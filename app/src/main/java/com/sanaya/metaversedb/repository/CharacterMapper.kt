package com.sanaya.metaversedb.repository

import com.sanaya.metaversedb.model.CharacterEntity
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.model.Favorite
import com.sanaya.metaversedb.model.FavoriteEntity
import com.sanaya.metaversedb.model.Team
import com.sanaya.metaversedb.model.TeamEntity

fun Character.toEntity(): CharacterEntity {
    return CharacterEntity(
        characterId = id,
        name = name,
        publisher = biography.publisher,
        imageUrl = images.md
    )
}

fun Favorite.toEntity(): FavoriteEntity {
    return FavoriteEntity(
        characterId = characterId,
        characterName = characterName,
        publisher = publisher,
        imageUrl = imageUrl,
        addedAt = addedAt
    )
}

fun Team.toEntity(): TeamEntity {
    return TeamEntity(
        teamId = teamId,
        teamName = teamName,
        description = description,
        characterIds = characterIds,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}