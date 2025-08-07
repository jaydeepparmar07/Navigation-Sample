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

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import com.techjd.navigation.UserType


@Composable
fun F3Step1(title: String, type: UserType, onNext: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Feature3 • Step 1")
        Text("Title: $title")
        Text("UserType: $type")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onNext) { Text("Next → Step 2") }
    }
}

@Composable
fun F3Step2(title: String, type: UserType, onBack: () -> Unit, onFinish: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Feature3 • Step 2")
        Text("Title: $title")
        Text("UserType: $type")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("← Back") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onFinish) { Text("Finish Feature3") }
    }
}