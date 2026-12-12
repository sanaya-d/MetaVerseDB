
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.ui.components.CharacterCard

@Composable
fun MyCollectionScreen(
    characters: List<Character>,
    favoriteIds: Set<Int>,
    onFavoriteClick: (Character) -> Unit,
    onCharacterClick: (Character) -> Unit
) {
    val favoriteCharacters = characters.filter {
        it.id in favoriteIds
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "My Collection",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (favoriteCharacters.isEmpty()) {
            Text("Your collection is empty.")
        } else {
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
