package com.techjd.feature3

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.techjd.navigation.FeatureEntry

class Feature3Entry : FeatureEntry<Feature3Config> {
    override val route: String
        get() = Feature3Routes.Graph

    override fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        config: Feature3Config,
        onStepComplete: () -> Unit
    ) {
        builder.navigation(
            startDestination = Feature3Routes.Step1,
            route = Feature3Routes.Graph
        ) {
            composable(Feature3Routes.Step1) {
                Feature3ScreenStep1(
                    config = config,
                    onNext = { navController.navigate(Feature3Routes.Step2) }
                )
            }
            composable(Feature3Routes.Step2) {
                Feature3ScreenStep2(
                    config = config,
                    onBack = { navController.popBackStack() },
                    onFinish = onStepComplete
                )
            }
        }
    }
}