package com.vp.treelivesmatter.ui.Screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import java.util.Locale

private val ForestGreen = Color(0xFF086044)
private val DeepGreen = Color(0xFF064B38)
private val TextGreen = Color(0xFF203C32)
private val LightGreen = Color(0xFFEDF2EC)
private val LimeGreen = Color(0xFFA8D94F)
private val PageBackground = Color(0xFFF8FAF4)
private val MutedText = Color(0xFF7A827D)
private val ProgressTrack = Color(0xFFDCE5DB)
private val DeleteRed = Color(0xFFC90000)

enum class CampaignStatus { ONGOING, COMPLETED }
private enum class CampaignTab { ONGOING, COMPLETED }

/**
 * A mobile-first campaign dashboard based on the supplied references.
 *
 * Replace the sample campaign list and callback handlers with your API/database logic.
 * The screen uses Coil for the remote campaign/profile images.
 *
 * Dependencies (add these if your project does not already include them):
 * implementation("androidx.compose.material:material-icons-extended")
 * implementation("io.coil-kt:coil-compose:2.7.0")
 * Also add android.permission.INTERNET to AndroidManifest.xml for remote images.
 * Change the package declaration above to match your application package.
 */
@Composable
fun CampaignDashboardScreen(
    modifier: Modifier = Modifier,
    userName: String = "Christhoff",
    userAvatarUrl: String = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=160&q=85",
    canManageCampaigns: Boolean = true,
    onSupportCampaign: ((Campaign) -> Unit)? = null,
    onRewardsClick: (() -> Unit)? = null,
) {
    var selectedTab by remember { mutableStateOf(CampaignTab.ONGOING) }
    var managingCampaigns by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf("All Regions") }
    var selectedCategory by remember { mutableStateOf("All Categories") }
    var selectedSort by remember { mutableStateOf("Nearly Funded") }

    var campaigns by remember { mutableStateOf(sampleCampaigns()) }
    var editingCampaign by remember { mutableStateOf<Campaign?>(null) }
    var showCampaignEditor by remember { mutableStateOf(false) }
    var campaignToDelete by remember { mutableStateOf<Campaign?>(null) }
    var campaignToSupport by remember { mutableStateOf<Campaign?>(null) }
    var showRewardsDialog by remember { mutableStateOf(false) }
    var showInfoDialog by remember { mutableStateOf(false) }

    val visibleCampaigns = remember(
        campaigns,
        searchQuery,
        selectedRegion,
        selectedCategory,
        selectedSort,
        selectedTab,
        managingCampaigns,
    ) {
        campaigns.asSequence()
            .filter { managingCampaigns || it.status == selectedTab.toStatus() }
            .filter { selectedRegion == "All Regions" || it.region == selectedRegion }
            .filter { selectedCategory == "All Categories" || it.category == selectedCategory }
            .filter {
                searchQuery.isBlank() || listOf(
                    it.title, it.sponsor, it.location, it.region, it.category
                ).any { field -> field.contains(searchQuery, ignoreCase = true) }
            }
            .let { sequence ->
                when (selectedSort) {
                    "Newest" -> sequence.sortedByDescending { it.createdOrder }
                    "Most Needed" -> sequence.sortedByDescending { it.goal - it.treesPlanted }
                    else -> sequence.sortedByDescending { it.progress }
                }
            }
            .toList()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
        if (managingCampaigns) {
            ManageCampaignsHeader(
                onBack = { managingCampaigns = false },
                onAddCampaign = {
                    editingCampaign = null
                    showCampaignEditor = true
                },
            )
        } else {
            DashboardHeader(
                userName = userName,
                userAvatarUrl = userAvatarUrl,
                canManageCampaigns = canManageCampaigns,
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onManageCampaigns = { managingCampaigns = true },
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp)
                .padding(bottom = 28.dp)
        ) {
            if (!managingCampaigns) {
                ImpactSummaryCard(
                    onRewardsClick = {
                        if (onRewardsClick != null) onRewardsClick()
                        else showRewardsDialog = true
                    },
                    modifier = Modifier.padding(top = 18.dp, bottom = 14.dp),
                )
            } else {
                Spacer(Modifier.height(16.dp))
            }

            CampaignListToolbar(
                searchQuery = searchQuery,
                onSearchChange = { searchQuery = it },
            )

            Spacer(Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                Text(
                    text = "Filters",
                    color = ForestGreen,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.width(91.dp),
                )
                FilterMenuButton(
                    label = "Region",
                    selectedValue = selectedRegion,
                    options = listOf("All Regions", "Sumatra", "Java", "Kalimantan", "Sulawesi", "Papua"),
                    onOptionSelected = { selectedRegion = it },
                    modifier = Modifier.weight(1f),
                )
                FilterMenuButton(
                    label = "Category",
                    selectedValue = selectedCategory,
                    options = listOf("All Categories", "Coastal", "Urban", "Forest"),
                    onOptionSelected = { selectedCategory = it },
                    modifier = Modifier.weight(1f),
                )
                FilterMenuButton(
                    label = "Sort By",
                    selectedValue = selectedSort,
                    options = listOf("Nearly Funded", "Newest", "Most Needed"),
                    onOptionSelected = { selectedSort = it },
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "Filter information",
                    tint = MutedText,
                    modifier = Modifier
                        .size(18.dp)
                        .clickable { showInfoDialog = true },
                )
            }

            Spacer(Modifier.height(16.dp))

            if (visibleCampaigns.isEmpty()) {
                EmptyCampaignState(managingCampaigns)
            } else {
                visibleCampaigns.forEach { campaign ->
                    CampaignCard(
                        campaign = campaign,
                        managing = managingCampaigns,
                        onSupport = {
                            if (onSupportCampaign != null) onSupportCampaign(campaign)
                            else campaignToSupport = campaign
                        },
                        onEdit = {
                            editingCampaign = campaign
                            showCampaignEditor = true
                        },
                        onDelete = { campaignToDelete = campaign },
                        modifier = Modifier.padding(bottom = 12.dp),
                    )
                }
            }
        }
    }

    if (showCampaignEditor) {
        CampaignEditorDialog(
            existingCampaign = editingCampaign,
            onDismiss = { showCampaignEditor = false },
            onSave = { edited ->
                campaigns = if (editingCampaign == null) {
                    campaigns + edited.copy(id = (campaigns.maxOfOrNull { it.id } ?: 0) + 1)
                } else {
                    campaigns.map { if (it.id == edited.id) edited else it }
                }
                showCampaignEditor = false
            },
        )
    }

    campaignToDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { campaignToDelete = null },
            title = { Text("Delete campaign?", color = TextGreen, fontWeight = FontWeight.Bold) },
            text = { Text("\"${target.title}\" will be removed from this list.") },
            confirmButton = {
                TextButton(onClick = {
                    campaigns = campaigns.filterNot { it.id == target.id }
                    campaignToDelete = null
                }) {
                    Text("Delete", color = DeleteRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { campaignToDelete = null }) { Text("Cancel", color = TextGreen) }
            },
        )
    }

    campaignToSupport?.let { target ->
        AlertDialog(
            onDismissRequest = { campaignToSupport = null },
            title = { Text("Support this campaign", color = TextGreen, fontWeight = FontWeight.Bold) },
            text = { Text("You selected ${target.title}. Connect this action to your donation or checkout flow.") },
            confirmButton = {
                TextButton(onClick = { campaignToSupport = null }) { Text("Got it", color = ForestGreen) }
            },
        )
    }

    if (showRewardsDialog) {
        AlertDialog(
            onDismissRequest = { showRewardsDialog = false },
            title = { Text("Your rewards", color = TextGreen, fontWeight = FontWeight.Bold) },
            text = { Text("Keep supporting environmental campaigns to earn leaf points and unlock rewards.") },
            confirmButton = {
                TextButton(onClick = { showRewardsDialog = false }) { Text("Close", color = ForestGreen) }
            },
        )
    }

    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = { Text("Campaign filters", color = TextGreen, fontWeight = FontWeight.Bold) },
            text = { Text("Filter campaigns by region or environmental category, search by name, and change the sort order.") },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) { Text("Understood", color = ForestGreen) }
            },
        )
    }
}

