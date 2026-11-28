package com.vp.treelivesmatter.model

data class Campaign(
    val id: String,
    val title: String,
    val description: String,
    val location: String,                 // format is "Kalimantan, Indonesia"
    val category: CampaignCategory,       // the tag thing on the top right of the campaign list
    val imageUrl: String?,                // will be replaced later probably
    val organizer: Organizer,             // info on organizers. Can be viewed down below
    val isLandVerified: Boolean,          // "Land Verified" row in the Transparency tab
    val species: List<TreeSpecies>,       // it's a list because a campaign has several
    val pricePerTree: Long,
    val pointsPerTree: Int,
    val targetTreeCount: Int,             // the number under the bar
    val fundedTreeCount: Int,             // also the number under the bar, not the percentage
    val plantedTreeCount: Int,            // "Trees Planted" stat
    val status: CampaignStatus,           // Used to determine the flow of status
    val submittedAtEpochMillis: Long?,    // EpochMillis is a time tracker thing that converts a time into long that is universal outside of timezones
    val approvedAtEpochMillis: Long?,
    val startsAtEpochMillis: Long,        // campaign duration start in the Transparency tab
    val endsAtEpochMillis: Long,          // campaign duration finish in the Transparency tab

    val updates: List<CampaignUpdate> = emptyList()
) {
    val remainingTreeCount: Int           // to prevent the count from becoming negative
        get() = (targetTreeCount - fundedTreeCount).coerceAtLeast(0)

    val fundedPercent: Int                // the percentage number
        get() = if (targetTreeCount == 0) 0
        else (fundedTreeCount * 100 / targetTreeCount).coerceIn(0, 100)
}

data class Organizer(
    val id: String,
    val name: String,                     // the name in the campaign list
    val isVerified: Boolean,
    val instagramUrl: String?,
    val focusArea: String?                // "Konservasi SDA & Ekosistem". the thing next to "Kalimantan, Indonesia" in the details pages
)

data class TreeSpecies(
    val id: String,
    val name: String,
    val scientificName: String,
    val description: String,
    val co2KgPerYear: Double,
    val growthMinMetersPerYear: Double,
    val growthMaxMetersPerYear: Double
)

data class CampaignUpdate(
    val id: String,
    val title: String,
    val description: String,
    val postedAtEpochMillis: Long
)

enum class CampaignCategory { // in the campaign list
    FOREST,
    COASTAL
}

enum class CampaignStatus {
    DRAFT,
    PENDING_REVIEW,   // submitted, not yet approved
    ACTIVE,
    PAUSED,
    COMPLETED,
    REJECTED
}