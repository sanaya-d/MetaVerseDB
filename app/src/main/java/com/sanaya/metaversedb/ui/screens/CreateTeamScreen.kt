
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.ui.components.ScreenHeader
import com.sanaya.metaversedb.ui.theme.BackgroundDark
import com.sanaya.metaversedb.ui.theme.Gold
import com.sanaya.metaversedb.ui.theme.TextMuted

@Composable
fun CreateTeamScreen(
    characters: List<Character>,
    isLoading: Boolean = false,
    error: String? = null,
    isCreating: Boolean = false,
    modifier: Modifier = Modifier,
    onCreateClick: (String, String, List<Int>) -> Unit = { _, _, _ -> },
    onCancelClick: () -> Unit = {}
) {
    var teamName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCharacterIds by remember { mutableStateOf(setOf<Int>()) }
    var selectedTab by remember { mutableIntStateOf(0) }

    val normalizedQuery = searchQuery.replace(
        Regex("[\\s-]"),
        ""
    )

    val filteredCharacters = characters.filter {
        it.name.replace(Regex("[\\s-]"), "")
            .contains(normalizedQuery, ignoreCase = true)
    }

    val displayedCharacters = if (selectedTab == 0) {
        filteredCharacters
    } else {
        filteredCharacters.filter {
            it.id in selectedCharacterIds
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(20.dp)
    ) {
        ScreenHeader()

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "TEAM BUILDER",
            style = MaterialTheme.typography.labelMedium,
            color = Gold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Create Your Team",
            style = MaterialTheme.typography.headlineMedium,
            color = TextMuted
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = teamName,
            onValueChange = { teamName = it },
            label = { Text("Team Name") },
            placeholder = { Text("Enter your team name") },
            singleLine = true,
            enabled = !isCreating,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description (Optional)") },
            placeholder = { Text("Describe your squad") },
            enabled = !isCreating,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "CHOOSE CHARACTERS",
            style = MaterialTheme.typography.titleMedium,
            color = Gold
        )

        Spacer(modifier = Modifier.height(8.dp))

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = BackgroundDark,
            contentColor = Gold
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("All Characters") }
            )

            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = {
                    Text("My Team (${selectedCharacterIds.size})")
                }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (selectedTab == 0) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search Characters") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
        }

        Text(
            text = "${selectedCharacterIds.size} characters selected",
            style = MaterialTheme.typography.labelMedium,
            color = TextMuted
        )

        Spacer(modifier = Modifier.height(8.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Gold)
                }
            }

            displayedCharacters.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (selectedTab == 1) {
                            "Your selected characters will appear here."
                        } else {
                            "No characters found."
                        },
                        color = TextMuted
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = displayedCharacters,
                        key = { it.id }
                    ) { character ->

                        val isSelected =
                            character.id in selectedCharacterIds

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isCreating) {
                                    selectedCharacterIds =
                                        if (isSelected) {
                                            selectedCharacterIds - character.id
                                        } else {
                                            selectedCharacterIds + character.id
                                        }
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = ImageRequest.Builder(
                                        LocalContext.current
                                    )
                                        .data(character.images.sm)
                                        .crossfade(true)
                                        .build(),
                                    contentDescription = character.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                )

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = character.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextMuted,
                                    modifier = Modifier.weight(1f)
                                )

                                Checkbox(
                                    checked = isSelected,
                                    onCheckedChange = { checked ->
                                        selectedCharacterIds =
                                            if (checked) {
                                                selectedCharacterIds +
                                                        character.id
                                            } else {
                                                selectedCharacterIds -
                                                        character.id
                                            }
                                    },
                                    enabled = !isCreating,
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Gold
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        if (error != null) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                onCreateClick(
                    teamName.trim(),
                    description.trim(),
                    selectedCharacterIds.toList()
                )
            },
            enabled = teamName.isNotBlank() && !isCreating,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gold,
                contentColor = BackgroundDark
            )
        ) {
            if (isCreating) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = BackgroundDark,
                    strokeWidth = 2.dp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Creating Team...")
            } else {
                Text("Create Team (${selectedCharacterIds.size})")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = onCancelClick,
            enabled = !isCreating,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }
    }
}
