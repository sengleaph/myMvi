package com.sifu.mymvikoin.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sifu.mymvikoin.data.model.GameQueryParams
import com.sifu.mymvikoin.data.remote.GameEffect
import com.sifu.mymvikoin.data.remote.GameIntent
import com.sifu.mymvikoin.data.remote.GameState
import com.sifu.mymvikoin.domain.usecase.GetGamesUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(
    private val getGamesUseCase: GetGamesUseCase
) : ViewModel() {

    private val _state   = MutableStateFlow(value = GameState())
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val _effect  = Channel<GameEffect>(Channel.BUFFERED)
    val effect           = _effect.receiveAsFlow()

    init { handleIntent(GameIntent.LoadGames) }

    fun handleIntent(intent: GameIntent) {
        when (intent) {
            is GameIntent.LoadGames      -> loadGames()
            is GameIntent.Retry          -> loadGames()
            is GameIntent.ChangeParams   -> changeParams(intent.params)
        }
    }

    private fun changeParams(params: GameQueryParams) {
        _state.update { it.copy(queryParams = params) }
        loadGames()
    }

    private fun loadGames() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            getGamesUseCase(_state.value.queryParams)
                .onSuccess { games ->
                    _state.update { it.copy(isLoading = false, games = games) }
                }
                .onFailure { error ->
                    val msg = error.message ?: "Unknown error"
                    _state.update { it.copy(isLoading = false, error = msg) }
                    _effect.send(GameEffect.ShowError(msg))
                }
        }
    }
}