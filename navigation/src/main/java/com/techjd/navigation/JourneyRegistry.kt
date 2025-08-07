package com.techjd.navigation

/**
 * Central registry for all journeys.
 * Clients register their journey definitions here at app startup.
 */
object JourneyRegistry {
    private val journeys = mutableMapOf<String, JourneyDefinition>()

    fun register(journey: JourneyDefinition) {
        journeys[journey.id] = journey
    }

    fun get(id: String): JourneyDefinition =
        journeys[id] ?: error("Journey not found: $id")
}