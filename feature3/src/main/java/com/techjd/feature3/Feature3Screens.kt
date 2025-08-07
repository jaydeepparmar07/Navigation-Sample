package com.techjd.feature3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Feature3ScreenStep1(config: Feature3Config, onNext: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Feature3 - Step 1 (${config.title})")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onNext) { Text("Next → Step 2") }
    }
}

@Composable
fun Feature3ScreenStep2(config: Feature3Config, onBack: () -> Unit, onFinish: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Feature3 - Step 2 (${config.title})")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("← Back") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onFinish) { Text("Finish Feature3") }
    }
}