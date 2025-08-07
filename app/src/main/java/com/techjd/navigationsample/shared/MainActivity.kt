package com.techjd.navigationsample.shared

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.techjd.client1.registerClient1Journeys
import com.techjd.navigation.FeatureEntry
import com.techjd.navigation.JourneyNavigator
import com.techjd.navigation.JourneyRegistry
import com.techjd.navigationsample.journey1.AccountOpeningRoot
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

                    val journey = remember { JourneyRegistry.get("account_opening") }
                    val navigator = remember { JourneyNavigator(navController, journey) }

                    Log.d("Journey1", "onCreate: ${journey.steps.forEach {
                        Log.d("Hello", "onCreate: ${it.config}")
                    }}")

                    NavHost(
                        navController = navController,
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        startDestination = journey.steps.first().entry.route
                    ) {
                        journey.steps.forEach { step ->
                            @Suppress("UNCHECKED_CAST")
                            (step.entry as FeatureEntry<Any>).register(
                                builder = this,
                                navController = navController,
                                config = step.config as Any,
                                onStepComplete = { navigator.next() }
                            )
                        }

                        composable("home") { Text("🎉 Journey Complete → Home") }
                    }
                }
            }
        }
    }
}