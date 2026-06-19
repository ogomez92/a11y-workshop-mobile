package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private val inboxItems = listOf(
    "Quarterly report",
    "Invoice #1042",
    "Holiday photo",
)

// INACCESSIBLE: Archive and Delete are hidden behind a long-press on the row.
// There are no visible buttons and nothing is exposed to semantics, so the
// actions are completely undiscoverable to TalkBack and unreachable for switch
// users — they have no way to know the gesture exists, let alone perform it.
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun InaccessibleGestureOnly() {
    var status by remember { mutableStateOf("Long-press a message to archive it.") }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(status, style = MaterialTheme.typography.bodyMedium)
        inboxItems.forEach { item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    // The ONLY way to act on a message — invisible and silent.
                    // No Role, no customActions: TalkBack never mentions it.
                    .combinedClickable(
                        onClick = { /* open */ },
                        onLongClick = { status = "Archived \"" + item + "\"" },
                    )
                    .padding(16.dp),
            ) {
                Text(item, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

// ACCESSIBLE: the same row still opens on tap, but Archive and Delete are now
// exposed to assistive tech via Modifier.semantics { customActions = ... }.
// TalkBack surfaces them in its Actions menu and switch access can reach them,
// while sighted users keep both the visible buttons and the gesture shortcut.
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun AccessibleGestureOnly() {
    var status by remember { mutableStateOf("Use the buttons, or TalkBack's Actions menu.") }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(status, style = MaterialTheme.typography.bodyMedium)
        inboxItems.forEach { item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    // Keep the long-press shortcut for sighted users…
                    .combinedClickable(
                        onClick = { /* open */ },
                        onLongClick = { status = "Archived \"" + item + "\"" },
                    )
                    // …and ALSO publish the actions so TalkBack/switch users can
                    // reach them from the Actions menu. Each action returns true
                    // to report it was handled.
                    .semantics {
                        customActions = listOf(
                            CustomAccessibilityAction("Archive") {
                                status = "Archived \"" + item + "\""
                                true
                            },
                            CustomAccessibilityAction("Delete") {
                                status = "Deleted \"" + item + "\""
                                true
                            },
                        )
                    }
                    .padding(start = 16.dp, top = 4.dp, bottom = 4.dp, end = 4.dp),
            ) {
                Text(
                    item,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.minimumInteractiveComponentSize(),
                )
                // Visible buttons make the actions discoverable to everyone —
                // touch, keyboard and switch users alike.
                IconButton(onClick = { status = "Archived \"" + item + "\"" }) {
                    Icon(Icons.Filled.Archive, contentDescription = "Archive " + item)
                }
                IconButton(onClick = { status = "Deleted \"" + item + "\"" }) {
                    Icon(Icons.Filled.Delete, contentDescription = "Delete " + item)
                }
            }
        }
    }
}

val gestureOnlyDemo = Demo(
    id = "gesture-only",
    title = "Gesture-only actions",
    summary = "An inbox whose Archive/Delete live only behind a long-press vs. one that exposes them to assistive tech.",
    inaccessible = { InaccessibleGestureOnly() },
    accessible = { AccessibleGestureOnly() },
    explanation = Explanation(
        howToTest = "With TalkBack on, focus a message row and swipe up-then-right to open the " +
            "Actions menu. In the broken version there are no actions at all — the long-press " +
            "to archive is invisible and unreachable. In the fixed version TalkBack lists " +
            "\"Archive\" and \"Delete\", and the visible buttons are focusable too.",
        problems = listOf(
            "The only way to Archive/Delete is a long-press, which TalkBack and switch users cannot discover.",
            "Nothing is exposed to semantics, so the Actions menu is empty and the gesture is invisible.",
            "Motor-impaired users who can't long-press or swipe are locked out of the action entirely.",
            "There is no visible affordance, so even sighted keyboard users have nothing to trigger.",
        ),
        fixes = listOf(
            "Publish the actions with Modifier.semantics { customActions = listOf(CustomAccessibilityAction(...)) }.",
            "Each CustomAccessibilityAction takes a label and a lambda that returns true when handled.",
            "Keep the long-press as a shortcut for sighted users — the two are additive, not exclusive.",
            "Better still, also render real visible buttons (with contentDescription) so everyone can reach them.",
        ),
        inaccessibleCode = """
Row(
    Modifier.combinedClickable(
        onClick = { open() },
        onLongClick = { archive(item) },   // hidden, silent, undiscoverable
    ),
) {
    Text(item)                             // no actions in semantics
}
        """,
        accessibleCode = """
Row(
    Modifier
        .minimumInteractiveComponentSize()
        .combinedClickable(
            onClick = { open() },
            onLongClick = { archive(item) },   // shortcut for sighted users
        )
        .semantics {
            customActions = listOf(
                CustomAccessibilityAction("Archive") { archive(item); true },
                CustomAccessibilityAction("Delete") { delete(item); true },
            )
        },
) {
    Text(item)
    IconButton(onClick = { archive(item) }) {   // also visible for everyone
        Icon(Icons.Filled.Archive, contentDescription = "Archive " + item)
    }
}
        """,
    ),
)
