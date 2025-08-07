package com.techjd.navigation

import androidx.compose.runtime.MutableState
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/**
 * Helper that manages moving through steps in a journey.
 */
class JourneyNavigator(
    private val navController: NavHostController,
    private val journey: JourneyDefinition,
) {
    val currentStep = MutableStateFlow<Int>(0)

    fun start() {
        navController.navigate(journey.steps.first().startEntry)
    }

    fun next() {
        currentStep.value = currentStep.value + 1
        if (currentStep.value < journey.steps.size) {
            navController.navigate(journey.steps[currentStep.value].startEntry)
        } else {
            journey.onCompleteRouteProvider?.invoke()?.let { route ->
                navController.navigate(route) {
                    popUpTo(0) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }
    }
}