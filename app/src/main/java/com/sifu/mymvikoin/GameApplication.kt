package com.sifu.mymvikoin

import android.app.Application
import com.sifu.mymvikoin.data.di.dataModule
import com.sifu.mymvikoin.domain.di.domainModule
import com.sifu.mymvikoin.presentation.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class GameApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@GameApplication)
            modules(dataModule, domainModule, presentationModule)
        }
    }
}