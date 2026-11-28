package com.vp.treelivesmatter.model

data class UserProfile(
    val id: String,
    val displayName: String,
    val profileImageUri: String? = null,
    val leafPointsBalance: Int = 0,
    val totalTreesFunded: Int = 0,
    val totalDonatedAmount: Long = 0L,
    val consent: UserConsent = UserConsent(),
)
