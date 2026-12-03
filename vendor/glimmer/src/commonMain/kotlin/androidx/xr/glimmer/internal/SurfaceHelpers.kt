/*
 * Copyright 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package androidx.xr.glimmer.internal

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.xr.glimmer.surface

/** Enter animation for focus highlight and depth effect */
internal val SurfaceAnimationFocusedEnter =
    tween<Float>(durationMillis = 800, easing = LinearOutSlowInEasing)

/** Exit animation for focus highlight and depth effect */
internal val SurfaceAnimationFocusedExit =
    tween<Float>(durationMillis = 500, easing = LinearOutSlowInEasing)

internal val SurfaceAnimationAmbientEnterExit =
    tween<Float>(durationMillis = 2000, easing = LinearEasing)
internal const val SurfaceAnimationAmbientInitialDelayMillis = 1800L
internal const val SurfaceAnimationAmbientDelayMillis = 4000L

internal val SurfaceAnimationPressedEnter = spring<Float>(dampingRatio = 0.84f, stiffness = 8000f)
internal val SurfaceAnimationPressedExit = spring<Float>(dampingRatio = 0.85f, stiffness = 50f)
internal const val SurfaceAnimationPressedMinimumDurationMillis = 300L

internal const val SurfaceFocusedColorTone = 34f
internal val SurfaceDisabledOverlayColor = Color(0x8F191919)

/** Returns the overlay color that should be used when a press is at [pressedProgress]. */
internal fun surfacePressedOverlayColor(pressedProgress: Float) =
    Color.White.copy(alpha = 0.16f * pressedProgress)

// CMP-PORT: Android RuntimeShader/AGSL helpers have no common Compose equivalent. Retain the
// portable border constants used by SurfaceNode's solid fallback path.
internal object BorderShader {
    /** Default border width for a [surface]. */
    internal val DefaultSurfaceBorderWidth = 1.5.dp

    /** Focused border width for a [surface]. */
    internal val FocusedSurfaceBorderWidth = 2.dp

    internal val DefaultSolidBorderIdleColor = Color(0.25f, 0.25f, 0.25f, 0.5f)
}
