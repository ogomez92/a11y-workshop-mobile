package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: three fields with no keyboard configuration. The keyboard shows
// a generic action that doesn't advance, the email field uses the plain
// alphabetic keyboard, and there is no logical "go to next field" flow — every
// user has to dismiss the keyboard and hunt for the next box.
@Composable
private fun InaccessibleImeFocus() {
    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(first, { first = it }, label = { Text("First name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(last, { last = it }, label = { Text("Last name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
    }
}

// ACCESSIBLE: each field declares its IME action and what to do next. "Next"
// moves focus down the form; the email field gets the email keyboard and a
// "Done" action that dismisses the keyboard. Names auto-capitalize words.
@Composable
private fun AccessibleImeFocus() {
    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = first,
            onValueChange = { first = it },
            label = { Text("First name") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = last,
            onValueChange = { last = it },
            label = { Text("Last name") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

val imeFocusDemo = Demo(
    id = "ime-focus",
    title = "Keyboard & focus order",
    summary = "Fields with no IME action vs. Next/Done that flow through the form.",
    inaccessible = { InaccessibleImeFocus() },
    accessible = { AccessibleImeFocus() },
    explanation = Explanation(
        howToTest = "Tap the first field on each version and watch the on-screen keyboard's " +
            "action key (bottom-right). On the broken form it never says \"Next\" and tapping it " +
            "doesn't move you on; the email field shows letters, not an @-keyboard. On the fixed " +
            "form the key reads \"Next\" and jumps field to field, then \"Done\" closes the keyboard.",
        problems = listOf(
            "No imeAction means the keyboard can't help the user advance through the form.",
            "Wrong keyboardType makes typing an email needlessly hard (no @ key).",
            "A broken focus flow hurts physical-keyboard, switch-access, and one-handed users most.",
        ),
        fixes = listOf(
            "Set keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next) and handle onNext to move focus.",
            "Use focusManager.moveFocus(FocusDirection.Down) to advance, clearFocus() to finish.",
            "Pick the right keyboardType (Email, Number, Phone…) and singleLine = true for one-line fields.",
            "Add capitalization = Words for names so the user types less.",
        ),
        inaccessibleCode = """
OutlinedTextField(first, { first = it }, label = { Text("First name") })
OutlinedTextField(last,  { last = it },  label = { Text("Last name") })
OutlinedTextField(email, { email = it }, label = { Text("Email") })
// default IME action, default keyboard, no focus flow
        """,
        accessibleCode = """
val focusManager = LocalFocusManager.current

OutlinedTextField(
    value = first,
    onValueChange = { first = it },
    label = { Text("First name") },
    singleLine = true,
    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
    keyboardActions = KeyboardActions(
        onNext = { focusManager.moveFocus(FocusDirection.Down) },
    ),
)
// last field:
OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    label = { Text("Email") },
    singleLine = true,
    keyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Email,
        imeAction = ImeAction.Done,
    ),
    keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
)
        """,
    ),
)
