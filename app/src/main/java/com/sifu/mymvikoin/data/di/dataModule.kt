package com.sifu.mymvikoin.data.di

import com.sifu.mymvikoin.data.remote.GameApi
import com.sifu.mymvikoin.data.repoimpl.GameRepositoryImpl
import com.sifu.mymvikoin.domain.repo.GameRepository
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val dataModule = module {

    single {
        HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
            install(Logging) {
                level = LogLevel.BODY
            }
        }
    }

    single { GameApi(get()) }

    single<GameRepository> { GameRepositoryImpl(get()) }
}