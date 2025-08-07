package com.techjd.feature2

object Feature2Routes {
    const val Graph = "feature2"

    const val Step1 = "feature2/step1?userType={userType}&title={title}"
    const val Step2 = "feature2/step2?userType={userType}&title={title}"
    const val Step3 = "feature2/step3?userType={userType}&title={title}"
    const val Step4 = "feature2/step4?userType={userType}&title={title}"

    fun start(userType: String, title: String) =
        "feature2/step1?userType=$userType&title=${android.net.Uri.encode(title)}"
    fun step2(userType: String, title: String) =
        "feature2/step2?userType=$userType&title=${android.net.Uri.encode(title)}"
    fun step3(userType: String, title: String) =
        "feature2/step3?userType=$userType&title=${android.net.Uri.encode(title)}"
    fun step4(userType: String, title: String) =
        "feature2/step4?userType=$userType&title=${android.net.Uri.encode(title)}"
}
