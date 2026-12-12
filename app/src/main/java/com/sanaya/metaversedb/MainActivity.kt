package com.sanaya.metaversedb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.sanaya.metaversedb.database.AppDatabase
import com.sanaya.metaversedb.firebase.AuthManager
import com.sanaya.metaversedb.repository.LocalRepository
import com.sanaya.metaversedb.repository.CharacterRepository
import com.sanaya.metaversedb.repository.FirestoreRepository
import com.sanaya.metaversedb.repository.SyncRepository
import com.sanaya.metaversedb.ui.navigation.AppNavigation
import com.sanaya.metaversedb.ui.theme.MetaVerseDBTheme
import com.sanaya.metaversedb.viewmodel.ExplorerViewModel
import com.sanaya.metaversedb.viewmodel.ExplorerViewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val localRepository = LocalRepository(database)
        val characterRepository = CharacterRepository(localRepository)

        val firestoreRepository = FirestoreRepository()
        val syncRepository = SyncRepository(
            firestoreRepository,
            localRepository
        )

        val viewModelFactory = ExplorerViewModelFactory(
            characterRepository,
            localRepository,
            syncRepository
        )

        setContent {
            MetaVerseDBTheme {

                val explorerViewModel: ExplorerViewModel = viewModel(
                    factory = viewModelFactory
                )

                LaunchedEffect(explorerViewModel) {
                    explorerViewModel.loadCharacters()
                }

                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    AppNavigation(
                        navController = navController,
                        explorerViewModel = explorerViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }

                LaunchedEffect(explorerViewModel) {
                    AuthManager.signInAnonymously(
                        onSuccess = { userId ->
                            println("Anonymous user signed in: $userId")
                            explorerViewModel.setUserId(userId)
                        },
                        onFailure = { exception ->
                            println(
                                "Anonymous sign-in failed: ${exception.message}"
                            )
                        }
                    )
                }
            }
        }
    }
}