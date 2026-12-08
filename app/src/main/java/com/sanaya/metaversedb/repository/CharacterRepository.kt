package com.sanaya.metaversedb.repository

import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.remote.RetrofitInstance

class CharacterRepository {

    suspend fun getAllCharacters(): List<Character> {
        return RetrofitInstance.api.getAllCharacters()
    }
}