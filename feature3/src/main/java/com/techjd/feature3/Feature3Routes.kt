package com.techjd.feature3

object Feature3Routes {
    const val Graph = "feature3"

    const val Step1 = "feature3/step1?userType={userType}&title={title}"
    const val Step2 = "feature3/step2?userType={userType}&title={title}"

    fun start(userType: String, title: String) =
        "feature3/step1?userType=$userType&title=${android.net.Uri.encode(title)}"
    fun step2(userType: String, title: String) =
        "feature3/step2?userType=$userType&title=${android.net.Uri.encode(title)}"
}