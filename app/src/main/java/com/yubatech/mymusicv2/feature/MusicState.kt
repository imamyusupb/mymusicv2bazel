package com.yubatech.mymusicv2.feature

import com.yubatech.mymusicv2.data.api.model.Result

data class MusicState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val results: List<Result> = emptyList(),
    val message: String = "",
    val isPlaying: Boolean = false,
    val position: Long = 0,
    val duration: Long = 0,
    val selectedSong: Result? = null
)
