
package com.sanaya.metaversedb.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.sanaya.metaversedb.ui.components.ScreenHeader
import com.sanaya.metaversedb.ui.screens.CharacterProfileScreen
import com.sanaya.metaversedb.ui.screens.CreateTeamScreen
import com.sanaya.metaversedb.ui.screens.ExplorerScreen
import com.sanaya.metaversedb.ui.screens.MyCollectionScreen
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

    var isSearchExpanded by remember { mutableStateOf(false) }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showTopNavigation = currentRoute == "explorer" ||
            currentRoute == "collection" ||
            currentRoute == "teams"

    // Close and reset search whenever the active route changes.
    LaunchedEffect(currentRoute) {
        isSearchExpanded = false
        explorerViewModel.clearSearch()
    }

    fun closeSearch() {
        isSearchExpanded = false
        explorerViewModel.clearSearch()
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        if (showTopNavigation) {
            ScreenHeader(
                selectedTab = currentRoute ?: "explorer",

                onExploreClick = {
                    closeSearch()
                    navController.navigate("explorer") {
                        popUpTo("explorer") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },

                onCollectionClick = {
                    closeSearch()
                    navController.navigate("collection") {
                        popUpTo("explorer") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },

                onSquadsClick = {
                    closeSearch()
                    navController.navigate("teams") {
                        popUpTo("explorer") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },

                onSearchClick = {
                    isSearchExpanded = true
                },

                isSearchExpanded = isSearchExpanded,
                searchQuery = uiState.searchQuery,
                isSearchLoading = uiState.isSearchLoading,

                onSearchQueryChange = { query ->
                    explorerViewModel.searchCharacters(query)
                },

                onSearchClose = {
                    closeSearch()
                }
            )
        }

        NavHost(
            navController = navController,
            startDestination = "explorer",
            modifier = Modifier.weight(1f)
        ) {

            composable("explorer") {
                ExplorerScreen(
                    characters = uiState.characters,
                    favoriteIds = uiState.favoriteIds,
                    searchQuery = uiState.searchQuery,
                    searchResults = uiState.searchResults,
                    isSearchLoading = uiState.isSearchLoading,
                    isLoading = uiState.isLoading,
                    error = uiState.error,
                    onRetry = {
                        explorerViewModel.loadCharacters()
                    },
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
                    searchQuery = uiState.searchQuery,
                    searchResults = uiState.searchResults,
                    isSearchLoading = uiState.isSearchLoading,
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
                    searchQuery = uiState.searchQuery,
                    searchResults = uiState.searchResults,
                    isSearchLoading = uiState.isSearchLoading,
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
            ) { teamDetailsEntry ->

                val teamId = teamDetailsEntry.arguments?.getString("teamId")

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
            ) { profileEntry ->

                val characterId =
                    profileEntry.arguments?.getInt("characterId")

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
