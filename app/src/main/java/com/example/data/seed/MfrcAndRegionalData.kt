package com.example.data.seed

import com.example.data.model.CoreValueItem
import com.example.data.model.ExtendedScientificName
import com.example.data.model.RegionalTopProducer

object MfrcAndRegionalData {

    const val VISION_TEXT: String =
        "Agri Lens Review by MFRC envisions a future where every aspiring agriculturist, regardless of their background and capabilities, has equal and free access to quality, reliable, and inclusive review materials to successfully pass the Agriculturist Licensure Examination and become competent professional agriculturists who will help develop Philippine agriculture."

    const val MISSION_TEXT: String =
        "To provide accessible, simplified, and PWD‑friendly mobile review materials for future agriculturists, empowering them to review anytime and anywhere without the burden of expensive review centers, while continuously improving our content to match the standards of the licensure examination."

    val coreValues: List<CoreValueItem> = listOf(
        CoreValueItem(
            letter = "M",
            title = "MISSION‑DRIVEN",
            description = "We are guided by a sincere mission to make quality agricultural review materials accessible to every aspiring agriculturist, no matter their financial status or background. We believe that education should never be a privilege reserved only for those who can afford expensive review centers."
        ),
        CoreValueItem(
            letter = "F",
            title = "FOCUSED & FUTURE‑ORIENTED",
            description = "We stay focused on building the knowledge and competence of future agriculturists. We continuously improve our review content to align with the latest board examination standards, sustainable farming practices, and modern agricultural innovations to prepare them for the real world."
        ),
        CoreValueItem(
            letter = "R",
            title = "RESPECT & INCLUSIVITY",
            description = "We uphold respect for every learner, including persons with disabilities. We commit to creating an inclusive learning space where everyone — the visually impaired, persons with mobility challenges, and all aspiring agriculturists — is given an equal chance to learn, review, and achieve their dreams."
        ),
        CoreValueItem(
            letter = "C",
            title = "COMMITMENT & COMPASSION",
            description = "We serve with wholehearted commitment and compassion. Just as agriculture requires patience, care, and dedication to nurture growing crops, we nurture every learner with genuine care, motivational support, and reliable review materials to help them grow into competent, licensed agriculturists someday."
        )
    )

