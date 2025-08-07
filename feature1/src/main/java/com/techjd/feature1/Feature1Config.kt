package com.techjd.feature1

import com.techjd.navigation.UserType

data class Feature1Config(
    val title: String = "User Details",
    val showMiddleName: Boolean = true,
    val showAddress: Boolean = true,
    val userType: UserType
)