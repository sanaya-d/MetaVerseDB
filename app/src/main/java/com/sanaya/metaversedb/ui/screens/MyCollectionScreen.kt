
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.ui.components.CharacterCard
import com.sanaya.metaversedb.ui.theme.Gold

@Composable
fun MyCollectionScreen(
    characters: List<Character>,
    favoriteIds: Set<Int>,
    searchQuery: String,
    searchResults: List<Character>,
    isSearchLoading: Boolean,
    onFavoriteClick: (Character) -> Unit,
    onCharacterClick: (Character) -> Unit
) {
    val favoriteCharacters = if (searchQuery.length >= 3) {
        searchResults.filter { it.id in favoriteIds }
    } else {
        characters.filter { it.id in favoriteIds }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "YOUR CHOSEN MULTIVERSE LEGENDS",
            fontSize = 23.sp,
            lineHeight = 29.sp,
            fontWeight = FontWeight.Bold,
            color = Gold
        )

        Spacer(modifier = Modifier.height(20.dp))

        when {
            favoriteIds.isEmpty() && searchQuery.length < 3 -> {
                EmptyCollectionMessage(
                    message = "Your collection is empty.",
                    supportingText = "Explore characters and add your favourites to see them here."
                )
            }

            searchQuery.length >= 3 &&
                    !isSearchLoading &&
                    favoriteCharacters.isEmpty() -> {
                EmptyCollectionMessage(
                    message = "No characters found in your Collection."
                )
            }

            else -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(favoriteCharacters) { character ->
                        CharacterCard(
                            character = character,
                            isFavorite = true,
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
}

@Composable
private fun EmptyCollectionMessage(
    message: String,
    supportingText: String? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )

        if (supportingText != null) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = supportingText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
