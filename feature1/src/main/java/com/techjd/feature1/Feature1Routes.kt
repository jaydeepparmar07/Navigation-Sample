package com.techjd.feature1

object Feature1Routes {
    const val Graph = "feature1"
    const val Step1 = "feature1/step1?userType={userType}&title={title}"
    const val Step2 = "feature1/step2?userType={userType}&title={title}"
    const val Step3 = "feature1/step3?userType={userType}&title={title}"

    fun start(userType: String, title: String) =
        "feature1/step1?userType=$userType&title=${title}"
    fun step2(userType: String, title: String) =
        "feature1/step2?userType=$userType&title=${title}"
    fun step3(userType: String, title: String) =
        "feature1/step3?userType=$userType&title=${title}"
}