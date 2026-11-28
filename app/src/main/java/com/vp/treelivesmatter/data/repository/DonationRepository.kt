package com.vp.treelivesmatter.data.repository

import com.vp.treelivesmatter.model.Donation

interface DonationRepository {
    suspend fun createDonation(donation: Donation): Donation
    suspend fun getDonationById(donationId: String): Donation?
    suspend fun getDonationsForUser(userId: String): List<Donation>
}
