package com.example.data.seed

import com.example.data.model.Lesson
import com.example.data.model.Subject

object CurriculumData {

    const val APP_DESCRIPTION =
        "Agri Lens Review is a carefully crafted review application created by Mark Francis R. Cosme, a Registered Agriculturist, made specially to guide, assist, and empower future agriculturists as they prepare for their licensure examinations. This app serves as your handy learning companion that brings agricultural concepts, principles, and practices into clearer focus just like a lens making complex topics much easier to understand, memorize, and master. Whether you’re reviewing during your free time, commuting, or at home, Agri Lens Review aims to provide accessible, practical, and reliable review materials to help aspiring agriculturists build a strong foundation, boost their confidence, and take one big step closer to earning their own professional license in agriculture."

    const val AUTHOR_BIO =
        "Mark Francis Rogero Cosme is the creator of Agri Lens Review By MFRC. Coming from humble beginnings, Mark Francis understands very well the struggles, sacrifices, and countless hours of hard work that every future agriculturist endures while preparing for the board exam. He experienced firsthand how challenging it can be to find accessible, simplified, and reliable review materials, especially for students who do not have the privilege to attend expensive review centers. It was this personal experience that inspired him to create Agri Lens Review a mobile application built with so much passion, dedication, and love for agriculture. His vision is simple yet meaningful: to give back and help every aspiring agriculturist, regardless of their financial background, to have a free, handy, and comprehensive review companion that they can use anytime and anywhere. Beyond his goal of helping regular students, Mark Francis also strongly believes in inclusive education. This is why he designed the app to be PWD‑friendly, ensuring that even persons with disabilities especially the blind and low‑vision learners are given an equal opportunity to study, review, and chase their dreams of becoming licensed agriculturists someday. For Mark Francis, agriculture is more than just a profession it is a calling to feed the nation, uplift farming communities, and empower the next generation of agricultural professionals."

