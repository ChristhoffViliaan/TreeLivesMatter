package com.vp.treelivesmatter.model

import kotlin.math.roundToLong

data class DonationBreakdown(
    val treeCount: Int,
    val totalAmount: Long,
    val treePlantingShare: Long,
    val platformFeeShare: Long,
    val leafPointsEarned: Int,
    val co2ImpactKgPerYear: Long
) {
    companion object {
        const val TREE_PLANTING_PERCENT = 90
        const val PLATFORM_FEE_PERCENT = 10

        fun calculate(
            campaign: Campaign,
            requestedTreeCount: Int,
            species: TreeSpecies? = null
        ): DonationBreakdown {
            val safeTreeCount = requestedTreeCount.coerceAtLeast(1)
            val total = campaign.pricePerTree * safeTreeCount.toLong()
            val platformFee = total * PLATFORM_FEE_PERCENT / 100L

            val co2PerTreeKgPerYear = species?.co2KgPerYear
                ?: campaign.species.map { it.co2KgPerYear }.average().takeUnless { it.isNaN() }
                ?: 0.0

            return DonationBreakdown(
                treeCount = safeTreeCount,
                totalAmount = total,
                treePlantingShare = total - platformFee,
                platformFeeShare = platformFee,
                leafPointsEarned = safeTreeCount * campaign.pointsPerTree,
                co2ImpactKgPerYear = (safeTreeCount * co2PerTreeKgPerYear).roundToLong()
            )
        }
    }
}