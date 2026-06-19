package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.semantics.setProgress
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation
import kotlin.math.roundToInt

private val thumbColor = Color(0xFFF9A825)

// Shared visuals: a track plus a draggable thumb. It's a BoxScope extension so
// it can use align(); the width is passed in from BoxWithConstraints. The only
// difference between the two demos below is the SEMANTICS on the container.
@Composable
private fun BoxScope.TrackAndThumb(trackWidthPx: Float, fraction: Float, onFraction: (Float) -> Unit) {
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
            .background(thumbColor)
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, dragAmount ->
                    onFraction((fraction + dragAmount / trackWidthPx).coerceIn(0f, 1f))
                }
            },
    )
}

// INACCESSIBLE: the custom slider has no semantics at all — TalkBack can't find
// it or change it.
@Composable
private fun InaccessibleCustomSlider() {
    var fraction by remember { mutableFloatStateOf(0.5f) }
    Column {
        Text("Brightness", style = MaterialTheme.typography.bodyMedium)
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
        ) {
            TrackAndThumb(constraints.maxWidth.toFloat(), fraction) { fraction = it }
        }
        Text("${(fraction * 100).roundToInt()}%", style = MaterialTheme.typography.bodyMedium)
    }
}

// ACCESSIBLE: SAME custom drawing, now made operable by TalkBack with
// progressSemantics (range info), a setProgress action (so up/down swipes
// adjust it), a name, and a human-readable value.
@Composable
private fun AccessibleCustomSlider() {
    var fraction by remember { mutableFloatStateOf(0.5f) }
    Column {
        Text("Brightness", style = MaterialTheme.typography.bodyMedium)
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .progressSemantics(fraction, 0f..1f, steps = 0)
                .semantics {
                    contentDescription = "Brightness"
                    stateDescription = "${(fraction * 100).roundToInt()} percent"
                    setProgress { target ->
                        fraction = target.coerceIn(0f, 1f)
                        true
                    }
                },
        ) {
            TrackAndThumb(constraints.maxWidth.toFloat(), fraction) { fraction = it }
        }
        Text("${(fraction * 100).roundToInt()}%", style = MaterialTheme.typography.bodyMedium)
    }
}

val customSliderDemo = Demo(
    id = "custom-slider",
    title = "Custom slider done right",
    summary = "You don't have to use Material — a custom slider can be accessible too.",
    inaccessible = { InaccessibleCustomSlider() },
    accessible = { AccessibleCustomSlider() },
    explanation = Explanation(
        howToTest = "With TalkBack on, find the Brightness control. The broken one can't be focused " +
            "at all. The fixed one — the same hand-drawn slider — is announced as \"Brightness, 50 " +
            "percent, adjustable\", and swiping up/down changes the value, because we added the right " +
            "semantics.",
        problems = listOf(
            "A custom-drawn slider has no semantics, so screen readers and switch access can't use it.",
            "Drag is the only way to change it, which excludes anyone who can't perform a precise drag.",
            "Switching to Material isn't always possible — design or branding may require a custom control.",
        ),
        fixes = listOf(
            "Add Modifier.progressSemantics(value, range, steps) so it reports as an adjustable with a range.",
            "Add a setProgress { target -> … } semantics action so AT gestures can change the value.",
            "Add contentDescription (name) and stateDescription (friendly value like \"50 percent\").",
            "Keep the drag gesture for sighted users — semantics are added alongside, not instead.",
        ),
        inaccessibleCode = """
BoxWithConstraints(Modifier.height(48.dp)) {
    // track + thumb, thumb has a detectHorizontalDragGestures pointerInput
    // ...and NO semantics -> invisible & inoperable for TalkBack
}
        """,
        accessibleCode = """
BoxWithConstraints(
    Modifier
        .height(48.dp)
        .progressSemantics(fraction, 0f..1f, steps = 0)   // adjustable + range
        .semantics {
            contentDescription = "Brightness"             // name
            stateDescription = (fraction * 100).roundToInt().toString() + " percent"
            setProgress { target ->                       // AT can change it
                fraction = target.coerceIn(0f, 1f)
                true
            }
        },
) {
    // same track + thumb drawing as before
}
        """,
    ),
)
