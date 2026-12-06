package com.example.carcompare.ui.compare

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carcompare.data.model.CarVariantItem
import com.example.carcompare.data.repository.CarRepository
import com.example.carcompare.ui.theme.*
import java.util.Locale

@Composable
fun CompareScreen(
    viewModel: CompareViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    val cars = uiState.selectedCars.take(2) // STRICTLY 2 CARS
    var swapIndex by remember { mutableStateOf<Int?>(null) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF9FAFB)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Bar Navigation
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
                    text = "Compare Cars (2 Cars)",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkHeader
                )

                // Diff Only Toggle Switch
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { viewModel.toggleDiffOnly() },
                    shape = RoundedCornerShape(16.dp),
                    color = if (uiState.isDiffOnly) Color(0xFFEFF6FF) else Color(0xFFF3F4F6),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (uiState.isDiffOnly) BlueAccent else BorderGray
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = uiState.isDiffOnly,
                            onCheckedChange = { viewModel.toggleDiffOnly() },
                            modifier = Modifier.size(16.dp),
                            colors = CheckboxDefaults.colors(checkedColor = BlueAccent)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Diff Only",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (uiState.isDiffOnly) BlueAccent else DarkHeader
                        )
                    }
                }
            }

            HorizontalDivider(color = BorderGray, thickness = 1.dp)

            // Scrollable Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(16.dp)
            ) {
                // Vehicle Header Cards with REAL CAR PHOTOS (STRICTLY 2 CARS SIDE-BY-SIDE)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    cars.forEachIndexed { index, car ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White)
                                .border(1.dp, BorderGray, RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(90.dp)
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
                                        modifier = Modifier.size(36.dp)
                                    )
                                }

                                Surface(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(4.dp)
                                        .clickable { swapIndex = index },
                                    shape = RoundedCornerShape(10.dp),
                                    color = DarkHeader
                                ) {
                                    Text(
                                        text = "Swap ⇄",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "${car.brandName} ${car.modelName} ${car.variantName}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkHeader,
                                maxLines = 2
                            )
                            Text(
                                text = "${car.year} • ${car.fuelType}",
                                fontSize = 11.sp,
                                color = TextGray
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "৳${String.format(Locale.US, "%.1f", car.lowestShowroomPriceBdt / 100000.0)}L",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = BlueAccent
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Comparison Matrix Sections
                val allFeatureKeys = listOf(
                    "Panoramic Sunroof", "Glass Roof", "360 Degree Camera", "ADAS Safety Sense",
                    "Leather Upholstery", "Power Tailgate", "Wireless Charger", "Apple CarPlay / Android Auto",
                    "Dual-Zone Climate Control", "LED Projector Headlights", "Alloy Wheels"
                )

                // 1. Pricing & Availability Section
                SpecSectionHeader("Pricing & Availability")
                CompareSpecRow(
                    label = "Lowest Price",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { "৳${String.format(Locale.US, "%.1f", it.lowestShowroomPriceBdt / 100000.0)} Lakh" }
                )
                CompareSpecRow(
                    label = "Showroom Units",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { "${it.dealerCount} Showroom Units" }
                )

                // 2. Powertrain & Economy Section
                SpecSectionHeader("Powertrain & Economy")
                CompareSpecRow(
                    label = "Displacement",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { if (it.engineCc > 0) "${it.engineCc} cc" else "Electric (0 cc)" }
                )
                CompareSpecRow(
                    label = "Power Output",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { "${it.horsepowerPs.toInt()} PS ${it.fuelType}" }
                )
                CompareSpecRow(
                    label = "Fuel Economy (Mileage)",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { if (it.mileageKmpl > 0) "${it.mileageKmpl} km/L" else "420 km EV Range" }
                )

                // 3. Dimensions & Utility Section
                SpecSectionHeader("Dimensions & Utility")
                CompareSpecRow(
                    label = "Boot Space",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { "${it.bootSpaceL} Liters" }
                )
                CompareSpecRow(
                    label = "Ground Clearance",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { "${it.groundClearanceMm} mm" }
                )

                // 4. Safety & Features Section
                SpecSectionHeader("Safety & Features")
                CompareSpecRow(
                    label = "Airbags Count",
                    cars = cars,
                    isDiffOnly = uiState.isDiffOnly,
                    getValue = { "${it.airbagsCount} Airbags" }
                )

                // Render Feature Rows with ✅ / ❌ Logic
                allFeatureKeys.forEach { featureKey ->
                    val featureValues = cars.map { it.features[featureKey] }
                    val isIdentical = featureValues.distinct().size == 1

                    if (!uiState.isDiffOnly || !isIdentical) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = featureKey,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextGray
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    cars.forEach { car ->
                                        val hasFeature = car.features.containsKey(featureKey)
                                        val featureVal = car.features[featureKey] ?: "Not Available"

                                        Row(
                                            modifier = Modifier.weight(1f),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            if (hasFeature) {
                                                Text(text = "✅ ", fontSize = 12.sp)
                                                Text(
                                                    text = featureVal,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = TagGreenText
                                                )
                                            } else {
                                                Text(text = "❌ ", fontSize = 12.sp)
                                                Text(
                                                    text = "Not Available",
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Normal,
                                                    color = Color(0xFFDC2626)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Expandable Review Text Section (>= 150 Words per Car)
                SpecSectionHeader("Expert Reviews (>150 Words)")
                cars.forEach { car ->
                    val isExpanded = uiState.expandedReviewCarId == car.id
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { viewModel.toggleReviewExpand(car.id) },
                        shape = RoundedCornerShape(10.dp),
                        color = Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "📖 Review: ${car.brandName} ${car.modelName} ${car.variantName}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkHeader
                                )
                                Icon(
                                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Expand",
                                    tint = TextGray
                                )
                            }

                            AnimatedVisibility(visible = isExpanded) {
                                Column(modifier = Modifier.padding(top = 10.dp)) {
                                    HorizontalDivider(color = BorderGray, thickness = 1.dp)
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = car.reviewText,
                                        fontSize = 13.sp,
                                        lineHeight = 20.sp,
                                        color = DarkHeader
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Bottom Deals Buttons (Kept, No-op click)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    cars.forEach { car ->
                        Button(
                            onClick = { /* No-op as requested */ },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = DarkHeader)
                        ) {
                            Text(
                                text = "Show ${car.dealerCount} Deals",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    // SWAP VEHICLE DIALOG
    swapIndex?.let { index ->
        AlertDialog(
            onDismissRequest = { swapIndex = null },
            title = {
                Text(
                    text = "Select Vehicle to Swap Column ${index + 1}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkHeader
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CarRepository.sampleCars.forEach { car ->
                        val isCurrentCar = cars.getOrNull(index)?.id == car.id
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    viewModel.swapCarAt(index, car)
                                    swapIndex = null
                                },
                            shape = RoundedCornerShape(8.dp),
                            color = if (isCurrentCar) Color(0xFFF3F4F6) else Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${car.brandName} ${car.modelName} ${car.variantName}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkHeader
                                    )
                                    Text(
                                        text = "৳${String.format(Locale.US, "%.1f", car.lowestShowroomPriceBdt / 100000.0)}L • ${car.fuelType}",
                                        fontSize = 11.sp,
                                        color = TextGray
                                    )
                                }

                                Text(
                                    text = if (isCurrentCar) "Current" else "Swap →",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BlueAccent
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { swapIndex = null }) {
                    Text(text = "Close", fontSize = 13.sp, color = DarkHeader)
                }
            }
        )
    }
}

@Composable
private fun SpecSectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = DarkHeader,
        modifier = Modifier.padding(top = 12.dp, bottom = 6.dp)
    )
}

@Composable
private fun CompareSpecRow(
    label: String,
    cars: List<CarVariantItem>,
    isDiffOnly: Boolean,
    getValue: (CarVariantItem) -> String
) {
    val values = cars.map { getValue(it) }
    val isIdentical = values.distinct().size == 1

    if (!isDiffOnly || !isIdentical) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 2.dp),
            shape = RoundedCornerShape(8.dp),
            color = Color.White
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextGray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    cars.forEach { car ->
                        Text(
                            text = getValue(car),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkHeader,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}
