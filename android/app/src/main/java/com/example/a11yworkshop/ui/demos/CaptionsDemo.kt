package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// The single line "spoken" by our fake video. In the inaccessible version it
// lives only in (imaginary) audio; in the accessible version it appears as real
// on-screen text that TalkBack and a Deaf user can both read.
private const val SPOKEN_LINE = "\"Tap Settings, then choose Accessibility to begin.\""

private const val TRANSCRIPT =
    "Narrator: Welcome to the setup guide. Tap Settings, then choose " +
        "Accessibility to begin. From there you can turn on TalkBack, " +
        "adjust text size, and enable captions for every video in the app."

// A stand-in for a real video: a black Box with a play icon. There is no real
// media, so think of the "content" as audio narration the user would hear.
@Composable
private fun FakeVideo(content: @Composable BoxScope.() -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Black),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            Icons.Filled.PlayArrow,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(48.dp),
        )
        content()
    }
}

// INACCESSIBLE: the key instruction is delivered by audio narration only. There
// is no caption strip and no transcript, so Deaf and hard-of-hearing users — and
// anyone with the sound off, or in a loud or quiet place — receive nothing. A
// TalkBack user hears "video" and the play button, but never the spoken content.
@Composable
private fun InaccessibleCaptions() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FakeVideo()
        // The information lives only in sound. Nothing on screen conveys it.
        Text(
            "Audio-only narration. No captions, no transcript.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// ACCESSIBLE: the same fake video now carries the spoken content as real text.
// A caption strip burns the current line over the video (toggled by a "CC"
// switch), and a collapsible transcript repeats the full narration. Everything
// is plain Compose Text, so TalkBack reads it and a Deaf user can see it.
@Composable
private fun AccessibleCaptions() {
    var captionsOn by remember { mutableStateOf(true) }
    var showTranscript by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FakeVideo {
            // Caption overlay: the spoken line, shown as on-screen text along the
            // bottom of the video. This is what a real caption track renders.
            if (captionsOn) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(8.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        SPOKEN_LINE,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black.copy(alpha = 0.7f))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }
            }
        }

        // CC toggle: the whole row is one toggleable control so the "CC" label
        // names the switch and the entire row flips captions on or off.
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "CC  Captions",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f),
            )
            Switch(checked = captionsOn, onCheckedChange = { captionsOn = it })
        }

        // Secondary transcript: a button that expands the full spoken narration
        // as selectable, screen-reader-readable text.
        Text(
            text = if (showTranscript) "Hide transcript" else "Show transcript",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .clickable(role = Role.Button) { showTranscript = !showTranscript }
                .padding(vertical = 4.dp),
        )
        if (showTranscript) {
            Text(
                TRANSCRIPT,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

val captionsDemo = Demo(
    id = "captions",
    title = "Media captions",
    summary = "A sound-only \"video\" with no captions vs. one with a caption strip and transcript.",
    inaccessible = { InaccessibleCaptions() },
    accessible = { AccessibleCaptions() },
    explanation = Explanation(
        howToTest = "Mute your device (or imagine you can't hear) and play each clip. The broken " +
            "version shows only a play button — the instruction exists only in audio, so you learn " +
            "nothing. The fixed version shows the spoken line as a caption over the video and offers " +
            "a transcript, so you read the same content. With TalkBack on, the caption text and the " +
            "transcript are announced; the broken version has nothing to announce.",
        problems = listOf(
            "The information is delivered by sound only, so Deaf and hard-of-hearing users miss it.",
            "Anyone in a loud place (no audio audible) or a quiet place (sound off) is also excluded.",
            "There is no caption track and no transcript, so there is no text alternative at all.",
            "A TalkBack user hears \"video\" but never the words spoken in it.",
        ),
        fixes = listOf(
            "Show captions as real on-screen text synced to the media (here a static caption strip).",
            "Offer a \"CC\" toggle so users can turn captions on, and a full transcript as a fallback.",
            "Make captions and transcript actual Text nodes so both Deaf users and TalkBack get them.",
            "In a real app, ship a caption track: Media3/ExoPlayer adds it via MediaItem.SubtitleConfiguration.",
        ),
        inaccessibleCode = """
Box(Modifier.background(Color.Black)) {       // fake video
    Icon(Icons.Filled.PlayArrow, contentDescription = null)
}
Text("Audio-only narration. No captions, no transcript.")
// The spoken instruction lives ONLY in sound — no text alternative.
        """,
        accessibleCode = """
Box(Modifier.background(Color.Black)) {       // fake video
    Icon(Icons.Filled.PlayArrow, contentDescription = null)
    if (captionsOn) {
        Text(spokenLine, color = Color.White) // caption strip = on-screen text
    }
}
Row {
    Text("CC  Captions", Modifier.weight(1f))
    Switch(checked = captionsOn, onCheckedChange = { captionsOn = it })
}
Text("Show transcript", Modifier.clickable(role = Role.Button) { expand() })
if (showTranscript) Text(fullTranscript)      // text fallback for the audio

// Real apps attach a caption track instead of hard-coded Text, e.g. with
// Media3/ExoPlayer:
//   val item = MediaItem.Builder()
//       .setUri(videoUri)
//       .setSubtitleConfigurations(listOf(
//           MediaItem.SubtitleConfiguration.Builder(captionsUri)   // .vtt / CEA-608
//               .setMimeType(MimeTypes.TEXT_VTT)
//               .setLanguage("en")
//               .build()))
//       .build()
// and enable them via TrackSelectionParameters (preferredTextLanguage / CC).
        """,
    ),
)
