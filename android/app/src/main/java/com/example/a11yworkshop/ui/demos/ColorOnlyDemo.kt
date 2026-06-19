package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private val green = Color(0xFF2E7D32)
private val red = Color(0xFFC62828)
private val amber = Color(0xFFF9A825)

private data class Order(
    val id: String,
    val statusLabel: String,
    val color: Color,
    val icon: ImageVector,
)

private val orders = listOf(
    Order("Order #1024", "Paid", green, Icons.Filled.CheckCircle),
    Order("Order #1025", "Failed", red, Icons.Filled.Cancel),
    Order("Order #1026", "Pending", amber, Icons.Filled.Schedule),
)

// INACCESSIBLE: status is shown ONLY as a coloured dot. A colour-blind user
// can't tell green from red, and a TalkBack user hears just the order number —
// the dot has no label, so the status is completely lost.
@Composable
private fun InaccessibleColorOnly() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        orders.forEach { order ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(order.color),
                )
                Spacer(Modifier.width(12.dp))
                Text(order.id, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

// ACCESSIBLE: status is conveyed by colour AND an icon AND text. The colour is
// now redundant reinforcement, not the only signal. The decorative icon is
// hidden because the text already names the status.
@Composable
private fun AccessibleColorOnly() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        orders.forEach { order ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Icon is decorative (null), so TalkBack reads only the Text:
                // "Order #1024, Paid" — one clean announcement.
                Icon(order.icon, contentDescription = null, tint = order.color)
                Spacer(Modifier.width(12.dp))
                Text(
                    "${order.id}, ${order.statusLabel}",
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}

val colorOnlyDemo = Demo(
    id = "color-only",
    title = "Colour-only status",
    summary = "Status shown by a coloured dot alone vs. colour + icon + text.",
    inaccessible = { InaccessibleColorOnly() },
    accessible = { AccessibleColorOnly() },
    explanation = Explanation(
        howToTest = "Squint or imagine you can't distinguish red from green, then turn on TalkBack. " +
            "In the broken list the only difference between a paid and a failed order is the dot's " +
            "colour — and TalkBack just reads \"Order #1025\" with no status. The fixed list says " +
            "\"Order #1025, Failed\" and adds a distinct icon shape.",
        problems = listOf(
            "Colour is the only carrier of meaning, which fails for colour-blind and low-vision users.",
            "The coloured dot has no text alternative, so TalkBack conveys no status at all.",
            "Roughly 1 in 12 men have some form of colour vision deficiency.",
        ),
        fixes = listOf(
            "Always pair colour with a second cue: text and/or a distinct icon shape.",
            "Put the status into the accessible name (\"Order #1025, Failed\").",
            "Here the coloured icon is decorative (null) because the text already names the status.",
        ),
        inaccessibleCode = """
Row {
    Box(Modifier.size(16.dp).clip(CircleShape).background(order.color))  // colour only
    Text(order.id)   // no status text -> TalkBack never says "Failed"
}
        """,
        accessibleCode = """
Row {
    Icon(order.icon, contentDescription = null, tint = order.color)   // shape + colour
    Text(order.id + ", " + order.statusLabel)   // status in text too
}
// reads as "Order #1025, Failed"
        """,
    ),
)
