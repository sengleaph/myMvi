package com.sifu.mymvikoin.domain.repo

import com.sifu.mymvikoin.data.model.GameQueryParams
import com.sifu.mymvikoin.domain.model.Game


interface GameRepository {
    suspend fun getGames(params: GameQueryParams): Result<List<Game>>
}