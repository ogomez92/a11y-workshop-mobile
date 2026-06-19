package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: an icon-only toolbar where every button passes
// contentDescription = null. TalkBack lands on each one and says only
// "button, double tap to activate" — the user has no idea what it does.
@Composable
private fun InaccessibleIconButtons() {
    Column {
        Text("Article toolbar", style = MaterialTheme.typography.bodyMedium)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, contentDescription = null) }
            IconButton(onClick = {}) { Icon(Icons.Filled.Share, contentDescription = null) }
            IconButton(onClick = {}) { Icon(Icons.Filled.Delete, contentDescription = null) }
            IconButton(onClick = {}) { Icon(Icons.Filled.MoreVert, contentDescription = null) }
        }
    }
}

// ACCESSIBLE: each icon describes the ACTION it performs.
@Composable
private fun AccessibleIconButtons() {
    Column {
        Text("Article toolbar", style = MaterialTheme.typography.bodyMedium)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, contentDescription = "Add to favorites") }
            IconButton(onClick = {}) { Icon(Icons.Filled.Share, contentDescription = "Share article") }
            IconButton(onClick = {}) { Icon(Icons.Filled.Delete, contentDescription = "Delete article") }
            IconButton(onClick = {}) { Icon(Icons.Filled.MoreVert, contentDescription = "More options") }
        }
    }
}

val iconButtonDemo = Demo(
    id = "icon-button",
    title = "Icon-only buttons",
    summary = "A toolbar of icons that are either unlabelled or describe their action.",
    inaccessible = { InaccessibleIconButtons() },
    accessible = { AccessibleIconButtons() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe across the toolbar. The broken version says " +
            "\"button\" four times with no name. The fixed version names each action: " +
            "\"Add to favorites, button\", \"Share article, button\", and so on.",
        problems = listOf(
            "Icon-only buttons have no visible text, so the icon's contentDescription is the only accessible name.",
            "contentDescription = null leaves the button unnamed — TalkBack just says \"button\".",
            "Users must guess what each button does, which is impossible by ear.",
        ),
        fixes = listOf(
            "Set contentDescription on each icon to the ACTION, not the picture (\"Share article\", not \"share icon\").",
            "Don't include the word \"button\" — TalkBack adds the role automatically.",
            "Keep labels short but unambiguous so a list of buttons stays distinct.",
        ),
        inaccessibleCode = """
IconButton(onClick = { share() }) {
    Icon(Icons.Filled.Share, contentDescription = null)   // unnamed button
}
        """,
        accessibleCode = """
IconButton(onClick = { share() }) {
    Icon(Icons.Filled.Share, contentDescription = "Share article")
}
        """,
    ),
)
