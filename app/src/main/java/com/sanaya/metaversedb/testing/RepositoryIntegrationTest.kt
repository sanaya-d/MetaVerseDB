
package com.sanaya.metaversedb.testing

import android.content.Context
import android.util.Log
import com.sanaya.metaversedb.database.AppDatabase
import com.sanaya.metaversedb.repository.CharacterRepository
import com.sanaya.metaversedb.repository.FirestoreRepository
import com.sanaya.metaversedb.repository.LocalRepository
import com.sanaya.metaversedb.repository.SyncRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RepositoryIntegrationTest(context: Context) {

    private val database = AppDatabase.getDatabase(context)
    private val localRepository = LocalRepository(database)
    private val characterRepository = CharacterRepository(localRepository)
    private val firestoreRepository = FirestoreRepository()
    private val syncRepository = SyncRepository(
        firestoreRepository,
        localRepository
    )

    fun runTest() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val characters =
                    characterRepository.fetchAndCacheCharacters()

                Log.d("MetaVerseDB_INTEGRATION", "API characters: ${characters.size}")

                val localCharacters =
                    localRepository.getCharacters()

                Log.d("MetaVerseDB_INTEGRATION", "Room characters: ${localCharacters.size}")

                syncRepository.syncFavoritesFromCloud("test_user_01")
                syncRepository.syncTeamsFromCloud("test_user_01")

                Log.d("MetaVerseDB_INTEGRATION", "Favorites synced")
                Log.d("MetaVerseDB_INTEGRATION", "Teams synced")

            } catch (e: Exception) {
                Log.e("MetaVerseDB_INTEGRATION", "Integration test failed", e)
            }
        }
    }
}
