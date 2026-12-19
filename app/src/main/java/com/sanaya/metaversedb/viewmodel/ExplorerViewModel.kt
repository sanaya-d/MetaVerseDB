
package com.sanaya.metaversedb.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.model.Favorite
import com.sanaya.metaversedb.model.Team
import com.sanaya.metaversedb.repository.CharacterRepository
import com.sanaya.metaversedb.repository.LocalRepository
import com.sanaya.metaversedb.repository.SyncRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class ExplorerUiState(
    val characters: List<Character> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val teams: List<Team> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isCreatingTeam: Boolean = false,
    val teamError: String? = null,
    val searchQuery: String = "",
    val searchResults: List<Character> = emptyList(),
    val isSearchLoading: Boolean = false
)

class ExplorerViewModel(
    private val characterRepository: CharacterRepository,
    private val localRepository: LocalRepository,
    private val syncRepository: SyncRepository,
    private var userId: String? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExplorerUiState())
    val uiState: StateFlow<ExplorerUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadCharacters()
        loadFavorites()
    }

    fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val characters = characterRepository.fetchAndCacheCharacters()

                val currentQuery = _uiState.value.searchQuery

                _uiState.value = _uiState.value.copy(
                    characters = characters,
                    searchResults = if (currentQuery.length >= 3) {
                        characters.filter {
                            it.name.contains(currentQuery, ignoreCase = true)
                        }
                    } else {
                        characters
                    },
                    isLoading = false,
                    isSearchLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unable to load characters"
                )
            }
        }
    }

    fun searchCharacters(query: String) {
        searchJob?.cancel()

        _uiState.value = _uiState.value.copy(
            searchQuery = query,
            searchResults = emptyList(),
            isSearchLoading = query.length >= 3
        )

        if (query.length < 3) {
            _uiState.value = _uiState.value.copy(
                searchResults = _uiState.value.characters,
                isSearchLoading = false
            )
            return
        }

        searchJob = viewModelScope.launch {
            delay(450)

            val results = _uiState.value.characters.filter { character ->
                character.name.contains(query, ignoreCase = true)
            }

            _uiState.value = _uiState.value.copy(
                searchResults = results,
                isSearchLoading = false
            )
        }
    }

    fun clearSearch() {
        searchJob?.cancel()

        _uiState.value = _uiState.value.copy(
            searchQuery = "",
            searchResults = _uiState.value.characters,
            isSearchLoading = false
        )
    }

    fun loadFavorites() {
        viewModelScope.launch {
            try {
                val favorites = localRepository.getFavorites()

                _uiState.value = _uiState.value.copy(
                    favoriteIds = favorites.map { it.characterId }.toSet()
                )
            } catch (e: Exception) {
                Log.e("FAVORITE_ERROR", "Unable to load favorites", e)
            }
        }
    }

    fun toggleFavorite(character: Character) {
        viewModelScope.launch {
            val currentFavorites = _uiState.value.favoriteIds
            val currentUserId = userId

            if (currentUserId == null) {
                Log.e("FAVORITE_ERROR", "User is not authenticated yet")
                return@launch
            }

            try {
                if (character.id in currentFavorites) {
                    syncRepository.removeFavorite(currentUserId, character.id)

                    _uiState.value = _uiState.value.copy(
                        favoriteIds = currentFavorites - character.id
                    )
                } else {
                    val favorite = Favorite(
                        characterId = character.id,
                        characterName = character.name,
                        publisher = character.biography.publisher,
                        imageUrl = character.images.md,
                        addedAt = System.currentTimeMillis()
                    )

                    syncRepository.addFavorite(currentUserId, favorite)

                    _uiState.value = _uiState.value.copy(
                        favoriteIds = currentFavorites + character.id
                    )
                }
            } catch (e: Exception) {
                Log.e("FAVORITE_ERROR", "Favorite update failed", e)
            }
        }
    }

    fun loadTeams() {
        viewModelScope.launch {
            try {
                val localTeams = localRepository.getTeams()

                val teams = localTeams.map { entity ->
                    Team(
                        teamId = entity.teamId,
                        teamName = entity.teamName,
                        description = entity.description,
                        characterIds = entity.characterIds,
                        createdAt = entity.createdAt,
                        updatedAt = entity.updatedAt
                    )
                }

                _uiState.value = _uiState.value.copy(teams = teams)
            } catch (e: Exception) {
                Log.e("TEAM_ERROR", "Unable to load local teams", e)
            }
        }
    }

    fun createTeam(
        teamName: String,
        description: String,
        characterIds: List<Int>,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val currentUserId = userId

            if (currentUserId == null) {
                _uiState.value = _uiState.value.copy(
                    teamError = "Please wait for authentication and try again."
                )
                return@launch
            }

            if (teamName.isBlank()) {
                _uiState.value = _uiState.value.copy(
                    teamError = "Please enter a team name."
                )
                return@launch
            }

            _uiState.value = _uiState.value.copy(
                isCreatingTeam = true,
                teamError = null
            )

            try {
                val currentTime = System.currentTimeMillis()

                val team = Team(
                    teamId = UUID.randomUUID().toString(),
                    teamName = teamName.trim(),
                    description = description.trim().ifBlank { null },
                    characterIds = characterIds.distinct(),
                    createdAt = currentTime,
                    updatedAt = currentTime
                )

                syncRepository.saveTeam(currentUserId, team)

                loadTeams()

                _uiState.value = _uiState.value.copy(
                    isCreatingTeam = false,
                    teamError = null
                )

                onSuccess()
            } catch (e: Exception) {
                Log.e("TEAM_ERROR", "Team creation failed", e)

                _uiState.value = _uiState.value.copy(
                    isCreatingTeam = false,
                    teamError = e.message
                        ?: "Unable to create team. Please try again."
                )
            }
        }
    }

    fun updateTeam(team: Team) {
        viewModelScope.launch {
            val currentUserId = userId

            if (currentUserId == null) {
                _uiState.value = _uiState.value.copy(
                    teamError = "User is not authenticated."
                )
                return@launch
            }

            try {
                syncRepository.saveTeam(currentUserId, team)
                loadTeams()
            } catch (e: Exception) {
                Log.e("TEAM_ERROR", "Team update failed", e)
                _uiState.value = _uiState.value.copy(
                    teamError = e.message ?: "Unable to update team."
                )
            }
        }
    }

    fun deleteTeam(teamId: String) {
        viewModelScope.launch {
            val currentUserId = userId

            if (currentUserId == null) {
                _uiState.value = _uiState.value.copy(
                    teamError = "User is not authenticated."
                )
                return@launch
            }

            try {
                syncRepository.deleteTeam(currentUserId, teamId)
                loadTeams()
            } catch (e: Exception) {
                Log.e("TEAM_ERROR", "Team deletion failed", e)
                _uiState.value = _uiState.value.copy(
                    teamError = e.message ?: "Unable to delete team."
                )
            }
        }
    }

    fun setUserId(id: String) {
        userId = id

        viewModelScope.launch {
            try {
                syncRepository.syncFavoritesFromCloud(id)
                loadFavorites()

                syncRepository.syncTeamsFromCloud(id)
                loadTeams()
            } catch (e: Exception) {
                Log.e("SYNC_ERROR", "Cloud sync failed", e)
            }
        }
    }
}
