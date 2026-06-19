package com.example.a11yworkshop.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.demos

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onDemoClick: (String) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Accessible vs Inaccessible") }) },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(
                    text = "Pick a component. Each one has a broken version, a fixed " +
                        "version, and an explanation. Turn on TalkBack and feel the difference.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
            }
            items(demos, key = { it.id }) { demo ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    onClick = { onDemoClick(demo.id) },
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            text = demo.title,
                            style = MaterialTheme.typography.titleMedium,
                            // Marked as a heading so TalkBack users can jump
                            // card-to-card with the heading navigation gesture.
                            modifier = Modifier.semantics { heading() },
                        )
                        Text(
                            text = demo.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }
                }
            }
        }
    }
}
