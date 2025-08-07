package com.techjd.navigationsample.shared

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.techjd.client1.registerClient1Journeys
import com.techjd.navigation.FeatureEntry
import com.techjd.navigation.JourneyNavigator
import com.techjd.navigation.JourneyRegistry
import com.techjd.navigationsample.ui.theme.NavigationSampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        registerClient1Journeys()

        setContent {
            NavigationSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    val journey = remember { JourneyRegistry.get("journey_1") }
                    val navigator = remember { JourneyNavigator(navController, journey) }

                    NavHost(
                        modifier = Modifier
                            .padding(innerPadding)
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