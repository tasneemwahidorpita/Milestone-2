package com.example.carcompare.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carcompare.data.model.UserSession
import com.example.carcompare.data.repository.CarRepository
import com.example.carcompare.ui.theme.*
import com.example.carcompare.ui.wishlist.WishlistViewModel

@Composable
fun HomeScreen(
    userSession: UserSession?,
    wishlistViewModel: WishlistViewModel,
    onLogout: () -> Unit,
    onNavigateToCompare: () -> Unit,
    onNavigateToDetail: (Int) -> Unit,
    onNavigateToWishlist: () -> Unit
) {
    val scrollState = rememberScrollState()
    var selectedCategory by remember { mutableStateOf("All") }
    var comparedCarIds by remember { mutableStateOf(setOf(1, 2)) }

    // SHARED GLOBAL WISHLIST STATE FROM WISHLISTVIEWMODEL
    val wishlistUiState by wishlistViewModel.uiState.collectAsState()
    val wishlistCarIds = wishlistUiState.wishlistCarIds

    val allCars = CarRepository.sampleCars
    val filteredCars = remember(selectedCategory) {
        when (selectedCategory) {
            "Reconditioned" -> allCars.filter { it.condition == "RECONDITIONED" }
            "Brand New" -> allCars.filter { it.condition == "BRAND NEW" }
            "Hybrid" -> allCars.filter { it.fuelType == "Hybrid" }
            "< ৳35L" -> allCars.filter { it.lowestShowroomPriceBdt < 3500000.0 }
            else -> allCars
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF9FAFB)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(bottom = 120.dp) // Space for bottom Compare Dock & Nav Bar
            ) {
                // Top Bar (Location & Notifications & Logout)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Location",
                                tint = BlueAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Dhaka, BD",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DarkHeader
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .border(1.dp, BorderGray, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications",
                                tint = DarkHeader,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        TextButton(onClick = onLogout) {
                            Text(text = "Log Out", fontSize = 13.sp, color = BlueAccent)
                        }
                    }
                }

                // Search Bar & Filter
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Search brand, model, or trim...", fontSize = 13.sp, color = TextGray) },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = TextGray)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            unfocusedBorderColor = BorderGray
                        ),
                        singleLine = true
                    )

                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkHeader),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Filter",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Category Filter Chips
                val categories = listOf("All", "Reconditioned", "Brand New", "Hybrid", "< ৳35L")
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { cat ->
                        val isSelected = selectedCategory == cat
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { selectedCategory = cat },
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) DarkHeader else Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) DarkHeader else BorderGray
                            )
                        ) {
                            Text(
                                text = cat,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else DarkHeader,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                // Popular Brands Section with REAL BRAND LOGO PICTURES
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Popular Brands",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkHeader
                    )
                    Text(
                        text = "View all (24)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = BlueAccent
                    )
                }

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(CarRepository.popularBrands) { (brandName, logoRes) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .border(1.dp, BorderGray, CircleShape)
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(id = logoRes),
                                    contentDescription = "$brandName Logo",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = brandName,
                                fontSize = 12.sp,
                                color = TextGray
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Smart Recommendations Section
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SMART RECOMMENDATIONS",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkHeader,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "${filteredCars.size} Cars Available",
                        fontSize = 12.sp,
                        color = TextGray
                    )
                }

                // Car Recommendation Cards List with WISHLIST HEART FEATURE
                filteredCars.forEach { car ->
                    val isCompared = comparedCarIds.contains(car.id)
                    val isSavedInWishlist = wishlistCarIds.contains(car.id)

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onNavigateToDetail(car.id) },
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, DarkHeader)
                                ) {
                                    Text(
                                        text = "★ Most Compared in Dhaka",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkHeader,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = DarkHeader
                                    ) {
                                        Text(
                                            text = car.condition,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(8.dp))

                                    // WISHLIST HEART TOGGLE ICON BUTTON MUTATES WISHLISTVIEWMODEL
                                    IconButton(
                                        onClick = { wishlistViewModel.toggleWishlist(car.id) },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isSavedInWishlist) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                            contentDescription = "Wishlist",
                                            tint = if (isSavedInWishlist) Color(0xFFDC2626) else TextGray,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // REAL CAR PHOTO RENDER
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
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
                                        contentDescription = "Car Photo",
                                        tint = TextGray,
                                        modifier = Modifier.size(48.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "${car.brandName} ${car.modelName} ${car.variantName} (${car.year})",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkHeader
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf("${car.engineCc}cc", car.transmission.take(9), car.fuelType, car.auctionGrade).forEach { tag ->
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = Color(0xFFF3F4F6)
                                    ) {
                                        Text(
                                            text = tag,
                                            fontSize = 11.sp,
                                            color = TextGray,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(text = "Starting from", fontSize = 11.sp, color = TextGray)
                                    Text(
                                        text = "৳${String.format(java.util.Locale.US, "%,.0f", car.lowestShowroomPriceBdt)}",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkHeader
                                    )
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = { onNavigateToDetail(car.id) },
                                        shape = RoundedCornerShape(8.dp),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "${car.dealerCount} Deals",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = DarkHeader
                                        )
                                    }

                                    Button(
                                        onClick = {
                                            comparedCarIds = if (isCompared) {
                                                comparedCarIds - car.id
                                            } else {
                                                if (comparedCarIds.size < 3) comparedCarIds + car.id else comparedCarIds
                                            }
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (isCompared) BlueAccent else Color(0xFFF3F4F6),
                                            contentColor = if (isCompared) Color.White else DarkHeader
                                        ),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = if (isCompared) "✓ Added" else "👥 + Compare",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // REDESIGNED SLEEK BOTTOM COMPARE TRAY & NAVIGATION BAR
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            ) {
                // Floating Compare Tray
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(28.dp),
                    color = DarkHeader,
                    shadowElevation = 10.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f, fill = false)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.CompareArrows,
                                contentDescription = "Compare",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Compare Tray:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = BlueAccent
                            ) {
                                Text(
                                    text = if (comparedCarIds.isNotEmpty()) "Corolla Cross + Vezel" else "Empty",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = onNavigateToCompare,
                            modifier = Modifier.height(34.dp),
                            shape = RoundedCornerShape(17.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = DarkHeader
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                        ) {
                            Text(
                                text = "View (${comparedCarIds.size}/3) →",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                    }
                }

                // Persistent Bottom Navigation Bar (Home | Deals | Alerts | Saved Wishlist)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White,
                    shadowElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HomeNavItem(icon = Icons.Default.Home, label = "Home", isSelected = true, onClick = {})
                        HomeNavItem(icon = Icons.Default.LocalOffer, label = "Deals", isSelected = false, onClick = {})
                        HomeNavItem(icon = Icons.Default.Notifications, label = "Alerts", isSelected = false, onClick = {})
                        HomeNavItem(
                            icon = Icons.Default.Favorite,
                            label = "Saved (${wishlistCarIds.size})",
                            isSelected = false,
                            onClick = onNavigateToWishlist
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeNavItem(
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
