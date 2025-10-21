package com.yubatech.mymusicv2.data.api.repository

import com.yubatech.mymusicv2.data.api.model.Result

interface MusicRepository {
    suspend fun searchMusic(query: String): List<Result>
}