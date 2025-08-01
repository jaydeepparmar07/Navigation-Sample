package com.techjd.navigationsample.journey1.flowB

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.techjd.navigationsample.journey1.flowA.FlowARoute
import com.techjd.navigationsample.journey1.flowA.ScreenC
import com.techjd.navigationsample.navigation.Route
import kotlinx.serialization.Serializable

@Serializable
data object ScreenA

@Serializable
data object ScreenB

@Serializable
data object FlowBRoute

fun getFlow2(): List<String?> {
    return listOf(
        ScreenA::class.qualifiedName,
        ScreenB::class.qualifiedName,
    )
}

fun NavGraphBuilder.flowBNavigation(
    onNavigateToScreenB: () -> Unit,
    onNavigateToNextFeature: () -> Unit
) {
    navigation<FlowBRoute>(
        startDestination = ScreenA
    ) {
        composable<ScreenA> {
            ScreenA(onNavigateToScreenB)
        }
        composable<ScreenB> {
            ScreenB(onNavigateToNextFeature)
        }
    }
}