package com.sifu.mymvikoin.data.remote

import com.sifu.mymvikoin.data.model.GameDto
import com.sifu.mymvikoin.data.model.GameQueryParams
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

private const val BASE_URL  = "https://www.freetogame.com/api"
private const val GAMES_PATH = "/games"

class GameApi(private val client: HttpClient) {

    /**
     * Fetches games using a [GameQueryParams] instance.
     * Maps each field in the class to a URL query parameter automatically.
     */
    suspend fun getGames(params: GameQueryParams): List<GameDto> =
        client.get("$BASE_URL$GAMES_PATH") {
            parameter("category", params.category)
            parameter("platform", params.platform)
        }.body()
}