package com.techjd.navigationsample.shared

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.techjd.client1.registerClient1Journeys
import com.techjd.navigation.FeatureEntry
import com.techjd.navigation.JourneyNavigator
import com.techjd.navigation.JourneyRegistry
import com.techjd.navigation.JourneyStep
import com.techjd.navigationsample.ui.theme.NavigationSampleTheme
import kotlinx.coroutines.flow.map


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        registerClient1Journeys()

        setContent {
            NavigationSampleTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    val navController = rememberNavController()

                    val journey = remember { JourneyRegistry.get("journey_1") }
                    val navigator = remember { JourneyNavigator(navController, journey) }

                    val currentStepInfo = navigator.currentStep
                        .map { index ->

                            if (index != -1) {
                                StepUiInfo(
                                    stepNumber = index + 1,
                                    stepName = journey.steps[index].displayName
                                )
                            } else {
                                null
                            }
                        }
                        .collectAsStateWithLifecycle(null)

                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        TopAppBar(title = {
                            val stepInfo = currentStepInfo.value
                            if (stepInfo != null) {
                                Text("Step ${stepInfo.stepNumber} of ${journey.steps.size} — ${stepInfo.stepName}")
                            } else {
                                Text("App")
                            }
                        })
                        NavHost(
                            modifier = Modifier
                                .fillMaxSize(),
                            navController = navController,
                            startDestination = "dummy"
                        ) {
                            composable("dummy") {
                                LaunchedEffect(Unit) { navigator.start() }
                            }

                            journey.steps
                                .map { it.entry }
                                .distinctBy { it.route }
                                .forEach { entry ->
                                    entry.register(
                                        builder = this,
                                        navController = navController,
                                        onStepComplete = { navigator.next() }
                                    )
                                }

                            composable("home") { Text("Journey Complete → Home") }
                        }
                    }
                }
            }
        }
    }
}

fun JourneyStep.matchesRoute(route: String?): Boolean {
    if (route == null) return false
    val baseRoute = route.substringBefore('?')
    return startEntry.substringBefore('?') == baseRoute
}


data class StepUiInfo(
    val stepNumber: Int,
    val stepName: String
)
