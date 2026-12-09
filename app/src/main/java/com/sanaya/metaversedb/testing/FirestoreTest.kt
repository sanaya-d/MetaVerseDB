
package com.sanaya.metaversedb.testing

import android.util.Log
import com.sanaya.metaversedb.model.Favorite
import com.sanaya.metaversedb.model.Team
import com.sanaya.metaversedb.repository.FirestoreRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FirestoreTest {

    fun testFirestore() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val repository = FirestoreRepository()
                val userId = "test_user_01"

                val favorite = Favorite(
                    characterId = 620,
                    characterName = "Spider-Man",
                    publisher = "Marvel Comics",
                    imageUrl = "https://example.com/spiderman.jpg",
                    addedAt = System.currentTimeMillis()
                )

                repository.addFavorite(userId, favorite)

                val favorites = repository.getFavorites(userId)

                Log.d("MetaVerseDB_FIRESTORE", "Favorites: ${favorites.size}")
                Log.d("MetaVerseDB_FIRESTORE", "First favorite: ${favorites.firstOrNull()?.characterName}")

                val team = Team(
                    teamId = "team_test_01",
                    teamName = "Justice League",
                    description = "Earth's greatest heroes.",
                    characterIds = listOf(644, 70, 620),
                    createdAt = System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis()
                )

                repository.addTeam(userId, team)

                val teams = repository.getTeams(userId)

                Log.d("MetaVerseDB_FIRESTORE", "Teams: ${teams.size}")
                Log.d("MetaVerseDB_FIRESTORE", "First team: ${teams.firstOrNull()?.teamName}")

            } catch (e: Exception) {
                Log.e("MetaVerseDB_FIRESTORE", "Firestore test failed", e)
            }
        }
    }
}
