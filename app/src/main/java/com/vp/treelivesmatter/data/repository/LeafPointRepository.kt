package com.vp.treelivesmatter.data.repository

import com.vp.treelivesmatter.model.LeafPointTransaction

interface LeafPointRepository {
    suspend fun getTransactionsForUser(userId: String): List<LeafPointTransaction>
    suspend fun getBalanceForUser(userId: String): Int
}
