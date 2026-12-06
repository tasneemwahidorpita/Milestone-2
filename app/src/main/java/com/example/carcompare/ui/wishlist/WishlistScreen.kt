package com.example.carcompare.ui.wishlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carcompare.ui.theme.*
import java.util.Locale

@Composable
fun WishlistScreen(
    viewModel: WishlistViewModel,
    onNavigateToHome: () -> Unit,
    onNavigateToCompare: () -> Unit,
    onNavigateToDetail: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    val savedCars = viewModel.getWishlistCars()
    val selectedIds = uiState.selectedForCompareIds

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF9FAFB)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(bottom = 150.dp) // Space for bottom Launch Bar & Nav Bar
            ) {
                // Top Header (Saved & Tracked)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Saved & Tracked",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkHeader
                    )

                    OutlinedButton(
                        onClick = {},
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "+ New Folder",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkHeader
                        )
                    }
                }

                HorizontalDivider(color = BorderGray, thickness = 1.dp)

                // Sub-Tabs (Wishlist | Price Drops | Shortlists)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Wishlist (${savedCars.size})", "Price Drops (3)", "Shortlists").forEach { tab ->
                            val isSelected = tab.startsWith("Wishlist")
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { },
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) Color(0xFFF3F4F6) else Color.White,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) DarkHeader else BorderGray
                                )
                            ) {
                                Box(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = tab,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = DarkHeader
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = BorderGray, thickness = 1.dp)

                // Sub-Header Toolbar (Saved Vehicles count, Sort, Select All)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "${savedCars.size} Saved Vehicles",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkHeader
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                        ) {
                            Text(
                                text = "Sort: Recent ˅",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextGray,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { viewModel.toggleSelectAll() }
                    ) {
                        Checkbox(
                            checked = selectedIds.size == savedCars.size && savedCars.isNotEmpty(),
                            onCheckedChange = { viewModel.toggleSelectAll() },
                            modifier = Modifier.size(16.dp),
                            colors = CheckboxDefaults.colors(checkedColor = DarkHeader)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Select All",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkHeader
                        )
                    }
                }

                // Saved Vehicle Cards List
                savedCars.forEach { car ->
                    val isChecked = selectedIds.contains(car.id)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 6.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onNavigateToDetail(car.id) },
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                // Selection Checkbox
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { viewModel.toggleSelectForCompare(car.id) },
                                    colors = CheckboxDefaults.colors(checkedColor = DarkHeader),
                                    modifier = Modifier.padding(end = 8.dp)
                                )

                                // Car Image Thumbnail
                                Box(
                                    modifier = Modifier
                                        .size(80.dp, 60.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFF3F4F6)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (car.drawableResId != 0) {
                                        Image(
                                            painter = painterResource(id = car.drawableResId),
                                            contentDescription = car.modelName,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.DirectionsCar,
                                            contentDescription = "Car",
                                            tint = TextGray,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${car.brandName} ${car.modelName} ${car.variantName}",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = DarkHeader,
                                            modifier = Modifier.weight(1f)
                                        )

                                        IconButton(
                                            onClick = { viewModel.removeFromWishlist(car.id) },
                                            modifier = Modifier.size(20.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "Remove",
                                                tint = TextGray,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "Pearl White • 18,500 km • ${car.auctionGrade} • ${car.engineCc}cc",
                                        fontSize = 11.sp,
                                        color = TextGray
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(text = "Best Price", fontSize = 10.sp, color = TextGray)
                                            Text(
                                                text = "৳${String.format(Locale.US, "%,.0f", car.lowestShowroomPriceBdt)}",
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = DarkHeader
                                            )
                                        }

                                        OutlinedButton(
                                            onClick = { onNavigateToDetail(car.id) },
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "View Deals (${car.dealerCount}) →",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = DarkHeader
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Floating Launch Comparison Bar & Persistent Bottom Nav Bar
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            ) {
                // Launch Comparison Bar
                if (selectedIds.isNotEmpty()) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF3F4F6),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "👥 ${selectedIds.size} of ${savedCars.size} selected to compare",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkHeader
                                )

                                Text(
                                    text = "Clear Selection",
                                    fontSize = 11.sp,
                                    color = BlueAccent,
                                    modifier = Modifier.clickable { viewModel.clearSelection() }
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Button(
                                onClick = onNavigateToCompare,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = DarkHeader)
                            ) {
                                Text(
                                    text = "Launch Comparison for ${selectedIds.size} Saved →",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                // Bottom Navigation Bar (Home | Deals | Alerts | Account / Saved)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White,
                    shadowElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        NavItem(icon = Icons.Default.Home, label = "Home", isSelected = false, onClick = onNavigateToHome)
                        NavItem(icon = Icons.Default.LocalOffer, label = "Deals", isSelected = false, onClick = {})
                        NavItem(icon = Icons.Default.Notifications, label = "Alerts", isSelected = false, onClick = {})
                        NavItem(icon = Icons.Default.Person, label = "Account / Saved", isSelected = true, onClick = {})
                    }
                }
            }
        }
    }
}

@Composable
private fun NavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) BlueAccent else TextGray,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) BlueAccent else TextGray
        )
    }
}
