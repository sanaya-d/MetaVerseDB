package com.sanaya.metaversedb.repository

import androidx.room.Dao
import  androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sanaya.metaversedb.model.CharacterEntity

@Dao
interface CharacterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<CharacterEntity>)

    @Query("SELECT * FROM characters")
    suspend fun getAllCharacters(): List<CharacterEntity>

    @Query("SELECT * FROM characters WHERE characterId = :id")
    suspend fun getCharacterById(id: Int): CharacterEntity?

    @Query("DELETE FROM characters")
    suspend fun clearCharacters()

}