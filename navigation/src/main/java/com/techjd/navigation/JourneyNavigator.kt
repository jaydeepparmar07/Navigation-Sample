package com.techjd.navigation

import androidx.navigation.NavHostController

/**
 * Helper that manages moving through steps in a journey.
 */
class JourneyNavigator(
    private val navController: NavHostController,
    private val journey: JourneyDefinition,
) {
    private var currentIndex = 0

    fun start() {
        navController.navigate(journey.steps.first().entry.route)
    }

    fun next() {
        currentIndex++
        if (currentIndex < journey.steps.size) {
            navController.navigate(journey.steps[currentIndex].entry.route)
        } else {
            journey.onCompleteRouteProvider?.invoke()?.let { route ->
                navController.navigate(route) {
                    popUpTo(0) { inclusive = true } // clears everything in the backstack
                    launchSingleTop = true          // avoid multiple copies of 'route'
                }
            }
        }
    }
}