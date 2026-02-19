package com.sifu.mymvikoin.presentation.di

import com.sifu.mymvikoin.presentation.GameViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel { GameViewModel(get()) }
}