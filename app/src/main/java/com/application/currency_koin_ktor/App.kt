package com.application.currency_koin_ktor

import android.app.Application
import com.application.currency_koin_ktor.di.coreModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


/**
 * @Author: Umer Dev
 * @Created: 31/07/2025
 * @File: App.kt
 */
class App: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(coreModule)
        }
    }

}