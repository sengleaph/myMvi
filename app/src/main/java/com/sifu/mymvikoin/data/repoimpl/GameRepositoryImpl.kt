package com.sifu.mymvikoin.data.repoimpl

import com.sifu.mymvikoin.data.model.GameQueryParams
import com.sifu.mymvikoin.data.remote.GameApi
import com.sifu.mymvikoin.domain.model.Game
import com.sifu.mymvikoin.domain.repo.GameRepository

class GameRepositoryImpl(private val api: GameApi) : GameRepository {

    override suspend fun getGames(params: GameQueryParams): Result<List<Game>> =
        runCatching {
            api.getGames(params).map { dto ->
                Game(
                    id                    = dto.id,
                    title                 = dto.title,
                    thumbnail             = dto.thumbnail,
                    shortDescription      = dto.shortDescription,
                    gameUrl               = dto.gameUrl,
                    genre                 = dto.genre,
                    platform              = dto.platform,
                    publisher             = dto.publisher,
                    developer             = dto.developer,
                    releaseDate           = dto.releaseDate,
                    freeToGameProfileUrl  = dto.freeToGameProfileUrl
                )
            }
        }
}