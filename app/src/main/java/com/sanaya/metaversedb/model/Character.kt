package com.sanaya.metaversedb.model

data class Character(
    val id: Int,
    val name: String,
    val slug: String,
    val powerstats: Powerstats,
    val biography: Biography,
    val appearance: Appearance,
    val work: Work,
    val connections: Connections,
    val images: Images
)