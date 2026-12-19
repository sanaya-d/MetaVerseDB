
package com.sanaya.metaversedb.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.sanaya.metaversedb.R
import com.sanaya.metaversedb.ui.theme.Gold
import com.sanaya.metaversedb.ui.theme.TextMuted

@Composable
fun ScreenHeader(
    selectedTab: String,
    onExploreClick: () -> Unit,
    onCollectionClick: () -> Unit,
    onSquadsClick: () -> Unit,
    onSearchClick: () -> Unit,
    isSearchLoading: Boolean,
    isSearchExpanded: Boolean,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        // Centred branding row
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(112.dp)
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(
                    R.drawable.metaverse_db_logo_horizontal
                ),
                contentDescription = "MetaVerse.DB",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(104.dp),
                contentScale = ContentScale.Fit,
                alignment = Alignment.Center
            )
        }

        // Main navigation row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            HeaderTab(
                label = "EXPLORE",
                icon = Icons.Outlined.Explore,
                selected = selectedTab == "explorer",
                onClick = onExploreClick
            )

            HeaderTab(
                label = "COLLECTION",
                icon = Icons.Outlined.BookmarkBorder,
                selected = selectedTab == "collection",
                onClick = onCollectionClick
            )

            HeaderTab(
                label = "SQUADS",
                icon = Icons.Outlined.Groups,
                selected = selectedTab == "teams",
                onClick = onSquadsClick
            )
        }

        // Permanent search field
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text("Search...")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Gold
                    )
                },
                trailingIcon = {
                    IconButton(
                        onClick = onSearchClose
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Clear search",
                            tint = Gold
                        )
                    }
                },
                singleLine = true,
                shape = MaterialTheme.shapes.medium
            )

            if (isSearchLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = Gold,
                    strokeWidth = 2.dp
                )
            }
        }
    }
}

@Composable
private fun HeaderTab(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) Gold else TextMuted,
            modifier = Modifier.size(22.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            color = if (selected) Gold else TextMuted,
            style = MaterialTheme.typography.titleSmall
        )

        Spacer(modifier = Modifier.height(5.dp))

        if (selected) {
            Surface(
                modifier = Modifier
                    .width(36.dp)
                    .height(2.dp),
                color = Gold
            ) {}
        } else {
            Spacer(
                modifier = Modifier
                    .width(36.dp)
                    .height(2.dp)
            )
        }
    }
}
