package com.example.data.seed

import com.example.data.model.Lesson

/**
 * Additional bilingual, TOS-aligned review lessons ensuring every single one of the
 * 39 official PRC ALE TOS topics across all 6 major subjects is thoroughly covered.
 */
object TosCoverageLessons {

    val existingLessonTosMap: Map<String, String> = mapOf(
        // Crop Science
        "cs_1" to "Growth and Development (9 items)",
        "cs_2" to "Crop Improvement (16 items)",
        "cs_3" to "Production Practices (15 items)",
        // Soil Science
        "ss_1" to "Soil Development (25 items)",
        "ss_2" to "Physical Properties (15 items)",
        "ss_3" to "Chemical Properties (27 items)",
        // Crop Protection
        "cp_1" to "Pest Management (50 items)",
        "cp_2" to "Plant Pathogens (18 items)",
        "cp_3" to "Arthropods, Vertebrates, and Beneficials (17 items)",
        // Animal Science
        "as_1" to "Animal Nutrition (12 items)",
        "as_2" to "Genetics and Breeding (10 items)",
        "as_3" to "Production and Management (50 items)",
        // Agricultural Economics
        "ae_1" to "Microeconomics (30 items)",
        "ae_2" to "Microeconomics (30 items)",
        "ae_3" to "Agricultural Marketing (30 items)",
        // Agricultural Extension
        "ax_1" to "Extension Overview (9 items)",
        "ax_2" to "Frameworks (20 items)",
        "ax_3" to "Diffusion and Adoption (12 items)"
    )

