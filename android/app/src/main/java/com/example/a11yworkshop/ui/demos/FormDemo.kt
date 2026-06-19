package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// ---------------------------------------------------------------------------
// INACCESSIBLE: visual-only labels, a fake checkbox, and a fake button.
// ---------------------------------------------------------------------------
@Composable
private fun InaccessibleForm() {
    var email by remember { mutableStateOf("") }
    var accepted by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // The label is just a Text floating above the field — it is not
        // associated with it, so TalkBack announces an unnamed "Edit box".
        Text("Email")
        BasicTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                .padding(12.dp),
        )

        // A checkbox drawn by hand from a Box. It has no Role, no checked
        // state exposed to accessibility, and the label is a separate node.
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { accepted = !accepted },
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .border(1.dp, Color.Gray)
                    .background(if (accepted) Color(0xFF3366FF) else Color.Transparent),
            )
            Spacer(Modifier.width(8.dp))
            Text("I accept the terms and conditions")
        }

        // A "button" that is really a clickable Box: no Button role, so
        // TalkBack does not say "button" or expose it as an action.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF3366FF), RoundedCornerShape(8.dp))
                .clickable { /* submit */ }
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("Submit", color = Color.White)
        }
    }
}

// ---------------------------------------------------------------------------
// ACCESSIBLE: real labelled fields, a real checkbox row, and a real Button.
// ---------------------------------------------------------------------------
@Composable
private fun AccessibleForm() {
    var email by remember { mutableStateOf("") }
    var accepted by remember { mutableStateOf(false) }

    // A trivial validation error to show how to expose it to a screen reader.
    val emailError = if (email.isNotEmpty() && !email.contains("@")) {
        "Enter a valid email address"
    } else {
        null
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            isError = emailError != null,
            supportingText = { if (emailError != null) Text(emailError) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier
                .fillMaxWidth()
                .semantics { if (emailError != null) error(emailError) },
        )

        // toggleable() with Role.Checkbox merges the row into one focusable
        // node: "I accept… , checkbox, not checked, double tap to toggle".
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .toggleable(
                    value = accepted,
                    role = Role.Checkbox,
                    onValueChange = { accepted = it },
                ),
        ) {
            // onCheckedChange = null: the Row owns the click + semantics.
            Checkbox(checked = accepted, onCheckedChange = null)
            Spacer(Modifier.width(8.dp))
            Text("I accept the terms and conditions")
        }

        Button(
            onClick = { /* submit */ },
            enabled = accepted,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Submit")
        }
    }
}

val formDemo = Demo(
    id = "form",
    title = "Form",
    summary = "Labelled fields, a real checkbox, and a labelled submit button.",
    inaccessible = { InaccessibleForm() },
    accessible = { AccessibleForm() },
    explanation = Explanation(
        howToTest = "Turn on TalkBack and swipe through each field. On the broken " +
            "form the text field is announced as an unnamed \"Edit box\", the " +
            "checkbox is read as plain text with no checked/unchecked state, and " +
            "\"Submit\" is not announced as a button.",
        problems = listOf(
            "The \"Email\" label is a separate Text, not linked to the field, so the field has no accessible name.",
            "The checkbox is a Box with no Role.Checkbox and no checked state, so its on/off state is invisible to TalkBack.",
            "The label and the box are two separate focus stops instead of one control.",
            "\"Submit\" is a clickable Box, so it is not announced as a button and gives no role hint.",
            "Validation errors are shown only by color, never announced.",
        ),
        fixes = listOf(
            "OutlinedTextField(label = { Text(\"Email\") }) gives the field a real accessible name.",
            "Modifier.toggleable(role = Role.Checkbox) exposes the checked state and merges the row into one control.",
            "A real Button is automatically announced as a button with its label.",
            "isError + supportingText + semantics { error(...) } announce validation problems.",
            "minimumInteractiveComponentSize() keeps the touch target at least 48dp.",
        ),
        inaccessibleCode = """
Text("Email")                       // floating label, not linked
BasicTextField(value, onValueChange)

Row(Modifier.clickable { accepted = !accepted }) {
    Box(Modifier.size(20.dp)...)    // fake checkbox, no role/state
    Text("I accept the terms")
}

Box(Modifier.clickable { submit() }) {   // fake button, no role
    Text("Submit")
}
        """,
        accessibleCode = """
OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    label = { Text("Email") },                 // real accessible name
    isError = emailError != null,
    supportingText = { emailError?.let { Text(it) } },
    modifier = Modifier.semantics {
        if (emailError != null) error(emailError)
    },
)

Row(
    Modifier
        .minimumInteractiveComponentSize()
        .toggleable(
            value = accepted,
            role = Role.Checkbox,                  // real checkbox semantics
            onValueChange = { accepted = it },
        ),
) {
    Checkbox(checked = accepted, onCheckedChange = null)
    Text("I accept the terms")
}

Button(onClick = { submit() }) { Text("Submit") }  // real button role
        """,
    ),
)
