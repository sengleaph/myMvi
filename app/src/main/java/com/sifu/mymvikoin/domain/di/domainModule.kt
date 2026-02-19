package com.sifu.mymvikoin.domain.di

import com.sifu.mymvikoin.domain.usecase.GetGamesUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetGamesUseCase(get()) }
}