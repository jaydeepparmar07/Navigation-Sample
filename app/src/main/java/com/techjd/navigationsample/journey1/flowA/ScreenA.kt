package com.techjd.navigationsample.journey1.flowA

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ScreenA(
    onNavigateToScreenB: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text("Flow A - Screen A")
        Button(onNavigateToScreenB) {
            Text("Navigate to Screen B")
        }
    }
}