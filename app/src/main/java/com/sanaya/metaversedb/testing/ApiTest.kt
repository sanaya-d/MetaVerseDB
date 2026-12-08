package com.sanaya.metaversedb.testing

import android.util.Log
import com.sanaya.metaversedb.repository.CharacterRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ApiTest {
    fun testApi() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val repository = CharacterRepository()
                val characters = repository.getAllCharacters()

                Log.d("MetaVerseDB_API", "Total characters: ${characters.size}")
                Log.d("MetaverseDB_API", "First character: ${characters.first().name}")
            } catch (e: Exception) {
                Log.e("MetaVerseDB_API", "Request failed",e)
            }
        }
    }
}