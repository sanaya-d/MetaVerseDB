
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.ui.components.CharacterCard
import com.sanaya.metaversedb.ui.theme.Gold
import com.sanaya.metaversedb.ui.theme.TextMuted

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun ExplorerScreen(
    characters: List<Character>,
    favoriteIds: Set<Int>,
    searchQuery: String,
    searchResults: List<Character>,
    isSearchLoading: Boolean,
    isLoading: Boolean,
    error: String?,
    onRetry: () -> Unit,
    onFavoriteClick: (Character) -> Unit,
    onCharacterClick: (Character) -> Unit
) {
    val displayedCharacters = if (searchQuery.length >= 3) {
        searchResults
    } else {
        characters
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "MEET THE LEGENDS OF THE MULTIVERSE",
                    fontSize = 23.sp,
                    lineHeight = 29.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gold
                )

                Spacer(modifier = Modifier.height(28.dp))
            }
        }

        if (isLoading && characters.isEmpty()) {
            item {
                CircularProgressIndicator(color = Gold)
            }
        } else if (error != null && characters.isEmpty()) {
            item {
                Column {
                    Text(
                        text = "Unable to load characters.",
                        color = TextMuted
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(onClick = onRetry) {
                        Text("Retry")
                    }
                }
            }
        } else if (
            searchQuery.length >= 3 &&
            !isSearchLoading &&
            searchResults.isEmpty()
        ) {
            item {
                Text(
                    text = "No characters found in Explorer.",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextMuted
                )
            }
        } else {
            items(
                items = displayedCharacters,
                key = { character -> character.id }
            ) { character ->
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
