package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation
import kotlin.math.roundToInt

// INACCESSIBLE: a slider drawn from scratch with a draggable Box. It has zero
// semantics, so TalkBack cannot focus it, cannot announce its value, and
// cannot change it — the control simply doesn't exist for a screen reader.
@Composable
private fun InaccessibleSlider() {
    var fraction by remember { mutableFloatStateOf(0.5f) }
    Column {
        Text("Volume", style = MaterialTheme.typography.bodyMedium) // visual-only label
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
        ) {
            val trackWidthPx = constraints.maxWidth.toFloat()
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(Color.Gray),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset {
                        val thumbPx = 24.dp.toPx()
                        IntOffset(((trackWidthPx - thumbPx) * fraction).roundToInt(), 0)
                    }
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF3366FF))
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures { _, dragAmount ->
                            fraction = (fraction + dragAmount / trackWidthPx).coerceIn(0f, 1f)
                        }
                    },
            )
        }
        Text("${(fraction * 100).roundToInt()}%", style = MaterialTheme.typography.bodyMedium)
    }
}

// ACCESSIBLE: the Material Slider is operable by TalkBack out of the box. We add
// a name (contentDescription) and a human-friendly value (stateDescription).
@Composable
private fun AccessibleSlider() {
    var volume by remember { mutableFloatStateOf(50f) }
    Column {
        Text("Volume", style = MaterialTheme.typography.bodyMedium)
        Slider(
            value = volume,
            onValueChange = { volume = it },
            valueRange = 0f..100f,
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = "Volume"
                    stateDescription = "${volume.roundToInt()} percent"
                },
        )
        Text("${volume.roundToInt()}%", style = MaterialTheme.typography.bodyMedium)
    }
}

val sliderDemo = Demo(
    id = "slider",
    title = "Sliders",
    summary = "A hand-rolled draggable that TalkBack can't touch vs. a labelled Slider.",
    inaccessible = { InaccessibleSlider() },
    accessible = { AccessibleSlider() },
    explanation = Explanation(
        howToTest = "With TalkBack on, try to find and move the slider. The broken one cannot " +
            "be focused at all — there is no way to hear or change the volume. On the fixed one, " +
            "TalkBack says \"Volume, 50 percent, adjustable\" and you can swipe up/down to change it.",
        problems = listOf(
            "A custom draggable Box has no accessibility semantics, so it is invisible to TalkBack.",
            "There is no role, no value, and no way to adjust it without a precise drag gesture.",
            "Drag-only controls also exclude switch-access and keyboard users.",
        ),
        fixes = listOf(
            "Prefer the Material Slider: it ships with adjustable semantics and up/down gestures.",
            "Add contentDescription to give the slider a name (\"Volume\").",
            "Add stateDescription to announce a friendly value (\"50 percent\") instead of a raw 0..1 float.",
            "If you must build a custom slider, add Modifier.progressSemantics + setProgress action.",
        ),
        inaccessibleCode = """
BoxWithConstraints(Modifier.height(48.dp)) {
    Box(/* track */)
    Box(
        Modifier
            .offset { IntOffset(((width - thumb) * fraction).roundToInt(), 0) }
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, drag ->
                    fraction = (fraction + drag / width).coerceIn(0f, 1f)
                }
            },
        // no semantics at all -> invisible to TalkBack
    )
}
        """,
        accessibleCode = """
Slider(
    value = volume,
    onValueChange = { volume = it },
    valueRange = 0f..100f,
    modifier = Modifier.semantics {
        contentDescription = "Volume"
        stateDescription = volume.roundToInt().toString() + " percent"
    },
)
        """,
    ),
)
