package com.sanaya.metaversedb.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey
    val characterId: Int,
    val characterName: String,
    val publisher: String?,
    val imageUrl: String,
    val addedAt: Long
)