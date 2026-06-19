package com.example.a11yworkshop.ui.demos

import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import com.example.a11yworkshop.Demo
import com.example.a11yworkshop.Explanation

// INACCESSIBLE: the "links" are just coloured, underlined text spans, and the
// whole paragraph is wrapped in a single clickable. TalkBack reads it as one
// block of text with no link role, you can't focus an individual link, and
// every tap goes to the same URL regardless of which words you meant.
@Composable
private fun InaccessibleLinks() {
    val uriHandler = LocalUriHandler.current
    val text = buildAnnotatedString {
        append("By continuing you agree to our ")
        withStyle(
            SpanStyle(
                color = MaterialTheme.colorScheme.primary,
                textDecoration = TextDecoration.Underline,
            ),
        ) { append("Privacy Policy") }
        append(" and ")
        withStyle(
            SpanStyle(
                color = MaterialTheme.colorScheme.primary,
                textDecoration = TextDecoration.Underline,
            ),
        ) { append("Terms of Service") }
        append(".")
    }
    Text(
        text = text,
        modifier = Modifier.clickable { uriHandler.openUri("https://example.com/privacy") },
    )
}

// ACCESSIBLE: real links built with withLink(LinkAnnotation.Url(...)). Compose
// exposes each one to TalkBack as a focusable "link", and tapping opens the
// correct URL automatically.
@Composable
private fun AccessibleLinks() {
    val linkStyle = TextLinkStyles(
        style = SpanStyle(
            color = MaterialTheme.colorScheme.primary,
            textDecoration = TextDecoration.Underline,
        ),
    )
    val text = buildAnnotatedString {
        append("By continuing you agree to our ")
        withLink(LinkAnnotation.Url("https://example.com/privacy", linkStyle)) {
            append("Privacy Policy")
        }
        append(" and ")
        withLink(LinkAnnotation.Url("https://example.com/terms", linkStyle)) {
            append("Terms of Service")
        }
        append(".")
    }
    Text(text = text)
}

val linksDemo = Demo(
    id = "links",
    title = "Inline links in text",
    summary = "Coloured text that only looks like a link vs. real, focusable links.",
    inaccessible = { InaccessibleLinks() },
    accessible = { AccessibleLinks() },
    explanation = Explanation(
        howToTest = "With TalkBack on, focus the sentence. The broken version reads the whole " +
            "paragraph as one item with no mention of links, and there's no way to reach \"Terms " +
            "of Service\" on its own. The fixed version lets you swipe to each link, announces " +
            "\"Privacy Policy, link\", and opens the right page.",
        problems = listOf(
            "A coloured SpanStyle only LOOKS like a link; it carries no link semantics.",
            "Wrapping the whole Text in clickable makes one giant tap target with no link role.",
            "TalkBack can't focus or activate an individual link, and can't list links on the screen.",
            "Every tap opens the same URL, no matter which phrase the user aimed for.",
        ),
        fixes = listOf(
            "Build links with withLink(LinkAnnotation.Url(url)) inside buildAnnotatedString.",
            "Each link becomes its own focusable element announced as \"link\".",
            "Tapping (or double-tapping in TalkBack) opens that link's own URL automatically.",
            "Style links with TextLinkStyles so they still look like links.",
        ),
        inaccessibleCode = """
val text = buildAnnotatedString {
    append("By continuing you agree to our ")
    withStyle(SpanStyle(textDecoration = Underline)) { append("Privacy Policy") }
    append(".")
}
Text(text, Modifier.clickable { openUri("https://example.com/privacy") })
// looks like a link, but has no link role and isn't individually focusable
        """,
        accessibleCode = """
val text = buildAnnotatedString {
    append("By continuing you agree to our ")
    withLink(LinkAnnotation.Url("https://example.com/privacy", linkStyle)) {
        append("Privacy Policy")
    }
    append(".")
}
Text(text)   // real link: focusable, announced as "link", opens its own URL
        """,
    ),
)
