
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
import com.sanaya.metaversedb.ui.screens.CreateTeamScreen
import com.sanaya.metaversedb.ui.screens.TeamBuilderScreen
import com.sanaya.metaversedb.ui.screens.TeamDetailsScreen
import com.sanaya.metaversedb.viewmodel.ExplorerViewModel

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
            if (
                currentRoute == "explorer" ||
                currentRoute == "collection" ||
                currentRoute == "teams"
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

                    NavigationBarItem(
                        selected = currentRoute == "teams",
                        onClick = {
                            navController.navigate("teams") {
                                popUpTo("explorer") {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text("Team Builder") },
                        icon = {}
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "explorer",
            modifier = modifier.padding(innerPadding)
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

            composable("teams") {
                TeamBuilderScreen(
                    teams = uiState.teams,
                    isLoading = uiState.isLoading,
                    error = uiState.teamError,
                    onCreateTeamClick = {
                        navController.navigate("createTeam")
                    },
                    onTeamClick = { team ->
                        navController.navigate("teamDetails/${team.teamId}")
                    }
                )
            }

            composable("createTeam") {
                CreateTeamScreen(
                    characters = uiState.characters,
                    isLoading = uiState.isLoading,
                    error = uiState.teamError,
                    isCreating = uiState.isCreatingTeam,
                    onCreateClick = { teamName, description, characterIds ->
                        explorerViewModel.createTeam(
                            teamName = teamName,
                            description = description,
                            characterIds = characterIds,
                            onSuccess = {
                                navController.popBackStack()
                            }
                        )
                    },
                    onCancelClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = "teamDetails/{teamId}",
                arguments = listOf(
                    navArgument("teamId") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->

                val teamId =
                    backStackEntry.arguments?.getString("teamId")

                val team = uiState.teams.find {
                    it.teamId == teamId
                }

                if (team != null) {
                    TeamDetailsScreen(
                        team = team,
                        characters = uiState.characters,
                        onBackClick = {
                            navController.popBackStack()
                        },
                        onCharacterClick = { character ->
                            navController.navigate("profile/${character.id}")
                        },
                        onUpdateTeam = { updatedTeam ->
                            explorerViewModel.updateTeam(updatedTeam)
                        },
                        onDeleteTeam = { id ->
                            explorerViewModel.deleteTeam(id)
                            navController.popBackStack()
                        }
                    )
                }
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
