package com.yubatech.mymusicv2.data.implementation.repository

import com.yubatech.mymusicv2.data.api.model.Result
import com.yubatech.mymusicv2.data.api.repository.MusicRepository
import com.yubatech.mymusicv2.data.implementation.remote.api.MusicApi
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class MusicRepositoryImpl(
    private val musicApi: MusicApi,
    private val ioDispatcher: CoroutineDispatcher,
): MusicRepository {
    override suspend fun searchMusic(query: String): List<Result> {
        return withContext(ioDispatcher) {
            val response = musicApi.searchMusics(query)
            if (response.isSuccessful) {
                response.body()?.results?.map { it.map() } ?: emptyList()
            } else {
                emptyList()
            }
        }
    }
}