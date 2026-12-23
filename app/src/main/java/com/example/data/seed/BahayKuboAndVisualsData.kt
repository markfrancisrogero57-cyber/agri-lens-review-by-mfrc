package com.example.data.seed

import com.example.data.model.BahayKuboPlant
import com.example.data.model.VisualFlashcardItem

object BahayKuboAndVisualsData {

    const val BAHAY_KUBO_LYRICS: String =
        "Bahay kubo, kahit munti\n" +
        "Ang halaman doon ay sari-sari.\n" +
        "Singkamas at talong, sigarilyas at mani\n" +
        "Sitaw, bataw, patani.\n\n" +
        "Kundol, patola, upo't kalabasa\n" +
        "At saka mayroon pang labanos, mustasa,\n" +
        "Sibuyas, kamatis, bawang at luya\n" +
        "Sa paligid-ligid ay puro linga."

    const val BAHAY_KUBO_SCIENTIFIC_LYRICS: String =
        "Bahay kubo, kahit munti\n" +
        "Ang halaman doon ay sari-sari:\n" +
        "Pachyrhizus erosus, Solanum melongena,\n" +
        "Psophocarpus tetragonolobus, Arachis hypogaea,\n" +
        "Vigna unguiculata, Lablab purpureus, Phaseolus lunatus.\n\n" +
        "Benincasa hispida, Luffa acutangula,\n" +
        "Lagenaria siceraria, Cucurbita moschata,\n" +
        "At saka mayroon pang Raphanus sativus, Brassica juncea,\n" +
        "Allium cepa, Solanum lycopersicum,\n" +
        "Allium sativum, Zingiber officinale,\n" +
        "Sa paligid-ligid ay puro Sesamum indicum!"

