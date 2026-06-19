package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private data class Contact(val name: String, val role: String, val status: String)

private val contacts = listOf(
    Contact("Jane Doe", "Software Engineer", "Online"),
    Contact("Sam Patel", "Product Designer", "Away"),
)

// INACCESSIBLE: each line of a contact card is its own focus stop, so TalkBack
// users must swipe three times per contact and hear the data in disconnected
// fragments ("Jane Doe" ... swipe ... "Software Engineer" ... swipe ... "Online").
@Composable
private fun InaccessibleGrouping() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        contacts.forEach { c ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(c.name, style = MaterialTheme.typography.titleMedium)
                    Text(c.role, style = MaterialTheme.typography.bodyMedium)
                    Text(c.status, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

// ACCESSIBLE: mergeDescendants collapses each card into a single focus stop, so
// TalkBack reads "Jane Doe, Software Engineer, Online" in one go.
@Composable
private fun AccessibleGrouping() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        contacts.forEach { c ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .semantics(mergeDescendants = true) {},
                ) {
                    Text(c.name, style = MaterialTheme.typography.titleMedium)
                    Text(c.role, style = MaterialTheme.typography.bodyMedium)
                    Text(c.status, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

val groupingDemo = Demo(
    id = "grouping",
    title = "Grouping related text",
    summary = "Card fields read as disconnected fragments vs. one merged announcement.",
    inaccessible = { InaccessibleGrouping() },
    accessible = { AccessibleGrouping() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe across a contact card. The broken version takes three " +
            "swipes per card and reads name, role, and status as separate, context-free items. The " +
            "fixed version reads the whole card as one item: \"Jane Doe, Software Engineer, Online\".",
        problems = listOf(
            "Each Text is its own accessibility node, so related info is split across many swipes.",
            "The pieces lose their relationship — \"Online\" alone doesn't say who is online.",
            "More focus stops mean more effort to read a simple card.",
        ),
        fixes = listOf(
            "Wrap the card content in Modifier.semantics(mergeDescendants = true) {}.",
            "TalkBack then reads all child text as a single, coherent announcement.",
            "Clickable cards merge automatically; for non-clickable groups, merge explicitly.",
        ),
        inaccessibleCode = """
Column {                       // 3 separate focus stops
    Text(c.name)
    Text(c.role)
    Text(c.status)
}
        """,
        accessibleCode = """
Column(
    Modifier.semantics(mergeDescendants = true) {},   // 1 focus stop
) {
    Text(c.name)
    Text(c.role)
    Text(c.status)
}
// reads as "Jane Doe, Software Engineer, Online"
        """,
    ),
)
