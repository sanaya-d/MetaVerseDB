package com.sanaya.metaversedb.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.sanaya.metaversedb.database.Converters

@TypeConverters(Converters::class)

@Entity(tableName = "teams")
data class TeamEntity(
    @PrimaryKey
    val teamId: String,
    val teamName: String,
    val description: String?,
    val characterIds: List<Int>,
    val createdAt: Long,
    val updatedAt: Long
)