    val tosAdditionalLessons: List<Lesson> = listOf(
        // === CROP SCIENCE (covers remaining 6 TOS topics) ===
        Lesson(
            id = "cs_4", subjectId = "crop_science", order = 4,
            titleEn = "Nature of Agriculture & Philippine Programs",
            titleFil = "Kalikasan ng Agrikultura at mga Programa sa Pilipinas",
            readMinutes = 5,
            tosTopic = "Nature of Agriculture (9 items)",
            shortNotesEn = "Covers agricultural history, Philippine agriculture trends, biotechnology, plant patents/PVP (RA 9168), and major DA/PhilRice/BPI programs.",
            shortNotesFil = "Kasaysayan ng agrikultura, kalagayan sa Pilipinas, bioteknolohiya, patent ng halaman (RA 9168), at mga programa ng gobyerno.",
            simpleNotesEn = "Agriculture feeds the country. Laws like RA 9168 protect new plant varieties. Government agencies like DA, PhilRice, and BPI help farmers grow more food.",
            simpleNotesFil = "Pinapakain ng agrikultura ang bansa. Pinoprotektahan ng RA 9168 ang mga bagong barayti ng halaman at tumutulong ang DA at PhilRice sa mga magsasaka.",
            detailedLecture = """Key Pillars for the ALE:
• Evolution: Hunting-gathering → Settled farming → Green Revolution (IR8, 1966) → Precision & Climate-Smart Agriculture.
• Philippine Situation: High smallholder ratio, aging farmers, typhoon vulnerability, and rice/corn/coconut/banana dominance.
• Key Laws & IP: RA 9168 (Plant Variety Protection Act), RA 8435 (AFMA), RA 7308 (Seed Industry Development Act), RA 10068 / RA 11511 (Organic Agriculture).
• Biotechnology: Tissue culture, MAS (Marker-Assisted Selection), GM crops (Bt corn, Golden Rice) regulated under JDC biosafety rules.""",
            stepByStepGuide = listOf(
                "Memorize landmark crop laws: RA 7308 (Seeds), RA 9168 (PVP), RA 10068/11511 (Organic).",
                "Distinguish DUS criteria for PVP: Distinct, Uniform, Stable (+ New).",
                "Connect Green Revolution milestones to IRRI (Los Baños) and Dr. Ramon Barba (mango KNO₃)."
            ),
            keyTerms = listOf("RA 9168 (PVP)", "DUS Criteria", "Green Revolution", "IR8", "Biosafety", "Food Security"),
            diagramCaption = "Historical progression of Philippine crop production systems."
        ),
        Lesson(
            id = "cs_5", subjectId = "crop_science", order = 5,
            titleEn = "Crop Classification & Plant Composition",
            titleFil = "Klasipikasyon ng Pananim at Komposisyon ng Halaman",
            readMinutes = 6,
            tosTopic = "Crop Classification (9) & Plant Composition (9)",
            shortNotesEn = "Botanical taxonomy (family, genus, species), agronomic vs. horticultural groupings, origins, plus plant cells, tissues (xylem/phloem), and organs.",
            shortNotesFil = "Taksonomiya ng halaman, pang-agronomiya at pang-hortikultura na grupo, mga selula, tisyu (xylem/phloem), at bahagi ng halaman.",
            simpleNotesEn = "Every crop has a two-word scientific name. Xylem carries water UP. Phloem moves food DOWN. Roots anchor, stems support, leaves make food, flowers make seeds.",
            simpleNotesFil = "May dalawang-salitang pangalang siyentipiko ang bawat halaman. Xylem ang nagdadala ng tubig; Phloem ang nagdadala ng pagkain.",
            detailedLecture = """Botanical Classification & Origins:
• Poaceae (Gramineae): Rice (Oryza sativa), Corn (Zea mays), Sugarcane (Saccharum officinarum).
• Fabaceae (Leguminosae): Mungbean (Vigna radiata), Peanut (Arachis hypogaea), Soybean (Glycine max).
• Arecaceae: Coconut (Cocos nucifera); Musaceae: Banana (Musa spp.), Abaca (Musa textilis).
• Centers of Origin (Vavilov): Southeast Asia/Indo-Burma (rice, banana, citrus); Americas (corn, potato, tomato, peanut).

Plant Composition:
• Dermal (epidermis, stomata), Vascular (xylem = water/minerals; phloem = photosynthates), Ground (parenchyma, collenchyma, sclerenchyma).
• Vegetative organs: Root, stem, leaf. Reproductive organs: Flower, fruit, seed.""",
            stepByStepGuide = listOf(
                "Underline or italicize binomial names (Genus capitalized, species lowercase).",
                "Remember xylem = water UP (transpiration pull); phloem = food translocation.",
                "Group high-value horticultural crops into vegetables, fruits, ornamentals, and plantation crops."
            ),
            keyTerms = listOf("Binomial Name", "Poaceae", "Fabaceae", "Xylem", "Phloem", "Parenchyma", "Vavilov Origin"),
            diagramCaption = "Plant tissues connecting root uptake to leaf photosynthesis and seed yield."
        ),
        Lesson(
            id = "cs_6", subjectId = "crop_science", order = 6,
            titleEn = "Production Factors, Sustainability & Site Selection",
            titleFil = "Mga Salik sa Produksyon, Sustenabilidad at Pagpili ng Lugar",
            readMinutes = 6,
            tosTopic = "Production Factors (15), Sustainable (9) & Site Selection (9)",
            shortNotesEn = "Abiotic (climate, critical stages, soil) and biotic/genetic factors, eco-friendly climate-smart farming, biodiversity, and matching crops to site traits.",
            shortNotesFil = "Abiotic at biotic na salik, climate-smart at organikong pagsasaka, pangangalaga ng biodiversity, at tamang pagpili ng lugar na pagtataniman.",
            simpleNotesEn = "Good yield depends on G × E × M: Genetics (variety), Environment (sun, rain, soil), and Management (care). Pick the right crop for your land and slope.",
            simpleNotesFil = "Nakasalalay ang ani sa G × E × M: Barayti, Kapaligiran, at Pamamahala. Piliin ang tamang pananim para sa uri ng lupa at dalisdis.",
            detailedLecture = """Yield Equation: Y = f(G × E × M)
• Abiotic Factors: Solar radiation, temperature (cardinal temps: min/opt/max), rainfall/Coronas climate types I–IV, photoperiod, wind, soil pH/fertility.
• Critical Growth Stages: Booting/flowering/grain-filling in rice; silking/tasseling in corn — drought here causes steepest yield loss!
• Sustainable Production: Integrated farming, crop rotation, green manuring, agroforestry, organic soil building, AWD water-saving, biodiversity corridors.
• Site Selection: Evaluate slope, drainage, soil texture/depth, water access, road/market proximity, and local pest pressure before choosing planting setups (square, rectangular, triangular/hexagonal, contour).""",
            stepByStepGuide = listOf(
                "Memorize Philippine Coronas Climate Types I–IV (dry vs. wet season distribution).",
                "Protect crops from water stress during flowering and grain/fruit fill.",
                "Use triangular/hexagonal spacing on flat land to fit 15.5% more trees than square planting."
            ),
            keyTerms = listOf("G × E × M", "Coronas Type I–IV", "Abiotic vs Biotic", "Climate-Smart", "Biodiversity", "Site Selection"),
            diagramCaption = "Matching crop variety, climate type, and land topography."
        ),

        // === SOIL SCIENCE (covers remaining 2 TOS topics) ===
        Lesson(
            id = "ss_4", subjectId = "soil_science", order = 4,
            titleEn = "Soil Fertility, Erosion Control & Fertilizer Math",
            titleFil = "Taba ng Lupa, Pagpigil ng Erosion at Komputasyon ng Abono",
            readMinutes = 6,
            tosTopic = "Fertility and Management (20 items)",
            shortNotesEn = "Soil fertility vs. productivity, root uptake (mass flow, diffusion, interception), slope erosion control, and organic/inorganic fertilizer calculations.",
            shortNotesFil = "Kaibahan ng fertility at productivity, pagkuha ng sustansya ng ugat, pagpigil ng erosion sa dalisdis, at komputasyon ng abono.",
            simpleNotesEn = "Fertility means nutrients are in the soil. Productivity means the crop actually yields well. Always check %N-P-K on fertilizer bags before computing.",
            simpleNotesFil = "Ang fertility ay may sustansya sa lupa; ang productivity ay mataas na ani. Laging tingnan ang %N-P-K ng sako ng abono.",
            detailedLecture = """Core ALE Distinctions:
• Soil Fertility: Capacity to supply essential nutrients in available forms and balanced ratios.
• Soil Productivity: Capacity to produce yield under a given management system (a fertile soil with flooding/no light has low productivity!).
• Nutrient Uptake Mechanisms: Mass flow (NO₃⁻, Ca²⁺), Diffusion (P, K⁺), Root interception (small share).
• Erosion Control: Contour farming, terracing, strip cropping, hedgerows (SALT), cover crops, mulching.
• Fertilizer Math: Weight = Recommended Nutrient ÷ (% grade / 100). Bags = kg ÷ 50. Start with the least common nutrient first when blending (e.g., 14-14-14, 16-20-0, 46-0-0, 0-0-60).""",
            stepByStepGuide = listOf(
                "Memorize grades: Urea 46-0-0, Ammophos 16-20-0, Complete 14-14-14, Muriate of Potash 0-0-60.",
                "Remember: Every fertile soil is NOT automatically productive, but every productive soil IS fertile.",
                "Apply SALT (Sloping Agricultural Land Technology) contours on upland slopes."
            ),
            keyTerms = listOf("Fertility vs Productivity", "Mass Flow", "Diffusion", "SALT", "Contour Farming", "Fertilizer Grade"),
            diagramCaption = "Upland erosion control and balanced N-P-K fertilizer computation."
        ),
        Lesson(
            id = "ss_5", subjectId = "soil_science", order = 5,
            titleEn = "Soil Survey, CLORPT & USDA Soil Taxonomy",
            titleFil = "Soil Survey, CLORPT at Taksonomiya ng Lupa",
            readMinutes = 6,
            tosTopic = "Survey and Classification (13 items)",
            shortNotesEn = "Benefits of soil surveys, Hans Jenny's CLORPT factors, the 6 categories of Soil Taxonomy, and the classic 10/12 Soil Orders found in the tropics.",
            shortNotesFil = "Kahalagahan ng soil survey, mga salik ng CLORPT, 6 na kategorya at pangunahing Soil Orders sa taksonomiya ng lupa.",
            simpleNotesEn = "Soil forms from CLORPT: Climate, Organisms, Relief, Parent material, and Time. Soil Taxonomy groups soils from broad Order down to specific Series.",
            simpleNotesFil = "Nabubuo ang lupa dahil sa CLORPT. Pinapangkat ng Soil Taxonomy ang lupa mula Order hanggang Series.",
            detailedLecture = """6 Categories of USDA Soil Taxonomy (Broad → Specific):
1. Order (e.g., Ultisols) → 2. Suborder → 3. Great Group → 4. Subgroup → 5. Family → 6. Series (e.g., Antipolo clay).

Key Tropical & Philippine Soil Orders:
• Entisols: Young soils, no horizon development (recent alluvium).
• Inceptisols: Weakly developed B (cambic) horizon.
• Vertisols: Swelling/shrinking clay (montmorillonite), deep cracks when dry.
• Mollisols: Thick dark fertile surface (mollic epipedon).
• Alfisols: Moderately weathered, high base saturation (>35%).
• Ultisols: Acidic, highly weathered clay-rich uplands (base saturation <35%) — very common in PH!
• Oxisols: Most weathered red/yellow tropical soils (oxic horizon, Fe/Al oxides).
• Histosols: Organic soils / peat (>20–30% OM).
• Andisols: Volcanic ash soils (high P-fixation).
• Aridisols: Dry desert soils.""",
            stepByStepGuide = listOf(
                "Drill order clues: Ent = young, Incept = inception/start, Vert = invert/crack, Hist = organic tissue.",
                "Memorize the 6-level hierarchy: Order, Suborder, Great Group, Subgroup, Family, Series.",
                "Connect CLORPT factors to Philippine landscapes (volcanic ash → Andisols, alluvial plains → Entisols)."
            ),
            keyTerms = listOf("CLORPT", "Soil Survey", "6 Categories", "Ultisols", "Oxisols", "Vertisols", "Andisols", "Histosols"),
            diagramCaption = "Hierarchical structure of Soil Taxonomy and common Philippine orders."
        ),

        // === CROP PROTECTION (covers remaining 3 TOS topics) ===
        Lesson(
            id = "cp_4", subjectId = "crop_protection", order = 4,
            titleEn = "Crop Protection Overview & Invasive Species",
            titleFil = "Pangkalahatang Ideya at mga Invasive na Species",
            readMinutes = 4,
            tosTopic = "Protection Overview (3) & Invasive Species (3)",
            shortNotesEn = "Role of crop protection in global food security, economic pest losses, core fields, and management of invasive mollusks (kuhol) and scale insects (cocolisap).",
            shortNotesFil = "Papel ng proteksyon ng pananim sa seguridad sa pagkain, lugi sa peste, at pagpuksa ng mga invasive tulad ng kuhol at cocolisap.",
            simpleNotesEn = "Pests destroy a big share of crops before and after harvest. Invasive pests like Golden Apple Snail (kuhol) and coconut scale spread fast because they have few natural enemies.",
            simpleNotesFil = "Malaking bahagi ng ani ang nawawala sa peste. Mabilis kumalat ang mga invasive tulad ng kuhol at cocolisap.",
            detailedLecture = """Core Disciplines:
• Entomology (insects & mites), Plant Pathology (diseases), Weed Science (weeds), Vertebrate Pest Management (rodents, birds).
• Food Security Role: Pre- and postharvest pest losses routinely cost 20–40%+ of potential crop yield globally.

Key Invasive Species in the Philippines:
• Golden Apple Snail / Kuhol (Pomacea canaliculata): Pink egg clusters above waterline; damages young transplanted rice. Managed via handpicking, duck herding, draining, and metaldehyde only as last resort.
• Coconut Scale Insect / Cocolisap (Aspidiotus rigidus): Pierces coconut leaves, causes severe yellowing and yield collapse in CALABARZON; managed via quarantine, pruning, biocontrol (Comperiella calauanica), and systemic treatment.
• Fall Armyworm (Spodoptera frugiperda): Recent invasive corn pest; inverted 'Y' on head capsule.""",
            stepByStepGuide = listOf(
                "Identify Golden Apple Snail instantly by bright pink egg masses above water.",
                "Remember quarantine + eradication + biological control are key to invasive species control.",
                "Distinguish economic losses across pre-harvest field pests vs. postharvest storage pests."
            ),
            keyTerms = listOf("Pomacea canaliculata", "Aspidiotus rigidus", "Food Security", "Quarantine", "Eradication", "Economic Loss"),
            diagramCaption = "Early detection and quarantine barriers against invasive agricultural pests."
        ),
        Lesson(
            id = "cp_5", subjectId = "crop_protection", order = 5,
            titleEn = "Weed Biology, Competition & Management",
            titleFil = "Biyolohiya ng Damo, Kompetisyon at Pamamahala",
            readMinutes = 5,
            tosTopic = "Weeds (9 items)",
            shortNotesEn = "Grass vs. sedge vs. broadleaf morphology, crop-weed competition, critical period, seed dispersal, and cultural/chemical/biological weed control.",
            shortNotesFil = "Morpolohiya ng damo (grass, sedge, broadleaf), kompetisyon sa pananim, pagkalat ng buto, at kontrol na kultural, kemikal, at biyolohikal.",
            simpleNotesEn = "Weeds steal water, food, sunlight, and space from crops. Sedges have triangular stems ('sedges have edges'). Control weeds early during the crop's young stage!",
            simpleNotesFil = "Inaagawan ng damo ang pananim ng tubig, sustansya, at liwanag. Tatsulok ang tangkay ng sedge (mutha).",
            detailedLecture = """Classic Morphological Groups:
• Grasses (Poaceae): Round hollow stems, parallel veins, distinct nodes/internodes (e.g., Echinochloa crus-galli).
• Sedges (Cyperaceae): Triangular solid stems, 3-ranked leaves (e.g., Cyperus rotundus / mutha — world's worst weed!).
• Broadleaves: Wide net-veined leaves (e.g., Amaranthus spinosus, Ipomoea).

Competition & Control:
• Critical Period of Weed Competition (CPWC): Usually first 1/4 to 1/3 of the crop life cycle — keeping weeds down here protects yield!
• Dispersal: Wind (pappus), water, animals (hooks/burs), farm machinery, contaminated seeds.
• Herbicide Timing: Pre-plant, Pre-emergence (before weeds sprout), Post-emergence (on growing weeds); Selective vs. Non-selective (glyphosate).""",
            stepByStepGuide = listOf(
                "Memorize: 'Sedges have edges (triangular), grasses are hollow and round!'",
                "Control perennial tubers (like Cyperus rotundus) before they multiply via tillage fragmentation.",
                "Always pair chemical herbicides with stale seedbed, water flooding, and mulching."
            ),
            keyTerms = listOf("Sedges vs Grasses", "Cyperus rotundus", "CPWC", "Allelopathy", "Pre-emergence", "Selective Herbicide"),
            diagramCaption = "Weed stem cross-sections and the Critical Period of Weed Competition."
        ),

        // === ANIMAL SCIENCE (covers remaining 3 TOS topics) ===
        Lesson(
            id = "as_4", subjectId = "animal_science", order = 4,
            titleEn = "Livestock Industry, Anatomy & Physiology",
            titleFil = "Industriya ng Hayop, Anatomiya at Pisyolohiya",
            readMinutes = 6,
            tosTopic = "Introduction (8) & Anatomy and Physiology (12)",
            shortNotesEn = "Ecological and economic roles of livestock, Philippine/global numbers, anatomical terms, and internal body systems including endocrine and thermoregulation.",
            shortNotesFil = "Kahalagahan ng industriya ng hayop, mga bahagi ng katawan, at mga sistema tulad ng nervous, endocrine, cardiovascular, at thermoregulation.",
            simpleNotesEn = "Animals convert grass and crop by-products into milk, meat, and eggs. Internal systems work together — like oxytocin triggering milk let-down and panting cooling a hot pig.",
            simpleNotesFil = "Ginagawang karne, gatas, at itlog ng hayop ang damo at tira ng ani. Oxytocin ang nagpapalabas ng gatas.",
            detailedLecture = """Industry Overview:
• Ecological Role: Converts fibrous roughages unsuitable for humans into high-protein foods; supplies organic manure and draft power.
• Philippine Context: Strong backyard & commercial swine/poultry sector; ASF biosecurity pressures; low dairy self-sufficiency.

Body Systems & High-Yield Physiology:
• Anatomical Terms: Anterior/cranial (front), Posterior/caudal (rear), Dorsal (back), Ventral (belly), Lateral (side).
• Endocrine Hormones: Oxytocin (milk let-down & uterine contraction), Prolactin (milk synthesis), FSH/LH (ovulation), Progesterone (maintains pregnancy), Estrogen (heat signs).
• Thermoregulation: Homeotherms maintain constant body temp (Chicken ~41°C, Swine ~39°C, Cattle ~38.5°C). Pigs lack functional sweat glands → rely on panting/wallows!
• Avian Egg Tract: Infundibulum → Magnum (albumen) → Isthmus (membranes) → Uterus/Shell gland (~19–20 hrs) → Vagina.""",
            stepByStepGuide = listOf(
                "Pair hormones cleanly: Estrogen = Heat, Progesterone = Pregnancy, Oxytocin = Milk let-down.",
                "Know the hen's 24-hr egg formation order (Shell takes longest in the Uterus!).",
                "Compare body temperatures: poultry is warmest (~40.5–41.5°C)."
            ),
            keyTerms = listOf("Homeotherm", "Oxytocin", "Dorsal/Ventral", "Progesterone", "Shell Gland", "Draft Power"),
            diagramCaption = "Key livestock anatomical planes and hormone regulation pathways."
        ),
        Lesson(
            id = "as_5", subjectId = "animal_science", order = 5,
            titleEn = "Slaughtering, Processing & Meat Quality",
            titleFil = "Pagkatay, Pagproseso at Kalidad ng Karne",
            readMinutes = 5,
            tosTopic = "Slaughtering and Processing (8 items)",
            shortNotesEn = "Humane slaughter steps, meat fabrication, milk/egg/meat composition tests, spoilage prevention, PSE/DFD defects, and livestock marketing.",
            shortNotesFil = "Tamang pagkatay, pagputol ng karne, pagsusuri sa gatas/itlog/karne, pag-iwas sa pagkasira, at pagbebenta ng hayop.",
            simpleNotesEn = "Good meat starts with calm animals rested before slaughter. Check milk with lactometer, eggs with candling/Haugh unit, and keep meat chilled to stop bacteria.",
            simpleNotesFil = "Nagsisimula ang magandang karne sa hindi na-stress na hayop. Panatilihing malamig ang karne para hindi masira.",
            detailedLecture = """Humane Slaughter Sequence (NMIS Standard):
1. Fasting (12–24 hrs, water allowed) → 2. Ante-mortem inspection → 3. Stunning (prevents pain) → 4. Sticking/Bleeding → 5. Scalding/Dehairing (swine) or Flaying/Skinning (cattle) → 6. Evisceration → 7. Splitting & Post-mortem inspection → 8. Chilling (0–4°C).

Quality & Defects:
• PSE (Pale, Soft, Exudative): Sudden pre-slaughter stress → rapid pH drop (common in Pietrain pigs).
• DFD (Dark, Firm, Dry): Prolonged stress/starvation → depleted glycogen, high pH.
• Meat Terms: Beef (cattle), Veal (calf), Carabeef (carabao), Pork (swine), Chevon (goat), Mutton/Lamb (sheep).
• Product Tests: Candling & Haugh unit (eggs); Babcock fat test & methylene blue (milk).""",
            stepByStepGuide = listOf(
                "Memorize meat nomenclature alongside dressing percentages (Swine/Broiler ~70–75%, Cattle ~55–62%).",
                "Contrast PSE (short acute stress) vs. DFD (long chronic stress).",
                "Connect to the Meat Cuts & Gestation Reference Guide in this app!"
            ),
            keyTerms = listOf("NMIS", "PSE vs DFD", "Dressing %", "Haugh Unit", "Ante-mortem", "Evisceration"),
            diagramCaption = "Clean slaughter line steps from ante-mortem check to carcass chilling."
        ),

        // === AGRICULTURAL ECONOMICS (covers remaining 3 TOS topics) ===
        Lesson(
            id = "ae_4", subjectId = "agri_economics", order = 4,
            titleEn = "Economic Basics & Macroeconomics",
            titleFil = "Pangunahing Ekonomiya at Macroeconomics",
            readMinutes = 5,
            tosTopic = "Introduction (5) & Macroeconomics (15)",
            shortNotesEn = "Basic terms (scarcity, opportunity cost, ceteris paribus), economic systems, GDP/GNP, inflation, unemployment, monetary vs. fiscal policy, and banking.",
            shortNotesFil = "Scarcity, opportunity cost, GDP/GNP, implasyon, kawalan ng trabaho, monetary at fiscal policy, at bangko.",
            simpleNotesEn = "Macroeconomics looks at the whole country's economy. Fiscal policy uses government taxes and spending. Monetary policy is controlled by BSP using interest rates.",
            simpleNotesFil = "Tinitingnan ng macroeconomics ang buong ekonomiya. Buwis at gastos ang fiscal; bangko at interest rate ang monetary.",
            detailedLecture = """Economic Basics (5 items):
• Scarcity → Choice → Opportunity Cost (value of next best alternative foregone).
• Ceteris paribus: "All other things held constant."
• Economic Systems: Traditional, Command (central plan), Market (capitalism), Mixed (Philippines).

Macroeconomics (15 items):
• GDP (within borders) vs. GNP/GNI (by citizens, includes OFW income).
• Inflation: General rise in price level measured by CPI; erodes purchasing power.
• Fiscal Policy (Govt/Congress): Taxes & public spending.
• Monetary Policy (BSP): Money supply, reserve requirement, policy interest rates.""",
            stepByStepGuide = listOf(
                "Separate GDP (Geography/location) from GNP (Nationality/citizenship).",
                "Remember BSP runs Monetary policy; DBM/DOF/Congress run Fiscal policy.",
                "Memorize: Expansionary policy stimulates growth during slowdowns; contractionary cools inflation."
            ),
            keyTerms = listOf("Opportunity Cost", "Ceteris Paribus", "GDP vs GNP", "CPI Inflation", "Fiscal Policy", "Monetary Policy"),
            diagramCaption = "How fiscal and monetary levers balance growth, jobs, and inflation."
        ),
        Lesson(
            id = "ae_5", subjectId = "agri_economics", order = 5,
            titleEn = "Economic Growth, Farm Laws & Global Trade",
            titleFil = "Pag-unlad ng Ekonomiya, Batas at Pandaigdigang Kalakalan",
            readMinutes = 6,
            tosTopic = "Economic Growth (20 items)",
            shortNotesEn = "Intensive vs. extensive farming, Philippine agricultural laws (RA 11203, RA 6657, RA 8435, RA 9520), free trade, tariffs, GATT-WTO, BOP, and foreign exchange.",
            shortNotesFil = "Intensive vs extensive farming, batas sa Pilipinas (RA 11203, RA 6657, RA 9520), taripa, GATT-WTO, at foreign exchange.",
            simpleNotesEn = "Tariffs are taxes on imported goods. Comparative advantage means each country exports what it makes at lower opportunity cost. RA 11203 put tariffs on rice to fund RCEF.",
            simpleNotesFil = "Ang taripa ay buwis sa inaangkat na produkto. Pinalitan ng RA 11203 ang quota ng taripa upang pondohan ang RCEF.",
            detailedLecture = """Growth & Landmark Laws:
• Extensive (expanding land area) vs. Intensive (more yield per hectare using inputs/tech).
• RA 6657 (CARP, 1988) & RA 9700 (CARPER) — agrarian reform.
• RA 8435 (AFMA, 1997) — agriculture & fisheries modernization.
• RA 9520 (Cooperative Code) — one member, one vote.
• RA 11203 (Rice Tariffication Law, 2019) — replaced QRs with tariffs; created RCEF (₱10B/yr for seeds, machines, credit, extension).

International Trade:
• GATT-WTO: Promotes freer trade, tariffication, reduced export subsidies.
• Tariff (tax on imports) vs. Quota (quantity cap).
• Balance of Payments (BOP): Record of all economic transactions with the rest of the world; Peso depreciation makes exports cheaper and imports pricier!""",
            stepByStepGuide = listOf(
                "Drill RA numbers with 1-word anchors: 6657=CARP, 8435=AFMA, 9520=Coop, 11203=Rice Tariff.",
                "Remember: A weaker Peso helps exporters (banana/coconut) but raises imported fertilizer/fuel costs.",
                "Distinguish Absolute Advantage (more output) vs. Comparative Advantage (lower opportunity cost)."
            ),
            keyTerms = listOf("RA 11203 (RCEF)", "RA 6657 (CARP)", "Tariff vs Quota", "GATT-WTO", "Comparative Advantage", "BOP & Forex"),
            diagramCaption = "How trade policy, tariffs, and farm modernization laws shape Philippine agriculture."
        ),

        // === AGRICULTURAL EXTENSION (covers remaining 5 TOS topics) ===
        Lesson(
            id = "ax_4", subjectId = "agri_extension", order = 4,
            titleEn = "Extension Practice & Technology Attributes",
            titleFil = "Gawain ng Extension Worker at Katangian ng Teknolohiya",
            readMinutes = 5,
            tosTopic = "Extension Practice (9) & Technology Attributes (8)",
            shortNotesEn = "Core roles and field duties of an agricultural extension worker (change agent) plus Rogers' 5 attributes that speed up or slow down farm technology adoption.",
            shortNotesFil = "Mga tungkulin ng agricultural extension worker at ang 5 katangian ng teknolohiya na nakakaapekto sa pagtanggap ng magsasaka.",
            simpleNotesEn = "An extension worker teaches, listens, and links farmers to markets and scientists. Farmers adopt faster if a technology is better, fits local habits, easy to use, testable, and visible!",
            simpleNotesFil = "Ang extension worker ay guro at katuwang ng magsasaka. Mabilis tanggapin ang teknolohiyang kapaki-pakinabang, madali, at nakikitang epektibo.",
            detailedLecture = """Core Roles of the Extension Worker (Change Agent):
• Educator/Trainer, Facilitator, Broker/Linker (credit, inputs, markets), Organizer, Communicator, Feedback Channel (farmer → research).

Rogers' 5 Perceived Attributes of Innovation (8 items):
1. Relative Advantage (+): Clearly better than the old practice.
2. Compatibility (+): Fits local culture, beliefs, and farming system.
3. Complexity (−): Hard to understand or operate slows adoption!
4. Trialability (+): Can be tested first on a small plot.
5. Observability (+): Results are visibly clear to neighbors.""",
            stepByStepGuide = listOf(
                "Watch the board exam trap: Complexity is the ONLY attribute negatively related to adoption!",
                "Match extension duties to bottom-up facilitation, not top-down ordering.",
                "Remember hardware (physical tool/seed) vs. software (idea/knowledge) technology components."
            ),
            keyTerms = listOf("Change Agent", "Relative Advantage", "Compatibility", "Complexity (−)", "Trialability", "Observability"),
            diagramCaption = "The 5 attributes determining how fast farmers adopt new practices."
        ),
        Lesson(
            id = "ax_5", subjectId = "agri_extension", order = 5,
            titleEn = "Extension Communication Models & Strategies",
            titleFil = "Komunikasyon at mga Modelo sa Ekstensyon",
            readMinutes = 5,
            tosTopic = "Communication (20 items)",
            shortNotesEn = "Communication elements (SMCR), feedback loops, noise/barriers, classic models (Aristotle, Shannon-Weaver, Berlo, Schramm), and targeted outreach.",
            shortNotesFil = "Mga elemento ng komunikasyon (SMCR), feedback, hadlang, mga klasikong modelo, at tamang estratehiya sa pakikipag-ugnayan sa magsasaka.",
            simpleNotesEn = "Good communication is two-way: Sender → Message → Channel → Receiver, plus FEEDBACK back to the sender. Remove noise and use the farmer's own language!",
            simpleNotesFil = "Dalawang-daan ang mabuting komunikasyon: may Mensahe, Tsanel, Tagatanggap, at FEEDBACK.",
            detailedLecture = """Classic Communication Models:
• Aristotle: Speaker → Speech → Audience (persuasion, one-way).
• Shannon-Weaver (Mathematical): Adds Transmitter, Signal, and NOISE source.
• Berlo's SMCR: Source, Message, Channel, Receiver (attitude, knowledge, culture matter!).
• Schramm: Field of Experience overlap + continuous FEEDBACK loop.

Key Outreach Rules:
• Match channel to goal: Mass media (radio/TV/SMS) for Awareness; Group demos/FFS for Skills & Evaluation; Individual farm visits for Trial & Troubleshooting.
• Barriers: Physical noise, semantic jargon, psychological resistance, cultural mismatch.""",
            stepByStepGuide = listOf(
                "Never forget Feedback — it turns one-way broadcasting into true extension communication.",
                "Match Shannon-Weaver with 'Noise' and Berlo with 'SMCR'.",
                "Use local dialect and visual aids to prevent semantic barriers."
            ),
            keyTerms = listOf("Berlo SMCR", "Shannon-Weaver", "Schramm Overlap", "Feedback Loop", "Noise Barriers", "Channel Selection"),
            diagramCaption = "Two-way agricultural extension communication with feedback and noise filters."
        ),
        Lesson(
            id = "ax_6", subjectId = "agri_extension", order = 6,
            titleEn = "Program Management (M&E) & Adult Learning",
            titleFil = "Pamamahala ng Programa (M&E) at Adult Learning",
            readMinutes = 6,
            tosTopic = "Program Management (10) & Adult Learning (12)",
            shortNotesEn = "Participatory program planning (PRA/RRA), SMART objectives, Monitoring vs. Evaluation (M&E), plus Knowles' Andragogy vs. Pedagogy in farmer training.",
            shortNotesFil = "Participatory planning (PRA/RRA), SMART na layunin, Monitoring at Evaluation (M&E), at Andragogy vs Pedagogy para sa mga magsasaka.",
            simpleNotesEn = "Monitoring checks if work is on track DURING the project. Evaluation checks if it truly worked AFTER. Adults learn best by doing, solving real farm problems, and sharing their own experience!",
            simpleNotesFil = "Monitoring ang pagsusuri habang ginagawa ang proyekto; Evaluation ang pagsusuri sa resulta. Natututo ang mga adult sa aktwal na karanasan.",
            detailedLecture = """Program Planning & M&E (10 items):
• Cycle: Situation Analysis (PRA/RRA) → Problem Prioritization → SMART Objectives → Workplan/Budget → Implementation → Monitoring → Evaluation.
• Monitoring (ongoing, tracks inputs/activities/outputs) vs. Evaluation (periodic/final, assesses outcomes & long-term impact).

Adult Learning — Andragogy vs. Pedagogy (12 items):
• Pedagogy (children): Teacher-directed, dependent learner, subject-centered.
• Andragogy (adults, Malcolm Knowles): Self-directed, brings rich life experience, ready to learn practical needs, problem-centered, internally motivated.
• Applied in Farmer Field Schools (FFS): Learning-by-doing, Agro-Ecosystem Analysis (AESA), group discovery.""",
            stepByStepGuide = listOf(
                "Memorize: Monitoring = Ongoing outputs; Evaluation = Final outcomes & impact.",
                "Contrast Pedagogy (child, teacher-led) with Andragogy (adult, experience & problem-centered).",
                "Check objectives with SMART: Specific, Measurable, Attainable, Relevant, Time-bound."
            ),
            keyTerms = listOf("PRA / RRA", "SMART Objectives", "Monitoring vs Evaluation", "Andragogy", "Pedagogy", "Malcolm Knowles"),
            diagramCaption = "Participatory extension program cycle and adult learning principles."
        )
    )
}
