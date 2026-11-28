package com.vp.treelivesmatter.model

data class UserConsent(
    val termsVersion: String? = null,
    val termsAcceptedAtEpochMillis: Long? = null,
    val privacyPolicyVersion: String? = null,
    val privacyPolicyAcceptedAtEpochMillis: Long? = null
) {
    val hasAcceptedTermsAndPrivacy: Boolean
        get() = termsAcceptedAtEpochMillis != null && privacyPolicyAcceptedAtEpochMillis != null
}
