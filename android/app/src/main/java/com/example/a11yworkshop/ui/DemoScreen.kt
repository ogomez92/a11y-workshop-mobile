package com.example.a11yworkshop.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Explanation
import com.example.a11yworkshop.demoById
import com.example.a11yworkshop.ui.components.CodeBlock
import com.example.a11yworkshop.ui.components.DemoBanner
import com.example.a11yworkshop.ui.components.MarkerList
import com.example.a11yworkshop.ui.components.SectionTitle

private val tabs = listOf("Inaccessible", "Accessible", "Why")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoScreen(demoId: String?, onBack: () -> Unit) {
    val demo = demoById(demoId)
    var selected by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(demo?.title ?: "Demo") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { innerPadding ->
        if (demo == null) {
            Text("Unknown demo", Modifier.padding(innerPadding).padding(16.dp))
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { index, label ->
                    SegmentedButton(
                        selected = selected == index,
                        onClick = { selected = index },
                        shape = SegmentedButtonDefaults.itemShape(index, tabs.size),
                    ) {
                        Text(label, textAlign = TextAlign.Center)
                    }
                }
            }

            when (selected) {
                0 -> {
                    DemoBanner("Inaccessible version — try it with TalkBack", good = false)
                    demo.inaccessible()
                }
                1 -> {
                    DemoBanner("Accessible version — try it with TalkBack", good = true)
                    demo.accessible()
                }
                else -> ExplanationView(demo.explanation)
            }
        }
    }
}

@Composable
private fun ExplanationView(explanation: Explanation) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        SectionTitle("How to test it")
        Text(explanation.howToTest, style = MaterialTheme.typography.bodyMedium)

        SectionTitle("What's wrong with the inaccessible version")
        MarkerList(items = explanation.problems, tint = MaterialTheme.colorScheme.error)

        SectionTitle("What the accessible version does")
        MarkerList(items = explanation.fixes, tint = MaterialTheme.colorScheme.primary)

        SectionTitle("Inaccessible code")
        CodeBlock(explanation.inaccessibleCode)

        SectionTitle("Accessible code")
        CodeBlock(explanation.accessibleCode)
    }
}
