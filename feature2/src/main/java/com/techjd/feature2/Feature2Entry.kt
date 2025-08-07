package com.techjd.feature2

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.techjd.navigation.FeatureEntry

class Feature2Entry : FeatureEntry<Feature2Config> {
    override val route: String
        get() = Feature2Routes.Graph

    override fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        config: Feature2Config,
        onStepComplete: () -> Unit
    ) {
        builder.navigation(
            startDestination = Feature2Routes.Step1,
            route = Feature2Routes.Graph
        ) {
            composable(Feature2Routes.Step1) {
                Feature2ScreenStep1(
                    config = config,
                    onNext = { navController.navigate(Feature2Routes.Step2) }
                )
            }
            composable(Feature2Routes.Step2) {
                Feature2ScreenStep2(
                    config = config,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Feature2Routes.Step3) }
                )
            }
            composable(Feature2Routes.Step3) {
                Feature2ScreenStep3(
                    config = config,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Feature2Routes.Step4) }
                )
            }
            composable(Feature2Routes.Step4) {
                Feature2ScreenStep4(
                    config = config,
                    onBack = { navController.popBackStack() },
                    onFinish = onStepComplete
                )
            }
        }
    }
}
