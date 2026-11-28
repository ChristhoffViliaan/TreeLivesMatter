package com.vp.treelivesmatter.model

/** Payment details are kept separately from the donation they settle. */
data class Payment(
    val id: String,
    val donationId: String,
    val amount: Long,
    val method: PaymentMethod,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val providerName: String? = null,
    val providerTransactionId: String? = null,
    val qrCodeUrl: String? = null,
    val createdAtEpochMillis: Long,
    val expiresAtEpochMillis: Long? = null,
    val paidAtEpochMillis: Long? = null
)

enum class PaymentMethod {
    QRIS,
    E_WALLET,
    BANK_TRANSFER,
    CARD,
    OTHER
}

enum class PaymentStatus {
    PENDING,
    PAID,
    FAILED,
    EXPIRED,
    CANCELLED
}
