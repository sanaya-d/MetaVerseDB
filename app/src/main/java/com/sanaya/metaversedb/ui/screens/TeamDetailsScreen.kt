
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.model.Team

@Composable
fun TeamDetailsScreen(
    team: Team,
    characters: List<Character>,
    onBackClick: () -> Unit,
    onCharacterClick: (Character) -> Unit,
    onUpdateTeam: (Team) -> Unit,
    onDeleteTeam: (String) -> Unit
) {
    var showEditDialog by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val teamCharacters = characters.filter {
        it.id in team.characterIds
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text("← Back to Team Builder")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = team.teamName,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = team.description ?: "No description added.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${teamCharacters.size} Team Members",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { showAddDialog = true }) {
                Text("Add Characters")
            }

            OutlinedButton(onClick = { showEditDialog = true }) {
                Text("Edit Team")
            }

            TextButton(onClick = { showDeleteDialog = true }) {
                Text("Delete")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (teamCharacters.isEmpty()) {
            Text("This team has no characters yet.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(teamCharacters, key = { it.id }) { character ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = character.images.md,
                                contentDescription = character.name,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clickable {
                                        onCharacterClick(character)
                                    },
                                contentScale = ContentScale.Crop
                            )

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 12.dp)
                                    .clickable {
                                        onCharacterClick(character)
                                    }
                            ) {
                                Text(
                                    text = character.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = character.biography.publisher
                                        ?: "Unknown Publisher",
                                    style = MaterialTheme.typography.bodySmall
                                )

                                Text(
                                    text = "View Profile",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }

                            TextButton(
                                onClick = {
                                    onUpdateTeam(
                                        team.copy(
                                            characterIds = team.characterIds
                                                .filterNot { it == character.id },
                                            updatedAt = System.currentTimeMillis()
                                        )
                                    )
                                }
                            ) {
                                Text("Remove")
                            }
                        }
                    }
                }
            }
        }
    }

    if (showEditDialog) {
        var name by remember(team.teamName) {
            mutableStateOf(team.teamName)
        }
        var description by remember(team.description) {
            mutableStateOf(team.description ?: "")
        }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Team") },
            text = {
                Column {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Team Name") },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Description") }
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (name.isNotBlank()) {
                            onUpdateTeam(
                                team.copy(
                                    teamName = name.trim(),
                                    description = description.trim()
                                        .ifBlank { null },
                                    updatedAt = System.currentTimeMillis()
                                )
                            )
                            showEditDialog = false
                        }
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showAddDialog) {
        var selectedIds by remember(team.characterIds) {
            mutableStateOf(team.characterIds.toSet())
        }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Characters") },
            text = {
                LazyColumn(
                    modifier = Modifier.heightIn(max = 400.dp)
                ) {
                    items(characters, key = { it.id }) { character ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedIds =
                                        if (character.id in selectedIds) {
                                            selectedIds - character.id
                                        } else {
                                            selectedIds + character.id
                                        }
                                }
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = character.id in selectedIds,
                                onCheckedChange = {
                                    selectedIds =
                                        if (it) {
                                            selectedIds + character.id
                                        } else {
                                            selectedIds - character.id
                                        }
                                }
                            )

                            Text(
                                text = character.name,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUpdateTeam(
                            team.copy(
                                characterIds = selectedIds.toList(),
                                updatedAt = System.currentTimeMillis()
                            )
                        )
                        showAddDialog = false
                    }
                ) {
                    Text("Save Roster")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Team?") },
            text = {
                Text("Are you sure you want to delete ${team.teamName}? This cannot be undone.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteTeam(team.teamId)
                        showDeleteDialog = false
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
