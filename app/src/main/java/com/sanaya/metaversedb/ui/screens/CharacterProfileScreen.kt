package com.sanaya.metaversedb.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.sanaya.metaversedb.model.Character

@Composable
fun CharacterProfileScreen(
    character: Character,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Back Button
        TextButton(onClick = onBackClick) {
            Text("← Back to Explorer")
        }

        // Character Header
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AsyncImage(
                model = character.images.lg,
                contentDescription = character.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = character.name,
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text = character.biography.publisher ?: "Unknown Publisher",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = character.biography.alignment,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Biography
        ProfileSection(title = "Biography") {
            ProfileDetail("Full Name", character.biography.fullName)
            ProfileDetail("Aliases", character.biography.aliases.joinToString())
            ProfileDetail("Birthplace", character.biography.placeOfBirth)
            ProfileDetail("First Appearance", character.biography.firstAppearance)
        }

        // Powerstats
        ProfileSection(title = "Powerstats") {
            ProfileDetail("Intelligence", character.powerstats.intelligence.toString())
            ProfileDetail("Strength", character.powerstats.strength.toString())
            ProfileDetail("Speed", character.powerstats.speed.toString())
            ProfileDetail("Durability", character.powerstats.durability.toString())
            ProfileDetail("Power", character.powerstats.power.toString())
            ProfileDetail("Combat", character.powerstats.combat.toString())
        }

        // Appearance
        ProfileSection(title = "Appearance") {
            ProfileDetail("Gender", character.appearance.gender)
            ProfileDetail("Race", character.appearance.race ?: "Unknown")
            ProfileDetail("Height", character.appearance.height.joinToString())
            ProfileDetail("Weight", character.appearance.weight.joinToString())
            ProfileDetail("Eye Color", character.appearance.eyeColor)
            ProfileDetail("Hair Color", character.appearance.hairColor)
        }

        // Work and Connections
        ProfileSection(title = "Work & Connections") {
            ProfileDetail("Occupation", character.work.occupation)
            ProfileDetail("Base", character.work.base)
            ProfileDetail("Group Affiliation", character.connections.groupAffiliation)
            ProfileDetail("Relatives", character.connections.relatives)
        }
    }
}

@Composable
fun ProfileSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )

            content()
        }
    }
}

@Composable
fun ProfileDetail(
    label: String,
    value: String
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = value.ifBlank { "Unknown" },
            style = MaterialTheme.typography.bodyMedium
        )
    }
}