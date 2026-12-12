
package com.sanaya.metaversedb.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.sanaya.metaversedb.ui.screens.ExplorerScreen
import com.sanaya.metaversedb.ui.screens.MyCollectionScreen
import com.sanaya.metaversedb.ui.screens.CharacterProfileScreen
import com.sanaya.metaversedb.viewmodel.ExplorerViewModel
import androidx.compose.foundation.layout.PaddingValues

@Composable
fun AppNavigation(
    navController: NavHostController,
    explorerViewModel: ExplorerViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by explorerViewModel.uiState.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute == "explorer" ||
                currentRoute == "collection"
            ) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == "explorer",
                        onClick = {
                            navController.navigate("explorer") {
                                popUpTo("explorer") {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text("Explorer") },
                        icon = {}
                    )

                    NavigationBarItem(
                        selected = currentRoute == "collection",
                        onClick = {
                            navController.navigate("collection") {
                                popUpTo("explorer") {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text("My Collection") },
                        icon = {}
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "explorer",
            modifier = modifier
        ) {
            composable("explorer") {
                ExplorerScreen(
                    characters = uiState.characters,
                    favoriteIds = uiState.favoriteIds,
                    onFavoriteClick = { character ->
                        explorerViewModel.toggleFavorite(character)
                    },
                    onCharacterClick = { character ->
                        navController.navigate("profile/${character.id}")
                    }
                )
            }

            composable("collection") {
                MyCollectionScreen(
                    characters = uiState.characters,
                    favoriteIds = uiState.favoriteIds,
                    onFavoriteClick = { character ->
                        explorerViewModel.toggleFavorite(character)
                    },
                    onCharacterClick = { character ->
                        navController.navigate("profile/${character.id}")
                    }
                )
            }

            composable(
                route = "profile/{characterId}",
                arguments = listOf(
                    navArgument("characterId") {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->

                val characterId =
                    backStackEntry.arguments?.getInt("characterId")

                val character = uiState.characters.find {
                    it.id == characterId
                }

                if (character != null) {
                    CharacterProfileScreen(
                        character = character,
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
