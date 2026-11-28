package com.vp.treelivesmatter.data.repository

import com.vp.treelivesmatter.model.FundedTree
import com.vp.treelivesmatter.model.TreeUpdate

interface TreeRepository {
    suspend fun getTreesForUser(userId: String): List<FundedTree>
    suspend fun getTreeUpdates(treeId: String): List<TreeUpdate>
}
