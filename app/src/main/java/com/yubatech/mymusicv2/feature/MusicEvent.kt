package com.yubatech.mymusicv2.feature

import com.yubatech.mymusicv2.data.api.model.Result

sealed class MusicEvent {
    data object OnBack : MusicEvent()
    data class OnSearch(val query: String) : MusicEvent()
    data class OnPrepare(val result: Result): MusicEvent()
    data class OnSeekTo(val position: Long): MusicEvent()
    data object OnPlayPause : MusicEvent()
    data object OnNext : MusicEvent()
    data object OnPrevious : MusicEvent()
}