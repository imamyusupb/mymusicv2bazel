package com.yubatech.mymusicv2

import android.app.Application
import com.yubatech.mymusicv2.core.coroutine.coroutinesModule
import com.yubatech.mymusicv2.core.exoplayer.exoPlayerModule
import com.yubatech.mymusicv2.core.network.networkModule
import com.yubatech.mymusicv2.data.di.musicDataModule
import com.yubatech.mymusicv2.domain.di.musicDomainModule
import com.yubatech.mymusicv2.feature.musicFeatureModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@MainApplication)
            modules(
                coroutinesModule,
                networkModule,
                exoPlayerModule,
                musicDataModule,
                musicDomainModule,
                musicFeatureModule
            )
        }
    }
}