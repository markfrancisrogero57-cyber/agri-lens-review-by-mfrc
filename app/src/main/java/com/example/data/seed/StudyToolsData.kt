package com.example.data.seed

import com.example.data.model.FormulaItem
import com.example.data.model.MnemonicItem
import com.example.data.model.TosAreaSummary
import com.example.data.model.TriviaItem

object StudyToolsData {

    val formulas: List<FormulaItem> = listOf(
        // === CROP SCIENCE ===
        FormulaItem(
            "f_cs_1", "crop_science",
            "Percent Seed Germination",
            "% Germination = (Normal Seedlings ÷ Total Seeds Tested) × 100",
            "Normal seedlings = strong healthy sprouts; standard certified seed target ≥ 85%.",
            "If 170 of 200 rice seeds sprout normally: (170 ÷ 200) × 100 = 85%.",
            "Remember RA 7308 certified seed minimums before adjusting seeding rates."
        ),
        FormulaItem(
            "f_cs_2", "crop_science",
            "Adjusted Seeding Rate",
            "Adjusted Rate (kg/ha) = Recommended Rate ÷ (% Germination as decimal)",
            "If target seeding rate is 40 kg/ha and seed tests at 80% (0.80), plant more seed.",
            "40 ÷ 0.80 = 50 kg/ha needed to achieve the full field stand.",
            "Lower germination ALWAYS raises the required seeding rate."
        ),
        FormulaItem(
            "f_cs_3", "crop_science",
            "Plant Population (Square Planting)",
            "Plants / ha = 10,000 m² ÷ (Row Spacing (m) × Hill Spacing (m))",
            "1 hectare = 10,000 m². For square planting, multiply row × plant spacing in meters.",
            "Mango at 10 m × 10 m: 10,000 ÷ 100 = 100 trees/ha. Corn at 0.75 m × 0.25 m = 53,333 plants/ha.",
            "Multiply by 1.155 for triangular/hexagonal planting (+15.5% more trees)."
        ),
        FormulaItem(
            "f_cs_4", "crop_science",
            "Land Equivalent Ratio (LER)",
            "LER = (Intercrop A ÷ Sole A) + (Intercrop B ÷ Sole B)",
            "Compares intercropping efficiency against sole/monocropping yield.",
            "Corn (3.5/5.0) + Mungbean (0.6/1.0) = 0.70 + 0.60 = 1.30 → 30% land advantage.",
            "LER > 1.0 = advantageous; LER = 1.0 = equal; LER < 1.0 = disadvantage."
        ),
        FormulaItem(
            "f_cs_5", "crop_science",
            "Harvest Index (HI)",
            "HI = Economic Yield (grain/fruit) ÷ Biological Yield (total biomass)",
            "Measures how efficiently a crop partitions biomass into harvestable product.",
            "Rice grain 5 t/ha, total dry biomass 10 t/ha → HI = 5 ÷ 10 = 0.50 (50%).",
            "Modern semi-dwarf HYV rice typically achieves HI of 0.45–0.50."
        ),

        // === SOIL SCIENCE ===
        FormulaItem(
            "f_ss_1", "soil_science",
            "Fertilizer Weight & 50-kg Bags",
            "Fertilizer (kg) = Recommended Nutrient (kg/ha) ÷ (% Nutrient ÷ 100)",
            "Divide kg result by 50 to get the number of standard 50-kg bags.",
            "Need 90 kg N/ha from Urea (46-0-0): 90 ÷ 0.46 = 195.65 kg (≈ 3.91 bags).",
            "Quick mental check: Urea is just under half N, so kg Urea is slightly over 2× N needed."
        ),
        FormulaItem(
            "f_ss_2", "soil_science",
            "Bulk Density (Db)",
            "Db (g/cm³) = Mass of Oven-Dry Soil (g) ÷ Total Bulk Volume (cm³)",
            "Includes both solid particles and pore spaces. Ideal loam ≈ 1.33 g/cm³.",
            "130 g dry soil in a 100 cm³ core ring → Db = 130 ÷ 100 = 1.30 g/cm³.",
            "Higher Db = more compaction = less pore space and slower root penetration."
        ),
        FormulaItem(
            "f_ss_3", "soil_science",
            "Percent Pore Space (Porosity)",
            "% Porosity = [1 − (Bulk Density ÷ Particle Density)] × 100",
            "Standard average Particle Density (Dp) for mineral soils = 2.65 g/cm³.",
            "Db = 1.33 g/cm³: [1 − (1.33 ÷ 2.65)] × 100 ≈ 49.8% (≈ 50% pores!).",
            "Classic ALE shortcut: if Db = 1.325, Porosity is EXACTLY 50%."
        ),
        FormulaItem(
            "f_ss_4", "soil_science",
            "Gravimetric Soil Moisture (%MC)",
            "%MC = [(Fresh Soil − Oven-Dry Soil) ÷ Oven-Dry Soil] × 100",
            "ALWAYS divide by the OVEN-DRY weight, never the fresh wet weight.",
            "Fresh = 120 g, Dry = 100 g → [(120 − 100) ÷ 100] × 100 = 20% moisture.",
            "Trap alert: board exams love giving the wet weight as a distractor divisor!"
        ),
        FormulaItem(
            "f_ss_5", "soil_science",
            "Multi-Fertilizer N-P₂O₅-K₂O Computation",
            "Step 1: Solve K₂O (14-14-14 or 0-0-60) → Step 2: Remaining P₂O₅ (16-20-0) → Step 3: Remaining N (46-0-0)",
            "Always subtract nutrients already supplied by complete or compound fertilizers before computing Urea.",
            "For 90-60-30 kg/ha: 214.3 kg 14-14-14 (gives 30-30-30) → 150 kg 16-20-0 (gives 24-30-0) → 78.3 kg 46-0-0 (remaining 36 kg N).",
            "Working backwards from K → P → N prevents double-counting Nitrogen!"
        ),

        // === CROP PROTECTION ===
        FormulaItem(
            "f_cp_1", "crop_protection",
            "Spray Dilution Formula",
            "C1 × V1 = C2 × V2  →  V1 = (C2 × V2) ÷ C1",
            "C1 = product concentration, V1 = product to measure, C2 = target spray %, V2 = sprayer tank volume.",
            "Make 16 L (16,000 mL) of 0.1% spray from 10% EC: (0.1 × 16,000) ÷ 10 = 160 mL product.",
            "Keep units identical on both sides (both % or both ppm; both mL or both L)."
        ),
        FormulaItem(
            "f_cp_2", "crop_protection",
            "Pest / Disease Incidence (%)",
            "% Incidence = (Number of Infected Plants ÷ Total Plants Sampled) × 100",
            "Measures how widespread a pest or disease is across a field sample.",
            "18 infected rice hills out of 100 sampled → 18% disease incidence.",
            "Incidence counts HOW MANY plants are sick; Severity scores HOW MUCH leaf area is damaged."
        ),
        FormulaItem(
            "f_cp_3", "crop_protection",
            "Disease Severity Index (DSI)",
            "% Severity = [Σ(Rating × Count) ÷ (Total Sampled × Highest Rating)] × 100",
            "Uses standardized rating scales (e.g., 0–9 IRRI blast or blight scale).",
            "Sample 10 plants on a 0–5 scale with rating sum 20 → [20 ÷ (10 × 5)] × 100 = 40%.",
            "Higher DSI signals stronger yield-loss risk than incidence alone."
        ),
        FormulaItem(
            "f_cp_4", "crop_protection",
            "Economic Injury Level (EIL)",
            "EIL = C ÷ (V × I × D × K)",
            "C = control cost/ha, V = crop value/unit, I = injury/pest, D = damage/injury, K = control efficiency.",
            "If crop price (V) rises, EIL drops — lower pest counts justify spraying.",
            "Remember: ET (Action Threshold) is ALWAYS set BELOW EIL so you act in time."
        ),
        FormulaItem(
            "f_cp_5", "crop_protection",
            "Knapsack Sprayer Calibration (L/ha)",
            "Output (L/ha) = (Water Sprayed in L ÷ Test Area in m²) × 10,000 m²/ha",
            "Test Area = Swath Width (m) × Walking Distance (m). Tanks/ha = Output ÷ Tank Volume (L).",
            "2.5 L sprayed over 100 m² (2 m × 50 m) → 250 L/ha ÷ 16 L tank = 15.6 tanks/ha.",
            "Product per tank = Recommended Rate per ha ÷ Number of tanks per ha."
        ),

        // === ANIMAL SCIENCE ===
        FormulaItem(
            "f_as_1", "animal_science",
            "Feed Conversion Ratio (FCR)",
            "FCR = Total Feed Consumed (kg) ÷ Total Weight Gain (kg)",
            "Weight gain = Final Weight − Initial Weight. Lower FCR means better efficiency.",
            "Pig eats 270 kg feed to gain 90 kg → FCR = 270 ÷ 90 = 3.0.",
            "Typical benchmarks: Broiler ~1.5–1.8, Swine ~2.6–3.2, Beef ~6–8."
        ),
        FormulaItem(
            "f_as_2", "animal_science",
            "Average Daily Gain (ADG)",
            "ADG = (Final Weight − Initial Weight) ÷ Number of Days",
            "Measures daily growth rate in kg/day or g/day.",
            "Calf grows from 120 kg to 240 kg in 150 days → (240 − 120) ÷ 150 = 0.80 kg/day.",
            "Higher ADG reduces days-to-market and lowers maintenance feed cost."
        ),
        FormulaItem(
            "f_as_3", "animal_science",
            "Dressing Percentage",
            "Dressing % = (Chilled Carcass Weight ÷ Live Weight) × 100",
            "Ratio of usable dressed carcass to live animal weight prior to slaughter.",
            "100 kg hog yields 72 kg carcass → (72 ÷ 100) × 100 = 72% dressing percentage.",
            "Usual rankings: Chicken/Swine (~70–75%) > Cattle (~55–62%) > Carabao/Goat (~45–52%)."
        ),
        FormulaItem(
            "f_as_4", "animal_science",
            "Crude Protein (Kjeldahl Factor)",
            "% Crude Protein (CP) = % Nitrogen (N) × 6.25",
            "Based on the assumption that average feed proteins contain ~16% nitrogen (100 ÷ 16 = 6.25).",
            "Soybean meal has 7.0% N → 7.0 × 6.25 = 43.75% Crude Protein.",
            "One of the most frequently repeated Animal Science board exam computations!"
        ),
        FormulaItem(
            "f_as_5", "animal_science",
            "Pearson Square Feed Formulation",
            "Parts Energy = |Protein% − Target%|  |  Parts Protein = |Target% − Energy%|",
            "Target CP% MUST lie between the energy feed CP% and protein supplement CP%. Divide each part by Total Parts × 100 for % inclusion.",
            "Corn (8.5% CP) + SBM (44% CP) for 16% CP: Corn = 28 parts (78.9%), SBM = 7.5 parts (21.1%). Total = 35.5 parts.",
            "Always subtract diagonally across the square, then read the ingredient straight across!"
        ),

        // === AGRICULTURAL ECONOMICS ===
        FormulaItem(
            "f_ae_1", "agri_economics",
            "Marketing Margin & Farmer's Share",
            "MM = Retail Price − Farmgate Price  |  Farmer's Share = (Farmgate ÷ Retail) × 100",
            "Measures the gap paid for marketing services vs what the farmer actually keeps.",
            "Farmgate ₱20/kg, Retail ₱50/kg → MM = ₱30/kg; Farmer's Share = (20 ÷ 50) × 100 = 40%.",
            "High processing/spoilage crops (fresh vegetables) tend to have bigger margins."
        ),
        FormulaItem(
            "f_ae_2", "agri_economics",
            "Return on Investment (ROI)",
            "ROI (%) = (Net Income ÷ Total Cost) × 100",
            "Net Income = Gross Revenue − Total Cost (Cash + Non-cash).",
            "Revenue ₱120,000, Cost ₱80,000 → Net ₱40,000 → ROI = (40,000 ÷ 80,000) × 100 = 50%.",
            "Don't confuse ROI (divides by Total Cost) with Profit Margin (divides by Revenue)."
        ),
        FormulaItem(
            "f_ae_3", "agri_economics",
            "Break-Even Price (BEP)",
            "Break-Even Price = Total Cost ÷ Total Yield",
            "Minimum selling price per kg/unit needed so profit equals zero (no loss).",
            "Total cost ₱45,000 for 3,000 kg palay → BEP = ₱15.00/kg.",
            "Selling below BEP means the farm is operating at a loss."
        ),
        FormulaItem(
            "f_ae_4", "agri_economics",
            "Price Elasticity of Demand (Ed)",
            "Ed = % Δ Quantity Demanded ÷ % Δ Price",
            "|Ed| > 1 Elastic • |Ed| = 1 Unit Elastic • |Ed| < 1 Inelastic (staples like rice!).",
            "Price rises 10%, demand falls 4% → |Ed| = 0.4 (Inelastic necessity).",
            "Basic food staples usually have inelastic demand because buyers have few substitutes."
        ),
        FormulaItem(
            "f_ae_5", "agri_economics",
            "Gross Margin, Net Income & BCR",
            "GM = Rev − VC  |  Net = Rev − (VC + FC)  |  BCR = Gross Revenue ÷ Total Cost",
            "Gross Margin measures short-run return above variable costs; BCR > 1.0 means profitable.",
            "Rev ₱120,000, VC ₱55,000, FC ₱25,000 → GM ₱65,000; Net ₱40,000; BCR = 1.50.",
            "Every ₱1.00 spent returns ₱1.50 in gross sales when BCR = 1.50."
        ),
        FormulaItem(
            "f_ae_6", "agri_economics",
            "Break-Even Yield & Straight-Line Depreciation",
            "BEY = Total Cost ÷ Price  |  Annual Dep. = (Asset Cost − Salvage Value) ÷ Useful Life",
            "BEY tells minimum harvest needed to break even; depreciation spreads fixed machinery cost per year.",
            "Tractor ₱180,000, Salvage ₱30,000, Life 10 yrs → (180k − 30k) ÷ 10 = ₱15,000/yr.",
            "Never forget to subtract Salvage Value before dividing by Useful Life!"
        ),

        // === AGRICULTURAL EXTENSION ===
        FormulaItem(
            "f_ax_1", "agri_extension",
            "Technology Adoption Rate (%)",
            "Adoption Rate (%) = (Number of Adopters ÷ Total Target Farmers) × 100",
            "Tracks the share of barangay/target farmers who actually apply the recommended practice.",
            "45 of 120 rice farmers adopt AWD irrigation → (45 ÷ 120) × 100 = 37.5%.",
            "Combine with Rogers' curve to see which adopter segment is already convinced."
        ),
        FormulaItem(
            "f_ax_2", "agri_extension",
            "Rogers Adopter Curve Counts",
            "Innov 2.5% • Early Ad 13.5% • Early Maj 34% • Late Maj 34% • Laggards 16%",
            "Always sums to 100% of a social system along a bell-shaped normal distribution.",
            "In 200 farmers: 5 Innovators, 27 Early Adopters, 68 Early Maj, 68 Late Maj, 32 Laggards.",
            "Exam favorite! Double-check the sum: 2.5 + 13.5 + 34 + 34 + 16 = 100%."
        ),
        FormulaItem(
            "f_ax_3", "agri_extension",
            "Training Knowledge Gain (%)",
            "Gain (%) = [(Post-Test − Pre-Test) ÷ Pre-Test] × 100",
            "Evaluates effectiveness of an extension seminar or Farmer Field School (FFS).",
            "Pre-test 50%, Post-test 80% → [(80 − 50) ÷ 50] × 100 = 60% relative gain.",
            "Method demos build Skills; lectures build Knowledge; field trips shift Attitudes (KSA)."
        )
    )

