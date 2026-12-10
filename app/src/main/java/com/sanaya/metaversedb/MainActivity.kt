
package com.sanaya.metaversedb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.sanaya.metaversedb.ui.theme.MetaVerseDBTheme
import com.sanaya.metaversedb.database.AppDatabase
import com.sanaya.metaversedb.repository.LocalRepository
import com.sanaya.metaversedb.repository.CharacterRepository
import com.sanaya.metaversedb.viewmodel.ExplorerViewModel
import com.sanaya.metaversedb.viewmodel.ExplorerViewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.layout.padding
import com.sanaya.metaversedb.ui.screens.ExplorerScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = AppDatabase.getDatabase(applicationContext)
        val localRepository = LocalRepository(database)
        val characterRepository = CharacterRepository(localRepository)
        val viewModelFactory = ExplorerViewModelFactory(characterRepository)

        setContent {
            MetaVerseDBTheme {
                val explorerViewModel: ExplorerViewModel = viewModel(
                    factory = viewModelFactory
                )
                LaunchedEffect(explorerViewModel) {
                    explorerViewModel.loadCharacters()
                }
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    val uiState = explorerViewModel.uiState.collectAsState()

                    if (uiState.value.isLoading) {
                        Text("Loading characters...",
                        modifier = Modifier.padding(innerPadding))
                    } else if (uiState.value.error != null) {
                        Text("Error: ${uiState.value.error}",
                        modifier = Modifier.padding(innerPadding))
                    } else {
                        ExplorerScreen(
                            characters = uiState.value.characters
                        )
                    }
                }
            }
        }
    }
}