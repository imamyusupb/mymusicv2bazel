package com.yubatech.mymusicv2.domain.di

import com.yubatech.mymusicv2.domain.api.MusicUseCase
import com.yubatech.mymusicv2.domain.implementation.MusicUseCaseImpl
import com.yubatech.mymusicv2.core.coroutine.CoroutineQualifier
import org.koin.core.qualifier.named
import org.koin.dsl.module

val musicDomainModule = module {
    single<MusicUseCase> {
        MusicUseCaseImpl(
            musicRepository = get(),
            dispatcher = get(named(CoroutineQualifier.IoDispatcher))
        )
    }
}