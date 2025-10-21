package com.yubatech.mymusicv2.data.api.model


data class Music(
    val resultCount: Int = 0,
    val results: List<Result> = emptyList()
)