package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private val gold = Color(0xFFFFC107)

// INACCESSIBLE: a hand-built star rating. The stars are clickable but expose no
// role and no current value, so TalkBack reads five identical icon nodes and the
// user can neither tell the current rating nor understand what the control is.
@Composable
private fun InaccessibleRating() {
    var rating by remember { mutableIntStateOf(3) }
    Column {
        Text("Rate this article", style = MaterialTheme.typography.bodyMedium)
        Row {
            (1..5).forEach { star ->
                Icon(
                    imageVector = if (star <= rating) Icons.Filled.Star else Icons.Filled.StarBorder,
                    contentDescription = null, // no label, no role, no state
                    tint = gold,
                    modifier = Modifier
                        .size(40.dp)
                        .clickable { rating = star },
                )
            }
        }
    }
}

// ACCESSIBLE: every star is a real button with a label that says what tapping
// it does, and a live summary announces the current value as it changes.
@Composable
private fun AccessibleRating() {
    var rating by remember { mutableIntStateOf(3) }
    Column {
        Text("Rate this article", style = MaterialTheme.typography.bodyMedium)
        Row {
            (1..5).forEach { star ->
                val unit = if (star == 1) "star" else "stars"
                Icon(
                    imageVector = if (star <= rating) Icons.Filled.Star else Icons.Filled.StarBorder,
                    // The label describes the ACTION; Role.Button announces it as a button.
                    contentDescription = "Rate $star $unit",
                    tint = gold,
                    modifier = Modifier
                        .size(40.dp)
                        .clickable(role = Role.Button) { rating = star },
                )
            }
        }
        // A readable summary of the current value. liveRegion makes TalkBack
        // announce it automatically whenever the rating changes.
        Text(
            text = "Rating: $rating out of 5 stars",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .padding(top = 8.dp)
                .semantics { liveRegion = LiveRegionMode.Polite },
        )
    }
}

val customControlDemo = Demo(
    id = "custom-control",
    title = "Custom control (no role)",
    summary = "A hand-built star rating that exposes no role or value vs. one that does.",
    inaccessible = { InaccessibleRating() },
    accessible = { AccessibleRating() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe onto the stars. The broken control gives you " +
            "five unnamed, role-less stops and never tells you the current rating. The fixed " +
            "control names each star (\"Rate 4 stars, button\") and announces the new total " +
            "after you set it.",
        problems = listOf(
            "When you draw a control yourself, Compose only sees plain icons, not a control.",
            "No Role means TalkBack never says \"button\", so users don't know it's interactive.",
            "The current value (3 stars) is never announced.",
            "Five identical, unlabelled stars are impossible to operate by ear.",
        ),
        fixes = listOf(
            "Add role = Role.Button to each tappable star so it is announced as interactive.",
            "Give each star a contentDescription that states its effect (\"Rate 4 stars\").",
            "Surface the current value in a Text, and mark it liveRegion = Polite so changes are announced.",
            "Tip: for a continuous value, Slider / Modifier.progressSemantics models an adjustable better.",
        ),
        inaccessibleCode = """
Row {
    (1..5).forEach { star ->
        Icon(
            imageVector = if (star <= rating) Star else StarBorder,
            contentDescription = null,                 // no label
            modifier = Modifier.clickable { rating = star },  // no role, no state
        )
    }
}
        """,
        accessibleCode = """
Row {
    (1..5).forEach { star ->
        Icon(
            imageVector = if (star <= rating) Star else StarBorder,
            contentDescription = "Rate " + star + " stars",
            modifier = Modifier.clickable(role = Role.Button) { rating = star },
        )
    }
}
Text(
    "Rating: " + rating + " out of 5 stars",
    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
)
        """,
    ),
)
