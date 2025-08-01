package com.techjd.navigationsample.journey1

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.techjd.navigationsample.components.StepIndicator
import com.techjd.navigationsample.journey1.flowA.FlowARoute
import com.techjd.navigationsample.journey1.flowA.ScreenA
import com.techjd.navigationsample.journey1.flowA.ScreenB
import com.techjd.navigationsample.journey1.flowA.ScreenC
import com.techjd.navigationsample.journey1.flowA.flowANavigation
import com.techjd.navigationsample.journey1.flowA.getFlow1
import com.techjd.navigationsample.journey1.flowB.FlowBRoute
import com.techjd.navigationsample.journey1.flowB.flowBNavigation
import com.techjd.navigationsample.journey1.flowB.getFlow2
import com.techjd.navigationsample.navigation.Route
import kotlin.reflect.KClass

val steps = listOf(
    FlowBRoute,
    FlowARoute,
)

val routeToSteps: Map<String, List<String?>> = steps.associate { flowRoute ->
    flowRoute::class.qualifiedName!! to when (flowRoute) {
        is FlowARoute -> getFlow1()
        is FlowBRoute -> getFlow2()
        else -> emptyList()
    }
}

val stepNumberMap: Map<String, Int> = routeToSteps
    .toList()
    .flatMapIndexed { flowIndex, (_, screens) ->
        screens.filterNotNull().map { screen ->
            screen to (flowIndex + 1)
        }
    }
    .toMap()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountOpeningRoot(
    onComplete: () -> Unit,
) {
    val journeyNavController = rememberNavController()

    val route = journeyNavController.currentBackStackEntryAsState().value?.destination?.route

    LaunchedEffect(route) {
        Log.d("Journey1", "AccountOpeningRoot: $route - ${getFlow1()} \n ${stepNumberMap}")
    }

    val currentStep = stepNumberMap[route] ?: 1

    val totalSteps = steps.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Journey 1")
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            StepIndicator(
                currentStep = currentStep,
                totalSteps = totalSteps
            )

            NavHost(
                navController = journeyNavController,
                startDestination = steps.first(),
                modifier = Modifier.weight(1f)
            ) {
                flowANavigation(
                    onNavigateToScreenB = {
                        journeyNavController.navigate(ScreenB)
                    },
                    onNavigateToScreenC = {
                        journeyNavController.navigate(ScreenC)
                    },
                    onNavigateToNextFeature = {
                        val idx = steps.indexOf(FlowARoute)
                        if (idx + 1 >= steps.size) {
                            onComplete()
                        } else {
                            journeyNavController.navigate(steps[idx + 1])
                        }
                    }
                )

                flowBNavigation(
                    onNavigateToScreenB = {
                        journeyNavController.navigate(com.techjd.navigationsample.journey1.flowB.ScreenB)
                    },
                    onNavigateToNextFeature = {
//                        journeyNavController.navigate(ScreenC)
                        val idx = steps.indexOf(FlowBRoute)
                        if (idx + 1 >= steps.size) {
                            onComplete()
                        } else {
                            journeyNavController.navigate(steps[idx + 1])
                        }
                    }
                )
            }
        }
    }
}