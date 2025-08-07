package com.techjd.journey1

import com.techjd.feature1.Feature1Config
import com.techjd.feature1.Feature1Entry
import com.techjd.feature2.Feature2Config
import com.techjd.feature2.Feature2Entry
import com.techjd.feature3.Feature3Config
import com.techjd.feature3.Feature3Entry
import com.techjd.navigation.JourneyDefinition
import com.techjd.navigation.JourneyRegistry
import com.techjd.navigation.JourneyStep
import com.techjd.navigation.UserType

/**
 * Base journey definition: Feature1 -> Feature2 -> Feature3
 * (Clients can override/skip steps in their own modules if they want.)
 */
fun registerJourney1() {
    val journey = JourneyDefinition(
        id = "journey_1",
        steps = listOf(
            JourneyStep(
                Feature1Entry(),
                Feature1Config(title = "User Details", userType = UserType.PRIMARY_APPLICANT)
            ),
            JourneyStep(
                Feature2Entry(),
                Feature2Config(title = "Document Upload", userType = UserType.PRIMARY_APPLICANT)
            ),
            JourneyStep(
                Feature3Entry(),
                Feature3Config(title = "Selfie Verification", userType = UserType.PRIMARY_APPLICANT)
            )
        ),
        onCompleteRouteProvider = { "home" } // you can make this dynamic later
    )
    JourneyRegistry.register(journey)
}
