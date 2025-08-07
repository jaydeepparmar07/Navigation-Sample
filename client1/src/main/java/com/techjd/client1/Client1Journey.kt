package com.techjd.client1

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
 * Client override: skip Feature2 (Document Upload)
 */
fun registerClient1Journeys() {
    val journey = JourneyDefinition(
        id = "account_opening",
        steps = listOf(
            JourneyStep(
                Feature1Entry(),
                Feature1Config(
                    title = "Algebrik — User Info",
                    userType = UserType.PRIMARY_APPLICANT
                )
            ),
            JourneyStep(
                Feature3Entry(),
                Feature3Config(title = "Algebrik — Selfie", userType = UserType.PRIMARY_APPLICANT)
            ),
            JourneyStep(
                Feature1Entry(),
                Feature1Config(
                    title = "Algebrik — User Info",
                    userType = UserType.JOINT_OWNER
                )
            ),
            JourneyStep(
                Feature2Entry(),
                Feature2Config(title = "Algebrik - Document", userType = UserType.PRIMARY_APPLICANT)
            )
        ),
        onCompleteRouteProvider = { "home" }
    )
    JourneyRegistry.register(journey)
}