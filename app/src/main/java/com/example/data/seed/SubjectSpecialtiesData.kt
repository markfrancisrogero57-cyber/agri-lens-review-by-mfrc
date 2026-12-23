package com.example.data.seed

import com.example.data.model.GestationSpeciesInfo
import com.example.data.model.MeatCutDetail
import com.example.data.model.MeatCutGroup
import com.example.data.model.PhilippineMoneyPlant

object SubjectSpecialtiesData {

    // Verified Bangko Sentral ng Pilipinas (BSP) New Generation Currency (NGC) Coins & First Philippine Polymer Banknotes
    val philippineMoneyPlants: List<PhilippineMoneyPlant> = listOf(
        // === NGC COINS ===
        PhilippineMoneyPlant(
            id = "pm_1c",
            denomination = "1¢ Coin",
            currencyType = "NGC Coin",
            commonName = "Mangkono (Philippine Ironwood)",
            localName = "Mangkono / Magkono",
            scientificName = "Xanthostemon verdugonianus",
            family = "Myrtaceae",
            meaning = "Symbolizes unmatched strength, toughness, and resilience. Its wood is denser than water, famously resistant to rot, termites, and harsh weather—mirroring Filipino fortitude.",
            botanicalNote = "Endemic hardwood tree found in Eastern Visayas, Dinagat, Palawan, and Northeastern Mindanao (the 'Mangkono Triangle'). Produces clusters of bright crimson-red flowers.",
            pairedFaunaOrSite = "Reverse side of the 1-sentimo NGC coin with BSP logo."
        ),
        PhilippineMoneyPlant(
            id = "pm_5c",
            denomination = "5¢ Coin",
            currencyType = "NGC Coin",
            commonName = "Kapal-kapal Baging (Crown Flower)",
            localName = "Kapal-kapal baging",
            scientificName = "Calotropis gigantea",
            family = "Apocynaceae",
            meaning = "Represents adaptability, endurance, and resourcefulness. Thriving even in open dry roadsides and poor soils, it reflects how Filipinos persevere and bloom in challenging conditions.",
            botanicalNote = "Despite 'baging' (vine) in its local name, it grows as a hardy milky-sap shrub with waxy white or lavender crown-shaped flowers; traditionally used in folk medicine and fiber.",
            pairedFaunaOrSite = "Reverse side of the 5-sentimo NGC coin with BSP logo."
        ),
        PhilippineMoneyPlant(
            id = "pm_25c",
            denomination = "25¢ Coin",
            currencyType = "NGC Coin",
            commonName = "Katmon (Philippine Dillenia)",
            localName = "Katmon",
            scientificName = "Dillenia philippinensis",
            family = "Dilleniaceae",
            meaning = "Symbolizes beauty, heritage, and nourishment. Endemic across Philippine forests, its crisp green sour-apple-like fruit and large white blossoms reflect native natural wealth.",
            botanicalNote = "Medium-sized evergreen native tree popular for urban landscaping. Its edible fleshy sepals are prized in Filipino cooking (used as a souring agent for sinigang) and jams.",
            pairedFaunaOrSite = "Reverse side of the 25-sentimo NGC coin with BSP logo."
        ),
        PhilippineMoneyPlant(
            id = "pm_1p",
            denomination = "₱1 Coin",
            currencyType = "NGC Coin",
            commonName = "Waling-waling",
            localName = "Waling-waling (Queen of Philippine Orchids)",
            scientificName = "Vanda sanderiana (syn. Euanthe sanderiana)",
            family = "Orchidaceae",
            meaning = "Embodies royal elegance, Filipino pride, and enduring grace. Revered by the Bagobo people of Mindanao as a sacred flower ('diwata' of the forest), it honors indigenous biodiversity.",
            botanicalNote = "Iconic epiphytic orchid endemic to Mindanao (Mt. Apo slopes, Davao, Cotabato, Zamboanga). Widely used by plant breeders worldwide as a parent of modern showy Vanda hybrids.",
            pairedFaunaOrSite = "Reverse side of the 1-piso NGC coin alongside José Rizal (obverse)."
        ),
        PhilippineMoneyPlant(
            id = "pm_5p",
            denomination = "₱5 Coin",
            currencyType = "NGC Coin",
            commonName = "Tayabak (Jade Vine)",
            localName = "Tayabak",
            scientificName = "Strongylodon macrobotrys",
            family = "Fabaceae",
            meaning = "Signifies rarity, wonder, and conservation. Its glowing turquoise-jade hanging blooms stand out as a living jewel unique to Philippine rainforests.",
            botanicalNote = "Endemic woody leguminous vine with pendulous racemes up to 3 meters long, naturally pollinated by bats in humid dipterocarp forests of Luzon, Mindoro, and Catanduanes.",
            pairedFaunaOrSite = "Reverse side of the 5-piso NGC coin alongside Andrés Bonifacio (obverse)."
        ),
        PhilippineMoneyPlant(
            id = "pm_10p",
            denomination = "₱10 Coin",
            currencyType = "NGC Coin",
            commonName = "Kapa-kapa (Showy Medinilla)",
            localName = "Kapa-kapa / Rose Grape",
            scientificName = "Medinilla magnifica",
            family = "Melastomataceae",
            meaning = "Symbolizes generosity, natural abundance, and brilliance. Its cascading pink bracts celebrate the vibrant flora thriving in Philippine cloud forests.",
            botanicalNote = "Endemic epiphytic ornamental shrub with bold leathery veined leaves and dramatic hanging pink flower panicles; treasured globally as a tropical houseplant.",
            pairedFaunaOrSite = "Reverse side of the 10-piso NGC coin alongside Apolinario Mabini (obverse)."
        ),
        PhilippineMoneyPlant(
            id = "pm_20p",
            denomination = "₱20 Coin",
            currencyType = "NGC Coin",
            commonName = "Nilad",
            localName = "Nilad",
            scientificName = "Scyphiphora hydrophyllacea",
            family = "Rubiaceae",
            meaning = "Honors Philippine history and coastal roots. The capital city Manila ('Maynila' / 'May-nilad') takes its very name from 'where the nilad thrives' along Manila Bay.",
            botanicalNote = "Hardy mangrove-associated coastal shrub with glossy thick leaves and small pinkish-white flowers. Plays a key role in stabilizing shorelines and estuarine habitats.",
            pairedFaunaOrSite = "Reverse side of the bi-metallic 20-piso coin alongside Manuel L. Quezon (obverse)."
        ),

        // === BANKNOTES (POLYMER & PAPER) ===
        PhilippineMoneyPlant(
            id = "pm_20b",
            denomination = "₱20 Bill",
            currencyType = "NGC Banknote",
            commonName = "Rice / Palay (Banaue Rice Terraces)",
            localName = "Palay (Bigas)",
            scientificName = "Oryza sativa",
            family = "Poaceae",
            meaning = "Represents food security, collective labor ('bayanihan'), and Filipino agricultural heritage carved into the Cordillera mountains for over 2,000 years.",
            botanicalNote = "Classic C3 staple cereal crop featuring hypogeal germination and panicle inflorescence. Featured visually through the UNESCO-listed Banaue Rice Terraces on the ₱20 note reverse.",
            pairedFaunaOrSite = "Banaue Rice Terraces & Palm Civet (Paradoxurus hermaphroditus) on ₱20 NGC bill."
        ),
        PhilippineMoneyPlant(
            id = "pm_50b",
            denomination = "₱50 Polymer",
            currencyType = "Polymer Banknote",
            commonName = "Vidal's Lanutan",
            localName = "Lanutan / Vidal's Lanutan",
            scientificName = "Hibiscus campylosiphon (syn. Hibiscus vidalianus)",
            family = "Malvaceae",
            meaning = "Symbolizes quiet strength, transformation, and Philippine endemism. Its flowers famously open pure white in the morning and gently turn pink by afternoon—reflecting grace through change.",
            botanicalNote = "Endemic medium-sized flowering tree with a striking red floral center. Rendered intricately in the transparent clear security window of the 2024 ₱50 Polymer Banknote.",
            pairedFaunaOrSite = "Visayan Leopard Cat (obverse) & Taal Lake / Maliputo fish (reverse)."
        ),
        PhilippineMoneyPlant(
            id = "pm_100b",
            denomination = "₱100 Polymer",
            currencyType = "Polymer Banknote",
            commonName = "Fessel's Ceratocentron",
            localName = "Philippine Orange Orchid",
            scientificName = "Ceratocentron fesselii",
            family = "Orchidaceae",
            meaning = "Represents urgent conservation and precious uniqueness. As one of the world's rarest orchids, it reminds Filipinos to guard fragile native ecosystems.",
            botanicalNote = "Critically endangered miniature epiphytic orchid endemic to Luzon and Negros, prized for its vivid fiery-orange star-like blossoms inside the clear polymer window.",
            pairedFaunaOrSite = "Palawan Peacock-Pheasant (obverse) & Mayon Volcano / Butanding (reverse)."
        ),
        PhilippineMoneyPlant(
            id = "pm_500b",
            denomination = "₱500 Polymer",
            currencyType = "Polymer Banknote",
            commonName = "Mantinian's Acanthephippium",
            localName = "Mantinian's Ground Orchid",
            scientificName = "Acanthephippium mantinianum",
            family = "Orchidaceae",
            meaning = "Symbolizes harmony between forest floor and mountain canopy. Highlights the rich terrestrial orchid heritage found across Luzon, Mindoro, Panay, Negros, and Leyte.",
            botanicalNote = "Rare endemic terrestrial orchid recognized by its plump yellowish jug-shaped flowers streaked with deep maroon-red stripes, featured on the polymer window.",
            pairedFaunaOrSite = "Visayan Spotted Deer (obverse) & Puerto Princesa Subterranean River (reverse)."
        ),
        PhilippineMoneyPlant(
            id = "pm_1000b",
            denomination = "₱1000 Polymer",
            currencyType = "Polymer Banknote",
            commonName = "Sampaguita (National Flower)",
            localName = "Sampaguita (from 'sumpa kita' — I promise you)",
            scientificName = "Jasminum sambac",
            family = "Oleaceae",
            meaning = "Declared the Philippine National Flower in 1934. Symbolizes purity, simplicity, humility, fidelity, devotion, and inner strength—woven into leis welcoming honored guests.",
            botanicalNote = "Fragrant evergreen jasmine shrub producing creamy-white blooms rich in aromatic essential oils; featured prominently in the clear security window of the ₱1000 Polymer Banknote.",
            pairedFaunaOrSite = "Philippine Eagle (Pithecophaga jefferyi) on obverse & Tubbataha Reefs / South Sea Pearl on reverse."
        )
    )

