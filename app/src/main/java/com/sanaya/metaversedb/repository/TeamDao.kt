package com.sanaya.metaversedb.repository

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sanaya.metaversedb.model.TeamEntity

@Dao
interface TeamDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addTeam(team: TeamEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addTeams(teams: List<TeamEntity>)

    @Query("SELECT * FROM teams")
    suspend fun getAllTeams(): List<TeamEntity>

    @Query("DELETE FROM teams WHERE teamId = :id")
    suspend fun deleteTeam(id: String)

    @Query("DELETE FROM teams")
    suspend fun clearTeams()
}