    val mnemonics: List<MnemonicItem> = listOf(
        // === CROP SCIENCE ===
        MnemonicItem(
            "m_cs_1", "crop_science", "W-R-G-B",
            "Seed Certification Tag Colors (RA 7308)",
            listOf(
                "W" to "White — Breeder Seed (highest purity)",
                "R" to "Red — Foundation Seed",
                "G" to "Green — Registered Seed",
                "B" to "Blue — Certified Seed (farmers' bag)"
            ),
            "Say: 'We Really Grow Best!' from breeder down to farmer."
        ),
        MnemonicItem(
            "m_cs_2", "crop_science", "E-H",
            "Epigeal vs. Hypogeal Germination",
            listOf(
                "E" to "Epigeal = 'E' for Elevated (cotyledons ABOVE soil, e.g., mungbean, beans)",
                "H" to "Hypogeal = 'H' for Hidden/Hypo below (cotyledons BELOW soil, e.g., rice, corn)"
            ),
            "Think hypothermia = low/below, epidermis = outer/above."
        ),
        MnemonicItem(
            "m_cs_3", "crop_science", "C3-C4-CAM",
            "Photosynthetic Pathways",
            listOf(
                "C3" to "Rice, Wheat, Potato (3-PGA, cool conditions)",
                "C4" to "Corn, Sugarcane, Sorghum (Kranz anatomy, hot sun)",
                "CAM" to "Pineapple, Cactus, Orchids (night CO₂ intake, water saver)"
            ),
            "Memory line: 'C3 Rice, C4 Corn, CAM Cactus/Pineapple!'"
        ),
        MnemonicItem(
            "m_cs_4", "crop_science", "A-G-C-A-E",
            "5 Major Plant Hormones",
            listOf(
                "A" to "Auxin — Apical dominance, rooting",
                "G" to "Gibberellin — Growth/elongation & breaks dormancy",
                "C" to "Cytokinin — Cell division & delays aging",
                "A" to "ABA (Abscisic Acid) — Stress hormone, closes stomata",
                "E" to "Ethylene — Ripens fruit & leaf drop"
            ),
            "Think: A-G-C grow the plant; A-E slow, protect, or ripen it."
        ),

        // === SOIL SCIENCE ===
        MnemonicItem(
            "m_ss_1", "soil_science", "CLORPT",
            "Hans Jenny's 5 Soil-Forming Factors",
            listOf(
                "CL" to "Climate (rainfall & temperature)",
                "O" to "Organisms (plants, microbes, earthworms)",
                "R" to "Relief / Topography (slope & elevation)",
                "P" to "Parent Material (rocks, alluvium, volcanic ash)",
                "T" to "Time (duration of weathering)"
            ),
            "Pronounce it 'CLOR-PT' — guaranteed Soil Science classic!"
        ),
        MnemonicItem(
            "m_ss_2", "soil_science", "O-A-E-B-C-R",
            "Master Soil Horizons (Top to Bedrock)",
            listOf(
                "O" to "Organic litter layer",
                "A" to "Topsoil (dark humus, roots)",
                "E" to "Eluviation — EXIT / leached pale zone",
                "B" to "Subsoil / Illuviation — BANK / accumulation zone",
                "C" to "Crumbled partially weathered parent rock",
                "R" to "Real solid bedrock"
            ),
            "Never confuse E and B: E = Exit (leaves), B = Bank (deposits)."
        ),
        MnemonicItem(
            "m_ss_3", "soil_science", "C. HOPKiNS CaFe",
            "Essential Plant Nutrients (CHOPKiNS)",
            listOf(
                "C H O" to "Carbon, Hydrogen, Oxygen (from air & water)",
                "P K N S" to "Phosphorus, Potassium, Nitrogen, Sulfur",
                "Ca Mg" to "Calcium, Magnesium",
                "Fe+" to "Iron + Mn, Zn, Cu, B, Mo, Cl, Ni (micronutrients)"
            ),
            "Phrase: 'C. HOPKiNS CaFe, Managed by Mine Cousins Mo, B, Cl!'"
        ),
        MnemonicItem(
            "m_ss_4", "soil_science", "45-5-25-25",
            "Ideal Mineral Soil Volume",
            listOf(
                "45%" to "Mineral solids",
                "5%" to "Organic matter",
                "25%" to "Soil air (macropores)",
                "25%" to "Soil water (micropores)"
            ),
            "Half solid (50%), half space (50%) — roots need both air and water!"
        ),

        // === CROP PROTECTION ===
        MnemonicItem(
            "m_cp_1", "crop_protection", "R-Y-B-G",
            "Philippine FPA Pesticide Toxicity Color Bands",
            listOf(
                "R" to "Red — Category I (Extremely toxic / Skull)",
                "Y" to "Yellow — Category II (Moderately toxic)",
                "B" to "Blue — Category III (Slightly toxic)",
                "G" to "Green — Category IV (Least toxic)"
            ),
            "Danger drops from fiery Red to safe-looking Green — still handle carefully!"
        ),
        MnemonicItem(
            "m_cp_2", "crop_protection", "Sedges Have Edges",
            "Grass vs. Sedge vs. Broadleaf Weeds",
            listOf(
                "Sedge" to "Triangular solid stem (edges) — e.g., Cyperus rotundus (mutha)",
                "Grass" to "Round hollow stem with nodes — e.g., Echinochloa",
                "Broadleaf" to "Wide net-veined leaves — e.g., Amaranthus"
            ),
            "Old rhyme: 'Sedges have edges, rushes are round, grasses are hollow right down to the ground!'"
        ),
        MnemonicItem(
            "m_cp_3", "crop_protection", "H-P-E-T",
            "Plant Disease Triangle (+ Pyramid)",
            listOf(
                "H" to "Susceptible Host",
                "P" to "Virulent Pathogen",
                "E" to "Favorable Environment",
                "T" to "Time (turns Triangle into Disease Pyramid)"
            ),
            "Remove ANY one corner and the disease cannot break out!"
        ),
        MnemonicItem(
            "m_cp_4", "crop_protection", "ET < EIL",
            "Action Threshold vs. Economic Injury Level",
            listOf(
                "ET" to "Economic Threshold = ACT/Trigger point (lower count)",
                "EIL" to "Economic Injury Level = LOSS equals control cost (higher count)"
            ),
            "Alphabet trick: T (Threshold) triggers BEFORE I (Injury) hits your wallet."
        ),

        // === ANIMAL SCIENCE ===
        MnemonicItem(
            "m_as_1", "animal_science", "3-3-3",
            "Swine Gestation Period Shortcut",
            listOf(
                "3" to "3 months (~90 days)",
                "3" to "3 weeks (+21 days)",
                "3" to "3 days (+3 days) = 114 days TOTAL!"
            ),
            "Classic ALE number: Sow pregnancy = 3-3-3 (114 days average)."
        ),
        MnemonicItem(
            "m_as_2", "animal_science", "R-R-O-A",
            "4 Stomach Chambers of Ruminants",
            listOf(
                "R" to "Rumen — largest paunch; microbial fermentation",
                "R" to "Reticulum — honeycomb; hardware stomach",
                "O" to "Omasum — manyplies; water absorption",
                "A" to "Abomasum — true stomach (acid & enzymes)"
            ),
            "Say: 'Really Rapid Oxen Absorb!' or remember Abomasum = Acid stomach."
        ),
        MnemonicItem(
            "m_as_3", "animal_science", "21-28-35-17",
            "Poultry Egg Incubation Days",
            listOf(
                "21" to "Chicken (Gallus gallus)",
                "28" to "Peking / Mallard Duck & Turkey",
                "35" to "Muscovy Duck (Bibe)",
                "17" to "Quail (Pugo)"
            ),
            "Notice the +7 day jump: Quail 17 → Chicken 21 → Duck 28 → Muscovy 35!"
        ),
        MnemonicItem(
            "m_as_adek", "animal_science", "A-D-E-K",
            "Fat-Soluble Vitamins — Uses & Deficiencies",
            listOf(
                "A (Retinol / Carotene)" to "USES: Vision (rhodopsin pigment), epithelial membrane health, mucosal immunity & reproduction. | DEFICIENCY: Night blindness (nyctalopia), xerophthalmia, keratinization of cornea/mucosa, poor fertility.",
                "D (Cholecalciferol D3 / D2)" to "USES: Intestinal Ca & P absorption, bone mineralization, eggshell strength ('Sunshine Vitamin'). | DEFICIENCY: Rickets in young animals (bent soft bones), Osteomalacia in adults, soft/thin-shelled eggs in layers, milk fever in dairy cows.",
                "E (Tocopherol)" to "USES: Master cellular antioxidant protecting cell membrane lipids against peroxides; acts synergistically with Selenium (Se). | DEFICIENCY: White Muscle Disease (Nutritional Muscular Dystrophy in calves/lambs), 'Crazy Chick Disease' (Encephalomalacia), exudative diathesis, mulberry heart in pigs.",
                "K (Phylloquinone / Menadione)" to "USES: Blood clotting cofactor required by the liver for prothrombin synthesis. | DEFICIENCY: Prolonged clotting time, subcutaneous/internal hemorrhages, sweet clover disease (caused by dicumarol anticoagulant antagonist)."
            ),
            "Mnemonic: 'All Dogs Eat Kibble (ADEK)' or 'A Fat DECK of cards'! Stored in liver & adipose fat tissue; excess builds up (hypervitaminosis)."
        ),
        MnemonicItem(
            "m_as_water_vit", "animal_science", "B-COMPLEX & C",
            "Water-Soluble Vitamins (B1–B12 & C) — Uses & Deficiencies",
            listOf(
                "B1 (Thiamine)" to "USES: Carbohydrate metabolism (coenzyme TPP), nerve conduction. | DEFICIENCY: Beriberi / Polyneuritis ('Star-Gazing' chick posture with opisthotonos), Polioencephalomalacia (PEM) in ruminants.",
                "B2 (Riboflavin)" to "USES: Cellular oxidation & electron transport chain (FAD, FMN). | DEFICIENCY: 'Curled-Toe Paralysis' in chicks (sciatic nerve sheath degeneration), poor egg hatchability, clubbed down.",
                "B3 (Niacin / Nicotinic Acid)" to "USES: Hydrogen carrier in glycolysis & Krebs cycle (NAD, NADP). | DEFICIENCY: Pellagra in pigs/humans, 'Black Tongue' in dogs, severe dermatitis, enlarged hock joints in poultry.",
                "B5 (Pantothenic Acid)" to "USES: Component of Coenzyme A (CoA) for fat, carb & amino acid oxidation. | DEFICIENCY: 'Goose-Stepping' gait in swine (sciatic & peripheral nerve lesions), loss of coat hair pigment (achromotrichia).",
                "B6 (Pyridoxine)" to "USES: Amino acid transamination, decarboxylation & protein synthesis. | DEFICIENCY: Microcytic hypochromic anemia, epileptic-like convulsions, poor protein feed utilization.",
                "B7 (Biotin)" to "USES: Carboxylation cofactor in gluconeogenesis & fatty acid synthesis. | DEFICIENCY: Severe skin dermatitis, cracked hooves, footpad ulcers in pigs/broilers, 'spectacle eye' syndrome.",
                "B9 (Folic Acid)" to "USES: One-carbon transfer, purine/pyrimidine DNA synthesis & RBC formation. | DEFICIENCY: Macrocytic megaloblastic anemia, poor feathering, slipped tendon (perosis) in chicks.",
                "B12 (Cyanocobalamin)" to "USES: Propionate conversion in ruminants, methionine regeneration, RBC maturation (contains Cobalt Co). | DEFICIENCY: Pernicious anemia, wasting disease ('Pining' or 'Bush Sickness' in cobalt-deficient ruminants).",
                "Vitamin C (Ascorbic Acid)" to "USES: Collagen triple helix synthesis, capillary integrity, antioxidant; synthesized endogenously by farm livestock (except primates & guinea pigs). | DEFICIENCY: Scurvy, capillary hemorrhages, heat-stress vulnerability."
            ),
            "Mnemonic: 'The Rhythm Never Pails; Proud Beauty Finds Calling, C' (Thiamine, Riboflavin, Niacin, Pantothenic, Pyridoxine, Biotin, Folic, Cobalamin, C). Excess is flushed in urine, so monogastrics need regular dietary intake!"
        ),
        MnemonicItem(
            "m_as_eaa", "animal_science", "PVT TIM HALL",
            "10 Essential Amino Acids (EAA) — Uses & Functions",
            listOf(
                "P — Phenylalanine" to "USES: Precursor for tyrosine, dopamine, epinephrine & norepinephrine; vital for nervous system coordination and muscular protein synthesis.",
                "V — Valine" to "USES: Branched-Chain Amino Acid (BCAA); promotes muscle metabolism, tissue repair, and maintains positive nitrogen balance in growing stock.",
                "T — Threonine" to "USES: Major component of intestinal mucin proteins (protects gut mucosal barrier) and antibody immunoglobulins; supports skin and plumage collagen.",
                "T — Tryptophan" to "USES: Precursor for serotonin (calming neurotransmitter) and niacin (Vitamin B3); regulates feed intake, sleep, and reduces stress in swine.",
                "I — Isoleucine" to "USES: Branched-Chain Amino Acid (BCAA); energy substrate in skeletal muscle during heavy exercise or stress, hemoglobin production.",
                "M — Methionine" to "USES: 1st LIMITING amino acid in poultry! Sulfur-containing; methyl donor for choline/carnitine synthesis; essential for feather and egg protein.",
                "H — Histidine" to "USES: Precursor of histamine; vital for tissue growth, hemoglobin synthesis, and maintaining protective myelin nerve sheaths.",
                "A — Arginine" to "USES: Critical driver of urea cycle (ammonia detoxification); ESSENTIAL dietary requirement in poultry because birds lack carbamoyl phosphate synthetase.",
                "L — Leucine" to "USES: Branched-Chain Amino Acid (BCAA); powerful direct trigger of the mTOR pathway stimulating muscle protein synthesis and wound healing.",
                "L — Lysine" to "USES: 1st LIMITING amino acid in swine! Fundamental for lean muscle meat accretion, collagen cross-linking, and calcium absorption."
            ),
            "Mnemonic: 'PVT TIM HALL' (Private Tim Hall). Monogastrics (swine & poultry) CANNOT synthesize these 10 in sufficient amounts—they MUST be supplied in feed!"
        ),
        MnemonicItem(
            "m_as_neaa", "animal_science", "A-A-A-C-G-G-P-S-T-G",
            "Non-Essential & Conditionally Essential Amino Acids — Uses & Biosynthesis",
            listOf(
                "Alanine" to "USES: Core component of the Glucose-Alanine cycle; transports amino nitrogen safely from muscle to liver during fasting or stress.",
                "Asparagine" to "USES: Glycoprotein synthesis, cellular ammonia buffering, and central nervous system metabolic balance.",
                "Aspartic Acid (Aspartate)" to "USES: Key nitrogen donor in the urea cycle; precursor for purines, pyrimidines, and oxaloacetate in gluconeogenesis.",
                "Cysteine" to "USES: Sulfur-containing amino acid synthesized from Methionine; forms strong disulfide cross-links in wool, hair, and feather keratin; precursor of glutathione.",
                "Glutamic Acid (Glutamate)" to "USES: Central transamination hub in animal tissues; precursor of GABA inhibitory neurotransmitter and glutamine.",
                "Glutamine" to "USES: Primary energetic fuel for enterocytes (gut intestinal lining cells) and immune lymphocytes; renal ammonia excretion.",
                "Glycine" to "USES: Simplest amino acid; essential component of collagen helix, bile acid salts, and uric acid excretion pathway in poultry.",
                "Proline" to "USES: Cyclic amino acid essential for collagen matrix tensile strength, tendon, and ligament stability; conditionally essential in rapid chick growth.",
                "Serine" to "USES: Phosphorylation signaling, precursor for phospholipids (phosphatidylserine), sphingolipids, cysteine, and purine nucleotides.",
                "Tyrosine" to "USES: Synthesized from Phenylalanine; precursor for thyroid hormones (T3/T4) and dark melanin skin, feather, and hair pigment."
            ),
            "Memory tip: 'Non-Essential' does NOT mean unimportant! It means the animal's body can synthesize them from carbon skeletons and amino nitrogen, provided total dietary crude protein is adequate."
        ),
        MnemonicItem(
            "m_as_5", "animal_science", "C-G-C-S-C",
            "Livestock Gestation Days Ladder",
            listOf(
                "Swine" to "~114 days (3-3-3)",
                "Goat/Sheep" to "~150 days (5 months)",
                "Cattle" to "~283 days (~9.3 months)",
                "Carabao" to "~315 days (~10.5 months)",
                "Horse" to "~336 days (~11 months)"
            ),
            "Carabao waits ~1 month longer than cattle before calving!"
        ),

        // === AGRICULTURAL ECONOMICS ===
        MnemonicItem(
            "m_ae_1", "agri_economics", "F-P-T-P",
            "4 Marketing Utilities",
            listOf(
                "F" to "Form Utility — processing (palay → milled rice)",
                "P" to "Place Utility — transport (farm → Manila market)",
                "T" to "Time Utility — storage (warehouse until off-season)",
                "P" to "Possession Utility — buying/selling ownership transfer"
            ),
            "Think: 'Farmers Produce Tasty Products!'"
        ),
        MnemonicItem(
            "m_ae_2", "agri_economics", "4 Ps",
            "Marketing Mix Elements",
            listOf(
                "P1" to "Product (quality, packaging, variety)",
                "P2" to "Price (farmgate, wholesale, discounts)",
                "P3" to "Place (distribution channels, retail)",
                "P4" to "Promotion (ads, demos, branding)"
            ),
            "Every agribusiness plan checks all 4 Ps before launching!"
        ),
        MnemonicItem(
            "m_ae_3", "agri_economics", "MR = MC",
            "Profit Maximization Golden Rule",
            listOf(
                "MR" to "Marginal Revenue (extra income from 1 more unit)",
                "MC" to "Marginal Cost (extra cost of producing 1 more unit)"
            ),
            "Stop adding input the exact moment extra return equals extra cost."
        ),
        MnemonicItem(
            "m_ae_4", "agri_economics", "I-I-I (Stage II)",
            "Three Stages of Production",
            listOf(
                "I" to "Stage I — Irrational (keep adding input; APP still rising)",
                "II" to "Stage II — Rational (max APP to MPP = 0; BEST profit zone)",
                "III" to "Stage III — Irrational (MPP negative; too much input hurts yield)"
            ),
            "Stay in the sweet spot: Stage II = Rational Region!"
        ),

        // === AGRICULTURAL EXTENSION ===
        MnemonicItem(
            "m_ax_1", "agri_extension", "AIETA",
            "Rogers' 5-Step Adoption Process",
            listOf(
                "A" to "Awareness — first hears about the idea",
                "I" to "Interest — seeks more details",
                "E" to "Evaluation — mentally weighs pros & cons",
                "T" to "Trial — tests on a small plot",
                "A" to "Adoption — full-scale continued use"
            ),
            "Think: 'Always Investigate Every Technology Appropriately!'"
        ),
        MnemonicItem(
            "m_ax_2", "agri_extension", "SMCR",
            "Berlo's Communication Model",
            listOf(
                "S" to "Source (extension worker / sender)",
                "M" to "Message (farming idea / content)",
                "C" to "Channel (radio, demo, SMS, FFS)",
                "R" to "Receiver (farmer / audience)"
            ),
            "Add Feedback from receiver back to source to complete two-way extension!"
        ),
        MnemonicItem(
            "m_ax_3", "agri_extension", "K-S-A",
            "Behavioral Objectives of Extension",
            listOf(
                "K" to "Knowledge — head (what farmers know)",
                "S" to "Skills — hands (what farmers can do)",
                "A" to "Attitudes — heart (what farmers feel/believe)"
            ),
            "Head, Hands, Heart — true extension changes all three!"
        ),
        MnemonicItem(
            "m_ax_4", "agri_extension", "SMART",
            "Good Extension Objective Checklist",
            listOf(
                "S" to "Specific",
                "M" to "Measurable",
                "A" to "Attainable / Achievable",
                "R" to "Realistic / Relevant",
                "T" to "Time-bound"
            ),
            "Example: '80% of barangay rice farmers apply AWD within 1 cropping season.'"
        )
    )

