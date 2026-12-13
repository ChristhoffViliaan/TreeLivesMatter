package com.vp.treelivesmatter.ui.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

private val DetailForest = Color(0xFF086044)
private val DetailDark = Color(0xFF203C32)
private val DetailMuted = Color(0xFF7A827D)
private val DetailBackground = Color(0xFFF8FAF4)
private val DetailPale = Color(0xFFEDF3EC)
private val DetailLine = Color(0xFFD9E2D9)
private val DetailLime = Color(0xFFA8D94F)

enum class CampaignDetailTab { ABOUT, SPECIES, TRANSPARENCY, UPDATES }

/**
 * Pass either CampaignDetailSamples.mangrove or CampaignDetailSamples.kalimantan.
 */
@Composable
fun CampaignDetailScreen(
    campaign: CampaignDetailData = CampaignDetailSamples.mangrove,
    onBack: () -> Unit = {},
    onDonate: (CampaignDetailData) -> Unit = {}
) {
    var selectedTab by remember(campaign.id) { mutableStateOf(CampaignDetailTab.ABOUT) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailBackground)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            CampaignHero(campaign = campaign, onBack = onBack)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 29.dp)
            ) {
                Spacer(Modifier.height(17.dp))
                Text(
                    text = campaign.title,
                    color = DetailDark,
                    fontSize = 21.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = DetailMuted,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(Modifier.width(3.dp))
                    Text(
                        text = "${campaign.location} · ${campaign.organizer}",
                        color = DetailMuted,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.height(20.dp))
                ProgressSummary(campaign)
                Spacer(Modifier.height(17.dp))
                MetricCards(campaign)
            }

            Spacer(Modifier.height(20.dp))
            DetailTabs(selectedTab = selectedTab, onSelect = { selectedTab = it })

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 29.dp)
            ) {
                when (selectedTab) {
                    CampaignDetailTab.ABOUT -> AboutContent(campaign)
                    CampaignDetailTab.SPECIES -> SpeciesContent(campaign)
                    CampaignDetailTab.TRANSPARENCY -> TransparencyContent(campaign)
                    CampaignDetailTab.UPDATES -> UpdatesContent(campaign)
                }
            }
            Spacer(Modifier.height(26.dp))
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 5.dp
        ) {
            Button(
                onClick = { onDonate(campaign) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 21.dp, vertical = 15.dp)
                    .height(57.dp),
                shape = RoundedCornerShape(17.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DetailForest)
            ) {
                Text(
                    text = "Donate Trees",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun CampaignHero(campaign: CampaignDetailData, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(242.dp)
    ) {
        AsyncImage(
            model = campaign.heroImageUrl,
            contentDescription = "${campaign.title} campaign image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.22f))
        )
        Surface(
            modifier = Modifier
                .padding(start = 29.dp, top = 54.dp)
                .size(38.dp)
                .clickable(onClick = onBack),
            shape = RoundedCornerShape(12.dp),
            color = Color.Black.copy(alpha = 0.42f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(21.dp)
                )
            }
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 29.dp, bottom = 17.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFFF1F8F2)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("✓", color = DetailForest, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(4.dp))
                    Text(campaign.organizerBadge, color = DetailForest, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            if (campaign.showInstagram) {
                Icon(Icons.Outlined.CameraAlt, contentDescription = "Instagram", tint = Color.White, modifier = Modifier.size(25.dp))
            }
            if (campaign.showWebsite) {
                Icon(Icons.Outlined.Public, contentDescription = "Website", tint = Color.White, modifier = Modifier.size(25.dp))
            }
        }
    }
}

@Composable
private fun ProgressSummary(campaign: CampaignDetailData) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(DetailLine)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(campaign.progress.coerceIn(0f, 1f))
                        .height(10.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            androidx.compose.ui.graphics.Brush.horizontalGradient(
                                listOf(Color(0xFF13875D), DetailLime)
                            )
                        )
                )
            }
            Spacer(Modifier.width(8.dp))
            Text("${campaign.progressPercent}%", color = DetailForest, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "${campaign.plantedTrees} / ${campaign.targetTrees} trees",
                color = DetailDark,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.weight(1f))
            Text(
                "${campaign.remainingTrees} trees remaining",
                color = DetailMuted,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun MetricCards(campaign: CampaignDetailData) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        campaign.metrics.forEach { metric ->
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 13.dp, horizontal = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(metric.value, color = DetailDark, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(3.dp))
                    Text(metric.label, color = DetailMuted, fontSize = 10.sp, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
private fun DetailTabs(
    selectedTab: CampaignDetailTab,
    onSelect: (CampaignDetailTab) -> Unit
) {
    val tabs = listOf(
        CampaignDetailTab.ABOUT to "About",
        CampaignDetailTab.SPECIES to "Species",
        CampaignDetailTab.TRANSPARENCY to "Transparency",
        CampaignDetailTab.UPDATES to "Updates"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        tabs.forEach { (tab, label) ->
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onSelect(tab) },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    label,
                    color = if (selectedTab == tab) DetailForest else DetailMuted,
                    fontSize = 12.sp,
                    fontWeight = if (selectedTab == tab) FontWeight.Bold else FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 13.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.82f)
                        .height(if (selectedTab == tab) 2.dp else 1.dp)
                        .background(if (selectedTab == tab) DetailForest else DetailLine)
                )
            }
        }
    }
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun AboutContent(campaign: CampaignDetailData) {
    Column(modifier = Modifier.padding(top = 12.dp)) {
        campaign.aboutParagraphs.forEachIndexed { index, paragraph ->
            Text(
                paragraph,
                color = DetailMuted,
                fontSize = 14.sp,
                lineHeight = 24.sp,
                textAlign = TextAlign.Justify
            )
            if (index != campaign.aboutParagraphs.lastIndex) Spacer(Modifier.height(14.dp))
        }
    }
}

