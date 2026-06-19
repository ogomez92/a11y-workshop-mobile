package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: a label Text and a Switch sitting in a Row, with no link
// between them. TalkBack reads the label as one stop and the switch as a
// separate stop, and tapping the (large) label area does nothing.
@Composable
private fun InaccessibleSwitch() {
    var enabled by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Push notifications", modifier = Modifier.weight(1f))
        Switch(checked = enabled, onCheckedChange = { enabled = it })
    }
}

// ACCESSIBLE: the whole row is one toggleable control with Role.Switch. The
// label IS the accessible name, the state is announced, and the entire row is
// a 48dp tap target.
@Composable
private fun AccessibleSwitch() {
    var enabled by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .toggleable(
                value = enabled,
                role = Role.Switch,
                onValueChange = { enabled = it },
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Push notifications", modifier = Modifier.weight(1f))
        Spacer(Modifier.width(8.dp))
        // onCheckedChange = null: the Row owns the toggle + semantics.
        Switch(checked = enabled, onCheckedChange = null)
    }
}

val switchDemo = Demo(
    id = "switch",
    title = "Switch with a label",
    summary = "A switch whose label isn't connected vs. a toggleable row.",
    inaccessible = { InaccessibleSwitch() },
    accessible = { AccessibleSwitch() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe onto the setting. The broken version is two stops " +
            "(\"Push notifications\" then \"Switch, on\") and only the small toggle is tappable. " +
            "The fixed version is one stop — \"Push notifications, switch, on\" — and the whole " +
            "row toggles.",
        problems = listOf(
            "The label and the switch are independent nodes, so the relationship isn't conveyed.",
            "Only the small Switch is the touch target; the label text isn't clickable.",
            "Sighted users can tap the label by habit, but it does nothing — inconsistent.",
        ),
        fixes = listOf(
            "Wrap the row in Modifier.toggleable(role = Role.Switch); pass onCheckedChange = null to the Switch.",
            "The label becomes the accessible name and the whole row toggles.",
            "minimumInteractiveComponentSize() guarantees a 48dp target across the full row.",
        ),
        inaccessibleCode = """
Row {
    Text("Push notifications", Modifier.weight(1f))   // separate node
    Switch(checked = enabled, onCheckedChange = { enabled = it })  // separate node
}
        """,
        accessibleCode = """
Row(
    Modifier
        .minimumInteractiveComponentSize()
        .toggleable(
            value = enabled,
            role = Role.Switch,
            onValueChange = { enabled = it },
        ),
) {
    Text("Push notifications", Modifier.weight(1f))
    Switch(checked = enabled, onCheckedChange = null)   // Row owns the toggle
}
        """,
    ),
)