@Composable
private fun DashboardHeader(
    userName: String,
    userAvatarUrl: String,
    canManageCampaigns: Boolean,
    selectedTab: CampaignTab,
    onTabSelected: (CampaignTab) -> Unit,
    onManageCampaigns: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 28.dp)
            .padding(top = 32.dp, bottom = 20.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Good morning,", color = MutedText, fontSize = 12.sp)
                Text(
                    userName,
                    color = TextGreen,
                    fontSize = 20.sp,
                    lineHeight = 23.sp,
                    fontWeight = FontWeight.ExtraBold,
                )
            }

            if (canManageCampaigns) {
                Surface(
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .height(42.dp)
                        .clickable(onClick = onManageCampaigns),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFD8F0B1),
                    border = BorderStroke(1.dp, ForestGreen),
                ) {
                    Box(Modifier.padding(horizontal = 10.dp), contentAlignment = Alignment.Center) {
                        Text("Manage Campaigns", color = ForestGreen, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }

            AsyncImage(
                model = userAvatarUrl,
                contentDescription = "Profile photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .border(2.dp, LimeGreen, RoundedCornerShape(13.dp)),
            )
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            DashboardTab(
                label = "Ongoing",
                selected = selectedTab == CampaignTab.ONGOING,
                onClick = { onTabSelected(CampaignTab.ONGOING) },
                modifier = Modifier.weight(1f),
            )
            DashboardTab(
                label = "Completed",
                selected = selectedTab == CampaignTab.COMPLETED,
                onClick = { onTabSelected(CampaignTab.COMPLETED) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun DashboardTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .height(49.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(15.dp),
        color = if (selected) ForestGreen else LightGreen,
        border = if (selected) null else BorderStroke(1.dp, Color(0xFFD9E1D9)),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                label,
                color = if (selected) Color.White else ForestGreen,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
private fun ManageCampaignsHeader(
    onBack: () -> Unit,
    onAddCampaign: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 14.dp)
            .padding(top = 28.dp, bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            Icons.AutoMirrored.Outlined.ArrowBack,
            contentDescription = "Back",
            tint = TextGreen,
            modifier = Modifier
                .size(22.dp)
                .clickable(onClick = onBack),
        )
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("Manage Campaigns", color = TextGreen, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            Text("Add, edit, or delete campaigns.", color = MutedText, fontSize = 12.sp)
        }
        Surface(
            modifier = Modifier
                .height(43.dp)
                .clickable(onClick = onAddCampaign),
            shape = RoundedCornerShape(12.dp),
            color = LimeGreen,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text("Add a campaign", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.Outlined.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun ImpactSummaryCard(
    onRewardsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(152.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Brush.horizontalGradient(listOf(Color(0xFF087B53), DeepGreen))),
    ) {
        AsyncImage(
            model = "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=600&q=80",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .width(145.dp)
                .fillMaxHeight()
                .graphicsLayer { alpha = 0.22f },
        )

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Your impact is growing!", color = Color(0xFFEAF4ED), fontSize = 12.sp)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ImpactStat(Icons.Outlined.Eco, "0", "Trees Donated", Modifier.weight(1f))
                    ImpactStat(Icons.Filled.CheckCircle, "0", "Trees Planted", Modifier.weight(1f))
                }
                Spacer(Modifier.height(9.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ImpactStat(Icons.Outlined.Cloud, "0 kg", "CO₂ Impact", Modifier.weight(1f))
                    ImpactStat(Icons.Outlined.Spa, "0", "Leaf Points", Modifier.weight(1f))
                }
            }

            Column(
                modifier = Modifier.width(104.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    color = Color(0xCC063D2D),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text("You can redeem", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(5.dp))
                        Text(
                            "none yet! please donate some trees to start earning.",
                            color = Color(0xFFB7C9BE),
                            fontSize = 6.sp,
                            lineHeight = 8.sp,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                        .clickable(onClick = onRewardsClick),
                    color = Color(0xFF07533B),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, LimeGreen),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Text("Rewards", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ImpactStat(
    icon: ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = LimeGreen, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(value, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
        }
        Text(label, color = Color(0xFFBDCEC4), fontSize = 9.sp, maxLines = 1)
    }
}

@Composable
private fun CampaignListToolbar(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            "Campaign List",
            color = TextGreen,
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 1,
        )
        Row(
            modifier = Modifier
                .weight(1f)
                .height(29.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, Color(0xFFD3D9D3), CircleShape)
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.weight(1f)) {
                if (searchQuery.isEmpty()) {
                    Text("search", color = MutedText, fontSize = 11.sp)
                }
                BasicTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    singleLine = true,
                    textStyle = TextStyle(color = TextGreen, fontSize = 11.sp),
                    cursorBrush = SolidColor(ForestGreen),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Icon(Icons.Outlined.Search, contentDescription = "Search", tint = TextGreen, modifier = Modifier.size(14.dp))
        }
    }
}

@Composable
private fun FilterMenuButton(
    label: String,
    selectedValue: String,
    options: List<String>,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(26.dp)
                .clickable { expanded = true },
            shape = RoundedCornerShape(6.dp),
            color = LightGreen,
            border = BorderStroke(1.dp, Color(0xFFDDE4DC)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    label,
                    color = Color(0xFF626B65),
                    fontSize = 10.sp,
                    maxLines = 1,
                )
                Icon(Icons.Outlined.ArrowDropDown, contentDescription = null, tint = MutedText, modifier = Modifier.size(15.dp))
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White),
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            option,
                            fontSize = 11.sp,
                            color = if (selectedValue == option) ForestGreen else TextGreen,
                            fontWeight = if (selectedValue == option) FontWeight.Bold else FontWeight.Normal,
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
private fun CampaignCard(
    campaign: Campaign,
    managing: Boolean,
    onSupport: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp),
            ) {
                AsyncImage(
                    model = campaign.imageUrl,
                    contentDescription = campaign.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                if (campaign.category == "Forest") {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0x442B1608), Color(0x33E36E20), Color.Transparent)
                                )
                            ),
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 13.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFF7F8F4),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Filled.Check, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(12.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(campaign.sponsor, color = ForestGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Surface(
                        shape = CircleShape,
                        color = if (campaign.category == "Coastal") Color(0xFF176B7C) else ForestGreen,
                    ) {
                        Text(
                            campaign.category,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                Text(
                    campaign.title,
                    color = TextGreen,
                    fontSize = 14.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.LocationOn, contentDescription = null, tint = MutedText, modifier = Modifier.size(13.dp))
                    Spacer(Modifier.width(2.dp))
                    Text(
                        buildAnnotatedString {
                            append(campaign.location)
                            append("  •  ")
                            withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(campaign.species) }
                        },
                        color = MutedText,
                        fontSize = 10.sp,
                        maxLines = 1,
                    )
                }
                Spacer(Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(CircleShape)
                        .background(ProgressTrack),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(campaign.progress.coerceIn(0f, 1f))
                            .fillMaxHeight()
                            .clip(CircleShape)
                            .background(Brush.horizontalGradient(listOf(Color(0xFF12875A), LimeGreen))),
                    )
                }
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "${campaign.treesPlanted.prettyNumber()} / ${campaign.goal.prettyNumber()} trees",
                        color = MutedText,
                        fontSize = 10.sp,
                    )
                    Text(
                        "${(campaign.progress * 100).toInt()}% funded",
                        color = ForestGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Spacer(Modifier.height(10.dp))

                if (managing) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ActionButton(
                            label = "Edit Campaign",
                            background = ForestGreen,
                            onClick = onEdit,
                            modifier = Modifier.weight(1f),
                        )
                        ActionButton(
                            label = "Delete Campaign",
                            background = DeleteRed,
                            onClick = onDelete,
                            modifier = Modifier.weight(1f),
                        )
                    }
                } else {
                    ActionButton(
                        label = "Support Campaign",
                        background = ForestGreen,
                        onClick = onSupport,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
private fun ActionButton(
    label: String,
    background: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .height(44.dp)
            .clickable(onClick = onClick),
        color = background,
        shape = RoundedCornerShape(14.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(label, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        }
    }
}

@Composable
private fun EmptyCampaignState(managing: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 42.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(Icons.Outlined.Eco, contentDescription = null, tint = LimeGreen, modifier = Modifier.size(34.dp))
        Spacer(Modifier.height(10.dp))
        Text(
            if (managing) "No campaigns found" else "No campaigns in this tab yet",
            color = TextGreen,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
        )
        Text("Try changing your search or filters.", color = MutedText, fontSize = 11.sp)
    }
}

@Composable
private fun CampaignEditorDialog(
    existingCampaign: Campaign?,
    onDismiss: () -> Unit,
    onSave: (Campaign) -> Unit,
) {
    var title by remember(existingCampaign?.id) { mutableStateOf(existingCampaign?.title.orEmpty()) }
    var sponsor by remember(existingCampaign?.id) { mutableStateOf(existingCampaign?.sponsor ?: "TeamTrees") }
    var location by remember(existingCampaign?.id) { mutableStateOf(existingCampaign?.location ?: "Demak, Central Java") }
    var goalText by remember(existingCampaign?.id) { mutableStateOf((existingCampaign?.goal ?: 4000).toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (existingCampaign == null) "Add a campaign" else "Edit campaign",
                color = TextGreen,
                fontWeight = FontWeight.ExtraBold,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Campaign name") },
                    singleLine = true,
                )
                OutlinedTextField(
                    value = sponsor,
                    onValueChange = { sponsor = it },
                    label = { Text("Organizer") },
                    singleLine = true,
                )
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Location") },
                    singleLine = true,
                )
                OutlinedTextField(
                    value = goalText,
                    onValueChange = { goalText = it.filter(Char::isDigit) },
                    label = { Text("Tree goal") },
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() && (goalText.toIntOrNull() ?: 0) > 0,
                onClick = {
                    val goal = (goalText.toIntOrNull() ?: 4000).coerceAtLeast(1)
                    val base = existingCampaign ?: Campaign(
                        id = 0,
                        title = title,
                        sponsor = sponsor,
                        category = "Forest",
                        region = "Java",
                        location = location,
                        species = "Trembesi (Samanea saman)",
                        treesPlanted = 0,
                        goal = goal,
                        imageUrl = "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=1200&q=85",
                        status = CampaignStatus.ONGOING,
                        createdOrder = System.currentTimeMillis(),
                    )
                    onSave(base.copy(title = title.trim(), sponsor = sponsor.trim(), location = location.trim(), goal = goal))
                },
            ) {
                Text("Save", color = ForestGreen, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = MutedText) }
        },
    )
}

data class Campaign(
    val id: Int,
    val title: String,
    val sponsor: String,
    val category: String,
    val region: String,
    val location: String,
    val species: String,
    val treesPlanted: Int,
    val goal: Int,
    val imageUrl: String,
    val status: CampaignStatus,
    val createdOrder: Long,
) {
    val progress: Float
        get() = if (goal <= 0) 0f else treesPlanted.toFloat() / goal.toFloat()
}

private fun CampaignTab.toStatus(): CampaignStatus = when (this) {
    CampaignTab.ONGOING -> CampaignStatus.ONGOING
    CampaignTab.COMPLETED -> CampaignStatus.COMPLETED
}

private fun Int.prettyNumber(): String = String.format(Locale.US, "%,d", this)

private fun sampleCampaigns(): List<Campaign> = listOf(
    Campaign(
        id = 1,
        title = "Restore the Mangroves of Demak",
        sponsor = "TeamTrees",
        category = "Coastal",
        region = "Java",
        location = "Demak, Central Java",
        species = "Trembesi (Samanea saman)",
        treesPlanted = 2760,
        goal = 4000,
        imageUrl = "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=1200&q=85",
        status = CampaignStatus.ONGOING,
        createdOrder = 3,
    ),
    Campaign(
        id = 2,
        title = "Restore the Kalimantan Forest",
        sponsor = "KSDAE",
        category = "Forest",
        region = "Kalimantan",
        location = "Demak, Central Java",
        species = "Trembesi (Samanea saman)",
        treesPlanted = 2760,
        goal = 4000,
        imageUrl = "https://images.unsplash.com/photo-1448375240586-882707db888b?w=1200&q=85",
        status = CampaignStatus.ONGOING,
        createdOrder = 2,
    ),
    Campaign(
        id = 3,
        title = "Replant the Coastal Greenbelt",
        sponsor = "Green Earth",
        category = "Coastal",
        region = "Sulawesi",
        location = "Makassar, South Sulawesi",
        species = "Mangrove (Rhizophora)",
        treesPlanted = 4000,
        goal = 4000,
        imageUrl = "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=1200&q=85",
        status = CampaignStatus.COMPLETED,
        createdOrder = 1,
    ),
)
