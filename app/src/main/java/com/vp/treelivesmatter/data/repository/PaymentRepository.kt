package com.vp.treelivesmatter.data.repository

import com.vp.treelivesmatter.model.Payment

interface PaymentRepository {
    suspend fun getPaymentById(paymentId: String): Payment?
    suspend fun getPaymentForDonation(donationId: String): Payment?
    suspend fun savePayment(payment: Payment)
}
