
package com.sanaya.metaversedb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.model.Favorite
import com.sanaya.metaversedb.repository.CharacterRepository
import com.sanaya.metaversedb.repository.LocalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.sanaya.metaversedb.model.FavoriteEntity
import com.sanaya.metaversedb.repository.SyncRepository
import android.util.Log

data class ExplorerUiState(
    val characters: List<Character> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ExplorerViewModel(
    private val characterRepository: CharacterRepository,
    private val localRepository: LocalRepository,
    private val syncRepository: SyncRepository,
    private var userId: String? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExplorerUiState())
    val uiState: StateFlow<ExplorerUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
        loadFavorites()
    }

    fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val characters = characterRepository.fetchAndCacheCharacters()

                _uiState.value = _uiState.value.copy(
                    characters = characters,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = ExplorerUiState(
                    error = e.message ?: "Unable to load characters"
                )
            }
        }
    }

    fun loadFavorites() {
        viewModelScope.launch {
            val favorites = localRepository?.getFavorites() ?: emptyList()

            _uiState.value = _uiState.value.copy(
                favoriteIds = favorites.map { it.characterId }.toSet()
            )
        }
    }

    fun toggleFavorite(character: Character) {
        println("FAVORITE CLICKED: ${character.name}")
        viewModelScope.launch {
            val currentFavorites = _uiState.value.favoriteIds
            val currentUserId = userId

            if (currentUserId == null) {
                println("Cannot update favorite: user not authenticated yet")
                return@launch
            }

            try {
                if (character.id in currentFavorites) {
                    syncRepository.removeFavorite(
                        currentUserId,
                        character.id
                    )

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

                    syncRepository.addFavorite(
                        currentUserId,
                        favorite
                    )

                    _uiState.value = _uiState.value.copy(
                        favoriteIds = currentFavorites + character.id
                    )
                }
            } catch (e: Exception) {
                Log.e("FAVORITE_ERROR", "Favorite update failed", e)
            }
        }
    }
    fun setUserId(id: String) {
        userId = id

        viewModelScope.launch {
            try {
                syncRepository.syncFavoritesFromCloud(id)
                loadFavorites()
            } catch (e: Exception) {
                println("Favorites sync failed: ${e.message}")
            }
        }
    }
}