    val extendedScientificNames: List<ExtendedScientificName> = listOf(
        // === CROP SCIENCE (Major Crops, Plantation, Fruits, Vegetables) ===
        ExtendedScientificName("esn_cs_1", "crop_science", "Crop", "Asian Rice", "Palay / Bigas", "Humay (Bis/Waray) • Pagay (Ilk)", "Oryza sativa", "Poaceae", "Primary Philippine staple crop; C3 cereal with hypogeal germination."),
        ExtendedScientificName("esn_cs_2", "crop_science", "Crop", "Corn / Maize", "Mais", "Mais (Bis/Ilk/Waray)", "Zea mays", "Poaceae", "C4 monoecious cereal; tassel = male, silk/ear = female."),
        ExtendedScientificName("esn_cs_3", "crop_science", "Crop", "Coconut", "Niyog", "Lubi (Bis/Waray) • Niog (Ilk)", "Cocos nucifera", "Arecaceae", "'Tree of Life'; major PH export crop (copra, VCO)."),
        ExtendedScientificName("esn_cs_4", "crop_science", "Crop", "Sugarcane", "Tubo", "Tubo (Bis/Waray) • Unas (Ilk)", "Saccharum officinarum", "Poaceae", "C4 perennial grass propagated vegetatively via canepoints/setts."),
        ExtendedScientificName("esn_cs_5", "crop_science", "Crop", "Abaca / Manila Hemp", "Abaka", "Abaka (Bik/Waray/Bis)", "Musa textilis", "Musaceae", "Strongest natural leaf fiber; endemic to the Philippines."),
        ExtendedScientificName("esn_cs_6", "crop_science", "Crop", "Banana", "Saging", "Saging (Bis/Waray/Bik) • Saba (Ilk)", "Musa × paradisiaca / M. acuminata", "Musaceae", "Propagated via suckers or tissue culture; climacteric fruit."),
        ExtendedScientificName("esn_cs_7", "crop_science", "Crop", "Mango (Carabao)", "Mangga", "Mangga (Bis/Waray/Ilk)", "Mangifera indica", "Anacardiaceae", "Off-season flowering induced by KNO₃ (Dr. Ramon Barba)."),
        ExtendedScientificName("esn_cs_8", "crop_science", "Crop", "Pineapple", "Pinya", "Pinya (Bis/Waray/Ilk)", "Ananas comosus", "Bromeliaceae", "Classic CAM photosynthesis plant; multiple fruit (sorosis)."),
        ExtendedScientificName("esn_cs_9", "crop_science", "Crop", "Mungbean", "Munggo", "Balatong (Ilk/Bis) • Mongo (Waray)", "Vigna radiata", "Fabaceae", "Short-duration N₂-fixing legume; epigeal germination."),
        ExtendedScientificName("esn_cs_10", "crop_science", "Crop", "Sweet Potato", "Kamote", "Camote (Bis/Waray) • Kamote (Ilk)", "Ipomoea batatas", "Convolvulaceae", "Storage ROOT (not stem tuber!); rich in beta-carotene."),
        ExtendedScientificName("esn_cs_11", "crop_science", "Crop", "Cassava / Manioc", "Kamoteng Kahoy", "Balanghoy (Bis/Waray) • Balinghoy (Bik)", "Manihot esculenta", "Euphorbiaceae", "Drought-hardy root crop; contains cyanogenic glucosides."),
        ExtendedScientificName("esn_cs_12", "crop_science", "Crop", "Taro", "Gabi", "Gabi (Bis/Waray/Bik) • Aba (Ilk)", "Colocasia esculenta", "Araceae", "Edible underground stem (CORM) plus leaves (laing)."),
        ExtendedScientificName("esn_cs_13", "crop_science", "Crop", "Purple Yam", "Ube", "Ube (Bis/Waray/Ilk)", "Dioscorea alata", "Dioscoreaceae", "Climbing tuber crop prized for desserts and natural purple color."),
        ExtendedScientificName("esn_cs_14", "crop_science", "Crop", "Potato (White)", "Patatas", "Patatas (Bis/Ilk/Waray)", "Solanum tuberosum", "Solanaceae", "True stem TUBER (eyes are nodes/buds); highland crop."),
        ExtendedScientificName("esn_cs_15", "crop_science", "Crop", "Cacao / Cocoa", "Kakaw", "Cacao / Kakaw (Bis/Waray)", "Theobroma cacao", "Malvaceae", "Cauliflorous pods (grow directly on trunk & main branches)."),
        ExtendedScientificName("esn_cs_16", "crop_science", "Crop", "Coffee (Robusta)", "Kape", "Kape (Bis/Waray/Ilk)", "Coffea canephora", "Rubiaceae", "Most widely grown coffee species in the Philippines (~69%)."),
        ExtendedScientificName("esn_cs_17", "crop_science", "Crop", "Calamansi", "Kalamansi", "Lemunsito (Bis/Waray) • Kalamunding (Ilk)", "Citrus × microcarpa", "Rutaceae", "Non-climacteric acidic citrus native to PH & Southeast Asia."),
        ExtendedScientificName("esn_cs_18", "crop_science", "Crop", "Moringa / Horseradish Tree", "Malunggay", "Kamunggay (Bis/Waray) • Marunggay (Ilk)", "Moringa oleifera", "Moringaceae", "High-nutrition backyard tree rich in vitamins & minerals."),
        ExtendedScientificName("esn_cs_19", "crop_science", "Crop", "Rubber Tree", "Goma", "Rubber / Goma (Min/Bis)", "Hevea brasiliensis", "Euphorbiaceae", "Tapped for latex in Mindanao (Zamboanga Peninsula, SOCCSKSARGEN)."),
        ExtendedScientificName("esn_cs_20", "crop_science", "Crop", "Durian", "Duryan", "Durian (Davao/Min)", "Durio zibethinus", "Malvaceae", "'King of Fruits'; iconic Davao Region specialty crop."),
        ExtendedScientificName("esn_cs_21", "crop_science", "Crop", "Lanzones", "Lansones", "Buahan / Lansones (Bis/Min)", "Lansium domesticum", "Meliaceae", "Famous Camiguin & Laguna tropical fruit; cauliflorous clusters."),
        ExtendedScientificName("esn_cs_22", "crop_science", "Crop", "Pechay / Bok Choy", "Petsay", "Pechay (Bis/Waray/Ilk)", "Brassica rapa subsp. chinensis", "Brassicaceae", "Fast leafy vegetable (25–30 days to harvest)."),
        ExtendedScientificName("esn_cs_23", "crop_science", "Crop", "Water Spinach", "Kangkong", "Tangkong (Bis/Waray) • Balangeg (Ilk)", "Ipomoea aquatica", "Convolvulaceae", "Semi-aquatic leafy green rich in iron and vitamin A."),

        // === CROP PROTECTION — WEEDS, PESTS, DISEASES, BIOCONTROL ===
        ExtendedScientificName("esn_cp_1", "crop_protection", "Weed", "Purple Nutsedge", "Mutha", "Mutha (Tag/Bis) • Baris (Ilk)", "Cyperus rotundus", "Cyperaceae", "'World's Worst Weed'; solid triangular stem + tuber chains."),
        ExtendedScientificName("esn_cp_2", "crop_protection", "Weed", "Cogon Grass", "Kogon", "Cogon / Kogon (Bis/Waray) • Pan-aw (Ilk)", "Imperata cylindrica", "Poaceae", "Aggressive perennial rhizomatous grass of open uplands."),
        ExtendedScientificName("esn_cp_3", "crop_protection", "Weed", "Barnyard Grass", "Dauadaua / Bayakibok", "Dawa-dawa (Bis) • Marapagay (Ilk)", "Echinochloa crus-galli", "Poaceae", "Major lowland rice grass weed mimicking young rice seedlings."),
        ExtendedScientificName("esn_cp_4", "crop_protection", "Weed", "Goosegrass", "Paragis", "Bila-bila / Paragis (Bis/Waray) • Sabung-sabungan", "Eleusine indica", "Poaceae", "Tough flattened tuft grass resistant to trampling."),
        ExtendedScientificName("esn_cp_5", "crop_protection", "Weed", "Spiny Amaranth", "Uray / Kulitis", "Kulitis (Bis) • Kuantis (Ilk)", "Amaranthus spinosus", "Amaranthaceae", "Thorny broadleaf weed; heavy seed producer."),
        ExtendedScientificName("esn_cp_6", "crop_protection", "Weed", "Sensitive Plant", "Makahiya", "Huya-huya (Bis/Waray) • Bain-bain (Ilk)", "Mimosa pudica", "Fabaceae", "Thigmonastic leaves fold on touch; spiny legume weed."),
        ExtendedScientificName("esn_cp_7", "crop_protection", "Weed", "Water Hyacinth", "Water Lily / Liryo", "Waterlily (Bis/Waray)", "Pontederia crassipes (Eichhornia crassipes)", "Pontederiaceae", "Floating aquatic weed choking irrigation canals & rivers."),
        ExtendedScientificName("esn_cp_8", "crop_protection", "Weed", "Hagonoy / Siam Weed", "Hagonoy", "Hagonoy (Bis/Waray/Bik)", "Chromolaena odorata", "Asteraceae", "Invasive upland shrub; Allelopathic & toxic to cattle if eaten."),
        ExtendedScientificName("esn_cp_9", "crop_protection", "Weed", "Pickerelweed", "Gabi-gabihan", "Lagang / Gabi-gabi (Bis)", "Monochoria vaginalis", "Pontederiaceae", "Common flooded paddy broadleaf weed."),
        ExtendedScientificName("esn_cp_10", "crop_protection", "Pest", "Brown Planthopper", "Kayumangging Hanip", "BPH / Lukso (Bis)", "Nilaparvata lugens", "Delphacidae (Hemiptera)", "Causes hopperburn; vectors Grassy & Ragged Stunt Virus."),
        ExtendedScientificName("esn_cp_11", "crop_protection", "Pest", "Green Leafhopper", "Berdeng Hanip", "GLH / Lumulundag (Bis)", "Nephotettix virescens", "Cicadellidae (Hemiptera)", "Primary vector of Rice Tungro dual-virus complex."),
        ExtendedScientificName("esn_cp_12", "crop_protection", "Pest", "Fall Armyworm", "Uod sa Mais (FAW)", "Harabas / Ulod sa Mais (Bis/Ilk)", "Spodoptera frugiperda", "Noctuidae (Lepidoptera)", "Invasive corn whorl caterpillar; inverted 'Y' head mark."),
        ExtendedScientificName("esn_cp_13", "crop_protection", "Pest", "Yellow Stem Borer", "Dilaw na Bukbok-Palay", "Tamasok / Ulod sa Lawas (Bis)", "Scirpophaga incertulas", "Crambidae (Lepidoptera)", "Deadhearts (vegetative) & whiteheads (reproductive stage)."),
        ExtendedScientificName("esn_cp_14", "crop_protection", "Pest", "Rice Bug", "Atangya", "Tiangao (Bis/Waray) • Dangaw (Ilk)", "Leptocorisa oratorius", "Alydidae (Hemiptera)", "Sucks milky grain juice causing empty discolored grains; foul odor."),
        ExtendedScientificName("esn_cp_15", "crop_protection", "Pest", "Golden Apple Snail", "Kuhol", "Kohol / Golden Kuhol (Bis/Ilk)", "Pomacea canaliculata", "Ampullariidae (Mollusk)", "Invasive snail laying bright pink eggs above waterline."),
        ExtendedScientificName("esn_cp_16", "crop_protection", "Pest", "Coconut Scale Insect", "Cocolisap", "Kokolisap (Tag/CALABARZON)", "Aspidiotus rigidus", "Diaspididae (Hemiptera)", "Coats underside of coconut leaflets; controlled by Comperiella."),
        ExtendedScientificName("esn_cp_17", "crop_protection", "Pest", "Eggplant Fruit & Shoot Borer", "Uod ng Talong", "Ulod sa Talong (Bis/Waray)", "Leucinodes orbonalis", "Crambidae (Lepidoptera)", "Major eggplant pest; target of Bt Talong resistance."),
        ExtendedScientificName("esn_cp_18", "crop_protection", "Pest", "Diamondback Moth", "Gamugamo ng Repolyo", "Ulod sa Repolyo (Benguet/Bis)", "Plutella xylostella", "Plutellidae (Lepidoptera)", "Windowpane leaf damage in brassicas; quick pesticide resistance."),
        ExtendedScientificName("esn_cp_19", "crop_protection", "Pest", "Mango Leafhopper", "Hanip ng Mangga", "Mangga Hopper (Bis/Ilk)", "Idioscopus clypealis", "Cicadellidae (Hemiptera)", "Sucks mango blossom sap & causes sooty mold growth."),
        ExtendedScientificName("esn_cp_20", "crop_protection", "Pest", "Ricefield Rat", "Daga sa Bukid", "Ilaga / Daga (Bis/Waray/Ilk)", "Rattus tanezumi", "Muridae (Vertebrate)", "Managed via synchronous planting & Trap-Barrier System (TBS)."),
        ExtendedScientificName("esn_cp_21", "crop_protection", "Disease", "Rice Blast", "Alingasaw / Blast ng Palay", "Blast / Pagtuyo sa Dahon", "Magnaporthe oryzae", "Ascomycota (Fungus)", "Diamond-shaped leaf spots with gray center; also neck blast."),
        ExtendedScientificName("esn_cp_22", "crop_protection", "Disease", "Bacterial Leaf Blight", "BLB ng Palay", "Pagkalanta / Kresek", "Xanthomonas oryzae pv. oryzae", "Bacterium", "Wavy yellow marginal leaf streaks; systemic kresek in seedlings."),
        ExtendedScientificName("esn_cp_23", "crop_protection", "Disease", "Bacterial Wilt", "Pagkalanta (Sakit sa Kamatis/Talong)", "Laya / Lanat (Bis)", "Ralstonia solanacearum", "Bacterium", "Confirmed in clear water by milky bacterial streaming/ooze test."),
        ExtendedScientificName("esn_cp_24", "crop_protection", "Disease", "Rice Tungro", "Tungro", "Tungro / Pagkadilaw (Bis)", "RTBV + RTSV", "Viral Complex", "Yellow-orange stunted rice vectored by Green Leafhopper."),
        ExtendedScientificName("esn_cp_25", "crop_protection", "Disease", "Coconut Cadang-Cadang", "Cadang-Cadang", "Kadang-kadang (Bik/Waray)", "CCCvd", "Viroid (No protein coat)", "Lethal Bicol coconut viroid disease — classic ALE trivia!"),
        ExtendedScientificName("esn_cp_26", "crop_protection", "Disease", "Corn Downy Mildew", "Mildew sa Mais", "Puti sa Dahon sa Mais", "Peronosclerospora philippinensis", "Oomycete (Fungal-like)", "Chlorotic leaf stripes & white downy growth under morning dew."),
        ExtendedScientificName("esn_cp_27", "crop_protection", "Disease", "Root-Knot Nematode", "Bulate sa Ugat", "Bukol sa Ugat (Bis)", "Meloidogyne spp.", "Nematoda", "Microscopic stylet-bearing worms inducing root galls/knots."),
        ExtendedScientificName("esn_cp_28", "crop_protection", "Biocontrol", "Egg Parasitoid Wasp", "Putakti (Parasitoid)", "Trichogramma", "Trichogramma spp.", "Trichogrammatidae", "Destroys stem borer & FAW eggs before caterpillars hatch."),
        ExtendedScientificName("esn_cp_29", "crop_protection", "Biocontrol", "Bt Bio-insecticide", "Bakterya (Bt)", "Bt", "Bacillus thuringiensis", "Bacterium", "Produces Cry toxin crystals lethal to chewing caterpillar guts."),
        ExtendedScientificName("esn_cp_30", "crop_protection", "Biocontrol", "Green Muscardine Fungus", "Amag na Pamatay-Insekto", "Metarhizium", "Metarhizium anisopliae", "Entomopathogenic Fungus", "Infects locusts, rhinoceros beetle, and corn borers."),

        // === SOIL SCIENCE — SOIL ORGANISMS & BIO-FERTILIZERS ===
        ExtendedScientificName("esn_ss_1", "soil_science", "Soil Organism", "Legume N-Fixing Bacteria", "Bakterya sa Ugat", "Rhizobium", "Rhizobium / Bradyrhizobium spp.", "Proteobacteria", "Forms root nodules converting N₂ gas to usable NH₄⁺."),
        ExtendedScientificName("esn_ss_2", "soil_science", "Soil Organism", "Azolla Water Fern", "Azolla", "Azolla (Palayan)", "Azolla pinnata", "Salviniaceae (Fern)", "Hosts N₂-fixing cyanobacterium Anabaena azollae in rice paddies."),
        ExtendedScientificName("esn_ss_3", "soil_science", "Soil Organism", "Blue-Green Alga (Symbiont)", "Lumot na Nagpapayaman", "Anabaena", "Anabaena azollae", "Cyanobacteria", "Symbiotic partner inside Azolla leaf cavities fixing N₂."),
        ExtendedScientificName("esn_ss_4", "soil_science", "Soil Organism", "Nitrifier (Step 1)", "Bakterya sa Nitrifikasyon", "Nitrosomonas", "Nitrosomonas spp.", "Bacteria", "Oxidizes ammonium (NH₄⁺) into nitrite (NO₂⁻)."),
        ExtendedScientificName("esn_ss_5", "soil_science", "Soil Organism", "Nitrifier (Step 2)", "Bakterya sa Nitrifikasyon", "Nitrobacter", "Nitrobacter spp.", "Bacteria", "Oxidizes nitrite (NO₂⁻) into plant-available nitrate (NO₃⁻)."),
        ExtendedScientificName("esn_ss_6", "soil_science", "Soil Organism", "African Nightcrawler", "Bulati (Vermi)", "Wati / Bulati (Bis/Waray)", "Eudrilus eugeniae", "Earthworm", "Top vermicomposting worm in PH producing nutrient-rich castings."),
        ExtendedScientificName("esn_ss_7", "soil_science", "Soil Organism", "Mycorrhizal Fungus", "Amag sa Ugat", "Mycorrhiza", "Glomus / Funneliformis spp.", "Glomeromycota", "Expands effective root area boosting Phosphorus (P) uptake."),
        ExtendedScientificName("esn_ss_8", "soil_science", "Soil Organism", "Decomposer / Biocontrol Fungus", "Trichoderma", "Trichoderma", "Trichoderma harzianum", "Ascomycota", "Speeds rice straw composting & suppresses soil-borne pathogens."),
        ExtendedScientificName("esn_ss_9", "soil_science", "Soil Organism", "Earthy-Scent Microbe", "Actinomycetes", "Actinomycetes", "Streptomyces spp.", "Actinobacteria", "Releases geosmin ('amoy ulan') & decomposes tough organic matter."),

        // === ANIMAL SCIENCE — LIVESTOCK, POULTRY & FORAGES ===
        ExtendedScientificName("esn_as_1", "animal_science", "Animal", "Philippine Carabao", "Kalabaw", "Kabaw (Bis/Waray) • Nuang (Ilk)", "Bubalus bubalis", "Bovidae (Swamp/River)", "Gestation ~315d; meat = carabeef; high-butterfat milk."),
        ExtendedScientificName("esn_as_2", "animal_science", "Animal", "Domestic Cattle (Temperate)", "Baka", "Baka (Bis/Waray/Ilk)", "Bos taurus", "Bovidae", "Includes Holstein Friesian (#1 volume) & Jersey (#1 butterfat)."),
        ExtendedScientificName("esn_as_3", "animal_science", "Animal", "Domestic Cattle (Tropical/Zebu)", "Baka (Brahman/Nellore)", "Baka na may Bukol", "Bos indicus", "Bovidae", "Prominent hump & dewlap; heat- and tick-tolerant."),
        ExtendedScientificName("esn_as_4", "animal_science", "Animal", "Domestic Pig / Swine", "Baboy", "Baboy (Bis/Waray/Ilk)", "Sus scrofa domesticus", "Suidae", "Gestation 114d (3-3-3); meat = pork; farrowing."),
        ExtendedScientificName("esn_as_5", "animal_science", "Animal", "Domestic Goat", "Kambing", "Kanding (Bis/Waray) • Kalding (Ilk)", "Capra hircus", "Bovidae", "Gestation ~150d; meat = chevon; kidding."),
        ExtendedScientificName("esn_as_6", "animal_science", "Animal", "Domestic Sheep", "Tupa", "Karnero (Bis/Waray/Ilk)", "Ovis aries", "Bovidae", "Gestation ~147–150d; meat = mutton/lamb; lambing."),
        ExtendedScientificName("esn_as_7", "animal_science", "Animal", "Horse", "Kabayo", "Kabayo (Bis/Waray/Ilk)", "Equus caballus", "Equidae", "Gestation ~336d (~11 mos); foaling; hindgut fermenter."),
        ExtendedScientificName("esn_as_8", "animal_science", "Animal", "Domestic Chicken", "Manok", "Manok (Bis/Waray/Ilk)", "Gallus gallus domesticus", "Phasianidae", "Incubation 21 days; White Leghorn = white eggs."),
        ExtendedScientificName("esn_as_9", "animal_science", "Animal", "Mallard / Pateros Duck", "Itik", "Itik / Pato (Bis/Waray)", "Anas platyrhynchos", "Anatidae", "Incubation 28 days; famous source of Philippine balut."),
        ExtendedScientificName("esn_as_10", "animal_science", "Animal", "Muscovy Duck", "Bibe / Pato Real", "Pato / Bibe (Bis/Waray)", "Cairina moschata", "Anatidae", "Incubation 35 days; raised mainly for lean meat."),
        ExtendedScientificName("esn_as_11", "animal_science", "Animal", "Japanese Quail", "Pugo", "Pugo (Bis/Waray/Ilk)", "Coturnix japonica", "Phasianidae", "Fastest poultry incubation: 17 days!"),
        ExtendedScientificName("esn_as_12", "animal_science", "Animal", "Turkey", "Pabo", "Pabo (Bis/Waray/Ilk)", "Meleagris gallopavo", "Phasianidae", "Incubation 28 days."),
        ExtendedScientificName("esn_as_13", "animal_science", "Animal", "Rabbit", "Kuneho", "Kuneho (Bis/Waray)", "Oryctolagus cuniculus", "Leporidae", "Gestation ~31 days; meat = lapin; kindling."),
        ExtendedScientificName("esn_as_14", "animal_science", "Crop", "Napier / Elephant Grass", "Damo ng Elepante", "Napier (Bis/Waray/Ilk)", "Cenchrus purpureus (Pennisetum)", "Poaceae (Forage)", "Top high-yield cut-and-carry grass forage for ruminants."),
        ExtendedScientificName("esn_as_15", "animal_science", "Crop", "Ipil-Ipil", "Ipil-ipil", "Ipil-ipil / Santa Elena", "Leucaena leucocephala", "Fabaceae (Forage)", "High-protein tree legume; watch mimosine toxicity if overfed."),
        ExtendedScientificName("esn_as_16", "animal_science", "Crop", "Madre de Cacao", "Kakawate", "Madre de Cacao (Bis/Waray)", "Gliricidia sepium", "Fabaceae (Forage)", "Protein fodder, living fence & SALT contour hedgerow tree."),

        // === AGRI ECONOMICS & EXTENSION — CLASSIC TERMS & LATIN MAXIMS ===
        ExtendedScientificName("esn_ae_1", "agri_economics", "Key Term", "All Else Held Constant", "Lahat ng Iba ay Pareho", "Ceteris paribus", "Ceteris paribus (Latin)", "Economic Principle", "Isolates own-price effects in Law of Demand & Supply."),
        ExtendedScientificName("esn_ae_2", "agri_economics", "Key Term", "Price-Taker Market", "Perpektong Kompetisyon", "Malayang Pamilihan", "Pure Competition (Many Sellers)", "Market Structure", "Identical farm goods (palay); MR = MC = Market Price."),
        ExtendedScientificName("esn_ae_3", "agri_economics", "Key Term", "Father of Economics", "Adam Smith (1776)", "Invisible Hand", "The Wealth of Nations", "Classical Economics", "Introduced market coordination via self-interest."),
        ExtendedScientificName("esn_ax_1", "agri_extension", "Key Term", "Common / Shared Meaning", "Komunikasyon", "Pakikipag-ugnayan", "Communis (Latin root)", "Extension Principle", "Basis of two-way SMCR + Feedback extension outreach."),
        ExtendedScientificName("esn_ax_2", "agri_extension", "Key Term", "Adult Learning Art", "Pagkatuto ng Nakatatanda", "Andragogy", "Andragogy (Malcolm Knowles)", "Adult Education", "Self-directed, experience-based farmer training (vs. Pedagogy)."),
        ExtendedScientificName("esn_ax_3", "agri_extension", "Key Term", "Adoption Stages", "Limang Yugto ng Pagtanggap", "AIETA", "Awareness–Interest–Eval–Trial–Adopt", "Diffusion Theory", "Paired with Rogers' 2.5 / 13.5 / 34 / 34 / 16% curve.")
    )

