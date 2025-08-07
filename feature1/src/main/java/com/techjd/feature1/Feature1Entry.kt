package com.techjd.feature1

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.techjd.navigation.FeatureEntry

/**
 * Android-only navigation binding.
 * commonMain stays pure UI/config, while this connects the route to NavHost.
 */

// feature1/src/androidMain/kotlin/com/example/feature1/Feature1Entry.kt
import androidx.navigation.navigation

class Feature1Entry : FeatureEntry<Feature1Config> {
    override val route: String
        get() = Feature1Routes.Graph

    override fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        config: Feature1Config,
        onStepComplete: () -> Unit
    ) {
        builder.navigation(
            startDestination = Feature1Routes.Step1,
            route = Feature1Routes.Graph
        ) {
            composable(Feature1Routes.Step1) {
                Feature1ScreenStep1(
                    config = config,
                    onNext = { navController.navigate(Feature1Routes.Step2) }
                )
            }
            composable(Feature1Routes.Step2) {
                Feature1ScreenStep2(
                    config = config,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Feature1Routes.Step3) }
                )
            }
            composable(Feature1Routes.Step3) {
                Feature1ScreenStep3(
                    config = config,
                    onBack = { navController.popBackStack() },
                    onFinish = onStepComplete
                )
            }
        }
    }

}


//class Feature1Entry : FeatureEntry<Feature1Config> {
//    override val route: String = "feature1"
//
//    override fun NavGraphBuilder.register(
//        navController: NavHostController,
//        config: Feature1Config,
//        onStepComplete: () -> Unit
//    ) {
////        // Nested graph owned by the feature
////        navigation(
////            startDestination = Feature1Routes.Step1,
////            route = Feature1Routes.Graph
////        ) {
////            composable(Feature1Routes.Step1) {
////                Feature1ScreenStep1(
////                    config = config,
////                    onNext = { navController.navigate(Feature1Routes.Step2) }
////                )
////            }
////            composable(Feature1Routes.Step2) {
////                Feature1ScreenStep2(
////                    config = config,
////                    onNext = { navController.navigate(Feature1Routes.Review) },
////                    onBack = { navController.popBackStack() }
////                )
////            }
////            composable(Feature1Routes.Review) {
////                Feature1ScreenReview(
////                    config = config,
////                    onBack = { navController.popBackStack() },
////                    onFinish = {
////                        // Feature finished → hand control back to journey
////                        onStepComplete()
////                    }
////                )
////            }
////        }
//    }
//}