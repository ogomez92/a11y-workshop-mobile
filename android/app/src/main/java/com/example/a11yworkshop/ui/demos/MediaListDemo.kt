package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private data class Video(val title: String, val duration: String)

private val videos = listOf(
    Video("Building an accessible form", "4 min 12 sec"),
    Video("Labelling images well", "3 min 05 sec"),
    Video("Custom controls and roles", "6 min 47 sec"),
    Video("Designing for TalkBack", "5 min 30 sec"),
)

// INACCESSIBLE: every row is the identical phrase "Tap to play video" with a
// clickable row that has no button role. A TalkBack user hears the same thing
// four times and has no idea which video is which.
@Composable
private fun InaccessibleMediaList() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        videos.forEach { _ ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable { /* play */ }
                    .padding(12.dp),
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(12.dp))
                Text("Tap to play video")
            }
        }
    }
}

// ACCESSIBLE: each row is a single button-roled node with a unique, meaningful
// label. The decorative play icon is hidden so it is not announced twice.
@Composable
private fun AccessibleMediaList() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        videos.forEach { video ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    // clickable() merges its children into ONE focus stop, and
                    // role + onClickLabel make it announce as a button.
                    .clickable(
                        role = Role.Button,
                        onClickLabel = "Play video",
                    ) { /* play */ }
                    .padding(12.dp),
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(12.dp))
                Text("Play \"${video.title}\", ${video.duration}")
            }
        }
    }
}

val mediaListDemo = Demo(
    id = "media-list",
    title = "“Tap to play video” list",
    summary = "A list of media rows that are indistinguishable vs. uniquely labelled buttons.",
    inaccessible = { InaccessibleMediaList() },
    accessible = { AccessibleMediaList() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe down the list. The broken list announces " +
            "\"Tap to play video\" over and over with no way to tell the rows apart, and " +
            "never says \"button\". The fixed list announces each video's title, length, " +
            "and that it is a button.",
        problems = listOf(
            "Every row has the identical label \"Tap to play video\", so rows are indistinguishable by ear.",
            "The clickable row has no Role.Button, so TalkBack never says it is a button.",
            "\"Tap\" is a sighted instruction; a TalkBack user double-taps, so the wording is wrong for them.",
            "The play icon and the text can be announced as two separate pieces.",
        ),
        fixes = listOf(
            "Give each row a unique label that includes the title and duration.",
            "Add role = Role.Button (and an onClickLabel like \"Play video\") to the clickable.",
            "Mark the decorative play icon with contentDescription = null.",
            "clickable() already merges its children, so the icon and text become one clean announcement.",
        ),
        inaccessibleCode = """
Row(Modifier.clickable { play() }) {     // no role
    Icon(Icons.Filled.PlayArrow, contentDescription = null)
    Text("Tap to play video")            // identical for every row
}
        """,
        accessibleCode = """
Row(
    Modifier
        .minimumInteractiveComponentSize()
        .clickable(
            role = Role.Button,            // announced as a button
            onClickLabel = "Play video",   // clickable() also merges children
        ) { play() },
) {
    Icon(Icons.Filled.PlayArrow, contentDescription = null)
    Text("Play \"Building an accessible form\", 4 min 12 sec")
}
        """,
    ),
)
