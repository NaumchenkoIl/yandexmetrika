package com.example.yandexmetrika

import android.app.Application
import io.appmetrica.analytics.AppMetrica
import io.appmetrica.analytics.AppMetricaConfig

class YourApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        val config = AppMetricaConfig.newConfigBuilder("6542620c-a850-4051-82d8-2f14cfff134f").build()
        AppMetrica.activate(this, config)
    }
}