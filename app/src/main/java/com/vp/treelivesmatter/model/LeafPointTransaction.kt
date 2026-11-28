package com.vp.treelivesmatter.model

data class LeafPointTransaction(
    val id: String,
    val userId: String,
    val pointsChange: Int,
    val type: LeafPointTransactionType,
    val description: String,
    val donationId: String? = null,
    val rewardId: String? = null,
    val expiresAtEpochMillis: Long? = null,
    val createdAtEpochMillis: Long
)

enum class LeafPointTransactionType {
    EARNED,
    REDEEMED,
    EXPIRED,
    ADJUSTED
}

data class LeafReward(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String?,
    val costPoints: Int,
    val type: LeafRewardType,
    val isLimited: Boolean = false
) {
    fun isAffordable(balance: Int): Boolean = balance >= costPoints

    fun pointsNeeded(balance: Int): Int = (costPoints - balance).coerceAtLeast(0)
}

enum class LeafRewardType {
    PHYSICAL,
    DIGITAL
}