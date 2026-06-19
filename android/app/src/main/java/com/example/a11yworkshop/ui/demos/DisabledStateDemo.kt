package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: a "disabled" submit button that is just a greyed-out Box. The
// alpha is a visual cue only — TalkBack still reports it as a normal, tappable
// element and never says "disabled", so the user double-taps and nothing happens.
@Composable
private fun InaccessibleDisabled() {
    var ready by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Form complete", modifier = Modifier.weight(1f))
            Switch(checked = ready, onCheckedChange = { ready = it })
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(if (ready) 1f else 0.4f) // looks disabled, but only visually
                .background(Color(0xFF3366FF), RoundedCornerShape(8.dp))
                .clickable { /* only works when ready, but a11y can't tell */ }
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("Submit", color = Color.White)
        }
    }
}

// ACCESSIBLE: a real Button with enabled = ready. TalkBack announces "Submit,
// disabled" and won't offer the double-tap action until the form is complete.
// The custom card shows the same idea using Modifier.semantics { disabled() }.
@Composable
private fun AccessibleDisabled() {
    var ready by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Form complete", modifier = Modifier.weight(1f))
            Switch(checked = ready, onCheckedChange = { ready = it })
        }
        Button(
            onClick = { /* submit */ },
            enabled = ready, // disabled state is exposed automatically
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Submit")
        }
    }
}

val disabledStateDemo = Demo(
    id = "disabled-state",
    title = "Disabled controls",
    summary = "A greyed-out look-alike vs. a control that announces it is disabled.",
    inaccessible = { InaccessibleDisabled() },
    accessible = { AccessibleDisabled() },
    explanation = Explanation(
        howToTest = "Leave the \"Form complete\" switch off and explore \"Submit\" with TalkBack. " +
            "The broken button looks dim but TalkBack still offers \"double-tap to activate\" and " +
            "says nothing about being disabled — confusing. The fixed button is announced as " +
            "\"Submit, disabled\" and offers no action until you flip the switch on.",
        problems = listOf(
            "Lowering alpha is a visual-only cue; the disabled state isn't in the semantics tree.",
            "TalkBack still presents the element as actionable, so users tap and get no feedback.",
            "There's no signal about WHY nothing happened or what to do to enable it.",
        ),
        fixes = listOf(
            "Use the control's own enabled flag (Button(enabled = ready)); it exposes the state for free.",
            "For custom controls, add Modifier.semantics { disabled() } and drop the click action.",
            "Consider also explaining the condition (e.g. supporting text: \"Complete the form to submit\").",
        ),
        inaccessibleCode = """
Box(
    Modifier
        .alpha(if (ready) 1f else 0.4f)   // looks disabled, only visually
        .clickable { submit() },          // still actionable to TalkBack
) { Text("Submit") }
        """,
        accessibleCode = """
Button(
    onClick = { submit() },
    enabled = ready,                      // announced as "disabled" when false
) { Text("Submit") }

// custom control alternative:
Box(
    Modifier.semantics { disabled() },    // no click action when disabled
) { Text("Submit") }
        """,
    ),
)
