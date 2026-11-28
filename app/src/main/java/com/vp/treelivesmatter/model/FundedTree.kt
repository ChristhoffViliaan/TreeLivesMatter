package com.vp.treelivesmatter.model

/** A specific tree assigned to a donor after a successful contribution. */
data class FundedTree(
    val id: String,
    val donationId: String,
    val campaignId: String,
    val ownerUserId: String,
    val treeType: String,
    val status: TreeStatus = TreeStatus.PLANNED,
    val plantedAtEpochMillis: Long? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val imageUrl: String? = null,
    val lastUpdatedAtEpochMillis: Long? = null
)

enum class TreeStatus {
    PLANNED,
    PLANTED,
    GROWING,
    NEEDS_ATTENTION,
    DEAD
}
