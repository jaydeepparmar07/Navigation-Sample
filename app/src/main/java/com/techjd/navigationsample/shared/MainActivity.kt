package com.techjd.navigationsample.shared

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

enum class UserType { PRIMARY_APPLICANT, CO_BORROWER, BENEFICIARY, JOINT_OWNER }

private object Routes {
    const val Bootstrap = "bootstrap"
    const val Home = "home"

    // Feature1 graph + steps
    const val Feature1Graph = "feature1_graph"
    const val F1_S1 = "f1/step1?userType={userType}&title={title}"
    const val F1_S2 = "f1/step2?userType={userType}&title={title}"
    const val F1_S3 = "f1/step3?userType={userType}&title={title}"
    fun f1Start(type: UserType, title: String) =
        "f1/step1?userType=${type.name}&title=${Uri.encode(title)}"

    fun f1Step2(type: UserType, title: String) =
        "f1/step2?userType=${type.name}&title=${Uri.encode(title)}"

    fun f1Step3(type: UserType, title: String) =
        "f1/step3?userType=${type.name}&title=${Uri.encode(title)}"

    // Feature3 graph + steps
    const val Feature3Graph = "feature3_graph"
    const val F3_S1 = "f3/step1?userType={userType}&title={title}"
    const val F3_S2 = "f3/step2?userType={userType}&title={title}"
    fun f3Start(type: UserType, title: String) =
        "f3/step1?userType=${type.name}&title=${Uri.encode(title)}"

    fun f3Step2(type: UserType, title: String) =
        "f3/step2?userType=${type.name}&title=${Uri.encode(title)}"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val nav = rememberNavController()
            MaterialTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = nav,
                        startDestination = Routes.Bootstrap,
                        modifier = Modifier.padding(innerPadding)
                    ) {


                        // Bootstrap just decides where to start
                        composable(Routes.Bootstrap) {
                            LaunchedEffect(Unit) {
                                nav.navigate(Routes.Feature1Graph) {
                                    popUpTo(Routes.Bootstrap) { inclusive = true }
                                }
                            }
                        }

                        // Feature1 nested graph
                        navigation(
                            startDestination = Routes.f1Start(
                                UserType.PRIMARY_APPLICANT,
                                "User Info"
                            ),
                            route = Routes.Feature1Graph
                        ) {
                            val args = listOf(
                                navArgument("userType") { type = NavType.StringType },
                                navArgument("title") {
                                    type = NavType.StringType; defaultValue = "User Details"
                                }
                            )

                            composable(Routes.F1_S1, arguments = args) { be ->
                                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                                val title = be.arguments!!.getString("title")!!
                                F1Step(title, "Step 1", type) {
                                    nav.navigate(Routes.f1Step2(type, title))
                                }
                            }

                            composable(Routes.F1_S2, arguments = args) { be ->
                                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                                val title = be.arguments!!.getString("title")!!
                                F1Step(
                                    title, "Step 2", type,
                                    onBack = { nav.popBackStack() },
                                    onNext = { nav.navigate(Routes.f1Step3(type, title)) }
                                )
                            }

                            composable(Routes.F1_S3, arguments = args) { be ->
                                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                                val title = be.arguments!!.getString("title")!!
                                F1Step(
                                    title, "Step 3", type,
                                    onBack = { nav.popBackStack() },
                                    onNext = {
                                        if (type == UserType.PRIMARY_APPLICANT) {
                                            nav.navigate(Routes.Feature3Graph)
                                        } else {
                                            nav.navigate(Routes.Home) {
                                                popUpTo(0) { inclusive = true }
                                                launchSingleTop = true
                                            }
                                        }
                                    }
                                )
                            }
                        }

                        // Feature3 nested graph
                        navigation(
                            startDestination = Routes.f3Start(
                                UserType.PRIMARY_APPLICANT,
                                "Selfie Verification"
                            ),
                            route = Routes.Feature3Graph
                        ) {
                            val args = listOf(
                                navArgument("userType") { type = NavType.StringType },
                                navArgument("title") {
                                    type = NavType.StringType; defaultValue = "Selfie Verification"
                                }
                            )

                            composable(Routes.F3_S1, arguments = args) { be ->
                                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                                val title = be.arguments!!.getString("title")!!
                                F3Step(title, "Step 1", type) {
                                    nav.navigate(Routes.f3Step2(type, title))
                                }
                            }

                            composable(Routes.F3_S2, arguments = args) { be ->
                                val type = UserType.valueOf(be.arguments!!.getString("userType")!!)
                                val title = be.arguments!!.getString("title")!!
                                F3Step(
                                    title, "Step 2", type,
                                    onBack = { nav.popBackStack() },
                                    onNext = {
                                        nav.navigate(
                                            Routes.f1Start(
                                                UserType.JOINT_OWNER,
                                                "User Info (Joint Owner)"
                                            )
                                        )
                                    }
                                )
                            }
                        }

                        // Home
                        composable(Routes.Home) {
                            Text("🎉 Journey Complete → Home")
                        }
                    }
                }
            }
        }
    }
}

// Dummy UI for steps
@Composable
private fun F1Step(
    title: String,
    step: String,
    userType: UserType,
    onBack: (() -> Unit)? = null,
    onNext: () -> Unit
) {
    Column(Modifier
        .fillMaxSize()
        .padding(20.dp)) {
        Text("Feature1 • $step")
        Text("Title: $title")
        Text("UserType: $userType")
        Spacer(Modifier.height(16.dp))
        onBack?.let {
            Button(onClick = it) { Text("← Back") }
            Spacer(Modifier.height(8.dp))
        }
        Button(onClick = onNext) { Text("Next") }
    }
}

@Composable
private fun F3Step(
    title: String,
    step: String,
    userType: UserType,
    onBack: (() -> Unit)? = null,
    onNext: () -> Unit
) {
    Column(Modifier
        .fillMaxSize()
        .padding(20.dp)) {
        Text("Feature3 • $step")
        Text("Title: $title")
        Text("UserType: $userType")
        Spacer(Modifier.height(16.dp))
        onBack?.let {
            Button(onClick = it) { Text("← Back") }
            Spacer(Modifier.height(8.dp))
        }
        Button(onClick = onNext) { Text("Next") }
    }
}
