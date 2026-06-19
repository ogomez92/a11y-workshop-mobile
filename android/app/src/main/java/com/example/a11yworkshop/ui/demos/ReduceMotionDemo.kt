package com.example.a11yworkshop.ui.demos

import android.provider.Settings
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: a square that spins forever via rememberInfiniteTransition. It
// never checks any accessibility preference, so it keeps moving even for users
// who have "Remove animations" turned on. Large, continuous, distracting motion
// like this can trigger nausea or dizziness for people with vestibular disorders.
@Composable
private fun InaccessibleReduceMotion() {
    val transition = rememberInfiniteTransition(label = "spin")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "angle",
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            modifier = Modifier
                .size(96.dp)
                .rotate(angle) // never stops, ignores the user's motion preference
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.primary),
        )
        Text(
            "This keeps spinning even with \"Remove animations\" turned on.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

// ACCESSIBLE: read whether the system has animations switched off and adapt.
//
// Android has NO Compose `LocalReduceMotion`. The available proxy for the
// accessibility "Remove animations" toggle is Settings.Global.ANIMATOR_DURATION_SCALE,
// which becomes 0f when the user disables animations (Settings > Accessibility >
// Remove animations, or Developer options > Animator duration scale = off).
//
// When motion is reduced we swap the big spin for a Crossfade between two static
// states (an instant-feeling content swap); otherwise we still keep it small and
// brief. A manual "Simulate reduce motion" Switch lets workshop attendees see both
// behaviours without touching system settings.
@Composable
private fun AccessibleReduceMotion() {
    val context = LocalContext.current
    val systemScale = Settings.Global.getFloat(
        context.contentResolver,
        Settings.Global.ANIMATOR_DURATION_SCALE,
        1f,
    )
    val systemReduceMotion = systemScale == 0f

    var simulateReduceMotion by remember { mutableStateOf(false) }
    val reduceMotion = systemReduceMotion || simulateReduceMotion

    var expanded by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (reduceMotion) {
            // Motion reduced: cross-fade between two static states instead of moving.
            Crossfade(targetState = expanded, label = "reduceMotionCrossfade") { isExpanded ->
                Box(
                    modifier = Modifier
                        .size(if (isExpanded) 144.dp else 96.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.primary),
                )
            }
        } else {
            // Motion allowed: a small, brief one-shot animation is fine.
            val transition = rememberInfiniteTransition(label = "pulse")
            val angle by transition.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 1500, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart,
                ),
                label = "angle",
            )
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .rotate(angle)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.primary),
            )
        }

        Button(onClick = { expanded = !expanded }) {
            Text(if (expanded) "Shrink" else "Expand")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Simulate reduce motion", modifier = Modifier.weight(1f))
            Switch(
                checked = simulateReduceMotion,
                onCheckedChange = { simulateReduceMotion = it },
            )
        }

        Text(
            if (systemReduceMotion) {
                "System \"Remove animations\" is ON — motion is reduced."
            } else {
                "System animations are ON. Use the toggle to preview reduced motion."
            },
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

val reduceMotionDemo = Demo(
    id = "reduce-motion",
    title = "Reduce motion",
    summary = "An element that spins forever vs. one that honours \"Remove animations\".",
    inaccessible = { InaccessibleReduceMotion() },
    accessible = { AccessibleReduceMotion() },
    explanation = Explanation(
        howToTest = "Turn on Settings > Accessibility > Remove animations (or Developer options > " +
            "Animator duration scale = off). The broken version keeps spinning regardless. The " +
            "fixed version detects the setting and cross-fades between sizes instead of spinning. " +
            "If you can't change system settings during the workshop, flip the in-demo " +
            "\"Simulate reduce motion\" switch to preview both behaviours.",
        problems = listOf(
            "A large, continuous, looping animation runs no matter what the user prefers.",
            "Vestibular users can feel nausea or dizziness from motion they can't stop.",
            "rememberInfiniteTransition never consults any accessibility setting.",
        ),
        fixes = listOf(
            "Read Settings.Global.ANIMATOR_DURATION_SCALE; a value of 0f means motion is reduced.",
            "When reduced, swap the big motion for a Crossfade or an instant state change.",
            "Note: Android has no Compose LocalReduceMotion — that Global setting is the proxy.",
        ),
        inaccessibleCode = """
val transition = rememberInfiniteTransition()
val angle by transition.animateFloat(
    initialValue = 0f,
    targetValue = 360f,
    animationSpec = infiniteRepeatable(
        animation = tween(1500, easing = LinearEasing),
        repeatMode = RepeatMode.Restart,
    ),
)
Box(Modifier.rotate(angle))   // spins forever, ignores the setting
        """,
        accessibleCode = """
val context = LocalContext.current
val scale = Settings.Global.getFloat(
    context.contentResolver,
    Settings.Global.ANIMATOR_DURATION_SCALE,
    1f,
)
val reduceMotion = scale == 0f   // no LocalReduceMotion on Android; this is the proxy

if (reduceMotion) {
    Crossfade(targetState = expanded) { isExpanded ->
        Box(Modifier.size(if (isExpanded) 144.dp else 96.dp))   // instant-feeling swap
    }
} else {
    // small, brief animation is fine
}
        """,
    ),
)
