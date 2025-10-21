package com.yubatech.mymusicv2.domain.api

import com.yubatech.mymusicv2.data.api.model.Result

interface MusicUseCase {
    suspend fun invoke(query: String): List<Result>
}