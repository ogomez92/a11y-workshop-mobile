package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private data class Section(val title: String, val body: String)

private val sections = listOf(
    Section("Shipping", "We ship worldwide within 3–5 business days using tracked couriers."),
    Section("Returns", "Items can be returned within 30 days as long as they are unused."),
    Section("Warranty", "Every product is covered by a two-year limited manufacturer warranty."),
)

// INACCESSIBLE: the titles only LOOK like headings (bold, larger). They carry
// no heading semantics, so TalkBack's "navigate by heading" gesture skips them
// and the user must swipe through every line to find a section.
@Composable
private fun InaccessibleHeadings() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        sections.forEach { section ->
            Text(section.title, style = MaterialTheme.typography.titleMedium)
            Text(section.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// ACCESSIBLE: each title is marked with semantics { heading() }, so TalkBack
// users can jump section-to-section with the heading-navigation gesture.
@Composable
private fun AccessibleHeadings() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        sections.forEach { section ->
            Text(
                section.title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.semantics { heading() },
            )
            Text(section.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

val headingsDemo = Demo(
    id = "headings",
    title = "Headings",
    summary = "Section titles that look bold vs. titles exposed as real headings.",
    inaccessible = { InaccessibleHeadings() },
    accessible = { AccessibleHeadings() },
    explanation = Explanation(
        howToTest = "With TalkBack on, set the reading control to \"Headings\" and swipe up/down. " +
            "On the broken screen nothing happens (no headings exist), so you must read every " +
            "line. On the fixed screen you jump straight from \"Shipping\" to \"Returns\" to " +
            "\"Warranty\".",
        problems = listOf(
            "Bold, larger text is a visual cue only; it conveys no structure to a screen reader.",
            "Without headings, TalkBack's heading-navigation gesture has nothing to land on.",
            "On long screens, users must linearly swipe through everything to find a section.",
        ),
        fixes = listOf(
            "Add Modifier.semantics { heading() } to each section title.",
            "This lets TalkBack (and Switch Access) jump heading-to-heading.",
            "Use real headings to express document structure, not just font size.",
        ),
        inaccessibleCode = """
Text(section.title, style = MaterialTheme.typography.titleMedium)  // looks like a heading
Text(section.body)
        """,
        accessibleCode = """
Text(
    section.title,
    style = MaterialTheme.typography.titleMedium,
    modifier = Modifier.semantics { heading() },   // real heading
)
Text(section.body)
        """,
    ),
)
