package com.example.carcompare.ui.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.example.carcompare.R
import com.example.carcompare.data.repository.CarRepository
import com.example.carcompare.ui.theme.*
import java.util.Locale

@Composable
fun DetailScreen(
    carId: Int,
    onBackClick: () -> Unit,
    onNavigateToCompareWith: (Int, Int) -> Unit
) {
    val car = CarRepository.getCarById(carId) ?: CarRepository.sampleCars[0]
    val rivalCar = CarRepository.getRivalCarFor(carId)

    val scrollState = rememberScrollState()
    var selectedPhotoTab by remember { mutableStateOf("Exterior") }
    var isComparedByHeader by remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF9FAFB)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(bottom = 90.dp)
            ) {
                // Top Header Navigation
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { onBackClick() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = DarkHeader,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Back",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkHeader
                        )
                    }

                    Text(
                        text = "Car Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkHeader
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Share",
                            tint = TextGray,
                            modifier = Modifier.size(20.dp)
                        )

                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { isComparedByHeader = !isComparedByHeader },
                            shape = RoundedCornerShape(12.dp),
                            color = if (isComparedByHeader) BlueAccent else DarkHeader
                        ) {
                            Text(
                                text = if (isComparedByHeader) "✓ Compared" else "+ Compare",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                HorizontalDivider(color = BorderGray, thickness = 1.dp)

                // Hero Photo Gallery Viewport with REAL CAR PHOTO
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(12.dp))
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
                                modifier = Modifier.size(64.dp)
                            )
                        }

                        // 360 View Badge
                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(12.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = DarkHeader
                        ) {
                            Text(
                                text = "360° View",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Photo Gallery Category Tabs (Exterior, Interior, Rear, Auction Sheet)
                    val photoTabs = listOf("Exterior", "Interior", "Rear", "Auction Sheet")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        photoTabs.forEach { tab ->
                            val isSelected = selectedPhotoTab == tab
                            Text(
                                text = tab,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) BlueAccent else TextGray,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .clickable { selectedPhotoTab = tab }
                                    .padding(vertical = 4.dp, horizontal = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Variant Header & Price Range Card with COMPARE SHOWROOM PRICES BUTTON (NO-OP)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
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
                            Text(
                                text = "${car.brandName} ${car.modelName} ${car.variantName} (${car.year})",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkHeader,
                                modifier = Modifier.weight(1f)
                            )

                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = TagGreenBg
                            ) {
                                Text(
                                    text = car.auctionGrade,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TagGreenText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = "Current Market Range (BD)", fontSize = 12.sp, color = TextGray)
                        Text(
                            text = "৳${String.format(Locale.US, "%.1f", car.lowestShowroomPriceBdt / 100000.0)}L – ৳${String.format(Locale.US, "%.1f", (car.lowestShowroomPriceBdt + 350000.0) / 100000.0)}L",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkHeader
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Compare Showroom Prices Button (Kept, No-op click)
                        Button(
                            onClick = { /* No-op as requested */ },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BlueAccent)
                        ) {
                            Text(
                                text = "Compare ${car.dealerCount} Showroom Prices →",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Safety Rating Card
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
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
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Shield,
                                    contentDescription = "Safety",
                                    tint = TagGreenText,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Safety Rating (JNCAP)",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkHeader
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = TagGreenBg
                            ) {
                                Text(
                                    text = "${car.safetyStars} ★★★★★",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TagGreenText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(text = "Adult Occupant Protection: 96%", fontSize = 12.sp, color = TextGray)
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { 0.96f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = TagGreenText,
                            trackColor = Color(0xFFE5E7EB)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // DYNAMIC POPULAR MATCHUP / RIVAL CARD (DYNAMIC FOR EVERY SINGLE CAR!)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "POPULAR MATCHUP",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextGray,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "vs ${rivalCar.brandName} ${rivalCar.modelName} ${rivalCar.variantName}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkHeader,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = { onNavigateToCompareWith(car.id, rivalCar.id) },
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BlueAccent),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "Compare Rival →",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Key Specifications Snapshot Grid
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SpecSnapshotCard("Displacement", if (car.engineCc > 0) "${car.engineCc} cc" else "0 cc EV", modifier = Modifier.weight(1f))
                    SpecSnapshotCard("Fuel Type", car.fuelType, modifier = Modifier.weight(1f))
                    SpecSnapshotCard("Mileage (WLTC)", if (car.mileageKmpl > 0) "${car.mileageKmpl} km/L" else "420 km EV", modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Single Car Active Features Chart (NO NULL DATA CLUTTER)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "FEATURES & EQUIPMENT (ACTIVE)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkHeader,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        car.features.forEach { (featName, featValue) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(text = "✅ ", fontSize = 13.sp)
                                    Text(
                                        text = featName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = DarkHeader
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = Color(0xFFF3F4F6)
                                ) {
                                    Text(
                                        text = featValue,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = TextGray,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            HorizontalDivider(color = Color(0xFFF3F4F6), thickness = 1.dp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Comprehensive Review Text (>= 150 Words)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "📖 ", fontSize = 16.sp)
                            Text(
                                text = "Comprehensive Review & Driving Impressions",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkHeader
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = car.reviewText,
                            fontSize = 13.sp,
                            lineHeight = 22.sp,
                            color = DarkHeader
                        )
                    }
                }
            }

            // DYNAMIC BOTTOM COMPARE DOCK TRAY (DYNAMIC FOR ACTIVE CAR + ITS TRUE RIVAL!)
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                shape = RoundedCornerShape(28.dp),
                color = DarkHeader,
                shadowElevation = 10.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "👥 Compare Dock (2 Cars Selected)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "✓ ${car.modelName}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = BlueAccent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "• ✓ ${rivalCar.modelName}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TagGreenText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Button(
                        onClick = { onNavigateToCompareWith(car.id, rivalCar.id) },
                        modifier = Modifier.height(38.dp),
                        shape = RoundedCornerShape(19.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BlueAccent,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp)
                    ) {
                        Text(
                            text = "Compare Now (2) →",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SpecSnapshotCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, fontSize = 11.sp, color = TextGray)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkHeader)
        }
    }
}
