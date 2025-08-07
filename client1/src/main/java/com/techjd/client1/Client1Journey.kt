package com.techjd.client1

import com.techjd.feature1.Feature1Config
import com.techjd.feature1.Feature1Entry
import com.techjd.feature1.Feature1Routes
import com.techjd.feature2.Feature2Config
import com.techjd.feature2.Feature2Entry
import com.techjd.feature2.Feature2Routes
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
        id = "journey_1",
        steps = listOf(
            JourneyStep(
                Feature1Entry(),
                Feature1Routes.start(
                    userType = UserType.PRIMARY_APPLICANT.name,
                    title = "User Details"
                ),
                "User Details"
            ),
            JourneyStep(
                Feature2Entry(),
                startEntry = Feature2Routes.start(
                    userType = UserType.PRIMARY_APPLICANT.name,
                    title = "Document Upload"
                ),
                "Document Upload"
            ),
            JourneyStep(
                Feature1Entry(),
                Feature1Routes.start(
                    userType = UserType.JOINT_OWNER.name,
                    title = "User Details"
                ),
                "Joint Owner"
            ),
        ),
        onCompleteRouteProvider = { "home" } // you can make this dynamic later
    )
    JourneyRegistry.register(journey)
}