    val bahayKuboPlants: List<BahayKuboPlant> = listOf(
        BahayKuboPlant(
            id = "bk_01", order = 1,
            tagalogName = "Singkamas",
            englishName = "Jicama / Mexican Turnip",
            scientificName = "Pachyrhizus erosus",
            family = "Fabaceae (Leguminosae)",
            category = "Root / Tuber",
            ediblePart = "Taproot (tuberous root)",
            aleFact = "A rare leguminous root crop that fixes atmospheric N₂. Note: the mature seeds and pods contain rotenone (toxic!)."
        ),
        BahayKuboPlant(
            id = "bk_02", order = 2,
            tagalogName = "Talong",
            englishName = "Eggplant / Brinjal / Aubergine",
            scientificName = "Solanum melongena",
            family = "Solanaceae",
            category = "Fruit Vegetable",
            ediblePart = "Immature fruit (berry)",
            aleFact = "Key host of Eggplant Fruit & Shoot Borer (Leucinodes orbonalis) and Bacterial Wilt (Ralstonia solanacearum). Also basis of Bt Talong."
        ),
        BahayKuboPlant(
            id = "bk_03", order = 3,
            tagalogName = "Sigarilyas",
            englishName = "Winged Bean / Goa Bean",
            scientificName = "Psophocarpus tetragonolobus",
            family = "Fabaceae (Leguminosae)",
            category = "Legume / Pod",
            ediblePart = "Tender 4-winged pods, leaves, flowers, tubers, seeds",
            aleFact = "Called the 'One-Stalk Supermarket' because nearly every part is edible and exceptionally rich in protein."
        ),
        BahayKuboPlant(
            id = "bk_04", order = 4,
            tagalogName = "Mani",
            englishName = "Peanut / Groundnut",
            scientificName = "Arachis hypogaea",
            family = "Fabaceae (Leguminosae)",
            category = "Legume / Pod",
            ediblePart = "Seeds inside underground pods",
            aleFact = "Famous for geocarpy — fertilized pegs bend downward into the soil to develop pods. Prone to Aspergillus flavus (aflatoxin) if poorly dried."
        ),
        BahayKuboPlant(
            id = "bk_05", order = 5,
            tagalogName = "Sitaw",
            englishName = "Yardlong Bean / String Bean",
            scientificName = "Vigna unguiculata subsp. sesquipedalis",
            family = "Fabaceae (Leguminosae)",
            category = "Legume / Pod",
            ediblePart = "Immature long slender pods",
            aleFact = "Warm-season climbing legume requiring trellising; closely related to cowpea (V. unguiculata) and fixes N₂ with Bradyrhizobium."
        ),
        BahayKuboPlant(
            id = "bk_06", order = 6,
            tagalogName = "Bataw",
            englishName = "Hyacinth Bean / Lablab Bean",
            scientificName = "Lablab purpureus",
            family = "Fabaceae (Leguminosae)",
            category = "Legume / Pod",
            ediblePart = "Young flat pods and cooked seeds",
            aleFact = "Drought-tolerant tropical legume also valued as a high-protein green manure, cover crop, and livestock forage."
        ),
        BahayKuboPlant(
            id = "bk_07", order = 7,
            tagalogName = "Patani",
            englishName = "Lima Bean / Butter Bean",
            scientificName = "Phaseolus lunatus",
            family = "Fabaceae (Leguminosae)",
            category = "Legume / Pod",
            ediblePart = "Immature or dry mature seeds",
            aleFact = "Classic example in Philippine botany of epigeal germination. Wild colored seeds contain cyanogenic glycosides — always cook thoroughly."
        ),
        BahayKuboPlant(
            id = "bk_08", order = 8,
            tagalogName = "Kundol",
            englishName = "Winter Melon / Wax Gourd",
            scientificName = "Benincasa hispida",
            family = "Cucurbitaceae",
            category = "Fruit Vegetable",
            ediblePart = "Mature fruit (pepo)",
            aleFact = "Forms a protective white waxy bloom when mature, giving it months of room-temperature shelf life (used in soups and candied treats)."
        ),
        BahayKuboPlant(
            id = "bk_09", order = 9,
            tagalogName = "Patola",
            englishName = "Ridge Gourd / Luffa / Sponge Gourd",
            scientificName = "Luffa acutangula (ridged) / Luffa aegyptiaca (smooth)",
            family = "Cucurbitaceae",
            category = "Fruit Vegetable",
            ediblePart = "Immature fruit; dried fibrous skeleton as sponge",
            aleFact = "Monoecious vine (separate male and female flowers on the same plant). Board favorite: compare L. acutangula (10 sharp ridges) vs. L. cylindrica/aegyptiaca."
        ),
        BahayKuboPlant(
            id = "bk_10", order = 10,
            tagalogName = "Upo",
            englishName = "Bottle Gourd / Calabash",
            scientificName = "Lagenaria siceraria",
            family = "Cucurbitaceae",
            category = "Fruit Vegetable",
            ediblePart = "Immature fleshy fruit",
            aleFact = "Uniquely produces white night-blooming flowers (most cucurbits are yellow!), pollinated mainly by moths and bees."
        ),
        BahayKuboPlant(
            id = "bk_11", order = 11,
            tagalogName = "Kalabasa",
            englishName = "Squash / Tropical Pumpkin",
            scientificName = "Cucurbita moschata",
            family = "Cucurbitaceae",
            category = "Fruit Vegetable",
            ediblePart = "Fruit, young shoots, flowers, and seeds",
            aleFact = "Rich in beta-carotene (Vitamin A precursor). Major cucurbit pest: Melon Fly (Zeugodacus cucurbitae) and Powdery Mildew."
        ),
        BahayKuboPlant(
            id = "bk_12", order = 12,
            tagalogName = "Labanos",
            englishName = "Daikon / White Radish",
            scientificName = "Raphanus sativus var. longipinnatus",
            family = "Brassicaceae (Cruciferae)",
            category = "Root / Tuber",
            ediblePart = "Enlarged white fleshy taproot",
            aleFact = "Cool-season root brassica vulnerable to Diamondback Moth (Plutella xylostella) and soft rot if grown in waterlogged clay."
        ),
        BahayKuboPlant(
            id = "bk_13", order = 13,
            tagalogName = "Mustasa",
            englishName = "Mustard Greens / Indian Mustard",
            scientificName = "Brassica juncea",
            family = "Brassicaceae (Cruciferae)",
            category = "Leafy Vegetable",
            ediblePart = "Leaves and tender stems",
            aleFact = "Distinctive spicy bite comes from glucosinolates (sinigrin). Fast-maturing leafy crop (25–35 days) suited to home and urban gardening."
        ),
        BahayKuboPlant(
            id = "bk_14", order = 14,
            tagalogName = "Sibuyas",
            englishName = "Bulb Onion",
            scientificName = "Allium cepa",
            family = "Amaryllidaceae (Alliaceae)",
            category = "Bulb / Spice",
            ediblePart = "Fleshy swollen leaf bases (bulb)",
            aleFact = "Day-length sensitive (short-day cultivars in PH like Red Pinoy/Batanes). Harvested when ~70–80% of tops fall over, then cured before storage."
        ),
        BahayKuboPlant(
            id = "bk_15", order = 15,
            tagalogName = "Kamatis",
            englishName = "Tomato",
            scientificName = "Solanum lycopersicum",
            family = "Solanaceae",
            category = "Fruit Vegetable",
            ediblePart = "Fruit (botanical berry)",
            aleFact = "Rich in lycopene. Calcium deficiency causes Blossom-End Rot (BER) — classic Soil Science + Crop Science board exam overlap!"
        ),
        BahayKuboPlant(
            id = "bk_16", order = 16,
            tagalogName = "Bawang",
            englishName = "Garlic",
            scientificName = "Allium sativum",
            family = "Amaryllidaceae (Alliaceae)",
            category = "Bulb / Spice",
            ediblePart = "Compound bulb composed of cloves",
            aleFact = "Propagated vegetatively using cloves (asexual). Famous Ilocos/Batanes dry-season crop; pungent compound is allicin."
        ),
        BahayKuboPlant(
            id = "bk_17", order = 17,
            tagalogName = "Luya",
            englishName = "Ginger",
            scientificName = "Zingiber officinale",
            family = "Zingiberaceae",
            category = "Bulb / Spice",
            ediblePart = "Underground modified stem (rhizome)",
            aleFact = "Frequently tested morphology trick: ginger is a RHIZOME (modified stem with nodes/buds), NOT a true root! Propagated via seed pieces."
        ),
        BahayKuboPlant(
            id = "bk_18", order = 18,
            tagalogName = "Linga",
            englishName = "Sesame",
            scientificName = "Sesamum indicum",
            family = "Pedaliaceae",
            category = "Oilseed",
            ediblePart = "Oil-rich seeds inside capsules",
            aleFact = "One of the world's oldest oilseed crops (~50% oil). Drought-tolerant and closes the classic song: 'Sa paligid-ligid ay puro linga!'"
        )
    )

