
package com.sanaya.metaversedb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sanaya.metaversedb.R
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

                // Permanent full-screen cityscape background
                Box(modifier = Modifier.fillMaxSize()) {

                    Image(
                        painter = painterResource(
                            id = R.drawable.explorer_cityscape_bg
                        ),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Subtle navy overlay for readability
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0x660D1726))
                    )

                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = Color.Transparent
                    ) { innerPadding ->

                        AppNavigation(
                            navController = navController,
                            explorerViewModel = explorerViewModel,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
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
