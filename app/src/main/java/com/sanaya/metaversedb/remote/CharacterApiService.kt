package com.sanaya.metaversedb.remote

import com.sanaya.metaversedb.model.Character
import retrofit2.http.GET

interface CharacterApiService {

    @GET("all.json")
    suspend fun getAllCharacters(): List<Character>
}