    val subjects: List<Subject> = listOf(
        Subject(
            id = "crop_science",
            titleEn = "Crop Science",
            titleFil = "Agham ng Pananim",
            shortTitle = "Crops",
            weightPercent = 17,
            descriptionEn = "Plant physiology, agronomy, horticulture, breeding, and sustainable crop production systems.",
            descriptionFil = "Pisyolohiya ng halaman, agronomiya, hortikultura, at produksyon ng pananim.",
            iconName = "eco",
            diagramId = "plant_cycle",
            badgeTitle = "Crop Expert",
            weightLabel = "16.67%",
            tosItems = 100,
            tosDomains = listOf(
                "Nature of Agriculture (9 items)",
                "Crop Classification (9 items)",
                "Plant Composition (9 items)",
                "Growth and Development (9 items)",
                "Production Factors (15 items)",
                "Crop Improvement (16 items)",
                "Sustainable Production (9 items)",
                "Production Practices (15 items)",
                "Site Selection (9 items)"
            )
        ),
        Subject(
            id = "soil_science",
            titleEn = "Soil Science",
            titleFil = "Agham ng Lupa",
            shortTitle = "Soils",
            weightPercent = 17,
            descriptionEn = "Soil genesis, horizons, physical and chemical properties, fertility, and conservation.",
            descriptionFil = "Pinagmulan ng lupa, mga patong, katangiang pisikal at kemikal, at pagpapanatili ng taba ng lupa.",
            iconName = "terrain",
            diagramId = "soil_profile",
            badgeTitle = "Soil Master",
            weightLabel = "16.67%",
            tosItems = 100,
            tosDomains = listOf(
                "Soil Development (25 items)",
                "Physical Properties (15 items)",
                "Chemical Properties (27 items)",
                "Fertility and Management (20 items)",
                "Survey and Classification (13 items)"
            )
        ),
        Subject(
            id = "crop_protection",
            titleEn = "Crop Protection",
            titleFil = "Proteksyon ng Pananim",
            shortTitle = "Protection",
            weightPercent = 17,
            descriptionEn = "Entomology, plant pathology, weed science, and Integrated Pest Management (IPM).",
            descriptionFil = "Entomolohiya, patolohiya ng halaman, agham ng damo, at pinagsamang pamamahala ng peste.",
            iconName = "bug_report",
            diagramId = "ipm_cycle",
            badgeTitle = "Pest Defender",
            weightLabel = "16.67%",
            tosItems = 100,
            tosDomains = listOf(
                "Protection Overview (3 items)",
                "Plant Pathogens (18 items)",
                "Arthropods, Vertebrates, and Beneficials (17 items)",
                "Weeds (9 items)",
                "Invasive Species (3 items)",
                "Pest Management (50 items)"
            )
        ),
        Subject(
            id = "animal_science",
            titleEn = "Animal Science",
            titleFil = "Agham ng Hayop",
            shortTitle = "Animals",
            weightPercent = 16,
            descriptionEn = "Livestock and poultry physiology, nutrition, breeding, health, and farm management.",
            descriptionFil = "Pisyolohiya, nutrisyon, pagpapalahi, at pamamahala ng mga alagang hayop at manok.",
            iconName = "pets",
            diagramId = "ruminant_digest",
            badgeTitle = "Animal Scientist",
            weightLabel = "16.67%",
            tosItems = 100,
            tosDomains = listOf(
                "Introduction (8 items)",
                "Anatomy and Physiology (12 items)",
                "Genetics and Breeding (10 items)",
                "Animal Nutrition (12 items)",
                "Slaughtering and Processing (8 items)",
                "Production and Management (50 items: Poultry 15, Swine 15, Ruminants 20)"
            )
        ),
        Subject(
            id = "agri_economics",
            titleEn = "Agricultural Economics and Marketing",
            titleFil = "Ekonomiya at Marketing sa Agrikultura",
            shortTitle = "Economics",
            weightPercent = 17,
            descriptionEn = "Microeconomics, farm production, pricing, supply and demand, policy, and agri-marketing.",
            descriptionFil = "Ekonomiyang pambukid, presyo, supply at demand, patakaran, at pagbebenta ng ani.",
            iconName = "trending_up",
            diagramId = "supply_demand",
            badgeTitle = "Agri Economist",
            weightLabel = "16.67%",
            tosItems = 100,
            tosDomains = listOf(
                "Introduction (5 items)",
                "Microeconomics (30 items)",
                "Macroeconomics (15 items)",
                "Economic Growth (20 items)",
                "Agricultural Marketing (30 items)"
            )
        ),
        Subject(
            id = "agri_extension",
            titleEn = "Agricultural Extension and Communication",
            titleFil = "Ekstensyon at Komunikasyon",
            shortTitle = "Extension",
            weightPercent = 16,
            descriptionEn = "Extension philosophies, teaching methods, innovation adoption, and rural community development.",
            descriptionFil = "Pilosopiya ng ekstensyon, pagtuturo sa magsasaka, at pag-unlad ng komunidad.",
            iconName = "campaign",
            diagramId = "adoption_model",
            badgeTitle = "Extension Pro",
            weightLabel = "16.67%",
            tosItems = 100,
            tosDomains = listOf(
                "Extension Overview (9 items)",
                "Frameworks (20 items)",
                "Extension Practice (9 items)",
                "Technology Attributes (8 items)",
                "Communication (20 items)",
                "Diffusion and Adoption (12 items)",
                "Program Management (10 items)",
                "Adult Learning (12 items)"
            )
        )
    )

    val allLessons: List<Lesson> by lazy {
        val base = (lessonsPart1 + lessonsPart2).map { lesson ->
            val tag = TosCoverageLessons.existingLessonTosMap[lesson.id] ?: ""
            if (tag.isNotEmpty() && lesson.tosTopic.isEmpty()) lesson.copy(tosTopic = tag) else lesson
        }
        (base + TosCoverageLessons.tosAdditionalLessons)
            .sortedWith(compareBy({ it.subjectId }, { it.order }))
    }

