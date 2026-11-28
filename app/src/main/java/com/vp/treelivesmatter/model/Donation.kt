package com.vp.treelivesmatter.model

data class Donation(
    val id: String,
    val donorUserId: String,
    val campaignId: String,
    val treeCount: Int,
    val pricePerTree: Long,
    val totalAmount: Long,
    val treePlantingShare: Long,
    val platformFeeShare: Long,
    val leafPointsEarned: Int,
    val co2ImpactKgPerYear: Long,
    val status: DonationStatus = DonationStatus.PENDING_PAYMENT,
    val createdAtEpochMillis: Long,
    val paidAtEpochMillis: Long? = null
)

enum class DonationStatus {
    PENDING_PAYMENT,
    PAID,
    CANCELLED,
    FAILED
}
