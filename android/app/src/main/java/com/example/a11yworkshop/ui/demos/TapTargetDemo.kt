package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: a quantity stepper built from 24dp clickable Boxes crammed
// together. The targets are far below the 48dp minimum, so they are hard to
// hit for everyone and nearly impossible with a motor impairment or large
// finger — and TalkBack's focus rectangle is tiny.
@Composable
private fun InaccessibleStepper() {
    var qty by remember { mutableIntStateOf(1) }
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .clickable { if (qty > 0) qty-- },
            contentAlignment = Alignment.Center,
        ) { Icon(Icons.Filled.Remove, contentDescription = "Decrease", modifier = Modifier.size(16.dp)) }

        Text("$qty", modifier = Modifier.padding(horizontal = 4.dp))

        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .clickable { qty++ },
            contentAlignment = Alignment.Center,
        ) { Icon(Icons.Filled.Add, contentDescription = "Increase", modifier = Modifier.size(16.dp)) }
    }
}

// ACCESSIBLE: IconButton enforces a 48dp minimum interactive size out of the
// box (even when the icon itself is small), with comfortable spacing between
// the two controls.
@Composable
private fun AccessibleStepper() {
    var qty by remember { mutableIntStateOf(1) }
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        IconButton(onClick = { if (qty > 0) qty-- }) {
            Icon(Icons.Filled.Remove, contentDescription = "Decrease quantity")
        }
        Text("$qty", style = MaterialTheme.typography.titleMedium)
        IconButton(onClick = { qty++ }) {
            Icon(Icons.Filled.Add, contentDescription = "Increase quantity")
        }
    }
}

val tapTargetDemo = Demo(
    id = "tap-target",
    title = "Touch target size",
    summary = "Tiny 24dp buttons squeezed together vs. comfortable 48dp targets.",
    inaccessible = { InaccessibleStepper() },
    accessible = { AccessibleStepper() },
    explanation = Explanation(
        howToTest = "Try tapping +/− quickly with your thumb, and explore with TalkBack. The " +
            "broken stepper's 24dp targets are easy to miss and sit almost on top of each other; " +
            "TalkBack's green focus box is tiny. The fixed stepper's 48dp targets are easy to hit " +
            "and well separated.",
        problems = listOf(
            "24dp targets are well below the 48dp x 48dp minimum recommended by Material and WCAG.",
            "Adjacent tiny targets cause mis-taps — you decrease when you meant to increase.",
            "Small targets hurt users with motor impairments, tremors, or just large fingers.",
        ),
        fixes = listOf(
            "Use IconButton, which reserves a 48dp interactive area even for a small glyph.",
            "Or apply Modifier.minimumInteractiveComponentSize() / Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp).",
            "Leave spacing between adjacent controls so neighbouring targets don't overlap.",
        ),
        inaccessibleCode = """
Box(
    Modifier
        .size(24.dp)                 // far below the 48dp minimum
        .clickable { qty++ },
) { Icon(Icons.Filled.Add, contentDescription = "Increase") }
        """,
        accessibleCode = """
IconButton(onClick = { qty++ }) {    // 48dp interactive size by default
    Icon(Icons.Filled.Add, contentDescription = "Increase quantity")
}
        """,
    ),
)
