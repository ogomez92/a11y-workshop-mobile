package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: a decorative sparkle banner and a star icon that merely repeats
// the adjacent text both get contentDescriptions. TalkBack now reads noise:
// "Decorative sparkles banner image" and "gold star icon, Premium plan".
@Composable
private fun InaccessibleDecorative() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Image(
            painter = rememberVectorPainter(Icons.Filled.AutoAwesome),
            contentDescription = "Decorative sparkles banner image",
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Star, contentDescription = "gold star icon")
            Spacer(Modifier.width(8.dp))
            Text("Premium plan", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

// ACCESSIBLE: purely decorative imagery is hidden with contentDescription = null,
// so TalkBack announces only what matters: "Premium plan".
@Composable
private fun AccessibleDecorative() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Image(
            painter = rememberVectorPainter(Icons.Filled.AutoAwesome),
            contentDescription = null, // decorative -> skipped by TalkBack
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            // The star adds no information the text doesn't already give.
            Icon(Icons.Filled.Star, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Premium plan", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

val decorativeImageDemo = Demo(
    id = "decorative-image",
    title = "Decorative images",
    summary = "Eye-candy that clutters TalkBack vs. decorative images that are hidden.",
    inaccessible = { InaccessibleDecorative() },
    accessible = { AccessibleDecorative() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe through the card. The broken version makes you stop " +
            "on \"Decorative sparkles banner image\" and reads \"gold star icon\" before \"Premium " +
            "plan\". The fixed version skips the eye-candy and just says \"Premium plan\".",
        problems = listOf(
            "Decorative images that carry no information still get described, adding clutter.",
            "An icon that duplicates adjacent text makes TalkBack say the same idea twice.",
            "More stops and more words slow the user down without adding meaning.",
        ),
        fixes = listOf(
            "Set contentDescription = null for purely decorative images and icons.",
            "If an icon only reinforces nearby text, hide it so the text speaks once.",
            "Rule of thumb: describe it only if losing the image would lose information.",
        ),
        inaccessibleCode = """
Image(painter, contentDescription = "Decorative sparkles banner image")  // noise
Row {
    Icon(Icons.Filled.Star, contentDescription = "gold star icon")       // duplicate
    Text("Premium plan")
}
        """,
        accessibleCode = """
Image(painter, contentDescription = null)        // decorative -> skipped
Row {
    Icon(Icons.Filled.Star, contentDescription = null)   // text already says it
    Text("Premium plan")
}
        """,
    ),
)
