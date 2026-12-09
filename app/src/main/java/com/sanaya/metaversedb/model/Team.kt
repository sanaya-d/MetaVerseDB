package com.sanaya.metaversedb.model

data class Team(
    var teamId: String = "",
    var teamName: String = "",
    var description: String? = "",
    var characterIds: List<Int> = emptyList(),
    var createdAt: Long = 0L,
    var updatedAt: Long = 0L
)
