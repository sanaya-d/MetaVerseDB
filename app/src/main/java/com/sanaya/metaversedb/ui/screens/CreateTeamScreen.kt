
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.sanaya.metaversedb.model.Character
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

    val filteredCharacters = characters.filter {
        it.name.contains(searchQuery.trim(), ignoreCase = true)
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
            .imePadding()
            .padding(horizontal = 20.dp)
    ) {

        // TOP HEADER AND CLOSE BUTTON
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Create Your Squad",
                color = Gold,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = onCancelClick,
                enabled = !isCreating,
                modifier = Modifier.size(40.dp)
            ) {
                Text(
                    text = "×",
                    color = Gold,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Light
                )
            }
        }

        // SQUAD IDENTITY
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(
                1.dp,
                Gold.copy(alpha = 0.25f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "SQUAD IDENTITY",
                    color = Gold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = teamName,
                    onValueChange = { teamName = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Squad Name") },
                    placeholder = { Text("Give your squad a name") },
                    singleLine = true,
                    enabled = !isCreating,
                    shape = RoundedCornerShape(12.dp),
                    colors = squadFieldColors()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Squad Description") },
                    placeholder = {
                        Text("What makes your squad special?")
                    },
                    singleLine = false,
                    maxLines = 2,
                    enabled = !isCreating,
                    shape = RoundedCornerShape(12.dp),
                    colors = squadFieldColors()
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // CHARACTER SECTION
        Text(
            text = "Choose your characters",
            color = Gold,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CHARACTER TABS
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = BackgroundDark,
            contentColor = Gold
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                enabled = !isCreating,
                text = {
                    Text(
                        "All Characters",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                }
            )

            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                enabled = !isCreating,
                text = {
                    Text(
                        "My Squad (${selectedCharacterIds.size})",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // SEARCH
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
                    fontSize = 25.sp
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
            enabled = !isCreating,
            shape = RoundedCornerShape(12.dp),
            colors = squadFieldColors()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // CHARACTER LIST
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
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (selectedTab == 1) {
                                "Your squad is empty."
                            } else {
                                "No characters found."
                            },
                            color = Gold,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = if (selectedTab == 1) {
                                "Select heroes from All Characters."
                            } else {
                                "Try another search."
                            },
                            color = TextMuted,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 12.dp)
                ) {
                    items(
                        items = displayedCharacters,
                        key = { it.id }
                    ) { character ->

                        val isSelected =
                            character.id in selectedCharacterIds

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(enabled = !isCreating) {
                                    selectedCharacterIds =
                                        if (isSelected) {
                                            selectedCharacterIds - character.id
                                        } else {
                                            selectedCharacterIds + character.id
                                        }
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) {
                                Gold.copy(alpha = 0.12f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                if (isSelected) 1.5.dp else 1.dp,
                                if (isSelected) Gold else Color.Transparent
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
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
                                        .size(66.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = character.name,
                                        color = if (isSelected) Gold else Color.White,
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = character.biography.publisher
                                            ?: "Unknown Publisher",
                                        color = TextMuted,
                                        fontSize = 13.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Checkbox(
                                    checked = isSelected,
                                    onCheckedChange = { checked ->
                                        selectedCharacterIds =
                                            if (checked) {
                                                selectedCharacterIds + character.id
                                            } else {
                                                selectedCharacterIds - character.id
                                            }
                                    },
                                    enabled = !isCreating,
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Gold,
                                        uncheckedColor = TextMuted,
                                        checkmarkColor = BackgroundDark
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        // ERROR MESSAGE
        if (error != null) {
            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // CREATE SQUAD ACTION
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = BackgroundDark,
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                HorizontalDivider(
                    color = Gold.copy(alpha = 0.25f)
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        onCreateClick(
                            teamName.trim(),
                            description.trim(),
                            selectedCharacterIds.toList()
                        )
                    },
                    enabled = teamName.isNotBlank() && !isCreating,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold,
                        contentColor = BackgroundDark,
                        disabledContainerColor =
                            MaterialTheme.colorScheme.surface,
                        disabledContentColor = TextMuted
                    )
                ) {
                    if (isCreating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(21.dp),
                            color = BackgroundDark,
                            strokeWidth = 2.dp
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            "Creating Squad...",
                            fontSize = 15.sp
                        )
                    } else {
                        Text(
                            "CREATE SQUAD (${selectedCharacterIds.size})",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
    }
}

// REUSABLE INPUT FIELD COLOURS
@Composable
private fun squadFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Gold,
        unfocusedBorderColor = TextMuted.copy(alpha = 0.6f),
        focusedLabelColor = Gold,
        unfocusedLabelColor = TextMuted,
        cursorColor = Gold,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedPlaceholderColor = TextMuted,
        unfocusedPlaceholderColor = TextMuted
    )
