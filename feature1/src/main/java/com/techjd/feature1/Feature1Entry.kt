package com.techjd.feature1

import androidx.compose.runtime.Composable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.techjd.navigation.FeatureEntry

/**
 * Android-only navigation binding.
 * commonMain stays pure UI/config, while this connects the route to NavHost.
 */

// feature1/src/androidMain/kotlin/com/example/feature1/Feature1Entry.kt
import androidx.navigation.navigation
import com.techjd.navigation.UserType

class Feature1Entry : FeatureEntry {
    override val route: String = Feature1Routes.Graph

    override fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        onStepComplete: () -> Unit
    ) {
        val args = listOf(
            navArgument("userType") { type = NavType.StringType },
            navArgument("title") { type = NavType.StringType; defaultValue = "User Details" }
        )

        builder.navigation(startDestination = Feature1Routes.Step1, route = Feature1Routes.Graph) {
            composable(Feature1Routes.Step1, arguments = args) { be ->
                val vm: F1StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                F1Step1(title, type, onNext = {
                    navController.navigate(Feature1Routes.step2(type.name, title))
                })
            }
            composable(Feature1Routes.Step2, arguments = args) { be ->
                val vm: F1StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                F1Step2(
                    title, type,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Feature1Routes.step3(type.name, title)) }
                )
            }
            composable(Feature1Routes.Step3, arguments = args) { be ->
                val vm: F1StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                F1Step3(
                    title, type,
                    onBack = { navController.popBackStack() },
                    onFinish = onStepComplete
                )
            }
        }
    }
}

class F1StepVm(private val handle: SavedStateHandle) : ViewModel()