    // Gestation (Livestock) & Incubation (Poultry) Complete Reference
    val gestationSpecies: List<GestationSpeciesInfo> = listOf(
        GestationSpeciesInfo(
            id = "gs_swine",
            species = "Swine (Pig)",
            scientificName = "Sus domesticus",
            category = "Livestock",
            averageDays = "114 days",
            rangeOrNote = "Range: 111–117 days (~3 months, 3 weeks, 3 days)",
            memoryTrick = "3-3-3 Rule: 3 mo + 3 wk + 3 d = 114 days!",
            estrusOrLaying = "Estrus cycle: 21 days (heat lasts 2–3 days)",
            parturitionTerm = "Farrowing",
            meatTerm = "Pork",
            termsSummary = "Male: Boar • Female: Sow (Gilt if unbred) • Young: Piglet • Castrated: Barrow",
            dressingPercent = "70–75%"
        ),
        GestationSpeciesInfo(
            id = "gs_cattle",
            species = "Cattle (Brahman / Holstein)",
            scientificName = "Bos indicus / Bos taurus",
            category = "Livestock",
            averageDays = "283 days",
            rangeOrNote = "Range: 279–290 days (~9.3 months)",
            memoryTrick = "Almost the same as humans (~9 months + a few days).",
            estrusOrLaying = "Estrus cycle: 21 days (heat lasts 12–18 hours; AM-PM rule)",
            parturitionTerm = "Calving",
            meatTerm = "Beef (Calf = Veal)",
            termsSummary = "Male: Bull • Female: Cow (Heifer if unbred) • Young: Calf • Castrated: Steer",
            dressingPercent = "55–62%"
        ),
        GestationSpeciesInfo(
            id = "gs_carabao",
            species = "Carabao (Water Buffalo)",
            scientificName = "Bubalus bubalis",
            category = "Livestock",
            averageDays = "315 days",
            rangeOrNote = "Range: 300–325 days (~10.5 months)",
            memoryTrick = "Carabao waits ~1 FULL MONTH longer than cattle!",
            estrusOrLaying = "Estrus cycle: 21 days (silent heat common in swamp type)",
            parturitionTerm = "Calving",
            meatTerm = "Carabeef",
            termsSummary = "Male: Carabull • Female: Caracow • Young: Caracalf • Castrated: Carasteer",
            dressingPercent = "45–52%"
        ),
        GestationSpeciesInfo(
            id = "gs_goat",
            species = "Goat",
            scientificName = "Capra hircus",
            category = "Livestock",
            averageDays = "150 days",
            rangeOrNote = "Range: 145–155 days (~5 months)",
            memoryTrick = "5 months flat = 5 × 30 = 150 days.",
            estrusOrLaying = "Estrus cycle: 18–21 days (heat lasts 24–36 hours)",
            parturitionTerm = "Kidding",
            meatTerm = "Chevon",
            termsSummary = "Male: Buck • Female: Doe • Young: Kid • Castrated: Wether",
            dressingPercent = "45–52%"
        ),
        GestationSpeciesInfo(
            id = "gs_sheep",
            species = "Sheep",
            scientificName = "Ovis aries",
            category = "Livestock",
            averageDays = "147–150 days",
            rangeOrNote = "Range: 142–152 days (~5 months)",
            memoryTrick = "Pair with Goat: both ~150 days (~5 months)!",
            estrusOrLaying = "Estrus cycle: 16–17 days (heat lasts 24–36 hours)",
            parturitionTerm = "Lambing",
            meatTerm = "Lamb (<1 yr) / Mutton (>1 yr)",
            termsSummary = "Male: Ram • Female: Ewe • Young: Lamb • Castrated: Wether",
            dressingPercent = "48–55%"
        ),
        GestationSpeciesInfo(
            id = "gs_horse",
            species = "Horse",
            scientificName = "Equus caballus",
            category = "Livestock",
            averageDays = "336–340 days",
            rangeOrNote = "Range: 320–360 days (~11 months)",
            memoryTrick = "Longest common farm mammal (~11 months).",
            estrusOrLaying = "Estrus cycle: 21 days (heat lasts 4–7 days)",
            parturitionTerm = "Foaling",
            meatTerm = "Horsemeat",
            termsSummary = "Male: Stallion • Female: Mare • Young: Foal (Colt/Filly) • Castrated: Gelding",
            dressingPercent = "50–55%"
        ),
        GestationSpeciesInfo(
            id = "gs_rabbit",
            species = "Rabbit",
            scientificName = "Oryctolagus cuniculus",
            category = "Livestock",
            averageDays = "31 days",
            rangeOrNote = "Range: 28–34 days (~1 month)",
            memoryTrick = "Shortest livestock mammal — roughly 1 calendar month!",
            estrusOrLaying = "Induced ovulator (no regular estrus cycle)",
            parturitionTerm = "Kindling",
            meatTerm = "Lapin / Rabbit meat",
            termsSummary = "Male: Buck • Female: Doe • Young: Kit / Kitten",
            dressingPercent = "55–60%"
        ),
        // === POULTRY INCUBATION PERIODS ===
        GestationSpeciesInfo(
            id = "gs_quail",
            species = "Quail (Pugo)",
            scientificName = "Coturnix coturnix japonica",
            category = "Poultry",
            averageDays = "17 days",
            rangeOrNote = "Range: 16–18 days incubation",
            memoryTrick = "Quickest hatch! 17 days (Quail → Chicken 21 → Duck 28 → Muscovy 35).",
            estrusOrLaying = "Starts laying eggs as early as 35–42 days old",
            parturitionTerm = "Hatching",
            meatTerm = "Quail meat",
            termsSummary = "Incubation Temp: ~37.5°C • Stop turning 3 days before hatch",
            dressingPercent = "65–70%"
        ),
        GestationSpeciesInfo(
            id = "gs_chicken",
            species = "Chicken (Broiler / Layer)",
            scientificName = "Gallus gallus domesticus",
            category = "Poultry",
            averageDays = "21 days",
            rangeOrNote = "Exact standard: 21 days incubation (3 weeks)",
            memoryTrick = "21 = 3 lucky weeks! Candlestick check on Day 7 & 18.",
            estrusOrLaying = "Egg cycle ~24–26 hours (uterus/shell gland takes ~19–20 hrs)",
            parturitionTerm = "Hatching",
            meatTerm = "Poultry / Chicken",
            termsSummary = "Male: Rooster • Female: Hen (Pullet) • Young: Chick • Castrated: Capon",
            dressingPercent = "70–75%"
        ),
        GestationSpeciesInfo(
            id = "gs_duck",
            species = "Mallard / Peking / Pateros Duck",
            scientificName = "Anas platyrhynchos",
            category = "Poultry",
            averageDays = "28 days",
            rangeOrNote = "Standard: 28 days (4 weeks) • Balut harvested at Day 16–18",
            memoryTrick = "28 = 4 full weeks! (21 + 7 days = 28).",
            estrusOrLaying = "Itik / Pateros duck is prized for high egg/balut output",
            parturitionTerm = "Hatching",
            meatTerm = "Duck meat",
            termsSummary = "Male: Drake • Female: Duck • Young: Duckling",
            dressingPercent = "65–70%"
        ),
        GestationSpeciesInfo(
            id = "gs_turkey",
            species = "Turkey",
            scientificName = "Meleagris gallopavo",
            category = "Poultry",
            averageDays = "28 days",
            rangeOrNote = "Standard: 28 days incubation (4 weeks)",
            memoryTrick = "Matches Mallard/Peking Duck = 28 days!",
            estrusOrLaying = "Seasonal breeder without artificial lighting",
            parturitionTerm = "Hatching",
            meatTerm = "Turkey meat",
            termsSummary = "Male: Tom / Gobbler • Female: Hen • Young: Poult",
            dressingPercent = "72–78%"
        ),
        GestationSpeciesInfo(
            id = "gs_goose",
            species = "Goose",
            scientificName = "Anser anser",
            category = "Poultry",
            averageDays = "30 days",
            rangeOrNote = "Range: 28–32 days incubation",
            memoryTrick = "Between Mallard Duck (28d) and Muscovy Duck (35d).",
            estrusOrLaying = "Excellent natural forager and guard bird",
            parturitionTerm = "Hatching",
            meatTerm = "Goose meat",
            termsSummary = "Male: Gander • Female: Goose • Young: Gosling",
            dressingPercent = "65–72%"
        ),
        GestationSpeciesInfo(
            id = "gs_muscovy",
            species = "Muscovy Duck (Bibe)",
            scientificName = "Cairina moschata",
            category = "Poultry",
            averageDays = "35 days",
            rangeOrNote = "Standard: 35 days incubation (5 weeks)",
            memoryTrick = "35 = 5 weeks! Add +7 from Duck (28 + 7 = 35).",
            estrusOrLaying = "Raised mainly for lean meat rather than balut eggs",
            parturitionTerm = "Hatching",
            meatTerm = "Duck meat (lean)",
            termsSummary = "Cross with Mallard = sterile 'Mule duck' hybrid",
            dressingPercent = "68–73%"
        )
    )

