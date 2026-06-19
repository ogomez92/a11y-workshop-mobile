package com.example.a11yworkshop

import androidx.compose.runtime.Composable
import com.example.a11yworkshop.ui.demos.captionsDemo
import com.example.a11yworkshop.ui.demos.colorContrastDemo
import com.example.a11yworkshop.ui.demos.colorOnlyDemo
import com.example.a11yworkshop.ui.demos.customControlDemo
import com.example.a11yworkshop.ui.demos.customSliderDemo
import com.example.a11yworkshop.ui.demos.decorativeImageDemo
import com.example.a11yworkshop.ui.demos.disabledStateDemo
import com.example.a11yworkshop.ui.demos.dynamicTypeDemo
import com.example.a11yworkshop.ui.demos.flashingDemo
import com.example.a11yworkshop.ui.demos.formDemo
import com.example.a11yworkshop.ui.demos.gestureOnlyDemo
import com.example.a11yworkshop.ui.demos.groupingDemo
import com.example.a11yworkshop.ui.demos.headingsDemo
import com.example.a11yworkshop.ui.demos.iconButtonDemo
import com.example.a11yworkshop.ui.demos.imageGalleryDemo
import com.example.a11yworkshop.ui.demos.imeFocusDemo
import com.example.a11yworkshop.ui.demos.linksDemo
import com.example.a11yworkshop.ui.demos.liveRegionDemo
import com.example.a11yworkshop.ui.demos.mediaListDemo
import com.example.a11yworkshop.ui.demos.radioGroupDemo
import com.example.a11yworkshop.ui.demos.reduceMotionDemo
import com.example.a11yworkshop.ui.demos.sliderDemo
import com.example.a11yworkshop.ui.demos.switchDemo
import com.example.a11yworkshop.ui.demos.tabsDemo
import com.example.a11yworkshop.ui.demos.tapTargetDemo

/**
 * A single bullet point shown in the "Why" tab.
 */
data class Point(val text: String)

/**
 * The text + code that explains why one version is accessible and the other is not.
 */
data class Explanation(
    /** Concrete steps the workshop attendee can follow with TalkBack on. */
    val howToTest: String,
    /** What goes wrong in the inaccessible version. */
    val problems: List<String>,
    /** What the accessible version does differently. */
    val fixes: List<String>,
    /** The relevant snippet from the inaccessible composable. */
    val inaccessibleCode: String,
    /** The relevant snippet from the accessible composable. */
    val accessibleCode: String,
)

/**
 * One workshop topic. Each topic renders the same UI three ways:
 * a broken version, a fixed version, and an explanation.
 */
data class Demo(
    val id: String,
    val title: String,
    val summary: String,
    val inaccessible: @Composable () -> Unit,
    val accessible: @Composable () -> Unit,
    val explanation: Explanation,
)

/** The ordered list of topics shown on the home screen. */
val demos: List<Demo> = listOf(
    formDemo,
    imeFocusDemo,
    imageGalleryDemo,
    mediaListDemo,
    iconButtonDemo,
    customControlDemo,
    sliderDemo,
    customSliderDemo,
    switchDemo,
    radioGroupDemo,
    tabsDemo,
    linksDemo,
    headingsDemo,
    tapTargetDemo,
    decorativeImageDemo,
    groupingDemo,
    gestureOnlyDemo,
    liveRegionDemo,
    disabledStateDemo,
    colorOnlyDemo,
    colorContrastDemo,
    dynamicTypeDemo,
    reduceMotionDemo,
    captionsDemo,
    flashingDemo,
)

fun demoById(id: String?): Demo? = demos.firstOrNull { it.id == id }
