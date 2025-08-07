package com.techjd.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController


interface FeatureEntry {
    val route: String

    fun register(
        builder: NavGraphBuilder,
        navController: NavHostController,
        onStepComplete: () -> Unit
    )
}