
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.model.Team
import com.sanaya.metaversedb.ui.components.TeamEmblem
import com.sanaya.metaversedb.ui.theme.BackgroundDark
import com.sanaya.metaversedb.ui.theme.Gold
import com.sanaya.metaversedb.ui.theme.TextMuted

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
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {

        // Back navigation
        TextButton(
            onClick = onBackClick,
            contentPadding = PaddingValues(
                horizontal = 0.dp,
                vertical = 6.dp
            )
        ) {
            Text(
                text = "← Back to Your Squads",
                color = TextMuted,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Team identity header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TeamEmblem(teamName = team.teamName)

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = team.teamName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Gold,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Surface(
                        modifier = Modifier.size(40.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.5.dp, Gold)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = teamCharacters.size.toString(),
                                color = Gold,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = team.description
                        ?.takeIf { it.isNotBlank() }
                        ?: "No description added.",
                    color = TextMuted,
                    fontSize = 17.sp,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        HorizontalDivider(
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Character roster
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            if (teamCharacters.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Your squad is waiting!",
                                color = Gold,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Add characters to build your team.",
                                color = TextMuted,
                                fontSize = 15.sp
                            )
                        }
                    }
                }
            } else {
                items(
                    items = teamCharacters,
                    key = { it.id }
                ) { character ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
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
                                    .size(76.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable {
                                        onCharacterClick(character)
                                    },
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        onCharacterClick(character)
                                    }
                            ) {
                                Text(
                                    text = character.name,
                                    color = Gold,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = character.biography.publisher
                                        ?: "Unknown Publisher",
                                    color = TextMuted,
                                    fontSize = 14.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(modifier = Modifier.height(5.dp))

                                Text(
                                    text = "View Profile →",
                                    color = MaterialTheme.colorScheme.primary,
                                    fontSize = 14.sp
                                )
                            }

                            TextButton(
                                onClick = {
                                    onUpdateTeam(
                                        team.copy(
                                            characterIds = team.characterIds
                                                .filterNot {
                                                    it == character.id
                                                },
                                            updatedAt = System.currentTimeMillis()
                                        )
                                    )
                                }
                            ) {
                                Text(
                                    text = "Remove",
                                    color = TextMuted,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Bottom action panel
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = BackgroundDark,
            border = BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ActionPanelItem(
                    symbol = "+",
                    label = "Add",
                    modifier = Modifier.weight(1f),
                    onClick = { showAddDialog = true }
                )

                VerticalDivider(
                    modifier = Modifier.height(46.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                )

                ActionPanelItem(
                    symbol = "✎",
                    label = "Edit",
                    modifier = Modifier.weight(1f),
                    onClick = { showEditDialog = true }
                )

                VerticalDivider(
                    modifier = Modifier.height(46.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                )

                ActionPanelItem(
                    symbol = "×",
                    label = "Delete",
                    modifier = Modifier.weight(1f),
                    onClick = { showDeleteDialog = true }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }

    // EDIT TEAM DIALOG
    if (showEditDialog) {

        var name by remember(team.teamName) {
            mutableStateOf(team.teamName)
        }

        var description by remember(team.description) {
            mutableStateOf(team.description ?: "")
        }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            modifier = Modifier.border(
                1.dp,
                Gold.copy(alpha = 0.6f),
                RoundedCornerShape(24.dp)
            ),
            shape = RoundedCornerShape(24.dp),
            containerColor = BackgroundDark,
            titleContentColor = Gold,
            textContentColor = TextMuted,
            title = {
                Text(
                    "Edit Team",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Team Name") },
                        singleLine = true,
                        colors = appTextFieldColors()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Description") },
                        colors = appTextFieldColors()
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
                    Text("Save", color = Gold, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showEditDialog = false }
                ) {
                    Text("Cancel", color = TextMuted)
                }
            }
        )
    }

    // ADD CHARACTERS DIALOG WITH SEARCH
    if (showAddDialog) {

        var searchQuery by remember { mutableStateOf("") }

        var selectedIds by remember(team.characterIds) {
            mutableStateOf(team.characterIds.toSet())
        }

        val filteredCharacters = characters.filter { character ->
            character.name.contains(searchQuery.trim(), ignoreCase = true) ||
                    (character.biography.publisher?.contains(
                        searchQuery.trim(),
                        ignoreCase = true
                    ) == true)
        }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            modifier = Modifier.border(
                1.dp,
                Gold.copy(alpha = 0.6f),
                RoundedCornerShape(24.dp)
            ),
            shape = RoundedCornerShape(24.dp),
            containerColor = BackgroundDark,
            titleContentColor = Gold,
            textContentColor = TextMuted,
            title = {
                Column {
                    Text(
                        "Add Characters",
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        "${selectedIds.size} characters selected",
                        color = TextMuted,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    // Search field
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text("Search characters...")
                        },
                        leadingIcon = {
                            Text(
                                text = "⌕",
                                color = Gold,
                                fontSize = 24.sp
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                TextButton(
                                    onClick = { searchQuery = "" }
                                ) {
                                    Text("Clear", color = Gold)
                                }
                            }
                        },
                        singleLine = true,
                        colors = appTextFieldColors()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Filtered character list
                    if (filteredCharacters.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No characters found.",
                                color = TextMuted,
                                fontSize = 15.sp
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 320.dp)
                        ) {
                            items(
                                items = filteredCharacters,
                                key = { it.id }
                            ) { character ->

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
                                        .padding(vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = character.id in selectedIds,
                                        onCheckedChange = { checked ->
                                            selectedIds =
                                                if (checked) {
                                                    selectedIds + character.id
                                                } else {
                                                    selectedIds - character.id
                                                }
                                        },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = Gold,
                                            uncheckedColor = TextMuted,
                                            checkmarkColor = BackgroundDark
                                        )
                                    )

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = character.name,
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium
                                        )

                                        Text(
                                            text = character.biography.publisher
                                                ?: "Unknown Publisher",
                                            color = TextMuted,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            }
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
                    Text(
                        "Save Roster",
                        color = Gold,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showAddDialog = false }
                ) {
                    Text("Cancel", color = TextMuted)
                }
            }
        )
    }

    // DELETE TEAM DIALOG
    if (showDeleteDialog) {

        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            modifier = Modifier.border(
                1.dp,
                Gold.copy(alpha = 0.6f),
                RoundedCornerShape(24.dp)
            ),
            shape = RoundedCornerShape(24.dp),
            containerColor = BackgroundDark,
            titleContentColor = Gold,
            textContentColor = TextMuted,
            title = {
                Text(
                    "Delete Squad?",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    "Are you sure you want to delete ${team.teamName}? This cannot be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteTeam(team.teamId)
                        showDeleteDialog = false
                    }
                ) {
                    Text(
                        "Delete",
                        color = Gold,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteDialog = false }
                ) {
                    Text("Cancel", color = TextMuted)
                }
            }
        )
    }
}

// REUSABLE TEXT FIELD COLOURS
@Composable
private fun appTextFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Gold,
        unfocusedBorderColor = TextMuted.copy(alpha = 0.65f),
        focusedLabelColor = Gold,
        unfocusedLabelColor = TextMuted,
        cursorColor = Gold,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White
    )

// BOTTOM ACTION PANEL ITEM
@Composable
private fun ActionPanelItem(
    symbol: String,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = symbol,
            color = Gold,
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = label,
            color = Gold,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
