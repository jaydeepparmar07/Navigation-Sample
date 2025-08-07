package com.techjd.feature1

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Feature1ScreenStep1(config: Feature1Config, onNext: () -> Unit) {

    LaunchedEffect(config) {
        Log.d("Config", "Feature1ScreenStep1: ${config}")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Feature1 - Step 1 (${config.title}) - ${config.userType.name}")
        Spacer(Modifier.height(20.dp))
        Button(onClick = onNext) { Text("Next → Step 2") }
    }
}

@Composable
fun Feature1ScreenStep2(config: Feature1Config, onNext: () -> Unit, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Feature1 - Step 2 (${config.title}) - ${config.userType.name}")
        Spacer(Modifier.height(20.dp))
        Button(onClick = onBack) { Text("← Back to Step 1") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onNext) { Text("Next → Step 3") }
    }
}

@Composable
fun Feature1ScreenStep3(config: Feature1Config, onBack: () -> Unit, onFinish: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Feature1 - Step 3 (${config.title}) - ${config.userType.name}")
        Spacer(Modifier.height(20.dp))
        Button(onClick = onBack) { Text("← Back to Step 2") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onFinish) { Text("Finish Feature1") }
    }
}
