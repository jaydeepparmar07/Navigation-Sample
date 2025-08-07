package com.techjd.navigation



data class JourneyStep(
    val entry: FeatureEntry,
    val startEntry: String,
    val displayName: String
)

data class JourneyDefinition(
    val id: String,
    val steps: List<JourneyStep>,
    val onCompleteRouteProvider: (() -> String)? = null
)