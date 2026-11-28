package com.vp.treelivesmatter.data.repository

import com.vp.treelivesmatter.model.Campaign

interface CampaignRepository {
    suspend fun getActiveCampaigns(): List<Campaign>
    suspend fun getCampaignById(campaignId: String): Campaign?
}