@Composable
private fun SpeciesContent(campaign: CampaignDetailData) {
    Column(modifier = Modifier.padding(top = 13.dp)) {
        campaign.species.forEach { species ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(species.name, color = DetailDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(2.dp))
                            Text(species.scientificName, color = DetailMuted, fontSize = 12.sp, fontStyle = FontStyle.Italic)
                        }
                        Surface(shape = RoundedCornerShape(8.dp), color = Color(0xFFEAF5EF)) {
                            Text(
                                "Selected",
                                color = DetailForest,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        species.tags.forEach { tag ->
                            Surface(shape = RoundedCornerShape(50), color = DetailPale) {
                                Text(tag, color = DetailMuted, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(species.description, color = DetailMuted, fontSize = 12.sp, lineHeight = 18.sp)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun TransparencyContent(campaign: CampaignDetailData) {
    Column(
        modifier = Modifier.padding(top = 13.dp),
        verticalArrangement = Arrangement.spacedBy(11.dp)
    ) {
        campaign.transparencyRows.forEach { row ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                color = Color.White,
                shadowElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(row.label, color = DetailDark, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                    if (row.verified) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Verified, contentDescription = null, tint = Color(0xFF238B65), modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(3.dp))
                            Text(row.value, color = Color(0xFF238B65), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Text(row.value, color = DetailForest, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End)
                    }
                }
            }
        }
    }
}

@Composable
private fun UpdatesContent(campaign: CampaignDetailData) {
    Column(modifier = Modifier.padding(top = 14.dp)) {
        campaign.updates.forEachIndexed { index, update ->
            Row {
                Column(
                    modifier = Modifier.width(19.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(if (update.highlight) DetailLime else DetailLine)
                    )
                    if (index != campaign.updates.lastIndex) {
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(if (update.imageUrl != null) 165.dp else 105.dp)
                                .background(DetailLine)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f).padding(start = 2.dp, bottom = 13.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(update.date, color = DetailMuted, fontSize = 11.sp)
                        if (update.upcoming) {
                            Spacer(Modifier.width(10.dp))
                            Text("UPCOMING", color = DetailMuted.copy(alpha = 0.7f), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(7.dp))
                    Text(update.title, color = DetailDark, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(update.description, color = DetailMuted, fontSize = 12.sp, lineHeight = 18.sp)
                    update.imageUrl?.let { url ->
                        Spacer(Modifier.height(9.dp))
                        AsyncImage(
                            model = url,
                            contentDescription = "Campaign field update",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(101.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}

data class CampaignDetailMetric(val value: String, val label: String)
data class CampaignSpecies(
    val name: String,
    val scientificName: String,
    val tags: List<String>,
    val description: String
)
data class CampaignTransparencyRow(val label: String, val value: String, val verified: Boolean = false)
data class CampaignUpdate(
    val date: String,
    val title: String,
    val description: String,
    val imageUrl: String? = null,
    val highlight: Boolean = false,
    val upcoming: Boolean = false
)

data class CampaignDetailData(
    val id: String,
    val title: String,
    val location: String,
    val organizer: String,
    val organizerBadge: String,
    val heroImageUrl: String,
    val plantedTrees: String,
    val targetTrees: String,
    val remainingTrees: String,
    val progress: Float,
    val progressPercent: Int,
    val metrics: List<CampaignDetailMetric>,
    val aboutParagraphs: List<String>,
    val species: List<CampaignSpecies>,
    val transparencyRows: List<CampaignTransparencyRow>,
    val updates: List<CampaignUpdate>,
    val showInstagram: Boolean = true,
    val showWebsite: Boolean = false
)

/** Sample data reproducing the two distinct campaigns shown in the references. */
object CampaignDetailSamples {
    private const val MANGROVE_IMAGE =
        "https://images.unsplash.com/photo-1518837695005-2083093ee35b?w=1200"
    private const val FOREST_IMAGE =
        "https://images.unsplash.com/photo-1448375240586-882707db888b?w=1200"

    val mangrove = CampaignDetailData(
        id = "demak-mangrove",
        title = "Restore the Mangroves of Demak",
        location = "Demak, Central Java",
        organizer = "TeamTrees Company",
        organizerBadge = "TeamTrees",
        heroImageUrl = MANGROVE_IMAGE,
        plantedTrees = "2,760",
        targetTrees = "4,000",
        remainingTrees = "1,240",
        progress = 0.69f,
        progressPercent = 69,
        metrics = listOf(
            CampaignDetailMetric("2,760", "Trees Planted"),
            CampaignDetailMetric("512", "Donors"),
            CampaignDetailMetric("138 t", "CO₂ Est.")
        ),
        aboutParagraphs = listOf(
            "Restore degraded mangrove ecosystems along the coast of Demak to support coastal resilience, biodiversity, and local communities.",
            "Coastal erosion has severely impacted Demak's shoreline over the past two decades. Mangrove forests act as natural barriers, protecting communities, stabilizing sediment, and providing critical habitat. Every tree planted is assigned a unique TreeLivesMatter's ID and tracked through regular field updates."
        ),
        species = listOf(
            CampaignSpecies(
                "Trembesi",
                "Samanea saman",
                listOf("CO₂ 28.5 t CO₂/yr", "↑ 2–3 m/yr"),
                "Fast-growing canopy tree used in coastal buffer zones to stabilise land behind the mangrove fringe and boost carbon absorption."
            )
        ),
        transparencyRows = listOf(
            CampaignTransparencyRow("Land Verified", "Verified", true),
            CampaignTransparencyRow("Organizer Verified", "Verified", true),
            CampaignTransparencyRow("Target Trees", "4,000 trees"),
            CampaignTransparencyRow("Funds Collected", "Rp 27,600,000"),
            CampaignTransparencyRow("Trees Planted", "2,760 trees"),
            CampaignTransparencyRow("Last Field Update", "14 August 2026")
        ),
        updates = listOf(
            CampaignUpdate(
                "14 Aug 2026",
                "2nd planting batch completed",
                "560 Bakau seedlings planted in the northern coastal zone. GPS tags attached to all trees.",
                "https://images.unsplash.com/photo-1448375240586-882707db888b?w=1000",
                highlight = true
            ),
            CampaignUpdate(
                "1 Aug 2026",
                "Monthly monitoring report",
                "Average height 38 cm. Root systems developing well. Water clarity in planting zone improved."
            ),
            CampaignUpdate(
                "10 Jul 2026",
                "Campaign milestone: 2,000 trees",
                "Halfway milestone reached. Local fishing community participated in a symbolic planting ceremony."
            ),
            CampaignUpdate(
                "1 Jun 2026",
                "Campaign launched",
                "First 1,200 Bakau seedlings planted. Planting site prepared and verified by the TreeLivesMatter field team."
            )
        ),
        showWebsite = true
    )

    val kalimantan = CampaignDetailData(
        id = "kalimantan-forest",
        title = "Restore the Kalimantan Forest",
        location = "Kalimantan, Indonesia",
        organizer = "Konservasi SDA & Ekosistem",
        organizerBadge = "KSDAE",
        heroImageUrl = FOREST_IMAGE,
        plantedTrees = "620",
        targetTrees = "5,000",
        remainingTrees = "4,380",
        progress = 0.12f,
        progressPercent = 12,
        metrics = listOf(
            CampaignDetailMetric("620", "Trees Planted"),
            CampaignDetailMetric("5,000", "Target"),
            CampaignDetailMetric("12%", "Funded")
        ),
        aboutParagraphs = listOf(
            "Kalimantan lowland restoration through native species planting to support ecosystem recovery, biodiversity, and long-term forest resilience.",
            "This campaign restores degraded forest areas in Kalimantan's lowlands through a combination of Trembesi and Sukun planting. Trembesi provides rapid canopy formation and high CO₂ absorption, while Sukun contributes shade cover and ecological diversity. The campaign runs from September 2026 to August 2027."
        ),
        species = listOf(
            CampaignSpecies(
                "Sukun",
                "Artocarpus altilis",
                listOf("CO₂ 9.1 t CO₂/yr", "↑ 1–2 m/yr"),
                "Native breadfruit tree with ecological value; supports local biodiversity and provides shade cover in restored forest zones."
            )
        ),
        transparencyRows = listOf(
            CampaignTransparencyRow("Land Verified", "Verified", true),
            CampaignTransparencyRow("Organizer Verified", "Verified", true),
            CampaignTransparencyRow("Target Trees", "5,000 trees"),
            CampaignTransparencyRow("Campaign Duration", "Sep 2026 – Aug 2027"),
            CampaignTransparencyRow("Submitted", "18 August 2026"),
            CampaignTransparencyRow("Approved", "21 August 2026")
        ),
        updates = listOf(
            CampaignUpdate(
                "Aug 2027",
                "Campaign duration ends",
                "Target: full tree establishment across the designated Kalimantan lowland restoration zone.",
                upcoming = true
            ),
            CampaignUpdate(
                "Sep 2026",
                "Campaign begins",
                "First planting batches commence in the designated Kalimantan lowland restoration zone.",
                upcoming = true
            ),
            CampaignUpdate(
                "21 Aug 2026",
                "Campaign Approved",
                "TreeLivesMatter verification complete. The campaign is now live and accepting donations.",
                highlight = true
            ),
            CampaignUpdate(
                "18 Aug 2026",
                "Campaign Submitted",
                "Application submitted by Yayasan Kalimantan Hijau for TreeLivesMatter verification and review."
            )
        ),
        showWebsite = false
    )
}
