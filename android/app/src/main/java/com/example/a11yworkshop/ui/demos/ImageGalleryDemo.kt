package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BeachAccess
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

private data class Photo(val color: Color, val icon: ImageVector, val description: String)

private val photos = listOf(
    Photo(Color(0xFF2E7D32), Icons.Filled.Landscape, "A green valley with a river running through it"),
    Photo(Color(0xFF6D4C41), Icons.Filled.Pets, "A golden retriever puppy sitting in grass"),
    Photo(Color(0xFFC62828), Icons.Filled.Restaurant, "A plate of spaghetti with tomato sauce"),
    Photo(Color(0xFF1565C0), Icons.Filled.BeachAccess, "A striped umbrella on a sandy beach"),
    Photo(Color(0xFFAD1457), Icons.Filled.Cake, "A birthday cake with lit candles"),
)

@Composable
private fun Tile(photo: Photo, description: String?) {
    Box(
        modifier = Modifier
            .size(72.dp)
            .clip(RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        // The contentDescription on the Image is what TalkBack announces.
        Image(
            imageVector = photo.icon,
            contentDescription = description,
            modifier = Modifier.size(72.dp),
        )
    }
}

// INACCESSIBLE: every photo passes contentDescription = null, so a screen
// reader user is told nothing — the images simply do not exist for them.
@Composable
private fun InaccessibleGallery() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        photos.forEach { photo ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Tile(photo, description = null)
                Text(
                    "  Photo",
                    modifier = Modifier.padding(start = 12.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

// ACCESSIBLE: each photo carries a meaningful contentDescription.
@Composable
private fun AccessibleGallery() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        photos.forEach { photo ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Tile(photo, description = photo.description)
                Text(
                    photo.description,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

val imageGalleryDemo = Demo(
    id = "image-gallery",
    title = "Image gallery",
    summary = "A scroll of images that are either invisible to TalkBack or properly described.",
    inaccessible = { InaccessibleGallery() },
    accessible = { AccessibleGallery() },
    explanation = Explanation(
        howToTest = "With TalkBack on, swipe through the gallery. In the broken version " +
            "focus jumps straight past the pictures (or lands on a meaningless \"Photo\"); " +
            "the content of each image is never announced. In the fixed version every " +
            "image is described.",
        problems = listOf(
            "Meaningful images pass contentDescription = null, which tells the system the image is decorative and skippable.",
            "A user who cannot see the image gets none of the information it carries.",
            "A generic visible label like \"Photo\" adds noise without adding meaning.",
        ),
        fixes = listOf(
            "Give every informative Image a contentDescription that conveys what it shows.",
            "Write the description the way you would describe the photo to someone on the phone.",
            "Reserve contentDescription = null for images that are purely decorative (see the Decorative images demo).",
        ),
        inaccessibleCode = """
Image(
    imageVector = photo.icon,
    contentDescription = null,   // informative image hidden from TalkBack
)
        """,
        accessibleCode = """
Image(
    imageVector = photo.icon,
    contentDescription = "A green valley with a river running through it",
)
        """,
    ),
)
