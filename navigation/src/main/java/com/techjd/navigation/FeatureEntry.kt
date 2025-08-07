package com.techjd.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController

/**
 * Contract that every feature module implements to define its navigation entry point.
 * @param ConfigT Strongly typed config for this feature.
 */
interface FeatureEntry<ConfigT> {
    val route: String

    fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        config: ConfigT,
        onStepComplete: () -> Unit
    )
}