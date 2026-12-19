
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sanaya.metaversedb.model.Character
import com.sanaya.metaversedb.model.Team
import com.sanaya.metaversedb.ui.components.TeamEmblem
import com.sanaya.metaversedb.ui.theme.BackgroundDark
import com.sanaya.metaversedb.ui.theme.Gold
import com.sanaya.metaversedb.ui.theme.TextMuted

@Composable
fun TeamBuilderScreen(
    teams: List<Team> = emptyList(),
    searchQuery: String = "",
    searchResults: List<Character> = emptyList(),
    isSearchLoading: Boolean = false,
    isLoading: Boolean = false,
    error: String? = null,
    modifier: Modifier = Modifier,
    onCreateTeamClick: () -> Unit = {},
    onTeamClick: (Team) -> Unit = {}
) {
    val matchingCharacterIds = searchResults.map { it.id }.toSet()

    val displayedTeams = when {
        searchQuery.length < 3 -> teams
        isSearchLoading -> emptyList()
        else -> teams.filter { team ->
            team.teamName.contains(searchQuery, ignoreCase = true) ||
                    team.characterIds.any { it in matchingCharacterIds }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text(
            text = "YOUR CURATED SQUADS OF THE MULTIVERSE",
            fontSize = 23.sp,
            lineHeight = 29.sp,
            fontWeight = FontWeight.Bold,
            color = Gold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Scrollable team list
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Gold)
                    }
                }

                error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = error,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                searchQuery.length >= 3 && isSearchLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Gold)
                    }
                }

                searchQuery.length >= 3 && displayedTeams.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No matching characters or squads found.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted
                        )
                    }
                }

                teams.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No teams yet. Create your first squad!",
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextMuted
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 12.dp)
                    ) {
                        items(
                            items = displayedTeams,
                            key = { it.teamId }
                        ) { team ->

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onTeamClick(team)
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    TeamEmblem(teamName = team.teamName)

                                    Spacer(modifier = Modifier.width(14.dp))

                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = team.teamName,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Gold
                                        )

                                        if (!team.description.isNullOrBlank()) {
                                            Spacer(modifier = Modifier.height(6.dp))

                                            Text(
                                                text = team.description.orEmpty(),
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = TextMuted
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Text(
                                            text = "${team.characterIds.size} characters",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = TextMuted
                                        )

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Text(
                                            text = "Tap to view team →",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Gold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Fixed bottom button
        Button(
            onClick = onCreateTeamClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gold,
                contentColor = BackgroundDark
            )
        ) {
            Text(
                text = "Create New Squad",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
