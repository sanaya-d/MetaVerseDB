package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sanaya.metaversedb.model.Team
import com.sanaya.metaversedb.ui.components.ScreenHeader
import com.sanaya.metaversedb.ui.theme.BackgroundDark
import com.sanaya.metaversedb.ui.theme.Gold
import com.sanaya.metaversedb.ui.theme.TextMuted

@Composable
fun TeamBuilderScreen(
    teams: List<Team> = emptyList(),
    isLoading: Boolean = false,
    error: String? = null,
    modifier: Modifier = Modifier,
    onCreateTeamClick: () -> Unit = {},
    onTeamClick: (Team) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(20.dp)
    ) {
        ScreenHeader()

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "BUILD YOUR SQUAD",
            style = MaterialTheme.typography.labelMedium,
            color = Gold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Team Builder",
            style = MaterialTheme.typography.headlineMedium,
            color = TextMuted
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Assemble your ultimate team from across the multiverse.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onCreateTeamClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gold,
                contentColor = BackgroundDark
            )
        ) {
            Text("＋  Create New Team")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "YOUR TEAMS",
            style = MaterialTheme.typography.titleMedium,
            color = Gold
        )

        Spacer(modifier = Modifier.height(16.dp))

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

            error != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = error,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            teams.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No teams yet. Create your first squad!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = teams,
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
                            Column(
                                modifier = Modifier.padding(16.dp)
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