    val lessonsPart1: List<Lesson> = listOf(
        // --- CROP SCIENCE ---
        Lesson(
            id = "cs_1",
            subjectId = "crop_science",
            order = 1,
            titleEn = "Photosynthesis & Plant Physiology",
            titleFil = "Potosintesis at Pisyolohiya ng Halaman",
            readMinutes = 6,
            shortNotesEn = "Photosynthesis converts CO₂ and H₂O into glucose and O₂ using sunlight inside chloroplasts. Plants are grouped into C3 (rice, wheat), C4 (corn, sugarcane), and CAM (pineapple, orchids).",
            shortNotesFil = "Ginagawang pagkain (glucose) at oxygen ng potosintesis ang CO₂ at tubig gamit ang sikat ng araw. May tatlong grupo: C3 (palay), C4 (mais, tubo), at CAM (pinya).",
            simpleNotesEn = "Plants make their own food using sunlight, water, and air. Green parts called leaves do this work. Rice is a C3 plant. Corn is a C4 plant and loves strong sun. Pineapple is a CAM plant and saves water.",
            simpleNotesFil = "Gumagawa ng sariling pagkain ang halaman gamit ang araw, tubig, at hangin sa dahon. C3 ang palay. C4 ang mais. CAM ang pinya na nagtitipid ng tubig.",
            detailedLecture = """Photosynthesis occurs in two linked stages inside the chloroplast:
1. Light-dependent reactions (thylakoid membranes): Solar energy splits water (photolysis), releasing oxygen (O₂) and producing ATP and NADPH.
2. Light-independent reactions / Calvin Cycle (stroma): Rubisco fixes atmospheric CO₂ into 3-phosphoglycerate (3-PGA) to synthesize glucose.

Comparison of Carbon Fixation Pathways (High-Yield Board Exam Topic):
• C3 Plants (Oryza sativa, Solanum tuberosum): First stable product is 3-PGA. Prone to photorespiration under hot, dry conditions. Optimal temperature: 15–25°C.
• C4 Plants (Zea mays, Saccharum officinarum): First stable product is oxaloacetate (4-C). Kranz anatomy separates carbon fixation (mesophyll) from the Calvin cycle (bundle sheath cells). High water-use efficiency and minimal photorespiration.
• CAM Plants (Ananas comosus, Opuntia): Stomata open at night to fix CO₂ as malic acid and close by day to conserve water.

Key Plant Growth Hormones (Phytohormones):
• Auxins (IAA): Apical dominance, phototropism, root initiation.
• Gibberellins (GA): Stem elongation, breaking seed dormancy, bolting.
• Cytokinins: Cell division, delaying leaf senescence.
• Abscisic Acid (ABA): Stress hormone; closes stomata during drought and maintains dormancy.
• Ethylene: Fruit ripening, triple response, leaf abscission.""",
            stepByStepGuide = listOf(
                "Step 1: Roots absorb water (H₂O) from the soil.",
                "Step 2: Leaves take in carbon dioxide (CO₂) through tiny pores called stomata.",
                "Step 3: Chlorophyll traps sunlight energy in the chloroplast.",
                "Step 4: Plant combines water and CO₂ to make sugar (food) and releases oxygen (O₂).",
                "Step 5: Remember the exam shortcut: C3 = Rice, C4 = Corn/Sugarcane, CAM = Pineapple."
            ),
            keyTerms = listOf("Chloroplast", "Rubisco", "Kranz anatomy", "Photorespiration", "Auxin", "Ethylene"),
            diagramCaption = "Animated Cycle: Water + CO₂ + Sunlight flow into the green leaf and produce Glucose + Oxygen."
        ),
        Lesson(
            id = "cs_2",
            subjectId = "crop_science",
            order = 2,
            titleEn = "Seed Quality, Germination & Dormancy",
            titleFil = "Kalidad ng Binhi, Pagsibol at Dormansiya",
            readMinutes = 5,
            shortNotesEn = "High-quality certified seeds ensure genetic purity, vigor, and high germination (>85%). Four seed classes: Breeder, Foundation, Registered, and Certified seeds.",
            shortNotesFil = "Ang de-kalidad na binhi ay may mataas na porsyento ng pagsibol (>85%). Apat na uri ng binhi: Breeder, Foundation, Registered, at Certified.",
            simpleNotesEn = "Good seeds grow into strong crops. Check three things before planting: pure kind, clean from weeds, and able to sprout. Seed color tags help farmers know the seed level.",
            simpleNotesFil = "Ang magandang binhi ay malakas tumubo. Siguraduhing malinis, puro, at mataas ang pagsibol bago itanim.",
            detailedLecture = """Philippine Seed Certification Classes (RA 7308 — Seed Industry Development Act):
1. Breeder Seed (White tag): Produced directly by the plant breeder; highest genetic purity.
2. Foundation Seed (Red tag): Progeny of breeder seed; handled by authorized research stations (e.g., PhilRice, IPB).
3. Registered Seed (Green tag): Progeny of foundation seed; source for certified seed growers.
4. Certified Seed (Blue tag): Progeny of registered seed; distributed commercially to farmers.

Germination Formula (Frequent ALE Computation):
% Germination = (Number of normal seedlings ÷ Total seeds tested) × 100
Seeding Rate Adjustment = Recommended Rate ÷ (% Germination as decimal)

Epigeal vs. Hypogeal Germination:
• Epigeal (beans, mungbean, papaya): Cotyledons are pushed ABOVE the soil surface due to hypocotyl elongation.
• Hypogeal (rice, corn, pea): Cotyledons remain BELOW the soil surface; epicotyl elongates.

Methods to Break Seed Dormancy:
• Scarification: Mechanical nicking or acid treatment for hard seed coats (e.g., ipil-ipil).
• Stratification: Cold moist chilling for temperate seeds.
• Hot water treatment / soaking: Softens seed coat and leaches chemical inhibitors.""",
            stepByStepGuide = listOf(
                "Step 1: Count 100 clean seeds from your seed bag.",
                "Step 2: Place them on moist paper towels inside a tray.",
                "Step 3: Keep moist and count healthy sprouts after 5 to 7 days.",
                "Step 4: If 90 sprout, germination is 90% (above the 85% certified standard!).",
                "Step 5: Remember the tag colors: White (Breeder) → Red (Foundation) → Green (Registered) → Blue (Certified)."
            ),
            keyTerms = listOf("RA 7308", "Epigeal", "Hypogeal", "Scarification", "Certified Seed"),
            diagramCaption = "Seed tag progression from Breeder (White) through Certified (Blue) commercial seeds."
        ),
        Lesson(
            id = "cs_3",
            subjectId = "crop_science",
            order = 3,
            titleEn = "Cropping Systems & Propagation Methods",
            titleFil = "Sistema ng Pagtatanim at Pagpaparami",
            readMinutes = 5,
            shortNotesEn = "Cropping systems include monocropping, intercropping, relay cropping, and crop rotation. Asexual propagation (grafting, budding, marcotting) preserves true-to-type traits.",
            shortNotesFil = "Kabilang sa sistema ng pagtatanim ang monocropping, intercropping, at crop rotation. Pinananatili ng asexual propagation ang eksaktong katangian ng magulang na halaman.",
            simpleNotesEn = "Farmers can grow one crop or mix two crops together. Mixing corn and beans helps the soil. Cutting a branch to grow a new tree makes an exact copy of the sweet fruit tree.",
            simpleNotesFil = "Pwedeng isang pananim o magkahalo tulad ng mais at sitaw. Ang grafting at marcotting ay nagbibigay ng eksaktong kopya ng matamis na puno.",
            detailedLecture = """Major Multiple Cropping Patterns:
• Intercropping: Growing two or more crops simultaneously in the same field with distinct row arrangements (e.g., Corn + Mungbean).
• Strip Cropping: Alternating strips of crops along contours to minimize soil erosion.
• Relay Cropping: Planting a second crop into a standing first crop before the first crop is harvested.
• Crop Rotation: Growing different crop families sequentially (e.g., Rice → Legume → Corn) to break pest cycles and restore soil nitrogen.
• Ratooning: Allowing regrowth from the stubble of a harvested crop (common in sugarcane and sorghum).

Land Equivalent Ratio (LER):
LER = (Intercrop yield A ÷ Sole yield A) + (Intercrop yield B ÷ Sole yield B)
If LER > 1.0, intercropping is more productive than sole cropping.

Asexual (Vegetative) Propagation Techniques:
• Marcotting (Air layering): Inducing roots on an intact branch before separating (lanzones, rambutan).
• Grafting: Joining a scion (upper shoot) onto a rootstock (mango, citrus).
• Budding: Transferring a single bud (patch, T-bud, chip) onto a compatible rootstock (rubber, citrus).
• Tissue Culture (Micropropagation): Growing plantlets in sterile nutrient media from explants (banana, orchids).""",
            stepByStepGuide = listOf(
                "Step 1: Pick two partner crops (example: tall corn + short mungbean).",
                "Step 2: Plant them in planned rows so both get sunlight.",
                "Step 3: After harvest, rotate to a different plant family to stop pests.",
                "Step 4: To copy a prize fruit tree, graft a healthy scion onto a strong rootstock."
            ),
            keyTerms = listOf("LER", "Intercropping", "Ratooning", "Marcotting", "Scion", "Rootstock"),
            diagramCaption = "Visual cycle showing seed growth, flowering, pollination, fruit set, and vegetative renewal."
        ),

        // --- SOIL SCIENCE ---
        Lesson(
            id = "ss_1",
            subjectId = "soil_science",
            order = 1,
            titleEn = "Soil Formation & Soil Horizons",
            titleFil = "Pagkabuo at mga Patong ng Lupa",
            readMinutes = 6,
            shortNotesEn = "Hans Jenny's five soil-forming factors (CLORPT): Climate, Organisms, Relief, Parent Material, and Time. Master horizons from top down: O, A, E, B, C, R.",
            shortNotesFil = "Limang salik sa pagkabuo ng lupa (CLORPT): Klima, Organismo, Relief, Parent Material, at Oras. Mga patong: O, A, E, B, C, at R.",
            simpleNotesEn = "Soil forms very slowly from rocks broken by rain, sun, and roots. Soil has layers like a cake. Top layer (O and A) is dark and rich for plants. Bottom layer (R) is hard rock.",
            simpleNotesFil = "Nabubuo ang lupa mula sa bato na nadurog ng ulan, araw, at ugat. Ang ibabaw na patong (O at A) ang pinakamataba.",
            detailedLecture = """Soil-Forming Factors (S = f(cl, o, r, p, t)):
• Climate (cl): Temperature and rainfall drive weathering rates and leaching.
• Organisms (o): Plants, microbes, termites, and earthworms add organic matter and mix soil.
• Relief / Topography (r): Slope affects runoff, erosion, and soil depth.
• Parent Material (p): Unconsolidated mineral/organic material (residuum, alluvium, colluvium, volcanic ash).
• Time (t): Duration of pedogenic processes transforming parent material into distinct horizons.

Master Soil Horizons (from surface downward):
• O Horizon: Organic surface layer (fresh litter, decomposing humus).
• A Horizon (Topsoil): Mineral horizon darkened by accumulated humus; highest root and biological activity.
• E Horizon (Eluviation): Zone of leaching/loss of clay, iron, and aluminum — typically pale or bleached.
• B Horizon (Subsoil / Illuviation): Zone of accumulation of clay, Fe/Al oxides, and carbonates washed down from E/A.
• C Horizon: Partially weathered parent material with minimal biological activity.
• R Horizon: Unweathered solid bedrock.""",
            stepByStepGuide = listOf(
                "Step 1: Remember the acronym CLORPT for the 5 soil-forming factors.",
                "Step 2: Look at the soil pit from top to bottom: O → A → E → B → C → R.",
                "Step 3: O = Organic leaves on top; A = Dark rich topsoil.",
                "Step 4: E = Exit (materials wash out); B = Bank (materials collect).",
                "Step 5: C = Crumbled rock; R = Real hard bedrock."
            ),
            keyTerms = listOf("CLORPT", "Eluviation", "Illuviation", "Topsoil", "Parent Material"),
            diagramCaption = "Animated Soil Profile displaying weathering drops moving nutrients through O, A, E, B, C, and R horizons."
        ),
        Lesson(
            id = "ss_2",
            subjectId = "soil_science",
            order = 2,
            titleEn = "Soil Texture, Structure & Bulk Density",
            titleFil = "Tekstura, Istruktura at Bulk Density ng Lupa",
            readMinutes = 5,
            shortNotesEn = "Texture refers to % Sand, Silt, and Clay (permanent property). Loam balances aeration, drainage, and nutrient holding. Ideal mineral soil composition: 45% mineral, 5% OM, 25% air, 25% water.",
            shortNotesFil = "Ang tekstura ay porsyento ng Buhangin (Sand), Banlik (Silt), at Luwad (Clay). Ang ideyal na lupa ay 45% mineral, 5% organic matter, 25% hangin, at 25% tubig.",
            simpleNotesEn = "Sand feels gritty and drains fast. Silt feels smooth like flour. Clay feels sticky when wet and holds water. Loam mixes all three and is best for most crops.",
            simpleNotesFil = "Ang buhangin ay magaspang. Ang silt ay makinis. Ang luwad ay malagkit. Ang loam ang pinakamahusay na halo para sa tanim.",
            detailedLecture = """USDA Particle Size Limits (Board Exam Favorite!):
• Sand: 2.0 – 0.05 mm (largest; gritty feel, macro-pores, low CEC)
• Silt: 0.05 – 0.002 mm (smooth/floury feel, medium water holding)
• Clay: < 0.002 mm (colloidal; sticky/plastic, micro-pores, very high CEC)

Ideal Soil Volume Composition:
• 45% Mineral solids
• 5% Organic matter
• 25% Soil air (macro-pores)
• 25% Soil water (micro-pores)

Key Physical Formulas:
• Bulk Density (Db) = Mass of oven-dry soil ÷ Total bulk volume (typical loam: ~1.33 g/cm³)
• Particle Density (Dp) = Mass of oven-dry soil ÷ Volume of solids (standard average: 2.65 g/cm³)
• % Porosity = [1 − (Db ÷ Dp)] × 100
If Db = 1.33 and Dp = 2.65, Porosity ≈ 50%.""",
            stepByStepGuide = listOf(
                "Step 1: Wet a pinch of soil and rub it between your thumb and finger.",
                "Step 2: Gritty = Sand; Silky smooth = Silt; Sticky ribbon = Clay.",
                "Step 3: Use the formula Db = Oven-dry mass ÷ Total volume.",
                "Step 4: Find porosity by calculating [1 - (Db / 2.65)] × 100."
            ),
            keyTerms = listOf("Loam", "Bulk Density", "Particle Density", "Porosity", "Colloids"),
            diagramCaption = "Ideal soil makeup balances 50% solid particles and 50% pore space for air and water."
        ),
        Lesson(
            id = "ss_3",
            subjectId = "soil_science",
            order = 3,
            titleEn = "Soil pH, CEC & Fertilizer Computation",
            titleFil = "pH ng Lupa, CEC at Komputasyon ng Abono",
            readMinutes = 7,
            shortNotesEn = "Optimal pH for most crops is 6.0–7.0. Acidic soils are corrected with lime (CaCO₃). N promotes green leaves, P supports roots/flowers, K strengthens stems and fruit quality.",
            shortNotesFil = "Pinakamagandang pH ng lupa ay 6.0–7.0. Ginagamit ang apog (lime) sa maasim na lupa. N para sa dahon, P para sa ugat, K para sa bunga.",
            simpleNotesEn = "Soil pH tells if soil is sour (acidic) or bitter (alkaline). Add lime to fix sour soil. Fertilizer numbers N-P-K stand for Nitrogen (leaves), Phosphorus (roots), and Potassium (fruits).",
            simpleNotesFil = "Ipinapakita ng pH kung maasim ang lupa. Lagyan ng apog para bumalik sa balanse. Ang N-P-K ay pagkain ng dahon, ugat, at bunga.",
            detailedLecture = """Essential Macro-nutrients:
• Primary: Nitrogen (N - vegetative growth, chlorophyll), Phosphorus (P - ATP, root growth, flowering), Potassium (K - stomatal control, starch translocation, disease resistance).
• Secondary: Calcium (Ca - cell wall), Magnesium (Mg - core atom of chlorophyll), Sulfur (S - amino acids).

Cation Exchange Capacity (CEC):
Total capacity of a soil to hold exchangeable cations (Ca²⁺, Mg²⁺, K⁺, NH₄⁺, H⁺, Al³⁺). Expressed in meq/100g or cmol_c/kg. Humus and 2:1 clays (montmorillonite) have very high CEC; sandy soils and kaolinite (1:1) have low CEC.

Fertilizer Weight Formula (Must-Memorize!):
Weight of Fertilizer (kg) = Recommended Nutrient Rate (kg/ha) ÷ (% Nutrient in Fertilizer as decimal)

Example Problem:
Apply 90 kg N/ha using Urea (46-0-0).
Weight = 90 ÷ 0.46 = 195.65 kg Urea/ha (≈ 3.91 bags of 50 kg Urea).

Common Commercial Fertilizers:
• Urea: 46-0-0
• Ammonium Sulfate: 21-0-0 (with 24% S)
• Complete: 14-14-14
• Ammophos: 16-20-0
• Muriate of Potash (MOP): 0-0-60""",
            stepByStepGuide = listOf(
                "Step 1: Read the target nutrient rate (example: 90 kg N/ha).",
                "Step 2: Check the bag grade (Urea = 46% N, or 0.46).",
                "Step 3: Divide needed nutrient by the decimal grade: 90 ÷ 0.46 = 195.65 kg.",
                "Step 4: Divide by 50 kg to get the exact number of bags (≈ 4 bags)."
            ),
            keyTerms = listOf("CEC", "Urea 46-0-0", "MOP 0-0-60", "Lime", "Montmorillonite"),
            diagramCaption = "Always check soil pH (6.0–7.0) before applying fertilizers to avoid nutrient lock-up."
        ),

        // --- CROP PROTECTION ---
        Lesson(
            id = "cp_1",
            subjectId = "crop_protection",
            order = 1,
            titleEn = "Integrated Pest Management (IPM)",
            titleFil = "Pinagsamang Pamamahala ng Peste (IPM)",
            readMinutes = 6,
            shortNotesEn = "IPM combines cultural, mechanical, biological, genetic, and chemical controls (last resort). Key thresholds: EIL (Economic Injury Level) and ET (Economic Threshold).",
            shortNotesFil = "Pinagsasama ng IPM ang kultural, pisikal, biyolohikal, at kemikal na paraan (huling opsyon). Mahalaga ang EIL at ET.",
            simpleNotesEn = "Don't spray poison right away! First keep plants healthy, use natural enemies like ladybugs, and check pest counts. Spray only when pests can cause real money loss.",
            simpleNotesFil = "Huwag agad mag-spray ng lason. Alagaan ang halaman, gumamit ng kaibigang insekto tulad ng ladybug, at mag-spray lang kung malaki na ang sira.",
            detailedLecture = """Core IPM Pyramid (from Preventive to Last Resort):
1. Cultural Control: Sanitation, crop rotation, synchronous planting, proper spacing.
2. Host Plant Resistance: Certified tolerant/resistant varieties (e.g., tungro-resistant rice).
3. Biological Control: Parasitoids (Trichogramma), predators (Coccinellidae / lady beetles, spiders), pathogens (Bacillus thuringiensis / Bt).
4. Mechanical / Physical Control: Hand-picking, light traps, bagging fruits, solarization.
5. Chemical Control (Last Resort): Selective pesticides applied only at Economic Threshold (ET), respecting PHI (Pre-Harvest Interval).

Threshold Concepts:
• Economic Injury Level (EIL): Lowest pest population density causing economic damage equal to control cost.
• Economic Threshold (ET / Action Threshold): Pest density at which control measures MUST start to prevent reaching EIL (always lower than EIL).

Pesticide Toxicity Color Bands (Philippines FPA):
• Red Band: Extremely toxic (Category I)
• Yellow Band: Moderately toxic (Category II)
• Blue Band: Slightly toxic (Category III)
• Green Band: Least toxic (Category IV)""",
            stepByStepGuide = listOf(
                "Step 1: Monitor the field regularly to identify real pests vs. beneficial insects.",
                "Step 2: Compare pest count against the Economic Threshold (ET).",
                "Step 3: Try cultural, mechanical, and biological controls first.",
                "Step 4: Use selective chemical control ONLY if ET is reached, reading the label color band."
            ),
            keyTerms = listOf("EIL", "Economic Threshold", "Trichogramma", "Bt", "FPA Color Bands"),
            diagramCaption = "Animated IPM Cycle showing Monitor → Identify → Check Threshold → Act → Evaluate."
        ),
        Lesson(
            id = "cp_2",
            subjectId = "crop_protection",
            order = 2,
            titleEn = "Plant Pathology & The Disease Triangle",
            titleFil = "Patolohiya ng Halaman at Tatsulok ng Sakit",
            readMinutes = 6,
            shortNotesEn = "A plant disease occurs only when three factors meet: a susceptible host, a virulent pathogen, and a favorable environment (over time).",
            shortNotesFil = "Magkakaroon lang ng sakit ang halaman kung magtatagpo ang mahinang halaman (host), malakas na pathogen, at paborableng kapaligiran.",
            simpleNotesEn = "Three things cause plant sickness: (1) a weak plant, (2) a germ (fungus, bacteria, or virus), and (3) wet or hot weather that helps the germ grow. Remove just one side to stop the disease!",
            simpleNotesFil = "Tatlong bagay ang nagdudulot ng sakit: mahinang tanim, mikrobyo, at bagay na panahon. Alisin ang isa para mapigilan ang sakit.",
            detailedLecture = """The Plant Disease Triangle (+ Time = Disease Pyramid):
• Host: Must be genetically susceptible.
• Pathogen: Fungi (~70–80% of plant diseases), bacteria, viruses, nematodes, phytoplasmas.
• Environment: Humidity, leaf wetness, soil moisture, temperature.

Signs vs. Symptoms:
• Sign: Actual visible pathogen or its parts (mycelium, spores, bacterial ooze, sclerotia).
• Symptom: Plant's observable reaction to infection (chlorosis, necrosis, wilting, mosaic, galls, rots).

Major Philippine Crop Diseases:
• Rice Blast (Magnaporthe oryzae — Fungus; diamond-shaped leaf lesions)
• Bacterial Leaf Blight (Xanthomonas oryzae pv. oryzae — Bacteria; wavy yellow-white margins, bacterial ooze test)
• Rice Tungro (Virus complex transmitted by Green Leafhopper Nephotettix virescens)
• Panama Disease of Banana (Fusarium oxysporum f. sp. cubense — Fungus)
• Sigatoka Leaf Spot (Mycosphaerella spp. — Fungus)""",
            stepByStepGuide = listOf(
                "Step 1: Look closely — do you see the germ itself (SIGN) or plant reaction (SYMPTOM)?",
                "Step 2: Do the bacterial ooze test in clear water for suspected bacterial wilt.",
                "Step 3: Check the Disease Triangle: Host + Pathogen + Environment.",
                "Step 4: Break one side — plant resistant seeds, improve drainage, or sanitize tools."
            ),
            keyTerms = listOf("Disease Triangle", "Sign vs Symptom", "Magnaporthe oryzae", "Tungro", "Ooze test"),
            diagramCaption = "Break any side of Host + Pathogen + Environment to protect crops from outbreaks."
        ),
        Lesson(
            id = "cp_3",
            subjectId = "crop_protection",
            order = 3,
            titleEn = "Entomology & Major Insect Pests",
            titleFil = "Entomolohiya at mga Pangunahing Insektong Peste",
            readMinutes = 5,
            shortNotesEn = "Insects have 3 body regions (head, thorax, abdomen), 3 pairs of legs, and 2 pairs of wings (usually). Metamorphosis can be complete (holometabolous) or incomplete (hemimetabolous).",
            shortNotesFil = "Ang insekto ay may 3 bahagi ng katawan (ulo, thorax, tiyan) at 3 pares ng paa. May kumpleto at di-kumpletong metamorphosis.",
            simpleNotesEn = "Real insects have 6 legs and 3 body parts. Spiders have 8 legs so they are not insects — they are helpful friends that eat pests! Caterpillars turn into moths or butterflies.",
            simpleNotesFil = "Ang insekto ay may 6 na paa. Ang gagamba ay may 8 paa at kaibigan natin dahil kumakain ng peste.",
            detailedLecture = """Types of Insect Metamorphosis:
• Ametabolous (No change): Egg → Young → Adult (silverfish).
• Hemimetabolous (Incomplete / Gradual): Egg → Nymph → Adult (grasshoppers, leafhoppers, true bugs, planthoppers).
• Holometabolous (Complete): Egg → Larva → Pupa → Adult (butterflies, moths, beetles, flies, bees).

Key Insect Mouthparts & Damage Symptoms:
• Chewing (Lepidoptera larvae, beetles): Defoliation, deadhearts/whiteheads (rice stem borer).
• Piercing-Sucking (BPH Nilaparvata lugens, aphids, leafhoppers): Hopperburn, honeydew, viral transmission.
• Rasping-Sucking (Thrips): Silvering/curling of young leaves.

Top Philippine Crop Pests:
• Brown Planthopper (Nilaparvata lugens) — transmits Grassy & Ragged Stunt viruses.
• Fall Armyworm (Spodoptera frugiperda) — invasive corn pest.
• Yellow Stem Borer (Scirpophaga incertulas) — deadheart & whitehead.
• Mango Pulp Weevil (Sternochetus frigidus) — quarantine pest in Palawan.""",
            stepByStepGuide = listOf(
                "Step 1: Count the legs: 6 legs = Insect; 8 legs = Arachnid (spider/mite).",
                "Step 2: Check the leaf damage: chewed holes = chewing insect; yellow/burnt = sucking insect.",
                "Step 3: Match life cycle: Larva + Pupa = Complete; Nymph = Incomplete.",
                "Step 4: Protect natural predators like spiders, dragonflies, and lady beetles."
            ),
            keyTerms = listOf("Holometabolous", "Hemimetabolous", "Hopperburn", "Deadheart", "Spodoptera"),
            diagramCaption = "Knowing insect mouthparts helps diagnose pest damage faster in the field."
        )
    )
}
