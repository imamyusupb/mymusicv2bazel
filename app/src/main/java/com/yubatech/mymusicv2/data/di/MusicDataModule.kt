package com.yubatech.mymusicv2.data.di

import com.yubatech.mymusicv2.data.api.repository.MusicRepository
import com.yubatech.mymusicv2.data.implementation.remote.api.MusicApi
import com.yubatech.mymusicv2.data.implementation.repository.MusicRepositoryImpl
import com.yubatech.mymusicv2.core.coroutine.CoroutineQualifier
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit

val musicDataModule = module {
    single<MusicApi>{ provideMusicApi(get()) }
    single<MusicRepository> {
        MusicRepositoryImpl(
            musicApi = get(),
            ioDispatcher = get(named(CoroutineQualifier.IoDispatcher)),
        )
    }
}

private fun provideMusicApi(retrofit: Retrofit): MusicApi {
    return retrofit.create(MusicApi::class.java)
}