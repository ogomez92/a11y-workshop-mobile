package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// Hard-coded pale greys used by the broken version. On a white/light surface
// these land far below the WCAG 1.4.3 minimum:
//   #BFBFBF on white  ~ 1.6:1  (needs >= 4.5:1 for body text)
//   #CCCCCC on white  ~ 1.4:1  (the even fainter "secondary" line)
private val lowContrastBody = Color(0xFFBFBFBF)
private val lowContrastSecondary = Color(0xFFCCCCCC)

// INACCESSIBLE: body text is drawn in a hard-coded light grey on the surface.
// The ratio is roughly 1.6:1 — well under the 4.5:1 WCAG 1.4.3 needs for body
// text — so it's a strain for low-vision users and nearly invisible in sunlight.
// Because the colour is hard-coded it also ignores the theme entirely: in dark
// mode this same grey washes out against a dark background.
@Composable
private fun InaccessibleColorContrast() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "Your order ships in 2 to 3 business days.",
            style = MaterialTheme.typography.bodyLarge,
            color = lowContrastBody, // ~1.6:1 on white — fails 1.4.3
        )
        // An even fainter "secondary" line — the kind of low-priority text that
        // designers often lighten, pushing it further below the threshold.
        Text(
            "Free returns within 30 days.",
            style = MaterialTheme.typography.bodyMedium,
            color = lowContrastSecondary, // ~1.4:1 on white — worse
        )
    }
}

// ACCESSIBLE: the same text uses theme colours instead of hard-coded greys.
// onSurface (primary body) and onSurfaceVariant (secondary) are designed to sit
// on `surface` with adequate contrast, and — unlike a fixed grey — they adapt
// automatically to light and dark themes.
//
// Note: Android/Compose has no first-class "increase contrast" API the way iOS
// exposes Increase Contrast, so the realistic lesson here is simply adequate vs.
// inadequate static contrast: lean on the Material colour roles rather than
// inventing your own pale greys.
@Composable
private fun AccessibleColorContrast() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "Your order ships in 2 to 3 business days.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface, // meets contrast on surface
        )
        Text(
            "Free returns within 30 days.",
            style = MaterialTheme.typography.bodyMedium,
            // onSurfaceVariant is the role for de-emphasised text that still meets contrast.
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

val colorContrastDemo = Demo(
    id = "color-contrast",
    title = "Colour contrast",
    summary = "Pale grey text that fails the WCAG ratio vs. theme colours that meet it.",
    inaccessible = { InaccessibleColorContrast() },
    accessible = { AccessibleColorContrast() },
    explanation = Explanation(
        howToTest = "You don't need TalkBack for this one — just try to read both versions, " +
            "ideally with the screen brightness down or imagining bright sunlight. The broken " +
            "text is a faint grey that's a strain to read; the fixed text stays crisp. To be " +
            "precise, drop the foreground and background colours into a contrast checker: the " +
            "broken body text is around 1.6:1 where WCAG 1.4.3 requires at least 4.5:1 (3:1 for " +
            "large text). Also toggle dark mode — the hard-coded grey washes out, while the theme " +
            "colours adapt.",
        problems = listOf(
            "Hard-coded light grey (about 1.6:1) on the surface is far below the 4.5:1 WCAG 1.4.3 minimum for body text.",
            "The faint \"secondary\" line is worse still, so the lower-priority information is the hardest to read.",
            "Because the colours are fixed, they ignore the theme and break in dark mode and high-brightness/sunlight conditions.",
        ),
        fixes = listOf(
            "Use Material colour roles instead of inventing greys: onSurface for body text, onSurfaceVariant for secondary text.",
            "These roles are paired with surface to meet contrast and adapt automatically to light and dark themes.",
            "Android has no first-class Compose \"increase contrast\" API, so the practical rule is to ship adequate static contrast by leaning on the theme.",
        ),
        inaccessibleCode = """
Text(
    "Your order ships in 2 to 3 business days.",
    color = Color(0xFFBFBFBF),   // ~1.6:1 on white -> fails WCAG 1.4.3
)
Text(
    "Free returns within 30 days.",
    color = Color(0xFFCCCCCC),   // even fainter secondary line
)
        """,
        accessibleCode = """
Text(
    "Your order ships in 2 to 3 business days.",
    color = MaterialTheme.colorScheme.onSurface,        // meets contrast, adapts to theme
)
Text(
    "Free returns within 30 days.",
    color = MaterialTheme.colorScheme.onSurfaceVariant, // de-emphasised but still readable
)
        """,
    ),
)
