package com.sanaya.metaversedb.model

data class Favorite(
    var characterId: Int = 0,
    var characterName: String = "",
    var publisher: String? = "",
    var imageUrl: String = "",
    var addedAt: Long = 0L
)