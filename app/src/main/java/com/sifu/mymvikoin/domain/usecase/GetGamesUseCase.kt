package com.sifu.mymvikoin.domain.usecase

import com.sifu.mymvikoin.data.model.GameQueryParams
import com.sifu.mymvikoin.domain.model.Game
import com.sifu.mymvikoin.domain.repo.GameRepository


class GetGamesUseCase(private val repository: GameRepository) {
    suspend operator fun invoke(params: GameQueryParams): Result<List<Game>> =
        repository.getGames(params)
}