package com.sanaya.metaversedb.repository

import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.remote.RetrofitInstance
import com.sanaya.metaversedb.model.CharacterEntity
import com.sanaya.metaversedb.database.AppDatabase
import com.sanaya.metaversedb.repository.toEntity

class CharacterRepository(
    private val localRepository: LocalRepository? = null
) {

    suspend fun getAllCharacters(): List<Character> {
        return RetrofitInstance.api.getAllCharacters()
    }

    suspend fun fetchAndCacheCharacters(): List<Character> {
        val characters = getAllCharacters()

        localRepository?.saveCharacters(
            characters.map { it.toEntity() }
        )

        return characters
    }
}