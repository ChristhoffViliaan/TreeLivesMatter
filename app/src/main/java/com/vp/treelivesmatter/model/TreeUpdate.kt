package com.vp.treelivesmatter.model

data class TreeUpdate(
    val id: String,
    val treeId: String,
    val status: TreeStatus,
    val message: String,
    val recordedAtEpochMillis: Long,
    val imageUrl: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null
)
