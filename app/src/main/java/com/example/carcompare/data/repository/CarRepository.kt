package com.example.carcompare.data.repository

import com.example.carcompare.R
import com.example.carcompare.data.model.CarVariantItem

object CarRepository {

    val popularBrands = listOf(
        Pair("Toyota", R.drawable.ic_logo_toyota),
        Pair("Honda", R.drawable.ic_logo_honda),
        Pair("Nissan", R.drawable.ic_logo_nissan),
        Pair("Mitsubishi", R.drawable.ic_logo_mitsubishi),
        Pair("Hyundai", R.drawable.ic_logo_hyundai)
    )

    val sampleCars = listOf(
        CarVariantItem(
            id = 1,
            brandName = "Toyota",
            modelName = "Corolla Cross",
            variantName = "1.8 Z Hybrid",
            year = 2022,
            bodyType = "Compact SUV",
            fuelType = "Hybrid",
            transmission = "Automatic (e-CVT)",
            engineCc = 1798,
            horsepowerPs = 140.0,
            mileageKmpl = 23.20,
            bootSpaceL = 440,
            groundClearanceMm = 161,
            basePriceBdt = 4450000.0,
            lowestShowroomPriceBdt = 4350000.0,
            dealerCount = 6,
            condition = "RECONDITIONED",
            auctionGrade = "Grade 4.5",
            reviewText = "The 2022 Toyota Corolla Cross 1.8 Z Hybrid stands out as one of the most compelling compact crossovers currently available in the Bangladeshi market. Built on Toyota's TNGA-C platform, it combines elevated SUV stance with smooth hybrid efficiency that excels in Dhaka's congested stop-and-go traffic conditions. Under the hood, the 1798cc Atkinson-cycle petrol engine coupled with an electric motor produces 140 PS, delivering seamless acceleration via an e-CVT automatic gearbox. Real-world fuel efficiency easily reaches between 21.5 km/L to 23.2 km/L in local city-highway testing. The interior is refined, featuring leather seating, a fixed glass panoramic roof, dual-zone climate control, and an intuitive touchscreen supporting Apple CarPlay. Storage utility is generous with a 440-liter boot. Safety is a major highlight, earning 5 stars in JNCAP crash testing backed by 7 airbags and Toyota Safety Sense 2.0.",
            airbagsCount = 7,
            safetyStars = 5.0,
            features = mapOf(
                "Glass Roof" to "Standard",
                "360 Degree Camera" to "Standard",
                "ADAS Safety Sense" to "Toyota Safety Sense 2.0",
                "Leather Upholstery" to "Standard",
                "Power Tailgate" to "Standard",
                "Dual-Zone Climate Control" to "Standard",
                "LED Projector Headlights" to "Standard",
                "Alloy Wheels" to "18-inch Alloy"
            ),
            imageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/2022_Toyota_Corolla_Cross_1.8_Hybrid_Z_(ZSG10).jpg",
            drawableResId = R.drawable.img_corolla_cross,
            brandLogoResId = R.drawable.ic_logo_toyota
        ),
        CarVariantItem(
            id = 2,
            brandName = "Honda",
            modelName = "Vezel",
            variantName = "e:HEV Play Z",
            year = 2021,
            bodyType = "Compact Crossover",
            fuelType = "Hybrid",
            transmission = "Automatic (e-CVT)",
            engineCc = 1498,
            horsepowerPs = 131.0,
            mileageKmpl = 24.00,
            bootSpaceL = 390,
            groundClearanceMm = 170,
            basePriceBdt = 3780000.0,
            lowestShowroomPriceBdt = 3780000.0,
            dealerCount = 8,
            condition = "RECONDITIONED",
            auctionGrade = "Grade 4.5",
            reviewText = "The Honda Vezel e:HEV Play Z (2021) represents the pinnacle of modern Japanese compact crossover design, highly sought after by Bangladeshi buyers seeking style, advanced technology, and low operating costs. Powered by Honda's two-motor e:HEV hybrid powertrain consisting of a 1498cc engine paired with electric drive motors, it delivers 131 PS and 253 Nm of electric torque right from standstill. Mileage performance is outstanding, averaging 24.0 km/L in city driving. The Play Z trim elevates cabin ambiance with a full panoramic glass roof, dual-tone accent upholstery, wireless smartphone charging pad, and Honda's famous Magic Seats that fold flat. Its 170mm ground clearance provides superior confidence over broken roads during Dhaka monsoon seasons. Equipped with Honda Sensing ADAS, lane keep assist, and radar adaptive cruise control, the Vezel e:HEV offers top-notch safety and an engaging driving experience.",
            airbagsCount = 6,
            safetyStars = 5.0,
            features = mapOf(
                "Panoramic Sunroof" to "Panoramic Glass Roof",
                "360 Degree Camera" to "Optional",
                "ADAS Safety Sense" to "Honda Sensing ADAS",
                "Leather Upholstery" to "Dual-Tone Leather",
                "Wireless Charger" to "Standard",
                "Apple CarPlay / Android Auto" to "Standard",
                "Dual-Zone Climate Control" to "Standard",
                "LED Projector Headlights" to "Standard",
                "Alloy Wheels" to "18-inch Alloy"
            ),
            imageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/2021_Honda_Vezel_e-HEV_Play_(RV5).jpg",
            drawableResId = R.drawable.img_vezel_ehev,
            brandLogoResId = R.drawable.ic_logo_honda
        ),
        CarVariantItem(
            id = 3,
            brandName = "Toyota",
            modelName = "Axio",
            variantName = "Hybrid G",
            year = 2019,
            bodyType = "Compact Sedan",
            fuelType = "Hybrid",
            transmission = "Automatic (CVT)",
            engineCc = 1496,
            horsepowerPs = 100.0,
            mileageKmpl = 28.00,
            bootSpaceL = 461,
            groundClearanceMm = 155,
            basePriceBdt = 2500000.0,
            lowestShowroomPriceBdt = 2500000.0,
            dealerCount = 12,
            condition = "RECONDITIONED",
            auctionGrade = "Grade 4.0",
            reviewText = "The Toyota Axio Hybrid G (2019) is the undisputed king of practical daily commuting in Bangladesh. For over a decade, the Axio sedan has been the backbone of family transportation and executive transport in Dhaka and Chittagong. Equipped with Toyota's ultra-reliable 1.5-liter 1NZ-FXE hybrid engine producing 100 PS, the Axio Hybrid achieves incredible fuel economy figures reaching up to 28.0 km/L under ideal hybrid driving. Maintenance is exceptionally affordable due to widespread spare parts availability. Boot capacity is substantial at 461 liters. Toyota Safety Sense with pre-collision alert and lane departure warning comes standard on 2019+ models. For buyers seeking bulletproof mechanical reliability and minimal depreciation under Tk 30 Lakh, the Axio Hybrid remains the benchmark.",
            airbagsCount = 6,
            safetyStars = 5.0,
            features = mapOf(
                "ADAS Safety Sense" to "Toyota Safety Sense",
                "Dual-Zone Climate Control" to "Automatic AC",
                "LED Projector Headlights" to "Standard",
                "Apple CarPlay / Android Auto" to "Standard"
            ),
            imageUrl = "https://global.toyota/en/download/25353907",
            interiorImageUrl = "https://global.toyota/en/download/25353917",
            drawableResId = R.drawable.img_axio_hybrid,
            brandLogoResId = R.drawable.ic_logo_toyota
        ),
        CarVariantItem(
            id = 4,
            brandName = "Toyota",
            modelName = "Allion",
            variantName = "A18 Silver Metallic",
            year = 2018,
            bodyType = "Executive Sedan",
            fuelType = "Petrol",
            transmission = "Automatic (CVT)",
            engineCc = 1797,
            horsepowerPs = 143.0,
            mileageKmpl = 18.50,
            bootSpaceL = 460,
            groundClearanceMm = 160,
            basePriceBdt = 3000000.0,
            lowestShowroomPriceBdt = 2950000.0,
            dealerCount = 7,
            condition = "RECONDITIONED",
            auctionGrade = "Grade 4.5",
            reviewText = "The Toyota Allion A18 (2018) is a premium executive sedan favored across Bangladesh for its executive rear seat legroom, refined ride quality, and timeless styling. Powered by a responsive 1.8-liter 2ZR-FAE Valvematic petrol engine generating 143 PS, the Allion offers brisk highway overtaking power paired with a smooth Super CVT-i automatic transmission. The silver metallic exterior is highlighted by sleek projector headlights and chrome grille surrounds. Inside, the cabin offers plush seating, wooden trim accents, and an open layout with generous head and knee room for rear passengers. Its 160mm ground clearance easily navigates local city roads. For buyers looking for superior comfort and luxury sedan presence, the Toyota Allion remains a top choice.",
            airbagsCount = 6,
            safetyStars = 5.0,
            features = mapOf(
                "Leather Upholstery" to "Standard",
                "Dual-Zone Climate Control" to "Automatic AC",
                "LED Projector Headlights" to "Standard",
                "Apple CarPlay / Android Auto" to "Standard"
            ),
            imageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Toyota_Allion_A18_in_Silver_Metallic,_front_right.jpg",
            interiorImageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Allioninterior.jpg",
            rearImageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Toyota_Allion_A18_in_Silver_Metallic,_rear_right.jpg",
            drawableResId = R.drawable.img_axio_hybrid,
            brandLogoResId = R.drawable.ic_logo_toyota
        ),
        CarVariantItem(
            id = 5,
            brandName = "Toyota",
            modelName = "Premio",
            variantName = "F-EX Package",
            year = 2021,
            bodyType = "Luxury Sedan",
            fuelType = "Petrol",
            transmission = "Automatic (CVT)",
            engineCc = 1496,
            horsepowerPs = 109.0,
            mileageKmpl = 18.60,
            bootSpaceL = 460,
            groundClearanceMm = 160,
            basePriceBdt = 4199000.0,
            lowestShowroomPriceBdt = 4150000.0,
            dealerCount = 9,
            condition = "RECONDITIONED",
            auctionGrade = "Grade 4.5",
            reviewText = "The Toyota Premio F-EX Package (2021) represents the pinnacle of executive luxury sedans in Bangladesh. Renowned for its prestigious road presence, supreme cabin insulation, and electric power front seats, the F-EX trim is widely used by corporate leaders and high-net-worth families in Gulshan and Banani. Under the hood, a 1.5-liter 1NZ-FE engine produces 109 PS, engineered for quietness and fuel efficiency. The F-EX interior features plush leather seats, power driver adjustment, woodgrain dashboard accents, and a digital climate control panel. Safety features include Toyota Safety Sense with radar pre-collision warning and intelligent clearance sonar. For those seeking unmatched prestige and resale value, the Toyota Premio F-EX is the ultimate executive sedan.",
            airbagsCount = 6,
            safetyStars = 5.0,
            features = mapOf(
                "Leather Upholstery" to "Plush Leather",
                "ADAS Safety Sense" to "Toyota Safety Sense",
                "Dual-Zone Climate Control" to "Automatic Climate",
                "LED Projector Headlights" to "Bi-Beam LED",
                "Apple CarPlay / Android Auto" to "Standard"
            ),
            imageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/2004-2007_Toyota_Premio.jpg",
            interiorImageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/TOYOTA_PREMIO_T260_201606_03.jpeg",
            rearImageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/2004-2007_Toyota_Premio_rear.jpg",
            drawableResId = R.drawable.img_axio_hybrid,
            brandLogoResId = R.drawable.ic_logo_toyota
        ),
        CarVariantItem(
            id = 6,
            brandName = "Nissan",
            modelName = "X-Trail",
            variantName = "Hybrid 4WD",
            year = 2020,
            bodyType = "Mid-Size SUV",
            fuelType = "Hybrid",
            transmission = "Automatic (CVT)",
            engineCc = 1997,
            horsepowerPs = 147.0,
            mileageKmpl = 20.00,
            bootSpaceL = 550,
            groundClearanceMm = 210,
            basePriceBdt = 4500000.0,
            lowestShowroomPriceBdt = 4500000.0,
            dealerCount = 5,
            condition = "RECONDITIONED",
            auctionGrade = "Grade 4.5",
            reviewText = "The 2020 Nissan X-Trail Hybrid 4WD is an outstanding choice for Bangladeshi car enthusiasts who demand true 4WD highway stability, expansive cabin utility, and robust off-road capability. Featuring Nissan's 2.0-liter engine assisted by an electric motor, it puts out 147 PS and 207 Nm of torque mated to an intelligent 4x4-i mode selection. Whether driving on Dhaka-Chittagong expressways or navigating muddy rural roads in Sylhet, the 4WD system dynamically distributes power. Ground clearance is a massive 210mm. The cabin features an openable panoramic sunroof, 360-degree Around View Monitor camera, and a motion-activated power tailgate. Boot space is vast at 550 liters. For families prioritizing highway touring comfort and true 4WD capability, the X-Trail Hybrid is a formidable contender.",
            airbagsCount = 6,
            safetyStars = 5.0,
            features = mapOf(
                "Panoramic Sunroof" to "Openable Panoramic Sunroof",
                "360 Degree Camera" to "360 Around View Monitor",
                "ADAS Safety Sense" to "Nissan Safety Shield",
                "Leather Upholstery" to "Standard",
                "Power Tailgate" to "Motion Sensor Tailgate",
                "Dual-Zone Climate Control" to "Standard",
                "LED Projector Headlights" to "Standard",
                "Alloy Wheels" to "18-inch Alloy"
            ),
            imageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/2017-2020_Nissan_X-Trail_20X.jpg",
            drawableResId = R.drawable.img_xtrail_hybrid,
            brandLogoResId = R.drawable.ic_logo_nissan
        ),
        CarVariantItem(
            id = 7,
            brandName = "BYD",
            modelName = "Atto 3",
            variantName = "Extended Range EV",
            year = 2024,
            bodyType = "Electric SUV",
            fuelType = "Electric",
            transmission = "Automatic",
            engineCc = 0,
            horsepowerPs = 204.0,
            mileageKmpl = 0.0,
            bootSpaceL = 440,
            groundClearanceMm = 175,
            basePriceBdt = 5590000.0,
            lowestShowroomPriceBdt = 5590000.0,
            dealerCount = 2,
            condition = "BRAND NEW",
            auctionGrade = "New Car",
            reviewText = "The 2024 BYD Atto 3 Extended Range has revolutionized Bangladesh's electric vehicle landscape following its launch at Tejgaon. Powered by BYD's Blade Battery technology with a 60.4 kWh capacity, it yields a verified driving range of 420 km on a single charge — easily covering Dhaka to Chittagong without range anxiety. Its electric motor develops 204 PS and 310 Nm of instantaneous torque, accelerating from 0 to 100 km/h in 7.3 seconds. Operating costs are dramatically lower than petrol or hybrid cars. The cabin boasts a rotating 12.8-inch touchscreen display, panoramic glass sunroof, gym-inspired styling, and vegan leather power seats. Safety is top-tier with a Euro NCAP 5-star rating, 7 airbags, and Level 2 ADAS suite.",
            airbagsCount = 7,
            safetyStars = 5.0,
            features = mapOf(
                "Panoramic Sunroof" to "Panoramic Glass Roof",
                "360 Degree Camera" to "360 3D Camera",
                "ADAS Safety Sense" to "Level 2 ADAS Suite",
                "Leather Upholstery" to "Vegan Leather",
                "Power Tailgate" to "Electric Power Tailgate",
                "Wireless Charger" to "Standard",
                "Apple CarPlay / Android Auto" to "Standard",
                "Dual-Zone Climate Control" to "Standard",
                "LED Projector Headlights" to "Standard",
                "Alloy Wheels" to "18-inch Alloy"
            ),
            imageUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/BYD_Atto_3_1X7A6494.jpg",
            drawableResId = R.drawable.img_byd_atto3,
            brandLogoResId = R.drawable.ic_logo_toyota
        )
    )

    fun getCarById(id: Int): CarVariantItem? {
        return sampleCars.find { it.id == id }
    }

    // Dynamic 1:1 Distinct Market Rival Mapper (NEVER RETURNS SELF!)
    fun getRivalCarFor(carId: Int): CarVariantItem {
        val targetId = when (carId) {
            1 -> 2 // Corolla Cross -> Vezel e:HEV
            2 -> 1 // Vezel e:HEV -> Corolla Cross
            3 -> 4 // Axio -> Allion
            4 -> 5 // Allion -> Premio
            5 -> 4 // Premio -> Allion
            6 -> 7 // Nissan X-Trail -> BYD Atto 3 EV (SUV vs SUV!)
            7 -> 6 // BYD Atto 3 EV -> Nissan X-Trail (SUV vs SUV!)
            else -> 1
        }
        return sampleCars.first { it.id == targetId }
    }
}
