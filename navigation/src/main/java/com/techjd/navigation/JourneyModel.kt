package com.techjd.navigation


/**
 * Represents a single step in a journey.
 * @param entry The FeatureEntry to display.
 * @param config The config object passed to that feature.
 */
data class JourneyStep<T>(
    val entry: FeatureEntry<T>,
    val config: T
)

/**
 * Represents an ordered sequence of steps (features) that form a journey.
 */
data class JourneyDefinition(
    val id: String,
    val steps: List<JourneyStep<*>>,
    val onCompleteRouteProvider: (() -> String)? = null
)