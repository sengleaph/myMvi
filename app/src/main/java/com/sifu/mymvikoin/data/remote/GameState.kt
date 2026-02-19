package com.sifu.mymvikoin.data.remote

import com.sifu.mymvikoin.data.model.GameQueryParams
import com.sifu.mymvikoin.domain.model.Game

/** Everything the UI needs to render. */
data class GameState(
    val isLoading: Boolean            = false,
    val games: List<Game>             = emptyList(),
    val error: String?                = null,
    val queryParams: GameQueryParams = GameQueryParams.Default
)

/** All actions the user can trigger. */
sealed interface GameIntent {
    data object LoadGames : GameIntent
    data class ChangeParams(val params: GameQueryParams) : GameIntent
    data object Retry : GameIntent
}

/** One-shot side effects (navigation, snackbar, etc.). */
sealed interface GameEffect {
    data class ShowError(val message: String) : GameEffect
}