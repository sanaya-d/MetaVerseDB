package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sanaya.metaversedb.ui.theme.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.sanaya.metaversedb.ui.components.ScreenHeader
import com.sanaya.metaversedb.ui.components.CharacterSearchBar
import com.sanaya.metaversedb.model.Character
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.sanaya.metaversedb.ui.components.CharacterCard

@Composable
fun ExplorerScreen(
    characters: List<Character>,
    favoriteIds: Set<Int>,
    onFavoriteClick: (Character) -> Unit,
    onCharacterClick: (Character) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val normalizedQuery = searchQuery.replace(Regex("[\\s-]"), "")

    val filteredCharacters = characters.filter {
        it.name.replace(Regex("[\\s-]"), "")
            .contains(normalizedQuery, ignoreCase = true)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(20.dp)
    ) {
        ScreenHeader()

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "EXPLORE THE MULTIVERSE",
            style = MaterialTheme.typography.labelMedium,
            color = Gold
        )

        CharacterSearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Discover your heroes.",
            style = MaterialTheme.typography.titleMedium,
            color = TextMuted
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (filteredCharacters.isEmpty()) {
            Text(
                text = "No characters found.",
                style = MaterialTheme.typography.titleMedium,
                color = TextMuted
            )
        } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(filteredCharacters) { character ->
                        CharacterCard(
                            character = character,
                            isFavorite = character.id in favoriteIds,
                            onFavoriteClick = {
                                onFavoriteClick(character)
                            },
                            onClick = {
                                onCharacterClick(character)
                            }
                        )
                    }
                }
            }
        }
    }