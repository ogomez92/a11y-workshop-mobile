package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private val options = listOf("Standard (3–5 days)", "Express (1–2 days)", "Pickup in store")

// INACCESSIBLE: a hand-drawn radio group. The circles are clickable but expose
// no Role.RadioButton and no selected state, and there is no selectableGroup, so
// TalkBack reads three plain labels and never says "radio button, selected, 1 of 3".
@Composable
private fun InaccessibleRadioGroup() {
    var selected by remember { mutableStateOf(options.first()) }
    Column {
        Text("Shipping method", style = MaterialTheme.typography.titleSmall)
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selected = option }
                    .padding(vertical = 8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.Gray, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    if (option == selected) {
                        Box(
                            Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF3366FF)),
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Text(option)
            }
        }
    }
}

// ACCESSIBLE: selectableGroup() declares "these options form one group", and
// selectable(role = Role.RadioButton) gives each row the right role and the
// selected/not-selected state. TalkBack announces "Express, radio button,
// selected, 2 of 3".
@Composable
private fun AccessibleRadioGroup() {
    var selected by remember { mutableStateOf(options.first()) }
    Column(Modifier.selectableGroup()) {
        Text("Shipping method", style = MaterialTheme.typography.titleSmall)
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .selectable(
                        selected = (option == selected),
                        role = Role.RadioButton,
                        onClick = { selected = option },
                    ),
            ) {
                // onClick = null: the Row owns the click + semantics.
                RadioButton(selected = (option == selected), onClick = null)
                Spacer(Modifier.width(12.dp))
                Text(option)
            }
        }
    }
}

val radioGroupDemo = Demo(
    id = "radio-group",
    title = "Radio button group",
    summary = "Hand-drawn radios with no role/state vs. a real selectableGroup.",
    inaccessible = { InaccessibleRadioGroup() },
    accessible = { AccessibleRadioGroup() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe through the options. The broken group reads three " +
            "plain labels with no role and never tells you which is chosen. The fixed group " +
            "announces \"radio button\", the selected state, and the position (\"2 of 3\").",
        problems = listOf(
            "Custom circles have no Role.RadioButton, so TalkBack doesn't know they're radios.",
            "The selected option's state is conveyed only visually (a filled dot).",
            "Without selectableGroup() there is no \"1 of 3\" context tying the options together.",
        ),
        fixes = listOf(
            "Wrap the options in Modifier.selectableGroup().",
            "Give each row Modifier.selectable(selected, role = Role.RadioButton, onClick).",
            "Pass onClick = null to the RadioButton so the row owns the click and a11y.",
            "minimumInteractiveComponentSize() keeps each row a 48dp target.",
        ),
        inaccessibleCode = """
Column {
    options.forEach { option ->
        Row(Modifier.clickable { selected = option }) {  // no role, no group
            Box(/* hand-drawn circle, filled if selected */)
            Text(option)
        }
    }
}
        """,
        accessibleCode = """
Column(Modifier.selectableGroup()) {
    options.forEach { option ->
        Row(
            Modifier.selectable(
                selected = (option == selected),
                role = Role.RadioButton,
                onClick = { selected = option },
            ),
        ) {
            RadioButton(selected = (option == selected), onClick = null)
            Text(option)
        }
    }
}
        """,
    ),
)
