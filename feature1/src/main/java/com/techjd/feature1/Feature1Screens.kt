package com.techjd.feature1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techjd.navigation.UserType

@Composable
fun F1Step1(title: String, type: UserType, onNext: () -> Unit) {
    Column(Modifier
        .fillMaxSize()
        .padding(20.dp)) {
        Text("Feature1 • Step1 — $title • $type")
        Spacer(Modifier.height(12.dp))
        Button(onClick = onNext) { Text("Next → Step2") }
    }
}

@Composable
fun F1Step2(title: String, type: UserType, onBack: () -> Unit, onNext: () -> Unit) {
    Column(Modifier
        .fillMaxSize()
        .padding(20.dp)) {
        Text("Feature1 • Step2 — $title • $type")
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBack) { Text("← Back") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onNext) { Text("Next → Step3") }
    }
}

@Composable
fun F1Step3(title: String, type: UserType, onBack: () -> Unit, onFinish: () -> Unit) {
    Column(Modifier
        .fillMaxSize()
        .padding(20.dp)) {
        Text("Feature1 • Step3 — $title • $type")
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBack) { Text("← Back") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onFinish) { Text("Finish Feature1") }
    }
}