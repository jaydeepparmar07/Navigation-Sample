package com.techjd.navigationsample.journey1.flowA

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.techjd.navigationsample.navigation.Route
import kotlinx.serialization.Serializable

@Serializable
data object ScreenA

@Serializable
data object ScreenB

@Serializable
data object ScreenC

@Serializable
data object FlowARoute

fun getFlow1(): List<String?> {
    return listOf(
        ScreenA::class.qualifiedName,
        ScreenB::class.qualifiedName,
        ScreenC::class.qualifiedName
    )
}

fun NavGraphBuilder.flowANavigation(
    onNavigateToScreenB: () -> Unit,
    onNavigateToScreenC: () -> Unit,
    onNavigateToNextFeature: () -> Unit
) {
    navigation<FlowARoute>(startDestination = ScreenA) {
        composable<ScreenA> {
            ScreenA(
                onNavigateToScreenB = onNavigateToScreenB
            )
        }
        composable<ScreenB> {
            ScreenB(
                onNavigateToScreenC = onNavigateToScreenC
            )
        }
        composable<ScreenC> {
            ScreenC(
                onNavigateToNextFeature = onNavigateToNextFeature
            )
        }
    }
}