    val visualFlashcards: List<VisualFlashcardItem> = listOf(
        // === PESTS & WEEDS (4 cards using img_visual_pests_weeds) ===
        VisualFlashcardItem(
            id = "vf_pw_1",
            category = "Pests & Weeds",
            drawableKey = "img_visual_pests_weeds",
            panelBadge = "Panel 1 • Top-Left",
            frontPrompt = "Identify this major brown rice sucking insect that causes circular 'hopperburn' patches and transmits Grassy Stunt Virus.",
            answerTitle = "Brown Planthopper (BPH)",
            scientificName = "Nilaparvata lugens",
            keyTraits = listOf(
                "Feeds at the lower base of rice tillers near the waterline",
                "Brown wedge-shaped body with piercing-sucking mouthparts",
                "Resurgence linked to overuse of broad-spectrum insecticides killing spiders/mirid bugs"
            ),
            aleTip = "Vector of Grassy Stunt & Ragged Stunt viruses — avoid excessive N and unnecessary early sprays!"
        ),
        VisualFlashcardItem(
            id = "vf_pw_2",
            category = "Pests & Weeds",
            drawableKey = "img_visual_pests_weeds",
            panelBadge = "Panel 2 • Top-Right",
            frontPrompt = "Name the invasive corn whorl caterpillar showing an inverted 'Y' on its head and 4 dark dots forming a square near its tail.",
            answerTitle = "Fall Armyworm (FAW)",
            scientificName = "Spodoptera frugiperda",
            keyTraits = listOf(
                "Distinct inverted 'Y' suture on the brown head capsule",
                "Four black tubercles arranged in a square on the 8th abdominal segment",
                "Chews ragged windowpane holes and leaves sawdust-like frass in corn whorls"
            ),
            aleTip = "Top recent ALE pest question — scout early whorl stage and combine biocontrol (Trichogramma) with IPM."
        ),
        VisualFlashcardItem(
            id = "vf_pw_3",
            category = "Pests & Weeds",
            drawableKey = "img_visual_pests_weeds",
            panelBadge = "Panel 3 • Bottom-Left",
            frontPrompt = "Identify this bright green wedge-shaped rice insect notorious as the primary vector of Rice Tungro Virus.",
            answerTitle = "Green Leafhopper (GLH)",
            scientificName = "Nephotettix virescens",
            keyTraits = listOf(
                "Bright lime-green body often with black wing tips (males)",
                "Jumps sideways/diagonally when rice leaves are disturbed",
                "Transmits both RTBV (bacilliform) and RTSV (spherical) causing Tungro"
            ),
            aleTip = "Use synchronous planting and resistant varieties (NSIC Rc) to break the GLH–Tungro cycle."
        ),
        VisualFlashcardItem(
            id = "vf_pw_4",
            category = "Pests & Weeds",
            drawableKey = "img_visual_pests_weeds",
            panelBadge = "Panel 4 • Bottom-Right",
            frontPrompt = "Identify the 'World's Worst Weed' shown with a solid triangular stem and chained underground tubers (Mutha).",
            answerTitle = "Purple Nutsedge (Mutha)",
            scientificName = "Cyperus rotundus",
            keyTraits = listOf(
                "Solid triangular (3-angled) stem — 'Sedges have edges!'",
                "Glossy dark green leaves arranged in 3 ranks (tristichous)",
                "Reproduces mainly by dormant underground tuber chains (rhizomes)"
            ),
            aleTip = "Compare with grasses (round hollow stem with distinct nodes) and rushes (round solid stem)."
        ),

        // === PLANT DISEASES (4 cards using img_visual_plant_diseases) ===
        VisualFlashcardItem(
            id = "vf_pd_1",
            category = "Plant Diseases",
            drawableKey = "img_visual_plant_diseases",
            panelBadge = "Panel 1 • Top-Left",
            frontPrompt = "Identify this fungal rice disease characterized by diamond/spindle-shaped lesions with gray centers and dark brown borders.",
            answerTitle = "Rice Blast",
            scientificName = "Magnaporthe oryzae (Pyricularia oryzae)",
            keyTraits = listOf(
                "Diamond- or eye-shaped leaf spots with whitish-gray center",
                "Also infects nodes and panicle neck ('neck blast' causing white empty panicles)",
                "Favored by cool nights, high humidity, heavy dew, and excessive Nitrogen"
            ),
            aleTip = "Classic diagnostic shape: DIAMOND lesion = Blast; wavy edge streak = Bacterial Leaf Blight."
        ),
        VisualFlashcardItem(
            id = "vf_pd_2",
            category = "Plant Diseases",
            drawableKey = "img_visual_plant_diseases",
            panelBadge = "Panel 2 • Top-Right",
            frontPrompt = "Name this bacterial rice disease showing yellow-to-white wavy streaks drying inward along the leaf margins.",
            answerTitle = "Bacterial Leaf Blight (BLB)",
            scientificName = "Xanthomonas oryzae pv. oryzae",
            keyTraits = listOf(
                "Water-soaked marginal stripes that turn yellow/straw-colored with wavy edges",
                "Seedling phase called 'kresek' (systemic wilting and death)",
                "Spreads rapidly during typhoons, driving rain, and leaf wounding"
            ),
            aleTip = "Because it is a BACTERIUM, regular fungicides do NOT control BLB — plant resistant cultivars."
        ),
        VisualFlashcardItem(
            id = "vf_pd_3",
            category = "Plant Diseases",
            drawableKey = "img_visual_plant_diseases",
            panelBadge = "Panel 3 • Bottom-Left",
            frontPrompt = "Identify this viral disease causing stunted rice hills with yellow-orange leaf discoloration compared beside healthy green hills.",
            answerTitle = "Rice Tungro Disease",
            scientificName = "RTBV + RTSV (Dual Virus Complex)",
            keyTraits = listOf(
                "Yellow to bright orange leaf discoloration starting from leaf tips",
                "Severe stunting, reduced tillering, and delayed/empty panicles",
                "Transmitted exclusively in a semi-persistent manner by Green Leafhopper (GLH)"
            ),
            aleTip = "Always remember: Tungro requires TWO viruses (RTBV for symptoms + RTSV for insect transmission)."
        ),
        VisualFlashcardItem(
            id = "vf_pd_4",
            category = "Plant Diseases",
            drawableKey = "img_visual_plant_diseases",
            panelBadge = "Panel 4 • Bottom-Right",
            frontPrompt = "Name the simple field test in clear water shown here where milky white strands stream downward from a cut wilting stem.",
            answerTitle = "Bacterial Wilt (Ooze / Streaming Test)",
            scientificName = "Ralstonia solanacearum",
            keyTraits = listOf(
                "Sudden green wilt of tomato, eggplant, or pepper even in moist soil",
                "Cut lower stem dipped in clear water releases milky white bacterial threads",
                "Plugged xylem vessels block water movement upward"
            ),
            aleTip = "Guaranteed board exam differentiator: FUNGAL wilt (Fusarium) shows vascular browning, NO milky ooze!"
        ),

        // === ANIMAL BREEDS (4 cards using img_visual_animal_breeds) ===
        VisualFlashcardItem(
            id = "vf_ab_1",
            category = "Animal Breeds",
            drawableKey = "img_visual_animal_breeds",
            panelBadge = "Panel 1 • Top-Left",
            frontPrompt = "Identify this solid white pig breed with erect ears, famous as the 'Mother Breed' for large litter size and milk production.",
            answerTitle = "Large White (Yorkshire)",
            scientificName = "Sus scrofa domesticus",
            keyTraits = listOf(
                "Solid white coat and skin; alert, erect (upright) ears",
                "Long body, slightly dished face, superior maternal instincts",
                "Crossed with Landrace to produce prolific F1 commercial sows in PH"
            ),
            aleTip = "Ear trick: Large White = ERECT ears; Landrace = LONG DROOPING ears covering the eyes."
        ),
        VisualFlashcardItem(
            id = "vf_ab_2",
            category = "Animal Breeds",
            drawableKey = "img_visual_animal_breeds",
            panelBadge = "Panel 2 • Top-Right",
            frontPrompt = "Name this cherry-red/golden pig breed with drooping ears prized as a terminal sire for growth rate and pork marbling.",
            answerTitle = "Duroc",
            scientificName = "Sus scrofa domesticus",
            keyTraits = listOf(
                "Color ranges from golden yellow to dark cherry red ('Red Power')",
                "Medium-sized drooping ears; strong legs and arched back",
                "Excellent feed conversion, rapid ADG, and superior meat tenderness"
            ),
            aleTip = "Typical 3-way cross in Philippine swine farms: Duroc boar × (Landrace × Large White) sow."
        ),
        VisualFlashcardItem(
            id = "vf_ab_3",
            category = "Animal Breeds",
            drawableKey = "img_visual_animal_breeds",
            panelBadge = "Panel 3 • Bottom-Left",
            frontPrompt = "Compare these two large ruminants: the #1 milk-volume dairy cow (black & white) vs. the Philippine swamp draft animal (slate gray).",
            answerTitle = "Holstein Friesian & Philippine Carabao",
            scientificName = "Bos taurus  •  Bubalus bubalis",
            keyTraits = listOf(
                "Holstein Friesian: black-and-white patches; highest milk volume (~283d gestation)",
                "Carabao: dark slate-gray, swept-back horns; heat/mud tolerant (~315d gestation)",
                "Carabao milk has much higher butterfat (~7–8%) than Holstein (~3.5%)"
            ),
            aleTip = "Carabao stays pregnant ~1 full month longer than cattle (315 days vs. 283 days)!"
        ),
        VisualFlashcardItem(
            id = "vf_ab_4",
            category = "Animal Breeds",
            drawableKey = "img_visual_animal_breeds",
            panelBadge = "Panel 4 • Bottom-Right",
            frontPrompt = "Identify this sleek white laying hen with prominent white earlobes — the world's top commercial white-egg layer.",
            answerTitle = "Single Comb White Leghorn",
            scientificName = "Gallus gallus domesticus",
            keyTraits = listOf(
                "Mediterranean class; small body, bright white feathers, large red comb",
                "White earlobes reliably signal WHITE eggshells",
                "Low feed intake per dozen eggs; mostly non-broody"
            ),
            aleTip = "Earlobe rule: White earlobe = white egg; Red earlobe (e.g., Rhode Island Red) = brown egg."
        ),

        // === SOIL & FERTILIZERS (4 cards using img_visual_soil_fertilizer) ===
        VisualFlashcardItem(
            id = "vf_sf_1",
            category = "Soil & Fertilizers",
            drawableKey = "img_visual_soil_fertilizer",
            panelBadge = "Panel 1 • Top-Left",
            frontPrompt = "Name the master soil horizons from top surface down to solid bedrock, including the leached pale layer and accumulation zone.",
            answerTitle = "O – A – E – B – C – R Soil Profile",
            scientificName = "Soil Taxonomy / Pedology",
            keyTraits = listOf(
                "O: Organic litter  •  A: Dark mineral topsoil rich in humus",
                "E: Eluviation (EXIT / leached pale gray-brown layer)",
                "B: Illuviation (BANK / clay, Fe, Al oxide accumulation)  •  C: Parent rock  •  R: Bedrock"
            ),
            aleTip = "Solum = A + (E) + B; Regolith = A + (E) + B + C (all loose material above solid R bedrock)."
        ),
        VisualFlashcardItem(
            id = "vf_sf_2",
            category = "Soil & Fertilizers",
            drawableKey = "img_visual_soil_fertilizer",
            panelBadge = "Panel 2 • Top-Right",
            frontPrompt = "Compare these three soil texture classes shown settling in jars: coarse gritty bottom, balanced middle, and slow-settling silky fine top.",
            answerTitle = "Sand, Loam & Clay Textures",
            scientificName = "USDA Particle Size Classes",
            keyTraits = listOf(
                "Sand (2.0–0.05 mm): gritty, fast draining, very low CEC & water retention",
                "Silt (0.05–0.002 mm): smooth/floury feel; Loam balances sand, silt & clay",
                "Clay (<0.002 mm): sticky/plastic when wet; highest surface area, CEC & buffering"
            ),
            aleTip = "Stokes' Law: bigger/heavier sand particles settle FIRST; fine clay stays suspended longest."
        ),
        VisualFlashcardItem(
            id = "vf_sf_3",
            category = "Soil & Fertilizers",
            drawableKey = "img_visual_soil_fertilizer",
            panelBadge = "Panel 3 • Bottom-Left",
            frontPrompt = "Identify these smooth, bright white spherical prills containing the highest solid Nitrogen grade (46-0-0).",
            answerTitle = "Urea Fertilizer (46-0-0)",
            scientificName = "CO(NH₂)₂ (Carbamide)",
            keyTraits = listOf(
                "Highest solid synthetic N source (46% N); very water-soluble and hygroscopic",
                "Undergoes hydrolysis via urease enzyme → ammonium carbonate → raises local pH",
                "Prone to volatilization loss as NH₃ gas if left uncovered on dry/alkaline soil"
            ),
            aleTip = "Always incorporate Urea into moist soil or split-apply to cut volatilization losses."
        ),
        VisualFlashcardItem(
            id = "vf_sf_4",
            category = "Soil & Fertilizers",
            drawableKey = "img_visual_soil_fertilizer",
            panelBadge = "Panel 4 • Bottom-Right",
            frontPrompt = "Identify the two contrasting granules: dark gray/brown N-P basal granules (16-20-0) vs. reddish-pink K crystals (0-0-60).",
            answerTitle = "Ammophos (16-20-0) & Muriate of Potash (0-0-60)",
            scientificName = "Monoammonium Phosphate+AS  •  KCl",
            keyTraits = listOf(
                "Ammophos (16-20-0): 16% N and 20% P₂O₅ — ideal basal starter fertilizer for rice/corn",
                "MOP (0-0-60): Potassium chloride (KCl) — highest solid K grade (60% K₂O); reddish due to iron trace",
                "Avoid heavy KCl on chloride-sensitive crops like tobacco (causes poor leaf burning)"
            ),
            aleTip = "Fertilizer math order: solve P (16-20-0) or Complete (14-14-14) FIRST, then top up N with Urea (46-0-0)!"
        ),

        // === BAHAY KUBO BONUS PLATES (4 cards using img_visual_bahay_kubo) ===
        VisualFlashcardItem(
            id = "vf_bk_1",
            category = "Bahay Kubo",
            drawableKey = "img_visual_bahay_kubo",
            panelBadge = "Garden Overview • Solanaceae",
            frontPrompt = "From the Bahay Kubo garden: identify the two Solanaceae fruit vegetables named in the song and give their scientific names.",
            answerTitle = "Talong & Kamatis",
            scientificName = "Solanum melongena  •  Solanum lycopersicum",
            keyTraits = listOf(
                "Talong (Eggplant): Solanum melongena — host of Bt Talong innovation",
                "Kamatis (Tomato): Solanum lycopersicum — rich in lycopene; Ca deficiency = BER",
                "Both share susceptibility to Bacterial Wilt (Ralstonia solanacearum)"
            ),
            aleTip = "Avoid rotating tomato right after eggplant or pepper — rotate with rice, corn, or legumes."
        ),
        VisualFlashcardItem(
            id = "vf_bk_2",
            category = "Bahay Kubo",
            drawableKey = "img_visual_bahay_kubo",
            panelBadge = "Trellis Area • Cucurbitaceae",
            frontPrompt = "Which four Cucurbitaceae vine crops appear back-to-back in the 2nd stanza of Bahay Kubo?",
            answerTitle = "Kundol, Patola, Upo & Kalabasa",
            scientificName = "Benincasa • Luffa • Lagenaria • Cucurbita",
            keyTraits = listOf(
                "Kundol: Benincasa hispida (winter melon with white wax bloom)",
                "Patola: Luffa acutangula (ridged) / L. aegyptiaca (smooth)",
                "Upo: Lagenaria siceraria (unique white night-blooming flowers) • Kalabasa: Cucurbita moschata"
            ),
            aleTip = "Classic ALE distinction: Upo (bottle gourd) has WHITE flowers; most other cucurbits have YELLOW."
        ),
        VisualFlashcardItem(
            id = "vf_bk_3",
            category = "Bahay Kubo",
            drawableKey = "img_visual_bahay_kubo",
            panelBadge = "Bean Beds • Fabaceae",
            frontPrompt = "Name all 6 Fabaceae (legume) crops mentioned in Bahay Kubo — including the unexpected root crop!",
            answerTitle = "Singkamas, Sigarilyas, Mani, Sitaw, Bataw & Patani",
            scientificName = "Pachyrhizus • Psophocarpus • Arachis • Vigna • Lablab • Phaseolus",
            keyTraits = listOf(
                "Singkamas (Pachyrhizus erosus) is a tuberous root legume",
                "Mani (Arachis hypogaea) forms pods underground (geocarpy)",
                "All 6 host Rhizobium/Bradyrhizobium bacteria to fix atmospheric N₂"
            ),
            aleTip = "Singkamas = the famous trick question: 'Which root crop in Bahay Kubo belongs to Fabaceae?'"
        ),
        VisualFlashcardItem(
            id = "vf_bk_4",
            category = "Bahay Kubo",
            drawableKey = "img_visual_bahay_kubo",
            panelBadge = "Spice Corner • Modified Organs",
            frontPrompt = "From the last two lines of Bahay Kubo, distinguish Sibuyas, Bawang, Luya, and Linga by edible plant organ.",
            answerTitle = "Bulbs, Rhizome & Oilseed",
            scientificName = "Allium cepa • Allium sativum • Zingiber officinale • Sesamum indicum",
            keyTraits = listOf(
                "Sibuyas (onion) & Bawang (garlic): true BULBS (swollen fleshy leaf bases)",
                "Luya (ginger): RHIZOME (horizontal underground stem with nodes, NOT a root)",
                "Linga (sesame): oilseed in Pedaliaceae family (~50% oil)"
            ),
            aleTip = "Don't confuse ginger (rhizome/stem) with sweet potato (storage root) or potato (stem tuber)!"
        )
    )
}
