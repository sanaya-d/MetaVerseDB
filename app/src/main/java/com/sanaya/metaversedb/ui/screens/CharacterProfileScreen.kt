
package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.sanaya.metaversedb.model.Character

private val ProfileNavy = Color(0xFF08182B)
private val ProfilePanel = Color(0xFF172B43)
private val ProfileCard = Color(0xFF203751)
private val ProfileGold = Color(0xFFFFC857)
private val ProfileBlue = Color(0xFF367BFF)
private val ProfileText = Color(0xFFF1F5FA)
private val ProfileMuted = Color(0xFFA9B9CC)

@Composable
fun CharacterProfileScreen(
    character: Character,
    onBackClick: () -> Unit
) {
    val stats = listOf(
        "INT" to character.powerstats.intelligence.toString(),
        "STR" to character.powerstats.strength.toString(),
        "SPD" to character.powerstats.speed.toString(),
        "DUR" to character.powerstats.durability.toString(),
        "PWR" to character.powerstats.power.toString(),
        "CMB" to character.powerstats.combat.toString()
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfileNavy)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // BACK NAVIGATION
        TextButton(
            onClick = onBackClick,
            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp)
        ) {
            Text(
                text = "← Back to Explorer",
                color = ProfileMuted,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // COLLECTIBLE HERO CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    BorderStroke(1.dp, ProfileGold.copy(alpha = 0.8f)),
                    RoundedCornerShape(20.dp)
                ),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = ProfilePanel
            )
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // HERO PORTRAIT
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(270.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(ProfileCard)
                ) {
                    AsyncImage(
                        model = character.images.lg,
                        contentDescription = character.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        ProfileNavy.copy(alpha = 0.95f)
                                    )
                                )
                            )
                    )
                }

                // CHARACTER IDENTITY
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = character.name.uppercase(),
                        color = ProfileGold,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )

                    Text(
                        text = character.biography.publisher
                            ?.ifBlank { "Unknown Publisher" }
                            ?: "Unknown Publisher",
                        color = ProfileText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = character.biography.fullName
                            .ifBlank { "Identity Unknown" },
                        color = ProfileMuted,
                        fontSize = 13.sp
                    )
                }

                HorizontalDivider(
                    color = ProfileGold.copy(alpha = 0.45f)
                )

                // ALIGNMENT
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "ALIGNMENT",
                        color = ProfileMuted,
                        fontSize = 11.sp,
                        letterSpacing = 1.sp
                    )

                    Text(
                        character.biography.alignment.ifBlank { "Unknown" }
                            .uppercase(),
                        color = ProfileGold,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    "POWER RATINGS",
                    color = ProfileGold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                // POWER STAT GRID
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    stats.chunked(3).forEach { rowStats ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowStats.forEach { (label, value) ->
                                Box(modifier = Modifier.weight(1f)) {
                                    PowerStatTile(label, value)
                                }
                            }
                        }
                    }
                }
            }
        }

        // BIOGRAPHY
        ProfileInfoSection(
            title = "01  /  BIOGRAPHY",
            details = listOf(
                "Full Name" to character.biography.fullName,
                "Aliases" to character.biography.aliases.joinToString(),
                "Birthplace" to character.biography.placeOfBirth,
                "First Appearance" to character.biography.firstAppearance
            )
        )

        // APPEARANCE
        ProfileInfoSection(
            title = "02  /  APPEARANCE",
            details = listOf(
                "Gender" to character.appearance.gender,
                "Race" to (character.appearance.race ?: "Unknown"),
                "Height" to character.appearance.height.joinToString(),
                "Weight" to character.appearance.weight.joinToString(),
                "Eye Color" to character.appearance.eyeColor,
                "Hair Color" to character.appearance.hairColor
            )
        )

        // WORK & CONNECTIONS
        ProfileInfoSection(
            title = "03  /  WORK & CONNECTIONS",
            details = listOf(
                "Occupation" to character.work.occupation,
                "Base" to character.work.base,
                "Group Affiliation" to character.connections.groupAffiliation,
                "Relatives" to character.connections.relatives
            )
        )

        Spacer(modifier = Modifier.height(12.dp))
    }
}

// POWER STAT TILE
@Composable
private fun PowerStatTile(
    label: String,
    value: String
) {
    val score = value.toIntOrNull()?.coerceIn(0, 100) ?: 0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(ProfileCard)
            .padding(horizontal = 9.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = value,
            color = ProfileGold,
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = label,
            color = ProfileMuted,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        LinearProgressIndicator(
            progress = { score / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = ProfileGold,
            trackColor = ProfileNavy
        )
    }
}

// INFORMATION SECTION
@Composable
private fun ProfileInfoSection(
    title: String,
    details: List<Pair<String, String>>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                BorderStroke(
                    1.dp,
                    ProfileGold.copy(alpha = 0.45f)
                ),
                RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = ProfilePanel
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {

            // SECTION HEADING
            Text(
                text = title,
                color = ProfileGold,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(
                color = ProfileGold.copy(alpha = 0.5f),
                thickness = 1.dp
            )

            Spacer(modifier = Modifier.height(4.dp))

            // FULL-WIDTH INFORMATION ROWS
            details.forEachIndexed { index, (label, value) ->

                ProfileInfoRow(
                    label = label,
                    value = value
                )

                if (index != details.lastIndex) {
                    HorizontalDivider(
                        color = ProfileBlue.copy(alpha = 0.3f),
                        thickness = 0.7.dp
                    )
                }
            }
        }
    }
}

// INDIVIDUAL INFORMATION ROW
@Composable
private fun ProfileInfoRow(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = label.uppercase(),
            color = ProfileGold,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Text(
            text = value.ifBlank { "Unknown" },
            color = ProfileText,
            fontSize = 15.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 22.sp
        )
    }
}
