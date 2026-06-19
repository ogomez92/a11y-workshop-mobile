package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private const val HEADLINE = "Breaking: Compose makes accessibility the default"
private const val SUBTITLE =
    "A longer subtitle that should wrap onto multiple lines at large text sizes."

// Teaching aid: render the given content as if the user had cranked their font
// size up to 2x, WITHOUT anyone touching system settings. We override the
// ambient Density so only fontScale changes (the visual dp density stays the
// same), which is exactly what a large-font user experiences.
@Composable
private fun At2xFontScale(content: @Composable () -> Unit) {
    val current = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = current.density, fontScale = 2f),
    ) {
        content()
    }
}

// INACCESSIBLE: hard-coded, non-scaling fontSize values inside a FIXED-height
// row, plus maxLines = 1. The sp sizes are pinned so small that the layout is
// "designed" for the default font scale only. At 2x the text overflows the
// 28.dp row and the single line is truncated — the headline literally clips.
@Composable
private fun InaccessibleDynamicType() {
    At2xFontScale {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                // Fixed height: there is no room to grow when the font scales up.
                .height(28.dp)
                .padding(horizontal = 12.dp),
        ) {
            Icon(Icons.Filled.Info, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                // Hard-coded fontSize ignores MaterialTheme; maxLines = 1 + the
                // fixed height clip the text the moment it needs more space.
                Text(
                    HEADLINE,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Clip,
                )
                Text(SUBTITLE, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Clip)
            }
        }
    }
}

// ACCESSIBLE: the same content using MaterialTheme.typography styles (their sp
// sizes scale automatically with the user's setting) in a SELF-SIZING row
// (wrapContentHeight) that lets the text wrap onto as many lines as it needs.
// Nothing is clipped at 2x — the row simply grows taller.
@Composable
private fun AccessibleDynamicType() {
    At2xFontScale {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                // Self-sizing: the row is as tall as its (scaled) content needs.
                .wrapContentHeight()
                .padding(12.dp),
        ) {
            Icon(Icons.Filled.Info, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                // Theme typography is sp-based, so it scales with the font setting,
                // and with no maxLines the text wraps freely instead of clipping.
                Text(HEADLINE, style = MaterialTheme.typography.titleMedium)
                Text(SUBTITLE, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

val dynamicTypeDemo = Demo(
    id = "dynamic-type",
    title = "Dynamic type (font scaling)",
    summary = "A news row with hard-coded, clipped text vs. theme text that scales and wraps.",
    inaccessible = { InaccessibleDynamicType() },
    accessible = { AccessibleDynamicType() },
    explanation = Explanation(
        howToTest = "On a real device, raise Settings > Display > Font size (also under " +
            "Settings > Accessibility > Font size) to its largest setting, then reopen this " +
            "screen. Both versions here also simulate a 2x large-font user in-app so you can see " +
            "the effect without changing any setting. In the broken version the headline is " +
            "pinned to a tiny fixed size and chopped off by a fixed-height, single-line row. In " +
            "the fixed version the text grows and wraps onto several lines, and nothing is lost.",
        problems = listOf(
            "Hard-coded fontSize values (13.sp, 10.sp) ignore the user's font-size setting.",
            "A fixed Modifier.height(...) leaves no room for the text to grow when it scales.",
            "maxLines = 1 with overflow Clip truncates the headline instead of wrapping it.",
            "Low-vision users who rely on large fonts cannot read the clipped content.",
        ),
        fixes = listOf(
            "Use MaterialTheme.typography styles; their sp sizes scale with the font setting.",
            "Let the container self-size with wrapContentHeight instead of a fixed height.",
            "Drop maxLines / Clip so text wraps freely onto as many lines as it needs.",
            "Test at the largest font size to confirm nothing clips or overlaps.",
        ),
        inaccessibleCode = """
Row(Modifier.height(28.dp)) {            // fixed height, no room to grow
    Icon(Icons.Filled.Info, contentDescription = null)
    Column {
        Text(headline, fontSize = 13.sp, maxLines = 1)   // hard-coded, clipped
        Text(subtitle, fontSize = 10.sp, maxLines = 1)
    }
}
        """,
        accessibleCode = """
Row(Modifier.wrapContentHeight()) {      // self-sizing: grows with the text
    Icon(Icons.Filled.Info, contentDescription = null)
    Column {
        // sp-based theme styles scale; no maxLines, so the text wraps freely
        Text(headline, style = MaterialTheme.typography.titleMedium)
        Text(subtitle, style = MaterialTheme.typography.bodyMedium)
    }
}
        """,
    ),
)
