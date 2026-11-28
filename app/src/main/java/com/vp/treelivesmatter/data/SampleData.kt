package com.vp.treelivesmatter.data

import com.vp.treelivesmatter.model.Campaign
import com.vp.treelivesmatter.model.CampaignCategory
import com.vp.treelivesmatter.model.CampaignStatus
import com.vp.treelivesmatter.model.Organizer
import com.vp.treelivesmatter.model.TreeSpecies
import com.vp.treelivesmatter.model.UserProfile

object SampleData {
    val demoUser = UserProfile(
        id = "demo-user",
        displayName = "Christhoff",
        profileImageUri = null
    )

    val trembesi = TreeSpecies(
        id = "trembesi",
        name = "Trembesi",
        scientificName = "Samanea saman",
        description = "Fast-growing shade tree with rapid canopy formation and high CO₂ absorption.",
        co2KgPerYear = 28_448.0,
        growthMinMetersPerYear = 2.0,
        growthMaxMetersPerYear = 3.0
    )

    val sukun = TreeSpecies(
        id = "sukun",
        name = "Sukun",
        scientificName = "Artocarpus altilis",
        description = "Native breadfruit tree with ecological value; supports local biodiversity and provides shade cover in restored forest zones.",
        co2KgPerYear = 9_100.0,
        growthMinMetersPerYear = 1.0,
        growthMaxMetersPerYear = 2.0
    )

    val teamTrees = Organizer(
        id = "teamtrees",
        name = "TeamTrees",
        isVerified = true,
        instagramUrl = null,
        focusArea = null
    )

    val ksdae = Organizer(
        id = "ksdae",
        name = "KSDAE",
        isVerified = true,
        instagramUrl = "https://www.instagram.com/ksdae",
        focusArea = "Konservasi SDA & Ekosistem"
    )

    val demakMangroveCampaign = Campaign(
        id = "demak-mangroves",
        title = "Restore the Mangroves of Demak",
        description = "Support mangrove restoration in Demak, Central Java.",
        location = "Demak, Central Java",
        category = CampaignCategory.COASTAL,
        imageUrl = null,
        organizer = teamTrees,
        isLandVerified = true,
        species = listOf(trembesi),
        pricePerTree = 15_000L,
        pointsPerTree = 50,
        targetTreeCount = 4_000,
        fundedTreeCount = 2_760,
        plantedTreeCount = 2_760,
        status = CampaignStatus.ACTIVE,
        submittedAtEpochMillis = 1_782_864_000_000L,
        approvedAtEpochMillis = 1_783_209_600_000L,
        startsAtEpochMillis = 1_785_542_400_000L,
        endsAtEpochMillis = 1_816_992_000_000L
    )

    val kalimantanForestCampaign = Campaign(
        id = "kalimantan-forest",
        title = "Restore the Kalimantan Forest",
        description = "Kalimantan lowland restoration through native species planting to support ecosystem recovery, biodiversity, and long-term forest resilience.\n\nThis campaign restores degraded forest areas in Kalimantan's lowlands through a combination of Trembesi and Sukun planting. Trembesi provides rapid canopy formation and high CO₂ absorption, while Sukun contributes shade cover and ecological diversity. The campaign runs from September 2026 to August 2027.",
        location = "Kalimantan, Indonesia",
        category = CampaignCategory.FOREST,
        imageUrl = null,
        organizer = ksdae,
        isLandVerified = true,
        species = listOf(trembesi, sukun),
        pricePerTree = 15_000L,
        pointsPerTree = 50,
        targetTreeCount = 5_000,
        fundedTreeCount = 620,
        plantedTreeCount = 620,
        status = CampaignStatus.ACTIVE,
        submittedAtEpochMillis = 1_787_011_200_000L,
        approvedAtEpochMillis = 1_787_270_400_000L,
        startsAtEpochMillis = 1_788_220_800_000L,
        endsAtEpochMillis = 1_819_670_400_000L
    )

    val campaigns = listOf(demakMangroveCampaign, kalimantanForestCampaign)
}
