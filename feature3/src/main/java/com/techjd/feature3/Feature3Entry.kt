package com.techjd.feature3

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


class Feature3Entry : FeatureEntry {
    override val route: String = Feature3Routes.Graph

    override fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        onStepComplete: () -> Unit
    ) {
        val args = listOf(
            navArgument("userType") { type = NavType.StringType },
            navArgument("title") { type = NavType.StringType; defaultValue = "Selfie Verification" }
        )

        builder.navigation(
            startDestination = Feature3Routes.Step1,
            route = Feature3Routes.Graph
        ) {
            composable(Feature3Routes.Step1, arguments = args) { be ->
                val vm: F3StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                F3Step1(title, type) {
                    navController.navigate(Feature3Routes.step2(type.name, title))
                }
            }
            composable(Feature3Routes.Step2, arguments = args) { be ->
                val vm: F3StepVm = viewModel()
                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                val title = be.arguments!!.getString("title")!!
                F3Step2(
                    title, type,
                    onBack = { navController.popBackStack() },
                    onFinish = onStepComplete
                )
            }
        }
    }
}

class F3StepVm(private val handle: SavedStateHandle) : ViewModel()