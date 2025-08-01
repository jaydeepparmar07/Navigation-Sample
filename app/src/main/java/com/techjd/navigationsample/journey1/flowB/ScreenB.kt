package com.techjd.navigationsample.journey1.flowB

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ScreenB(onNavigateToNextFeature: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text("Flow B - Screen B")
        Button(onNavigateToNextFeature) {
            Text("Navigate to Screen Feature")
        }
    }
}