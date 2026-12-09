
package com.sanaya.metaversedb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ExplorerUiState(
    val characters: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ExplorerViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExplorerUiState())
    val uiState: StateFlow<ExplorerUiState> = _uiState.asStateFlow()

    fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = ExplorerUiState(isLoading = true)

            try {
                val characters = characterRepository.fetchAndCacheCharacters()

                _uiState.value = ExplorerUiState(
                    characters = characters
                )
            } catch (e: Exception) {
                _uiState.value = ExplorerUiState(
                    error = e.message ?: "Unable to load characters"
                )
            }
        }
    }
}
