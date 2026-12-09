package com.sanaya.metaversedb.repository

import com.sanaya.metaversedb.model.Favorite
import com.sanaya.metaversedb.model.Team

class SyncRepository(
    private val firestoreRepository: FirestoreRepository,
    private val localRepository: LocalRepository
) {

    suspend fun syncFavoritesFromCloud(userId: String) {
        val cloudFavorites = firestoreRepository.getFavorites(userId)

        localRepository.refreshFavorites(
            cloudFavorites.map { it.toEntity() }
        )
    }

    suspend fun syncTeamsFromCloud(userId: String) {
        val cloudTeams = firestoreRepository.getTeams(userId)

        localRepository.refreshTeams(
            cloudTeams.map { it.toEntity() }
        )
    }

    suspend fun addFavorite(userId: String, favorite: Favorite) {
        firestoreRepository.addFavorite(userId, favorite)
        localRepository.saveFavorite(favorite.toEntity())
    }

    suspend fun removeFavorite(userId: String, characterId: Int) {
        firestoreRepository.removeFavorite(userId, characterId)
        localRepository.removeFavorite(characterId)
    }

    suspend fun saveTeam(userId: String, team: Team) {
        firestoreRepository.addTeam(userId, team)
        localRepository.saveTeam(team.toEntity())
    }

    suspend fun deleteTeam(userId: String, teamId: String) {
        firestoreRepository.deleteTeam(userId, teamId)
        localRepository.deleteTeam(teamId)
    }
}