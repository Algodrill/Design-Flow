package com.algodrill.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import com.algodrill.designsystem.component.token.motion.Motion

object FlowNavTransitions {

    private val emphasizedEasing = Motion.EASING_EMPHASIZED

    val enterTransition: EnterTransition =
        slideInHorizontally(tween(Motion.MEDIUM, easing = emphasizedEasing)) { it } + fadeIn(tween(Motion.MEDIUM))

    val exitTransition: ExitTransition =
        slideOutHorizontally(tween(Motion.MEDIUM, easing = emphasizedEasing)) { -it / 3 } + fadeOut(tween(Motion.MEDIUM))

    val popEnterTransition: EnterTransition =
        slideInHorizontally(tween(Motion.MEDIUM, easing = emphasizedEasing)) { -it / 3 } + fadeIn(tween(Motion.MEDIUM))

    val popExitTransition: ExitTransition =
        slideOutHorizontally(tween(Motion.MEDIUM, easing = emphasizedEasing)) { it } + fadeOut(tween(Motion.MEDIUM))
}
