package com.sanaya.metaversedb.repository

import com.sanaya.metaversedb.database.AppDatabase
import com.sanaya.metaversedb.model.CharacterEntity
import com.sanaya.metaversedb.model.FavoriteEntity
import com.sanaya.metaversedb.model.TeamEntity

class LocalRepository(database: AppDatabase) {

    private val characterDao = database.characterDao()
    private val favoriteDao = database.favoriteDao()
    private val teamDao = database.teamDao()

    suspend fun saveCharacters(characters: List<CharacterEntity>) {
        characterDao.insertCharacters(characters)
    }

    suspend fun getCharacters(): List<CharacterEntity> {
        return characterDao.getAllCharacters()
    }

    suspend fun saveFavorite(favorite: FavoriteEntity) {
        favoriteDao.addFavorite(favorite)
    }

    suspend fun getFavorites(): List<FavoriteEntity> {
        return favoriteDao.getAllFavorites()
    }

    suspend fun removeFavorite(characterId: Int) {
        favoriteDao.removeFavorite(characterId)
    }

    suspend fun refreshFavorites(favorites: List<FavoriteEntity>) {
        favoriteDao.clearFavorites()
        favoriteDao.addFavorites(favorites)
    }

    suspend fun saveTeam(team: TeamEntity) {
        teamDao.addTeam(team)
    }

    suspend fun getTeams(): List<TeamEntity> {
        return teamDao.getAllTeams()
    }

    suspend fun deleteTeam(teamId: String) {
        teamDao.deleteTeam(teamId)
    }

    suspend fun refreshTeams(teams: List<TeamEntity>) {
        teamDao.clearTeams()
        teamDao.addTeams(teams)
    }
}