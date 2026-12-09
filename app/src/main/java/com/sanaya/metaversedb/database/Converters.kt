package com.sanaya.metaversedb.database

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromIntList(value: List<Int>): String {
        return value.joinToString(",")
    }

    @TypeConverter
    fun toIntList(value: String): List<Int> {
        return if (value.isBlank()) {
            emptyList()
        } else {
            value.split(",").map { it.toInt()}
        }
    }
}