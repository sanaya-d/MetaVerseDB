package com.sanaya.metaversedb.repository

import com.sanaya.metaversedb.firebase.FirestoreManager
import com.sanaya.metaversedb.model.Favorite
import com.sanaya.metaversedb.model.Team
import kotlinx.coroutines.tasks.await

class FirestoreRepository {

    private val db = FirestoreManager.db

// Adding, retrieving, deleting Favorite characters

    suspend fun addFavorite(userId: String, favorite: Favorite) {
        db.collection("users")
            .document(userId)
            .collection("favorites")
            .document(favorite.characterId.toString())
            .set(favorite)
            .await()
    }
    suspend fun getFavorites(userId: String): List<Favorite> {
        return db.collection("users")
            .document(userId)
            .collection("favorites")
            .get()
            .await()
            .toObjects(Favorite::class.java)
    }
    suspend fun removeFavorite(userId: String, characterId: Int) {
        db.collection("users")
            .document(userId)
            .collection("favorites")
            .document(characterId.toString())
            .delete()
            .await()
    }

// Adding, retrieving, updating, deleting Teams

    suspend fun addTeam(userId: String, team: Team) {
        db.collection("users")
            .document(userId)
            .collection("teams")
            .document(team.teamId)
            .set(team)
            .await()
    }
    suspend fun getTeams(userId: String): List<Team> {
        return db.collection("users")
            .document(userId)
            .collection("teams")
            .get()
            .await()
            .toObjects(Team::class.java)
    }
    suspend fun updateTeam(userId: String, team: Team) {
        db.collection("users")
            .document(userId)
            .collection("teams")
            .document(team.teamId)
            .set(team)
            .await()
    }
    suspend fun deleteTeam(userId: String, teamId: String) {
        db.collection("users")
            .document(userId)
            .collection("teams")
            .document(teamId)
            .delete()
            .await()
    }
}
