package com.sifu.mymvikoin.data.model

/**
 * Encapsulates the query parameters for the FreeToGame /games endpoint.
 *
 * Usage:
 *   val params = GameQueryParams(category = "racing", platform = "pc")
 *   // → ?category=racing&platform=pc
 */
data class GameQueryParams(
    val category: String,
    val platform: String
) {
    companion object {
        /** Convenient preset used by the app's main screen. */
        val Default = GameQueryParams(category = "racing", platform = "pc")
    }
}