    // 45 Trending Every Year ALE Trivia — Special Spotlight on Animal Science (18 items!)
    val triviaItems: List<TriviaItem> = listOf(
        // === ANIMAL SCIENCE SPOTLIGHT (18 TRENDING ITEMS!) ===
        TriviaItem(
            "tr_as_1", "animal_science",
            "Which swine breed is nicknamed the 'Mother Breed' because of its large litter size and great mothering ability?",
            "Large White (Yorkshire)",
            "White with erect ears; top maternal breed crossed with Landrace for F1 sows in Philippine commercial piggeries.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_2", "animal_science",
            "What is the exact nickname of Duroc hogs, famous for growth rate, feed efficiency, and meat marbling?",
            "Red Power / Red Breed",
            "Solid red/cherry coat with drooping ears; widely used as a terminal sire in 3-way crossbreeding.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_3", "animal_science",
            "Which heavily muscled pig breed with black-and-white spotted coat is known as the 'Muscular Breed' yet prone to PSS (stress)?",
            "Pietrain",
            "Very high lean meat percentage; carries the halothane/stress gene (Porcine Stress Syndrome) producing PSE meat if stressed.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_4", "animal_science",
            "What is the gestation period of a Carabao (Bubalus bubalis) compared to Cattle (Bos taurus/indicus)?",
            "Carabao: ~315 days  |  Cattle: ~283 days",
            "Carabao stays pregnant roughly 1 full month (30+ days) longer than cattle! A yearly ALE favorite.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_5", "animal_science",
            "Which chicken breed is the #1 world-record white-egg layer (small body, white earlobes)?",
            "Single Comb White Leghorn",
            "Mediterranean class; white earlobes = white eggs (classic rule!). High feed efficiency and non-broody.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_6", "animal_science",
            "What classic earlobe color rule helps predict whether a hen lays white or brown eggs?",
            "White earlobe → White eggs  |  Red earlobe → Brown eggs",
            "Classic exceptions exist (like Araucana blue eggs), but this rule answers dozens of board trivia items!",
            "Board Classic", true
        ),
        TriviaItem(
            "tr_as_7", "animal_science",
            "Which term refers to the 'First Milk' rich in immunoglobulins that newborn piglets/calves MUST drink within 24 hours?",
            "Colostrum",
            "Transfers passive immunity antibodies before gut closure occurs around 24–36 hours after birth.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_8", "animal_science",
            "Why do newborn piglets ALWAYS receive an Iron Dextran injection on Day 3 of life?",
            "To prevent Baby Pig Anemia",
            "Sow's milk is very low in iron, and concrete pens prevent piglets from rooting in iron-rich soil.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_9", "animal_science",
            "What is the exact Filipino/technical name for the 'hardware stomach' of ruminants where nails or wire collect?",
            "Reticulum (Honeycomb)",
            "Sharp swallowed objects lodge in the reticulum, causing Hardware Disease (traumatic reticulopericarditis).",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_10", "animal_science",
            "Which cattle breed gives the world's highest VOLUME of milk (black-and-white), and which gives the highest BUTTERFAT %?",
            "Volume: Holstein Friesian  |  Butterfat: Jersey",
            "Holstein produces ~25–35+ L/day; Jersey milk is richest in fat (~5%) and golden color.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_11", "animal_science",
            "What is the meat term for: Cattle, Calf, Swine, Goat, Sheep, and Carabao?",
            "Beef • Veal • Pork • Chevon • Mutton/Lamb • Carabeef",
            "Meat nomenclature appears almost EVERY single licensure exam year! Note: Horse meat = horsemeat; Rabbit = lapin.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_12", "animal_science",
            "What is the exact act of giving birth in Cattle, Swine, Goat, Sheep, Horse, and Chicken?",
            "Calving • Farrowing • Kidding • Lambing • Foaling • Hatching",
            "Memorize parturition verbs together with gestation days for guaranteed Animal Science points.",
            "Board Classic", true
        ),
        TriviaItem(
            "tr_as_13", "animal_science",
            "Which goat breed with long drooping pendulous ears and a Roman nose is called the 'Jersey Cow of the Goat World'?",
            "Anglo-Nubian",
            "Famous for high butterfat milk (~4.5–5%) ideal for cheese making and dual-purpose meat/milk use.",
            "High-Yield", true
        ),
        TriviaItem(
            "tr_as_14", "animal_science",
            "Which Philippine indigenous duck produces 'balut' and takes 28 days to hatch (vs. 35 days for Muscovy / bibe)?",
            "Pateros Duck (Itik / Anas platyrhynchos)",
            "Muscovy duck (Cairina moschata) incubates 35 days and is raised mainly for meat.",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_15", "animal_science",
            "Which hormone triggers MILK LET-DOWN when a calf suckles or a milker massages the udder?",
            "Oxytocin",
            "Produced in the hypothalamus and released by the posterior pituitary; stress/adrenaline blocks oxytocin!",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_16", "animal_science",
            "What is the average estrus cycle length of a Sow, Cow, and Doe (Goat)?",
            "Sow: 21 days  |  Cow: 21 days  |  Doe/Ewe: 17–21 days",
            "And remember the AM-PM rule for AI in cattle: if seen in heat in the morning, breed in the afternoon!",
            "High-Yield", true
        ),
        TriviaItem(
            "tr_as_17", "animal_science",
            "Which part of a hen's reproductive tract deposits the EGGSHELL (takes ~19–20 hours of the 24-hour cycle)?",
            "Uterus (Shell Gland)",
            "Remember the sequence: Infundibulum (fertilization) → Magnum (albumen) → Isthmus (membrane) → Uterus (shell).",
            "Trending Every Year", true
        ),
        TriviaItem(
            "tr_as_18", "animal_science",
            "Which disease causes dark-red hemorrhagic spots, high fever, and near-100% mortality in Philippine pigs with NO vaccine?",
            "African Swine Fever (ASF)",
            "Caused by a large DNA virus (Asfarviridae); strict farm biosecurity and swill-feeding bans are essential!",
            "Trending Every Year", true
        ),

        // === CROP SCIENCE TRIVIA (6 ITEMS) ===
        TriviaItem(
            "tr_cs_1", "crop_science",
            "What is the world's first high-yielding semi-dwarf rice variety developed by IRRI in 1966 ('Miracle Rice')?",
            "IR8",
            "Cross between Peta (tall tropical) and Dee-geo-woo-gen (semi-dwarf); sparked the Green Revolution in Asia.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_cs_2", "crop_science",
            "Why is the mango flower-induction chemical KNO₃ (potassium nitrate) famous in the Philippines?",
            "It triggers off-season flowering of Carabao mango (pioneered by Dr. Ramon Barba)",
            "Dr. Ramon Barba was named a National Scientist of the Philippines for this breakthrough!",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_cs_3", "crop_science",
            "Which crop is uniquely known as the 'Tree of Life' and produces copra, coco water, and virgin coconut oil?",
            "Coconut (Cocos nucifera)",
            "Every single part from root to frond has commercial, food, or craft value in the Philippines.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_cs_4", "crop_science",
            "Which legume unusually pushes its fertilized flower pegs underground to form pods?",
            "Peanut / Groundnut (Arachis hypogaea)",
            "This unusual reproductive process is called geocarpy!",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_cs_5", "crop_science",
            "Which plant hormone acts both as a fruit ripener AND as a gas (the only gaseous phytohormone)?",
            "Ethylene (C₂H₄)",
            "Also used via 'kalburo' (calcium carbide) releasing acetylene gas to mimic ethylene ripening.",
            "High-Yield"
        ),
        TriviaItem(
            "tr_cs_6", "crop_science",
            "What is the strongest natural leaf fiber in the world, an iconic export crop of Bicol & Eastern Visayas?",
            "Abaca / Manila Hemp (Musa textilis)",
            "Used in tea bags, marine cordage, specialty paper, and Philippine banknotes!",
            "Trending Every Year"
        ),

        // === SOIL SCIENCE TRIVIA (5 ITEMS) ===
        TriviaItem(
            "tr_ss_1", "soil_science",
            "Which central element sits at the very heart of every chlorophyll molecule?",
            "Magnesium (Mg)",
            "Without Mg, plants develop interveinal chlorosis on older leaves first because Mg is mobile.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ss_2", "soil_science",
            "What is the famous 'Law of the Minimum' stating yield is limited by the scarcest nutrient?",
            "Justus von Liebig's Barrel Analogy",
            "The shortest wooden stave determines how much water the barrel can hold.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_ss_3", "soil_science",
            "Which 1:1 silicate clay mineral is dominant in highly weathered acidic Philippine upland soils (Ultisols/Oxisols)?",
            "Kaolinite",
            "Non-expanding, low CEC, and high phosphorus fixation compared to 2:1 montmorillonite.",
            "High-Yield"
        ),
        TriviaItem(
            "tr_ss_4", "soil_science",
            "Which free-living aquatic fern hosts Anabaena azollae to fix atmospheric nitrogen in flooded rice paddies?",
            "Azolla",
            "Acts as a fast-growing green manure bio-fertilizer cutting synthetic urea requirements.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ss_5", "soil_science",
            "Which color chart is universally used in the field to objectively describe soil hue, value, and chroma?",
            "Munsell Soil Color Chart",
            "Example: 10YR 4/3 → Hue 10YR, Value 4 (lightness), Chroma 3 (purity/strength).",
            "Trending Every Year"
        ),

        // === CROP PROTECTION TRIVIA (6 ITEMS) ===
        TriviaItem(
            "tr_cp_1", "crop_protection",
            "Which destructive invasive moth larva attacks corn whorls across the Philippines and shows an inverted 'Y' on its head?",
            "Fall Armyworm (Spodoptera frugiperda)",
            "Four dark dots arranged in a square on the 8th abdominal segment + inverted 'Y' head mark.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_cp_2", "crop_protection",
            "Which tiny parasitic wasp is mass-reared on rice moth eggs to destroy stem borer eggs before hatching?",
            "Trichogramma spp.",
            "A classic biological control agent in Philippine corn and rice IPM programs.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_cp_3", "crop_protection",
            "What is the world's worst weed, a perennial sedge with underground chains of tubers ('mutha')?",
            "Purple Nutsedge (Cyperus rotundus)",
            "Has a triangular solid stem; tilling can break tubers apart and actually spread it further!",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_cp_4", "crop_protection",
            "Which simple 5-minute clear-glass water test confirms Bacterial Wilt (Ralstonia solanacearum) in tomato/eggplant?",
            "Bacterial Ooze (Streaming) Test",
            "Milky white threads stream downward from the cut stem end — fungi never produce bacterial streaming!",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_cp_5", "crop_protection",
            "Which tiny pink-egged aquatic snail devours newly transplanted rice seedlings in the Philippines?",
            "Golden Apple Snail / Kuhol (Pomacea canaliculata)",
            "Bright pink egg clusters above the waterline are its unmistakable diagnostic sign.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_cp_6", "crop_protection",
            "Which lethal viroid disease (no protein coat!) destroys coconut palms mainly in the Bicol Region?",
            "Coconut Cadang-Cadang (CCCvd)",
            "Unique board trivia: it is a viroid — even smaller and simpler than a virus.",
            "High-Yield"
        ),

        // === AGRICULTURAL ECONOMICS TRIVIA (5 ITEMS) ===
        TriviaItem(
            "tr_ae_1", "agri_economics",
            "Which famous Latin phrase literally means 'all other things held equal or constant'?",
            "Ceteris paribus",
            "Used in economics whenever isolating the effect of price alone on quantity demanded or supplied.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_ae_2", "agri_economics",
            "What landmark 2019 Philippine law replaced rice import quotas (QR) with tariffs to fund the Rice Competitiveness Enhancement Fund (RCEF)?",
            "RA 11203 (Rice Tariffication Law)",
            "Channels tariff revenues into seeds, mechanization, credit, and extension training for rice farmers.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ae_3", "agri_economics",
            "Who is hailed as the 'Father of Modern Economics' who wrote The Wealth of Nations (1776)?",
            "Adam Smith",
            "Introduced the concept of the 'invisible hand' guiding self-interested markets.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_ae_4", "agri_economics",
            "Under the Philippine Cooperative Code (RA 9520), how many votes does a member owning 50 shares get vs. 1 share?",
            "One member, one vote (both get 1 vote!)",
            "Democratic member control separates cooperatives from investor-owned corporations.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ae_5", "agri_economics",
            "What is the cost of the next best alternative farm enterprise you gave up?",
            "Opportunity Cost",
            "Example: if choosing corn over mungbean forfeits ₱25,000 net income, ₱25,000 is the opportunity cost.",
            "High-Yield"
        ),

        // === AGRICULTURAL EXTENSION TRIVIA (5 ITEMS) ===
        TriviaItem(
            "tr_ax_1", "agri_extension",
            "Which landmark 1991 law devolved agricultural extension services from the DA to Local Government Units (LGUs)?",
            "RA 7160 (Local Government Code of 1991)",
            "One of the top 3 most repeated Agricultural Extension laws in ALE history!",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ax_2", "agri_extension",
            "What is the core universal philosophy of Agricultural Extension summarized in 4 words?",
            "Helping people help themselves",
            "Non-formal education that builds farmers' capacity rather than creating permanent dependency.",
            "Board Classic"
        ),
        TriviaItem(
            "tr_ax_3", "agri_extension",
            "Which extension pioneer coined the Diffusion of Innovations curve (Innovators 2.5% to Laggards 16%)?",
            "Everett M. Rogers",
            "Categorized adopters by how quickly they accept a new technology relative to peers.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ax_4", "agri_extension",
            "Which Philippine law (1997) serves as the Agriculture and Fisheries Modernization Act (AFMA)?",
            "RA 8435",
            "Strengthened research, extension, irrigation, credit, and SAFDZ zoning nationwide.",
            "Trending Every Year"
        ),
        TriviaItem(
            "tr_ax_5", "agri_extension",
            "What is the classic difference between a Method Demonstration and a Result Demonstration?",
            "Method = HOW to do a skill  |  Result = WHY it works (yield comparison)",
            "Method demo takes minutes/hours; Result demo runs across a full season comparing old vs. new practice.",
            "Board Classic"
        )
    )

    // Official PRC ALE Table of Specifications (TOS) — 6 Subjects × 100 Items = 600 Total (39 Topics)
    val tosAreas: List<TosAreaSummary> = TosBlueprintData.tosAreas
}
