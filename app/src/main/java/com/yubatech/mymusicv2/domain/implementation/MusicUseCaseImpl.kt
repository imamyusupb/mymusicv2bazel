package com.yubatech.mymusicv2.domain.implementation

import com.yubatech.mymusicv2.data.api.model.Result
import com.yubatech.mymusicv2.data.api.repository.MusicRepository
import com.yubatech.mymusicv2.domain.api.MusicUseCase
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class MusicUseCaseImpl(
    private val musicRepository: MusicRepository,
    private val dispatcher: CoroutineDispatcher
): MusicUseCase {
    override suspend fun invoke(query: String): List<Result> {
        return withContext(dispatcher) {
            musicRepository.searchMusic(query)
        }
    }
}