package com.sanaya.metaversedb.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey
    val characterId: Int,
    val name: String,
    val publisher: String?,
    val imageUrl: String
)