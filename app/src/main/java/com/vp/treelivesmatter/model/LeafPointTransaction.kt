package com.vp.treelivesmatter.model

/** Ledger entry explaining why a user's Leaf Points balance changed. */
data class LeafPointTransaction(
    val id: String,
    val userId: String,
    val pointsChange: Int,
    val type: LeafPointTransactionType,
    val description: String,
    val donationId: String? = null,
    val createdAtEpochMillis: Long
)

enum class LeafPointTransactionType {
    EARNED,
    REDEEMED,
    ADJUSTED
}
