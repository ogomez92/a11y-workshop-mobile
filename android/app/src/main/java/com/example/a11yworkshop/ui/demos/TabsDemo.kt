package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private val tabTitles = listOf("Overview", "Specs", "Reviews")

private fun bodyFor(index: Int): String = when (index) {
    0 -> "A lightweight running shoe with a breathable knit upper."
    1 -> "Weight 220g · Drop 8mm · Sizes 6–13."
    else -> "Rated 4.6 / 5 from 1,284 reviewers."
}

// INACCESSIBLE: tabs faked from clickable Text. They change colour when chosen,
// but expose no Role.Tab and no selected state, so TalkBack reads three plain
// words and never says "tab" or which one is active.
@Composable
private fun InaccessibleTabs() {
    var selected by remember { mutableIntStateOf(0) }
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            tabTitles.forEachIndexed { i, title ->
                Text(
                    text = title,
                    color = if (i == selected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    modifier = Modifier
                        .clickable { selected = i }
                        .padding(12.dp),
                )
            }
        }
        Text(bodyFor(selected), modifier = Modifier.padding(top = 12.dp))
    }
}

// ACCESSIBLE: the Material TabRow + Tab give each tab Role.Tab, the selected
// state, and position info — "Specs, tab, selected, 2 of 3".
@Composable
private fun AccessibleTabs() {
    var selected by remember { mutableIntStateOf(0) }
    Column {
        TabRow(selectedTabIndex = selected) {
            tabTitles.forEachIndexed { i, title ->
                Tab(
                    selected = i == selected,
                    onClick = { selected = i },
                    text = { Text(title) },
                )
            }
        }
        Text(bodyFor(selected), modifier = Modifier.padding(top = 12.dp))
    }
}

val tabsDemo = Demo(
    id = "tabs",
    title = "Tabs (selectable)",
    summary = "Coloured clickable text vs. a real TabRow with tab roles and state.",
    inaccessible = { InaccessibleTabs() },
    accessible = { AccessibleTabs() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe across the tabs. The broken row reads \"Overview\", " +
            "\"Specs\", \"Reviews\" as plain text with no role and no hint at which is active. The " +
            "fixed row announces each as \"tab\", says \"selected\", and gives the position " +
            "(\"2 of 3\").",
        problems = listOf(
            "Clickable Text has no Role.Tab, so users don't know these are tabs.",
            "The active tab is shown only by colour — invisible to TalkBack and hard for low-vision users.",
            "No position/among-count context, so the tab strip feels like random words.",
        ),
        fixes = listOf(
            "Use TabRow + Tab(selected, onClick, text); they provide tab role, selected state, and counts.",
            "Or, for a custom tab, Modifier.selectable(selected, role = Role.Tab, onClick).",
            "Don't signal the active tab with colour alone — the role/state does the talking for AT.",
        ),
        inaccessibleCode = """
Row {
    tabTitles.forEachIndexed { i, title ->
        Text(
            title,
            color = if (i == selected) primary else onSurfaceVariant,  // colour only
            modifier = Modifier.clickable { selected = i },            // no Role.Tab
        )
    }
}
        """,
        accessibleCode = """
TabRow(selectedTabIndex = selected) {
    tabTitles.forEachIndexed { i, title ->
        Tab(
            selected = i == selected,    // selected state exposed
            onClick = { selected = i },
            text = { Text(title) },      // announced as "tab, selected, 2 of 3"
        )
    }
}
        """,
    ),
)
