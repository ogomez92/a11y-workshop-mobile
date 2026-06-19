package com.example.a11yworkshop.ui.demos

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private val recordingRed = Color(0xFFC62828)

// INACCESSIBLE: content that pulses to grab attention. Flashing more than three
// times a second over a large, high-contrast area can trigger photosensitive
// seizures (WCAG 2.3.1). The fix is not a setting to toggle — it is simply not
// building flashing content in the first place.
//
// SAFETY NOTE: this demo is INTENTIONALLY kept well under the hazard threshold.
// It is a SMALL element pulsing slowly (~0.5 Hz: a full light->dark->light cycle
// takes ~2 seconds) between two LOW-CONTRAST greys. This is NOT a real seizure
// hazard — it only gestures at the anti-pattern. Never render a fast (>3x/sec),
// large, high-contrast flash. Imagine this much faster and full-screen instead.
@Composable
private fun InaccessibleFlashing() {
    // Slow, gentle pulse between two near-identical greys. 1100ms per half-cycle
    // (~2.2s round trip, ~0.45 Hz) keeps it far below the 3-flashes-per-second
    // limit, and the tiny colour gap keeps the contrast low.
    val transition = rememberInfiniteTransition(label = "gentle-pulse")
    val pulseColor by transition.animateColor(
        initialValue = Color(0xFFBDBDBD),
        targetValue = Color(0xFFE0E0E0),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse-color",
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(pulseColor),
            contentAlignment = Alignment.Center,
        ) {
            Text("SALE", style = MaterialTheme.typography.labelLarge)
        }
        Text(
            "Imagine this flashing several times a second, full-screen and high-contrast.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Start,
        )
    }
}

// ACCESSIBLE: the same "active" status, conveyed steadily. A solid red dot plus
// the word "Recording" never flashes — there is nothing to trigger a seizure,
// and the meaning is carried by an icon AND text rather than by motion.
@Composable
private fun AccessibleFlashing() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Decorative (null) — the "Recording" text already names the status.
            Icon(
                Icons.Filled.FiberManualRecord,
                contentDescription = null,
                tint = recordingRed,
            )
            Spacer(Modifier.width(8.dp))
            Text("Recording", style = MaterialTheme.typography.titleMedium)
        }
        Text(
            "Status is shown with a steady icon and a word — no flashing at all.",
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

val flashingDemo = Demo(
    id = "flashing",
    title = "Flashing content",
    summary = "A pulsing attention-grabber vs. a steady status indicator.",
    inaccessible = { InaccessibleFlashing() },
    accessible = { AccessibleFlashing() },
    explanation = Explanation(
        howToTest = "You don't need TalkBack for this one — just watch. The broken version pulses to " +
            "pull your eye (kept deliberately small, slow, and low-contrast here for safety). Now " +
            "imagine it full-screen, high-contrast, and flashing several times a second: that can " +
            "trigger a photosensitive seizure. The fixed version shows the same \"active\" status with " +
            "a steady red dot and the word \"Recording\" — nothing moves.",
        problems = listOf(
            "Content that flashes more than three times per second can trigger photosensitive seizures (WCAG 2.3.1).",
            "The risk grows with the flashing area's size and contrast — large, bright, full-screen flashes are worst.",
            "Motion-as-meaning also fails low-vision and vestibular users, and is easy to miss entirely.",
        ),
        fixes = listOf(
            "Don't build flashing UI: convey status with a steady icon plus text instead.",
            "Keep any animation under three flashes per second, small, and low-contrast.",
            "Android has no system \"reduce flashing\" setting to hook, so the only fix is not shipping the flash.",
        ),
        inaccessibleCode = """
val pulse by transition.animateColor(
    initialValue = brightColor,
    targetValue = darkColor,
    animationSpec = infiniteRepeatable(tween(120), RepeatMode.Reverse),
)   // a fast, high-contrast flash -> seizure hazard
Box(Modifier.size(200.dp).background(pulse))
        """,
        accessibleCode = """
Row {
    Icon(Icons.Filled.FiberManualRecord, contentDescription = null, tint = red)
    Text("Recording")   // steady icon + text, no motion at all
}
        """,
    ),
)
