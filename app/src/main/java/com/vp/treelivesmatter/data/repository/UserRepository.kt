package com.vp.treelivesmatter.data.repository

import com.vp.treelivesmatter.model.UserProfile

interface UserRepository {
    suspend fun getProfile(userId: String): UserProfile?
    suspend fun saveProfile(profile: UserProfile)
}