    val topProducers: List<RegionalTopProducer> = listOf(
        // === CROPS ===
        RegionalTopProducer("tp_c1", "Palay (Rice)", "Oryza sativa", "Crop", "Luzon", "Central Luzon (Region III), Cagayan Valley (Region II), Western Visayas (Region VI)", "Nueva Ecija ('Rice Granary of PH'), Isabela, Pangasinan, Iloilo, Tarlac", "Region III consistently leads national palay volume; Nueva Ecija hosts PhilRice headquarters!"),
        RegionalTopProducer("tp_c2", "Corn (Yellow & White)", "Zea mays", "Crop", "Luzon", "Cagayan Valley (Region II), Northern Mindanao (Region X), SOCCSKSARGEN (Region XII)", "Isabela ('Corn Granary of PH'), Bukidnon, South Cotabato, Cagayan", "Yellow corn dominates feed milling; white corn is a staple food in Visayas & Mindanao."),
        RegionalTopProducer("tp_c3", "Coconut", "Cocos nucifera", "Crop", "Mindanao", "Davao Region (Region XI), Zamboanga Peninsula (Region IX), Northern Mindanao (Region X), Eastern Visayas (Region VIII)", "Quezon (top Luzon province), Davao Oriental, Zamboanga del Norte, Leyte, Samar", "Mindanao supplies the largest share of PH copra and coconut oil exports."),
        RegionalTopProducer("tp_c4", "Banana (Cavendish & Saba)", "Musa spp.", "Crop", "Mindanao", "Davao Region (Region XI), Northern Mindanao (Region X), SOCCSKSARGEN (Region XII)", "Davao del Norte ('Banana Capital'), Bukidnon, Cotabato, Davao de Oro", "Davao Region produces over half of PH export Cavendish bananas."),
        RegionalTopProducer("tp_c5", "Sugarcane", "Saccharum officinarum", "Crop", "Visayas", "Western Visayas (Region VI / Negros Island Region), Northern Mindanao (Region X), CALABARZON (Region IV-A)", "Negros Occidental ('Sugarbowl of PH'), Bukidnon, Batangas, Iloilo", "Negros alone produces roughly half to two-thirds of Philippine raw sugar."),
        RegionalTopProducer("tp_c6", "Pineapple", "Ananas comosus", "Crop", "Mindanao", "Northern Mindanao (Region X), SOCCSKSARGEN (Region XII), Bicol (Region V)", "Bukidnon, South Cotabato (Polomolok), Camarines Norte ('Queen' Formosa pineapple)", "Mindanao dominates MD2/Smooth Cayenne exports; Camarines Norte is famous for sweet Queen."),
        RegionalTopProducer("tp_c7", "Mango (Carabao)", "Mangifera indica", "Crop", "Luzon", "Ilocos Region (Region I), Central Luzon (Region III), Zamboanga Peninsula (Region IX)", "Pangasinan, Zambales, Guimaras ('Mango Capital' — GI certified), Iloilo, Cebu", "Guimaras mango carries the Philippines' famed Geographical Indication sweet reputation."),
        RegionalTopProducer("tp_c8", "Abaca (Manila Hemp)", "Musa textilis", "Crop", "Visayas", "Bicol Region (Region V), Eastern Visayas (Region VIII), Caraga (Region XIII)", "Catanduanes ('Abaca Capital of PH'), Northern Samar, Leyte, Davao Oriental", "Bicol (Catanduanes) and Eastern Visayas anchor world-leading natural abaca fiber supply."),
        RegionalTopProducer("tp_c9", "Coffee", "Coffea spp.", "Crop", "Mindanao", "SOCCSKSARGEN (Region XII), Davao Region (Region XI), Northern Mindanao (Region X), BARMM", "Sultan Kudarat, Bukidnon, Cavite (Barako/Liberica), Batangas, Cordillera (Arabica)", "PH grows 4 types: Robusta (largest share), Arabica (highlands), Excelsa & Liberica (Barako)."),
        RegionalTopProducer("tp_c10", "Cacao", "Theobroma cacao", "Crop", "Mindanao", "Davao Region (Region XI), Northern Mindanao (Region X), Zamboanga Peninsula (Region IX)", "Davao City ('Cacao Capital of PH'), Davao del Sur, Davao de Oro, Bohol", "Davao Region generates roughly 75–80% of total Philippine cacao beans."),
        RegionalTopProducer("tp_c11", "Rubber", "Hevea brasiliensis", "Crop", "Mindanao", "Zamboanga Peninsula (Region IX), SOCCSKSARGEN (Region XII), BARMM", "Zamboanga Sibugay ('Rubber Capital'), North Cotabato, Basilan, Agusan del Sur", "Mindanao supplies virtually 100% of Philippine natural rubber production."),
        RegionalTopProducer("tp_c12", "Bulb Onion", "Allium cepa", "Crop", "Luzon", "Central Luzon (Region III), Ilocos Region (Region I), MIMAROPA (Region IV-B)", "Nueva Ecija (Bongabon — 'Onion Capital'), Mindoro Occidental, Pangasinan", "Short-day crop grown mainly during the cool dry season (Nov–Apr)."),
        RegionalTopProducer("tp_c13", "Garlic", "Allium sativum", "Crop", "Luzon", "Ilocos Region (Region I), MIMAROPA (Region IV-B), Cagayan Valley (Region II)", "Ilocos Norte ('Garlic Capital'), Mindoro Occidental, Batanes", "Propagated asexually via cloves; thrives in dry coastal sandy-loam soils."),
        RegionalTopProducer("tp_c14", "White Potato & Cabbage", "Solanum tuberosum / Brassica oleracea", "Crop", "Luzon", "Cordillera Administrative Region (CAR), Northern Mindanao (Region X), Davao Region", "Benguet ('Salad Bowl of PH'), Mountain Province, Bukidnon (Impasugong)", "Cool high-elevation climates reduce heat stress for temperate vegetables."),
        RegionalTopProducer("tp_c15", "Tobacco", "Nicotiana tabacum", "Crop", "Luzon", "Ilocos Region (Region I), Cagayan Valley (Region II)", "Ilocos Sur, Ilocos Norte, La Union, Isabela, Cagayan", "Avoid excessive chloride (0-0-60 MOP) fertilizers on tobacco leaves!"),
        RegionalTopProducer("tp_c16", "Sweet Potato (Camote)", "Ipomoea batatas", "Crop", "Visayas", "Eastern Visayas (Region VIII), Bicol Region (Region V), Central Luzon (Region III)", "Leyte, Samar, Tarlac, Albay, Camarines Sur", "Vital typhoon-resilient food security crop across Visayas and Bicol."),
        RegionalTopProducer("tp_c17", "Cassava", "Manihot esculenta", "Crop", "Mindanao", "BARMM, Northern Mindanao (Region X), Cagayan Valley (Region II)", "Bukidnon, Lanao del Sur, Basilan, Isabela, Sulu", "Major starch, animal feed, and food crop grown on upland slopes."),
        RegionalTopProducer("tp_c18", "Tomato & Eggplant", "Solanum lycopersicum / S. melongena", "Crop", "Luzon", "Ilocos Region (Region I), Northern Mindanao (Region X), Central Luzon (Region III)", "Pangasinan, Ilocos Norte, Bukidnon, Nueva Ecija, Batangas", "Top high-volume Solanaceous vegetables in Philippine lowland & mid-elevation farms."),
        RegionalTopProducer("tp_c19", "Calamansi", "Citrus × microcarpa", "Crop", "Luzon", "MIMAROPA (Region IV-B), Central Luzon (Region III), Zamboanga Peninsula", "Oriental Mindoro ('Calamansi Capital'), Nueva Ecija, Bulacan", "Popular fresh citrus condiment & beverage crop across the archipelago."),
        RegionalTopProducer("tp_c20", "Durian", "Durio zibethinus", "Crop", "Mindanao", "Davao Region (Region XI), SOCCSKSARGEN (Region XII), Caraga", "Davao City, Davao del Sur, North Cotabato", "Puyat is the most commercially planted durian cultivar in Davao."),
        RegionalTopProducer("tp_c21", "Lanzones", "Lansium domesticum", "Crop", "Mindanao", "Northern Mindanao (Region X), CALABARZON (Region IV-A), Davao Region", "Camiguin Island ('Lanzones Capital'), Laguna (Paete), Misamis Oriental", "Sweet Camiguin lanzones thrives in rich volcanic ash soils (Andisols)."),

        // === ANIMALS & LIVESTOCK ===
        RegionalTopProducer("tp_a1", "Swine (Hogs / Pork)", "Sus scrofa domesticus", "Animal", "Luzon", "CALABARZON (Region IV-A), Central Luzon (Region III), Central Visayas (Region VII), Northern Mindanao (Region X)", "Batangas, Bulacan, Tarlac, Cebu, Bukidnon", "Traditional stronghold regions near Metro Manila & Cebu markets; watch ASF shifts."),
        RegionalTopProducer("tp_a2", "Broiler & Native Chicken", "Gallus gallus domesticus", "Animal", "Luzon", "Central Luzon (Region III), CALABARZON (Region IV-A), Northern Mindanao (Region X), Western Visayas (Region VI)", "Bulacan, Nueva Ecija, Batangas, Pampanga, Iloilo, Bukidnon", "Region III & IV-A lead commercial broiler integration due to proximity to feed mills & Manila."),
        RegionalTopProducer("tp_a3", "Layer Chicken Eggs", "Gallus gallus domesticus", "Animal", "Luzon", "CALABARZON (Region IV-A), Central Luzon (Region III), Central Visayas (Region VII)", "Batangas (San Jose — 'Egg Basket of PH'), Pampanga, Tarlac, Cebu", "San Jose, Batangas produces a huge share of daily table eggs nationwide."),
        RegionalTopProducer("tp_a4", "Beef & Dairy Cattle", "Bos taurus / Bos indicus", "Animal", "Luzon", "Northern Mindanao (Region X), Ilocos Region (Region I), CALABARZON (Region IV-A), Central Visayas (Region VII)", "Bukidnon, Batangas, Pangasinan, Masbate ('Cattle Country'), Cebu", "Masbate hosts major ranches; Bukidnon & Batangas anchor commercial dairy/feedlots."),
        RegionalTopProducer("tp_a5", "Philippine Carabao", "Bubalus bubalis", "Animal", "Visayas", "Western Visayas (Region VI), Cagayan Valley (Region II), Central Luzon (Region III), Bicol (Region V)", "Iloilo, Negros Occidental, Isabela, Nueva Ecija (PCC HQ), Cagayan", "Science City of Muñoz, Nueva Ecija houses the Philippine Carabao Center (PCC)."),
        RegionalTopProducer("tp_a6", "Goat (Chevon & Dairy)", "Capra hircus", "Animal", "Luzon", "Ilocos Region (Region I), Central Visayas (Region VII), Western Visayas (Region VI), SOCCSKSARGEN (Region XII)", "Pangasinan, Cebu, Iloilo, South Cotabato, Tarlac", "Strong backyard ruminant across dry coastal & rolling hills of Ilocos and Visayas."),
        RegionalTopProducer("tp_a7", "Duck & Balut Eggs", "Anas platyrhynchos", "Animal", "Luzon", "Central Luzon (Region III), SOCCSKSARGEN (Region XII), Cagayan Valley (Region II), CALABARZON", "Pampanga, Nueva Ecija, Laguna (Victoria/Pateros heritage), Sultan Kudarat", "Victoria (Laguna) & Pateros are historically famed for balut & salted duck eggs.")
    )
}
