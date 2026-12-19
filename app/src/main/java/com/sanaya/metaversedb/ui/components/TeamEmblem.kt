
package com.sanaya.metaversedb.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sanaya.metaversedb.ui.theme.BackgroundDark
import com.sanaya.metaversedb.ui.theme.Gold
import androidx.compose.material3.MaterialTheme

private val TeamShieldShape = GenericShape { size, _ ->
    moveTo(size.width * 0.12f, 0f)
    lineTo(size.width * 0.88f, 0f)
    lineTo(size.width, size.height * 0.18f)
    lineTo(size.width * 0.90f, size.height * 0.65f)
    quadraticBezierTo(
        size.width * 0.78f,
        size.height * 0.88f,
        size.width * 0.5f,
        size.height
    )
    quadraticBezierTo(
        size.width * 0.22f,
        size.height * 0.88f,
        size.width * 0.10f,
        size.height * 0.65f
    )
    lineTo(0f, size.height * 0.18f)
    close()
}

private fun getTeamInitials(teamName: String): String {
    val words = teamName.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotBlank() }

    return when {
        words.isEmpty() -> "?"
        words.size == 1 -> words.first().first().uppercase()
        else -> words.take(3)
            .mapNotNull { it.firstOrNull()?.uppercaseChar() }
            .joinToString("")
    }
}

@Composable
fun TeamEmblem(
    teamName: String,
    modifier: Modifier = Modifier
) {
    val heroBlue = MaterialTheme.colorScheme.primary

    Box(
        modifier = modifier
            .size(width = 68.dp, height = 76.dp)
            .clip(TeamShieldShape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(heroBlue, BackgroundDark)
                )
            )
            .border(
                width = 2.dp,
                color = Gold,
                shape = TeamShieldShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = getTeamInitials(teamName),
            color = Gold,
            fontFamily = FontFamily.Serif,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.5.sp
        )
    }
}