    // Primal & Retail Meat Cuts Guide (English + Filipino names + Carcass Zone + Cooking)
    val meatCutGroups: List<MeatCutGroup> = listOf(
        MeatCutGroup(
            speciesId = "pork",
            speciesName = "Pork (Swine)",
            meatTerm = "Pork",
            dressingBenchmark = "70–75% Dressing %",
            quickTip = "Loin & Tenderloin = quickest & leanest cuts; Shoulder & Hock = collagen-rich, ideal for slow simmering or roasting.",
            cuts = listOf(
                MeatCutDetail("Loin", "Lomo", "Top back (behind shoulder to hip)", "Very Tender", "Grilling, pan-frying, roasting", "Pork Chop, Tenderloin (Solomillo), Pork BBQ"),
                MeatCutDetail("Shoulder / Boston Butt", "Kasim", "Upper forequarter / neck", "Moderately Tender", "Braising, stewing, roasting", "Pork Adobo, Menudo, Mechado, Sisig"),
                MeatCutDetail("Picnic Shoulder", "Paypay", "Lower forequarter (above shank)", "Firm / Rich Collagen", "Slow cooking, grinding, curing", "Humba, Lumpia giniling, Longganisa"),
                MeatCutDetail("Belly", "Liempo", "Underside / abdomen", "Fatty & Tender", "Grilling, frying, braising", "Inihaw na Liempo, Lechon Kawali, Pork Binagoongan"),
                MeatCutDetail("Spare Ribs", "Tadyang / Costillas", "Lower rib cage", "Flavorful & Juicy", "Braising, simmering, grilling", "Sinigang na Baboy, Nilaga, BBQ Ribs"),
                MeatCutDetail("Ham / Hind Leg", "Pigue", "Rear leg / thigh", "Firm & Lean", "Curing, roasting, braising", "Christmas Ham, Pata Tim, Lechon Paksiw"),
                MeatCutDetail("Hock / Trotters", "Pata", "Lower leg & feet", "Gelatinous / Tough", "Long simmering, deep-frying", "Crispy Pata, Pata Tim, Bulalo-style soup")
            )
        ),
        MeatCutGroup(
            speciesId = "beef",
            speciesName = "Beef (Cattle)",
            meatTerm = "Beef (Calf = Veal)",
            dressingBenchmark = "55–62% Dressing %",
            quickTip = "Rule of thumb: Cuts from support muscles (loin/rib) are TENDER (dry heat). Working muscles (chuck/round/shank) are TOUGHER (moist heat / slow simmer).",
            cuts = listOf(
                MeatCutDetail("Chuck", "Paypay / Batok", "Shoulder & neck (forequarter)", "Moderately Tough", "Slow braising, stewing", "Kaldereta, Mechado, Beef Nilaga"),
                MeatCutDetail("Rib", "Tadyang / Costillas", "Center upper back (ribs 6–12)", "Very Tender & Marbled", "Roasting, grilling, broiling", "Ribeye Steak, Prime Rib, Bulalo-style ribs"),
                MeatCutDetail("Short Loin", "Lomo / T-Bone area", "Rear upper back", "Most Tender", "Grilling, pan-searing", "T-Bone, Porterhouse, Sirloin, Tenderloin (Filet Mignon)"),
                MeatCutDetail("Sirloin", "Kadera", "Behind short loin, near hip", "Tender", "Grilling, stir-frying", "Bistek Tagalog, Beef Tapa, Grilled Steak"),
                MeatCutDetail("Round", "Pierna / Pigue", "Hind leg / rump", "Lean & Tougher", "Roasting, thin-slicing, stewing", "Beef Tapa, Morcon, Ground Beef"),
                MeatCutDetail("Brisket", "Punta y Pecho", "Lower chest / breast", "Fatty & Flavorful", "Smoking, long simmering", "Beef Pares, Corned Beef, Sinigang na Baka"),
                MeatCutDetail("Plate / Flank", "Kabilugan / Kamto", "Lower belly & abdomen", "Coarse Grain", "Thin-slice dry heat or slow braise", "Kare-Kare, Pochero, Stir-fry strips"),
                MeatCutDetail("Shank", "Kenchi / Bulalo", "Upper leg bone with marrow", "Tough & Gelatinous", "Slow boiling / pressure cooking", "Bulalo, Nilagang Baka, Beef Caldereta")
            )
        ),
        MeatCutGroup(
            speciesId = "poultry",
            speciesName = "Poultry (Chicken)",
            meatTerm = "Chicken / Poultry",
            dressingBenchmark = "70–75% Dressing %",
            quickTip = "Breast = white meat (lean, high protein, dries quickly). Thigh & drumstick = dark meat (more myoglobin, juicier, ideal for frying/grilling).",
            cuts = listOf(
                MeatCutDetail("Breast", "Pitso", "Front chest", "Lean White Meat", "Grilling, roasting, stir-fry", "Chicken Fillet, Arroz Caldo, Inasal"),
                MeatCutDetail("Thigh", "Hita (upper)", "Upper leg", "Juicy Dark Meat", "Braising, grilling, frying", "Chicken Adobo, Chicken Curry, Inasal"),
                MeatCutDetail("Drumstick", "Hita / Binti", "Lower leg", "Juicy Dark Meat", "Deep-frying, roasting", "Fried Chicken, Tinola, BBQ"),
                MeatCutDetail("Wing", "Pakpak", "Forelimb (drumette/flat/tip)", "Flavorful / Skin-rich", "Frying, glazing, roasting", "Buffalo Wings, Adobo Wings"),
                MeatCutDetail("Back & Neck", "Likod at Leeg", "Spine & neck bones", "Bony / Rich Flavor", "Stocks & soups", "Chicken Stock, Tinola broth, Lugaw"),
                MeatCutDetail("Giblets", "Balun-balunan, Atay, Puso", "Gizzard, Liver, Heart", "Firm / Organ meat", "Stir-fry, skewering, stew", "Adobong Atay-Balunan, Isaw/Betamax, Menudo")
            )
        ),
        MeatCutGroup(
            speciesId = "chevon",
            speciesName = "Chevon & Mutton (Goat / Sheep)",
            meatTerm = "Chevon (Goat) / Lamb & Mutton (Sheep)",
            dressingBenchmark = "45–55% Dressing %",
            quickTip = "Chevon is leaner and lower in cholesterol than beef/pork; slow simmering with vinegar/citrus or tomato masks gamy odor ('anggo').",
            cuts = listOf(
                MeatCutDetail("Shoulder / Foreleg", "Paypay / Balikat", "Front quarter", "Moderately Firm", "Braising, slow stewing", "Kalderetang Kambing, Kilawin"),
                MeatCutDetail("Rack / Loin", "Lomo / Tadyang", "Upper center back & ribs", "Most Tender", "Grilling, roasting", "Grilled Goat/Lamb Chops, Papaitan"),
                MeatCutDetail("Leg", "Paa / Pigue", "Hind leg", "Lean & Mild", "Roasting, slow braising", "Roast Leg of Lamb, Kaldereta"),
                MeatCutDetail("Breast & Shank", "Tiyan / Binti", "Lower chest & legs", "Collagen-rich", "Slow soup / stew", "Sinampalukang Kambing, Bulalo-style broth")
            )
        )
    )
}
