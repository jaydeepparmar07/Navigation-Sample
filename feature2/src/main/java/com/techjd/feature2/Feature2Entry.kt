package com.techjd.feature2

import androidx.compose.runtime.Composable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.techjd.navigation.FeatureEntry
import com.techjd.navigation.UserType

class Feature2Entry : FeatureEntry {
    override val route: String = Feature2Routes.Graph

    override fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        onStepComplete: () -> Unit
    ) {
        val args = listOf(
            navArgument("userType") { type = NavType.StringType },
            navArgument("title") { type = NavType.StringType; defaultValue = "Document Upload" }
        )

        builder.navigation(
            startDestination = Feature2Routes.Step1,
            route = Feature2Routes.Graph
        ) {
            composable(Feature2Routes.Step1, arguments = args) { be ->
                // destination-scoped VM (fresh each visit)
                val vm: F2StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                DocUploadStep1(title, type) {
                    navController.navigate(Feature2Routes.step2(type.name, title))
                }
            }
            composable(Feature2Routes.Step2, arguments = args) { be ->
                val vm: F2StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                DocUploadStep2(
                    title, type,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Feature2Routes.step3(type.name, title)) }
                )
            }
            composable(Feature2Routes.Step3, arguments = args) { be ->
                val vm: F2StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                DocUploadStep3(
                    title, type,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Feature2Routes.step4(type.name, title)) }
                )
            }
            composable(Feature2Routes.Step4, arguments = args) { be ->
                val vm: F2StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                DocUploadStep4(
                    title, type,
                    onBack = { navController.popBackStack() },
                    onFinish = onStepComplete
                )
            }
        }
    }
}

// Tiny VM just to demonstrate SavedStateHandle per destination
class F2StepVm(private val handle: SavedStateHandle) : ViewModel()
