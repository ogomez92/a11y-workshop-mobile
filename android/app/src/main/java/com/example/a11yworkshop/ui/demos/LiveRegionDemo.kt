package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: the cart count updates on screen, but nothing tells TalkBack the
// status changed. A screen reader user taps "Add to cart" and hears silence —
// they have no confirmation that anything happened.
@Composable
private fun InaccessibleLiveRegion() {
    var count by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = { count++ }) { Text("Add to cart") }
        // Updates visually only — no announcement when it changes.
        Text("$count item(s) in cart", style = MaterialTheme.typography.bodyLarge)
    }
}

// ACCESSIBLE: the status Text is a polite live region, so TalkBack automatically
// announces the new value whenever it changes — without stealing focus.
@Composable
private fun AccessibleLiveRegion() {
    var count by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = { count++ }) { Text("Add to cart") }
        Text(
            text = "$count item(s) in cart",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        )
    }
}

val liveRegionDemo = Demo(
    id = "live-region",
    title = "Status announcements (live region)",
    summary = "A counter that changes silently vs. one that announces updates.",
    inaccessible = { InaccessibleLiveRegion() },
    accessible = { AccessibleLiveRegion() },
    explanation = Explanation(
        howToTest = "With TalkBack on, focus the \"Add to cart\" button and double-tap it a few " +
            "times. In the broken version you hear nothing change. In the fixed version TalkBack " +
            "announces \"1 item in cart\", \"2 items in cart\"… each time, while focus stays on the button.",
        problems = listOf(
            "When state changes away from the focused element, TalkBack isn't notified.",
            "The user gets no confirmation their action worked — a confusing, silent UI.",
            "This also hits validation errors, toasts, countdowns, and loading states.",
        ),
        fixes = listOf(
            "Mark the status text with Modifier.semantics { liveRegion = LiveRegionMode.Polite }.",
            "Polite waits for a pause; use LiveRegionMode.Assertive for urgent messages like errors.",
            "The announcement happens without moving focus, so the user keeps their place.",
        ),
        inaccessibleCode = """
Button(onClick = { count++ }) { Text("Add to cart") }
Text(count.toString() + " item(s) in cart")   // changes silently
        """,
        accessibleCode = """
Button(onClick = { count++ }) { Text("Add to cart") }
Text(
    count.toString() + " item(s) in cart",
    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
)   // TalkBack announces every change
        """,
    ),
)
