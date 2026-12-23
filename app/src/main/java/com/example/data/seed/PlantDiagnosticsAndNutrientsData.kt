package com.example.data.seed

import com.example.data.model.EssentialNutrientInfo
import com.example.data.model.PlantPathogenSignItem

object PlantDiagnosticsAndNutrientsData {

    val pathogenSigns: List<PlantPathogenSignItem> = listOf(
        // ==================== FUNGI ====================
        PlantPathogenSignItem(
            id = "path_fungi_leaf_spot",
            group = "Fungi",
            title = "Fungal Leaf Spots & Blights",
            symptoms = "Circular, diamond-shaped, or irregular necrotic lesions with yellow halos, concentric target rings, or dry papery centers; premature leaf drop.",
            signs = "Dark fuzzy fungal mycelium, spore masses (conidia), or tiny black fruiting bodies (pycnidia/acervuli) inside dead tissue.",
            diagnosticCue = "Use a hand lens after incubating leaf in a moist sealed bag overnight: fuzzy mold growth confirms a fungus.",
            classicExamples = "Rice Blast (Magnaporthe oryzae — diamond gray lesions), Black Sigatoka (Pseudocercospora fijiensis), Early Blight of tomato (Alternaria solani — target rings).",
            spreadMode = "Wind-borne spores, rain splash, infected seeds/crop residue",
            managementTip = "Resistant varieties, balanced nitrogen (avoid excess N), field sanitation, and protectant/systemic fungicides (e.g., azoxystrobin, mancozeb)."
        ),
        PlantPathogenSignItem(
            id = "path_fungi_powdery",
            group = "Fungi",
            title = "Powdery Mildew",
            symptoms = "Leaf yellowing, slight curling, distortion, reduced photosynthesis, premature drying of flowers/fruits.",
            signs = "White to grayish flour-like powdery coating on UPPER (and sometimes lower) leaf surfaces consisting of hyphae and conidia.",
            diagnosticCue = "Easily rubs off with a finger like talcum powder; thrives in warm, dry days with humid nights (does NOT need free leaf wetness!).",
            classicExamples = "Cucurbits (Podosphaera xanthii), Mango blossom mildew, Mungbean/cowpea (Erysiphe polygoni).",
            spreadMode = "Wind-blown conidia",
            managementTip = "Good airflow, sulfur or triazole fungicides, resistant cultivars; avoid overhead watering stress."
        ),
        PlantPathogenSignItem(
            id = "path_fungi_rust_smut",
            group = "Fungi",
            title = "Rusts & Smuts",
            symptoms = "Stunted growth, weak stalks, leaf yellowing/necrosis (rusts), or swollen tumor-like galls on ears/tassels/grains (smuts).",
            signs = "Rust: powdery orange, yellow, or reddish-brown raised pustules (uredinia). Smut: dense masses of sooty black dusty spores (teliospores).",
            diagnosticCue = "Touch a pustule: rusty-orange or sooty black powder immediately stains your fingertips.",
            classicExamples = "Corn Rust (Puccinia sorghi / P. polysora), Coffee Leaf Rust (Hemileia vastatrix), Corn Smut (Ustilago maydis).",
            spreadMode = "Long-distance wind-borne spores",
            managementTip = "Use resistant hybrids, destroy infected smut galls before bursting, and apply labeled fungicides when disease pressure is high."
        ),
        PlantPathogenSignItem(
            id = "path_fungi_anthracnose",
            group = "Fungi",
            title = "Anthracnose & Fruit Rots",
            symptoms = "Sunken dark circular to irregular lesions on ripening fruits, stems, pods, and young shoots; blossom blight.",
            signs = "Salmon-pink or orange slimy spore droplets (conidial masses) oozing in concentric rings under humid conditions.",
            diagnosticCue = "Look for sunken craters on mango/papaya/chili with pinkish-orange mucilaginous spore dots.",
            classicExamples = "Mango Anthracnose (Colletotrichum gloeosporioides), Chili Anthracnose (C. capsici), Papaya fruit rot.",
            spreadMode = "Rain splash, humid packing, latent field infections",
            managementTip = "Prune canopy for sunlight, bag mango fruits, hot water treatment postharvest (52–55°C for 5–10 min), copper/protectant sprays."
        ),
        PlantPathogenSignItem(
            id = "path_fungi_wilt",
            group = "Fungi",
            title = "Fungal Vascular Wilt & Sheath Blight",
            symptoms = "One-sided yellowing and wilting of leaves, browning of internal vascular ring inside stem, or greenish-gray water-soaked bands on rice sheaths.",
            signs = "Cottony white mycelium and tiny hard brown mustard-seed-like survival structures (sclerotia).",
            diagnosticCue = "Split stem lengthwise: brown vascular streaks WITH NO milky bacterial ooze when placed in clear water.",
            classicExamples = "Panama Disease / Fusarium Wilt of banana (Fusarium oxysporum f. sp. cubense), Rice Sheath Blight (Rhizoctonia solani), Southern Blight (Sclerotium rolfsii).",
            spreadMode = "Infected soil, planting suckers, water movement, farm tools",
            managementTip = "Disease-free tissue-cultured planting material, crop rotation, raised beds, Trichoderma biocontrol, clean tools."
        ),

        // ==================== OOMYCETES (WATER MOLDS) ====================
        PlantPathogenSignItem(
            id = "path_oomycete",
            group = "Oomycete",
            title = "Downy Mildew & Late Blight (Water Molds)",
            symptoms = "Chlorotic yellow-green stripes or angular patches on UPPER leaf surface; rapid dark water-soaked blighting killing entire plants in wet weather.",
            signs = "White-to-gray downy fluffy spore growth mainly on the UNDERSIDE of leaves (sporangiophores) during cool wet mornings.",
            diagnosticCue = "Remember: Oomycetes are fungus-LIKE (cellulose cell walls, NOT chitin!) — standard benzimidazoles fail; metalaxyl/mefenoxam or phosphites work.",
            classicExamples = "Philippine Corn Downy Mildew (Peronosclerospora philippinensis), Late Blight of potato/tomato (Phytophthora infestans), Damping-off (Pythium spp.).",
            spreadMode = "Free water film, rain splash, swimming zoospores, morning dew",
            managementTip = "Metalaxyl seed treatment for corn, resistant varieties, wider spacing, good drainage, avoid evening overhead irrigation."
        ),

        // ==================== BACTERIA ====================
        PlantPathogenSignItem(
            id = "path_bacteria_wilt",
            group = "Bacteria",
            title = "Bacterial Wilt (Vascular)",
            symptoms = "Sudden rapid green wilting of whole plant (especially during hot afternoons) while leaves remain green at first; dark brown vascular discoloration.",
            signs = "NO mycelium or fruiting bodies! Instead: milky-white viscous BACTERIAL OOZE streams directly from cut stem ends.",
            diagnosticCue = "★ CLASSIC ALE TEST: Suspend a freshly cut lower stem in clear water — milky cloudy threads streaming downward within 2–5 minutes = BACTERIAL WILT!",
            classicExamples = "Tomato/eggplant/potato/banana Moko & Bacterial Wilt (Ralstonia solanacearum).",
            spreadMode = "Infected soil, irrigation water, contaminated pruning knives, root wounds",
            managementTip = "No curative chemical! Rotate with non-solanaceous crops (corn/rice), sanitize tools (10% bleach), graft onto resistant rootstocks, improve drainage."
        ),
        PlantPathogenSignItem(
            id = "path_bacteria_blight",
            group = "Bacteria",
            title = "Bacterial Leaf Blight & Angular Leaf Spot",
            symptoms = "Water-soaked greasy translucent spots restricted by veins (angular) turning yellow-brown; wavy dry straw-colored stripes along rice leaf margins.",
            signs = "Tiny amber/yellow dried sticky beads of bacterial exudate on young lesions in early morning dew.",
            diagnosticCue = "Hold leaf up to sunlight: translucent 'water-soaked' greasy halo around lesion + NO fuzzy mold = bacterial!",
            classicExamples = "Rice Bacterial Leaf Blight / BLB (Xanthomonas oryzae pv. oryzae — Kresek phase), Citrus Canker (X. citri), Soft Rot (Pectobacterium carotovorum — foul smell!).",
            spreadMode = "Typhoon winds, rain splash, leaf wounds, contaminated knives, insect mechanical transfer",
            managementTip = "Resistant rice varieties, avoid excessive nitrogen & high planting density, copper-based bactericides (preventive only), sanitize cutting tools."
        ),
        PlantPathogenSignItem(
            id = "path_bacteria_softrot",
            group = "Bacteria",
            title = "Bacterial Soft Rot",
            symptoms = "Mushy, slimy, collapsing watery tissue in fleshy vegetables, tubers, cabbage heads, and carrots; strong offensive foul/fishy odor.",
            signs = "Slimy bacterial ooze mass inside collapsing watery pockets (secondary fungi absent initially).",
            diagnosticCue = "Mushy collapse + unmistakable foul smell (unlike dry/leathery fungal rots).",
            classicExamples = "Pectobacterium carotovorum (formerly Erwinia carotovora) on cabbage, onion, potato, and pechay.",
            spreadMode = "Harvest wounds, wash water, insects, warm humid storage",
            managementTip = "Gentle harvesting without bruising, cure onions/potatoes properly, chlorinate wash water, keep storage cool and dry."
        ),

        // ==================== VIRUSES ====================
        PlantPathogenSignItem(
            id = "path_virus_mosaic",
            group = "Virus",
            title = "Mosaic, Mottling & Leaf Curl",
            symptoms = "Alternating light-green/yellow and dark-green patchy mosaic patterns, vein clearing, puckering, upward/downward leaf curling, dwarfed stunted plants, small deformed fruits.",
            signs = "NO VISIBLE SIGNS in the field! Viruses are sub-microscopic obligate intracellular parasites — visible only under an electron microscope.",
            diagnosticCue = "No mold, no ooze, often patchy distribution matching INSECT VECTOR movement (aphids, whiteflies, thrips, leafhoppers).",
            classicExamples = "Banana Bunchy Top Virus (BBTV — vector: Pentalonia nigronervosa), Papaya Ringspot Virus (PRSV), Rice Tungro (green leafhopper Nephotettix virescens), Tomato Yellow Leaf Curl (whitefly Bemisia tabaci).",
            spreadMode = "Insect vectors (persistent/non-persistent), infected vegetative cuttings/suckers, mechanical sap (TMV)",
            managementTip = "Roguing infected plants immediately, controlling insect vectors, virus-free certified tissue-cultured planting material, reflective mulch, resistant varieties."
        ),

        // ==================== NEMATODES ====================
        PlantPathogenSignItem(
            id = "path_nematode",
            group = "Nematode",
            title = "Root-Knot & Cyst Nematodes",
            symptoms = "Patchy areas of stunted, yellowing plants mimicking nutrient deficiency or drought; midday wilting even in moist soil; severely swollen knots/galls on roots.",
            signs = "Microscopic eel-like worms (stylet-bearing); pearly white/golden tiny pinhead-sized swollen females embedded inside roots or cysts on root surface.",
            diagnosticCue = "Carefully uproot weak plants: swollen irregular ROOT GALLS (cannot be rubbed off easily, unlike Rhizobium nodules!) confirm root-knot nematode.",
            classicExamples = "Root-knot nematode (Meloidogyne incognita) on tomato, eggplant, okra, banana; Burrowing nematode (Radopholus similis) on banana.",
            spreadMode = "Infected soil, seedlings, flowing irrigation water, dirty farm boots/tools",
            managementTip = "Remember: Rhizobium nodules = pink inside & rub off cleanly; Nematode galls = solid swollen root tissue! Rotate with marigold (Tagetes), solarize soil, use organic compost/Paecilomyces lilacinus."
        ),

        // ==================== ABIOTIC / NON-INFECTIOUS ====================
        PlantPathogenSignItem(
            id = "path_abiotic",
            group = "Abiotic",
            title = "Abiotic / Non-Infectious Stress",
            symptoms = "Uniform repeating pattern across an entire row, field contour, or leaf age class (e.g., all lower leaves yellow, herbicide drift cupping, sunscald, salt burn on margins, frost/heat tip burn).",
            signs = "NONE — zero pathogen structures, zero ooze, and DOES NOT spread from sick to healthy plants over time.",
            diagnosticCue = "Check distribution pattern: sharp straight boundaries (sprayer overlap / plow pan) or uniform symptom across multiple unrelated weed & crop species points to abiotic stress!",
            classicExamples = "Nutrient deficiencies (N, P, K, Fe, Ca, Zn), herbicide injury (2,4-D epinasty), waterlogging/root hypoxia, salinity burn, pesticide phytotoxicity.",
            spreadMode = "Does NOT spread pathogenically",
            managementTip = "Correct root cause: soil test & balanced fertilization, proper drainage/irrigation, careful herbicide drift control & clean sprayers."
        )
    )

    val essentialNutrients: List<EssentialNutrientInfo> = listOf(
        // ==================== NON-MINERAL / STRUCTURAL (3) ====================
        EssentialNutrientInfo(
            id = "nut_c",
            symbol = "C",
            name = "Carbon",
            group = "Non-Mineral",
            uptakeForms = "CO₂ (from air)",
            mobility = "Immobile",
            symptomLocation = "Structural (Air/Water)",
            functions = "Backbone of all organic molecules (carbohydrates, proteins, lipids, lignin, DNA); forms ~45% of plant dry weight via photosynthesis.",
            deficiencySymptoms = "Stunted growth under sealed/low-CO₂ greenhouse conditions (rare outdoors).",
            excessOrLookAlike = "CO₂ enrichment boosts C₃ crops (rice, tomato) more than C₄ crops (corn, sugarcane).",
            commonSource = "Atmosphere (CO₂ gas) & decomposing organic matter"
        ),
        EssentialNutrientInfo(
            id = "nut_h",
            symbol = "H",
            name = "Hydrogen",
            group = "Non-Mineral",
            uptakeForms = "H₂O (from water)",
            mobility = "Mobile",
            symptomLocation = "Structural (Air/Water)",
            functions = "Essential component of organic compounds, proton gradients for ATP synthesis, and cell turgor pressure.",
            deficiencySymptoms = "Appears as drought/wilting stress when soil water is insufficient.",
            excessOrLookAlike = "Waterlogging displaces O₂ in soil, causing root hypoxia rather than H toxicity.",
            commonSource = "Rainfall and irrigation water (H₂O)"
        ),
        EssentialNutrientInfo(
            id = "nut_o",
            symbol = "O",
            name = "Oxygen",
            group = "Non-Mineral",
            uptakeForms = "O₂, H₂O, CO₂",
            mobility = "Mobile",
            symptomLocation = "Structural (Air/Water)",
            functions = "Required for cellular respiration (releasing ATP energy) in leaves and roots, and constituent of organic tissues (~45% dry weight).",
            deficiencySymptoms = "Low root-zone O₂ in flooded/compacted soils causes root rot, yellow leaves, and impaired active nutrient uptake.",
            excessOrLookAlike = "Rice survives flooding using specialized air channels called aerenchyma.",
            commonSource = "Atmosphere, soil pore air, and water"
        ),

        // ==================== PRIMARY MACRONUTRIENTS (3) ====================
        EssentialNutrientInfo(
            id = "nut_n",
            symbol = "N",
            name = "Nitrogen",
            group = "Primary Macro",
            uptakeForms = "NO₃⁻ (nitrate), NH₄⁺ (ammonium)",
            mobility = "Mobile",
            symptomLocation = "Older / Lower Leaves",
            functions = "Core building block of chlorophyll, amino acids, proteins, nucleic acids (DNA/RNA), and enzymes. Drives vigorous leafy vegetative growth.",
            deficiencySymptoms = "General pale-green to yellow chlorosis starting on OLDER/LOWER leaves. Classic corn symptom: V-SHAPED YELLOWING starting at leaf tip running down the midrib! Stunted, thin stems.",
            excessOrLookAlike = "Excess N: overly lush dark-green foliage, lodging, delayed maturity, higher pest (aphids/brown planthopper) & rice blast susceptibility, reduced fruit set.",
            commonSource = "Urea (46-0-0), Ammonium Sulfate (21-0-0), Organic compost/manures, Rhizobium N-fixation"
        ),
        EssentialNutrientInfo(
            id = "nut_p",
            symbol = "P",
            name = "Phosphorus",
            group = "Primary Macro",
            uptakeForms = "H₂PO₄⁻ (acidic), HPO₄²⁻ (neutral/alkaline)",
            mobility = "Mobile",
            symptomLocation = "Older / Lower Leaves",
            functions = "Key component of ATP/ADP (energy transfer), DNA/RNA, phospholipids, root development, flowering, seed formation, and early crop maturity.",
            deficiencySymptoms = "Stunted growth + characteristic PURPLISH-RED (anthocyanin) tinting on OLDER leaves, margins, and stalks (classic in young corn!); poor tillering and weak root system.",
            excessOrLookAlike = "High P can fix/tie up micronutrients like Zinc (Zn) and Iron (Fe). Often unavailable in very acidic soils (Al/Fe fixation) or calcareous soils (Ca fixation). Best pH: 6.0–7.0!",
            commonSource = "Single/Triple Superphosphate (SSP/TSP), DAP (18-46-0), Complete (14-14-14), Rock phosphate"
        ),
        EssentialNutrientInfo(
            id = "nut_k",
            symbol = "K",
            name = "Potassium",
            group = "Primary Macro",
            uptakeForms = "K⁺",
            mobility = "Mobile",
            symptomLocation = "Older / Lower Leaves",
            functions = "Enzyme activator (60+ enzymes), osmotic & STOMATAL regulation (drought tolerance), carbohydrate/sugar translocation, stalk strength (anti-lodging), disease resistance, and fruit quality.",
            deficiencySymptoms = "Yellowing and brown SCORCHED/BURNED margins along the OUTER edges of OLDER/LOWER leaves (starting at tips and moving inward); weak stalks leading to lodging; small wrinkled fruits.",
            excessOrLookAlike = "Remember 'Luxury Consumption' — crops absorb excess K without yield gain. High K can antagonize Magnesium (Mg) and Calcium (Ca) uptake.",
            commonSource = "Muriate of Potash / MOP (0-0-60), Sulfate of Potash / SOP (0-0-50), Wood ash, Complete (14-14-14)"
        ),

        // ==================== SECONDARY MACRONUTRIENTS (3) ====================
        EssentialNutrientInfo(
            id = "nut_ca",
            symbol = "Ca",
            name = "Calcium",
            group = "Secondary Macro",
            uptakeForms = "Ca²⁺",
            mobility = "Immobile",
            symptomLocation = "Terminal Bud / Fruit",
            functions = "Structural component of cell walls (calcium pectate — 'cement' between cells), membrane integrity, root tip elongation, and pollen tube growth.",
            deficiencySymptoms = "Because Ca is IMMOBILE, symptoms strike NEW growth: hooked, curled, deformed YOUNG leaf tips and dying terminal buds. Classic fruit symptom: BLOSSOM-END ROT in tomato/pepper & bitter pit in apple!",
            excessOrLookAlike = "Common in acidic soils OR irregular watering (Ca moves solely via xylem transpiration stream!). Excessive Ca raises pH and induces Fe/Zn/Mn deficiency.",
            commonSource = "Agricultural lime (CaCO₃), Dolomite, Gypsum (CaSO₄ — supplies Ca without raising pH!), Calcium nitrate"
        ),
        EssentialNutrientInfo(
            id = "nut_mg",
            symbol = "Mg",
            name = "Magnesium",
            group = "Secondary Macro",
            uptakeForms = "Mg²⁺",
            mobility = "Mobile",
            symptomLocation = "Older / Lower Leaves",
            functions = "The CENTRAL ATOM of the chlorophyll molecule! Also activates enzymes for ATP energy reactions and phosphorus translocation.",
            deficiencySymptoms = "INTERVEINAL CHLOROSIS (yellow tissue between dark green veins, Christmas-tree pattern) starting on OLDER/LOWER leaves. Leaves may turn reddish-purple along edges later.",
            excessOrLookAlike = "★ KEY ALE DISTINCTION: Mg deficiency = interveinal chlorosis on OLDER leaves (mobile); Fe deficiency = interveinal chlorosis on YOUNG leaves (immobile)!",
            commonSource = "Dolomitic lime (CaMg(CO₃)₂), Epsom salt (MgSO₄), Kieserite"
        ),
        EssentialNutrientInfo(
            id = "nut_s",
            symbol = "S",
            name = "Sulfur",
            group = "Secondary Macro",
            uptakeForms = "SO₄²⁻ (sulfate)",
            mobility = "Intermediate",
            symptomLocation = "Younger / Upper Leaves",
            functions = "Essential in sulfur-containing amino acids (cysteine, methionine), proteins, vitamins (thiamine, biotin), nitrogenase enzyme, and pungent oils of garlic/onion/crucifers.",
            deficiencySymptoms = "Uniform pale-yellow chlorosis resembling N deficiency, EXCEPT it starts on YOUNGER/UPPER leaves (since S is less mobile than N!). Slender stems.",
            excessOrLookAlike = "Often confused with N deficiency: check leaf age! Old leaves yellow = N; Young leaves uniformly yellow = S.",
            commonSource = "Ammonium sulfate (21-0-0-24S), Gypsum (CaSO₄), Single superphosphate, Elemental sulfur"
        ),

        // ==================== MICRONUTRIENTS (8) ====================
        EssentialNutrientInfo(
            id = "nut_fe",
            symbol = "Fe",
            name = "Iron",
            group = "Micro",
            uptakeForms = "Fe²⁺ (ferrous), Fe³⁺ (ferric)",
            mobility = "Immobile",
            symptomLocation = "Younger / Upper Leaves",
            functions = "Essential catalyst for chlorophyll synthesis (not part of chlorophyll itself!), cytochromes in electron transport, respiration, and nitrogen fixation.",
            deficiencySymptoms = "Sharp INTERVEINAL CHLOROSIS on YOUNGER/UPPER leaves (bright yellow blades with crisp dark-green veins); severe cases turn white-ivory.",
            excessOrLookAlike = "Common in alkaline/calcareous high-pH soils. Opposite issue in acidic waterlogged rice paddies: IRON TOXICITY ('bronzing' spots on rice leaves)!",
            commonSource = "Ferrous sulfate, Chelated iron (Fe-EDDHA / Fe-EDTA), Organic matter"
        ),
        EssentialNutrientInfo(
            id = "nut_zn",
            symbol = "Zn",
            name = "Zinc",
            group = "Micro",
            uptakeForms = "Zn²⁺",
            mobility = "Intermediate",
            symptomLocation = "Younger / Upper Leaves",
            functions = "Required for auxin (IAA) hormone synthesis, internode elongation, protein/enzyme function, and seed/grain viability.",
            deficiencySymptoms = "Shortened internodes causing ROSETTED ('little leaf') clustering. Rice: dusty brown streaks/blotches 2–4 wks after transplanting (Khaira disease / lowland alkaline soils). Corn: broad white-yellow bands flanking midrib.",
            excessOrLookAlike = "Most widespread micronutrient deficiency in continuously flooded calcareous Philippine rice paddies and high-P soils.",
            commonSource = "Zinc sulfate (ZnSO₄), Zn-chelate, Root dipping of rice seedlings in ZnO suspension"
        ),
        EssentialNutrientInfo(
            id = "nut_b",
            symbol = "B",
            name = "Boron",
            group = "Micro",
            uptakeForms = "H₃BO₃ (boric acid), H₂BO₃⁻",
            mobility = "Immobile",
            symptomLocation = "Terminal Bud / Fruit",
            functions = "Cell division & wall cross-linking, sugar translocation, POLLEN viability, pollen tube elongation, flowering, and fruit/seed set.",
            deficiencySymptoms = "Death of growing tips (terminal bud necrosis), thick brittle curled young leaves, hollow stems (broccoli/cauliflower), poor ear filling in corn, and deformed corky fruit.",
            excessOrLookAlike = "Narrow margin between deficiency and toxicity! Never over-apply borax.",
            commonSource = "Borax (sodium borate), Solubor, Boric acid foliar spray"
        ),
        EssentialNutrientInfo(
            id = "nut_mn",
            symbol = "Mn",
            name = "Manganese",
            group = "Micro",
            uptakeForms = "Mn²⁺",
            mobility = "Immobile",
            symptomLocation = "Younger / Upper Leaves",
            functions = "Water-splitting reaction (photolysis) in Photosystem II, enzyme activation, respiration, and lignin synthesis (disease resistance).",
            deficiencySymptoms = "Fine netted interveinal chlorosis on YOUNG leaves with small gray/tan necrotic flecks (gray speck in oats; marsh spot in peas).",
            excessOrLookAlike = "Mn toxicity occurs in strongly acidic soils (pH < 5.0) — causes dark speckling ('crinkle leaf') on older leaves.",
            commonSource = "Manganese sulfate (MnSO₄), Mn-EDTA, Correcting high pH"
        ),
        EssentialNutrientInfo(
            id = "nut_cu",
            symbol = "Cu",
            name = "Copper",
            group = "Micro",
            uptakeForms = "Cu²⁺",
            mobility = "Immobile",
            symptomLocation = "Younger / Upper Leaves",
            functions = "Component of plastocyanin (photosynthesis), polyphenol oxidase, lignin synthesis (strong stems), and reproductive fertility.",
            deficiencySymptoms = "Wilted twisted dark bluish-green young leaves, dieback of shoot tips, empty/sterile grain heads, pale weak stalks. Common in peat/organic Histosols!",
            excessOrLookAlike = "Excessive copper sprays accumulate in acidic soils and stunt roots.",
            commonSource = "Copper sulfate (CuSO₄), Copper fungicides"
        ),
        EssentialNutrientInfo(
            id = "nut_mo",
            symbol = "Mo",
            name = "Molybdenum",
            group = "Micro",
            uptakeForms = "MoO₄²⁻ (molybdate)",
            mobility = "Mobile",
            symptomLocation = "Older / Lower Leaves",
            functions = "Essential cofactor for NITRATE REDUCTASE (converts NO₃⁻ to usable N) and NITROGENASE (biological N-fixation in Rhizobium legume nodules!).",
            deficiencySymptoms = "Mimics N deficiency in legumes (pale yellowing, poor nodulation); classic crucifer symptom: WHIPTAIL of cauliflower/broccoli (strap-like narrow twisted leaves).",
            excessOrLookAlike = "UNIQUE MICRONUTRIENT: Mo becomes MORE available as soil pH RISES (liming often fixes Mo deficiency!).",
            commonSource = "Sodium/ammonium molybdate, Agricultural liming on acidic soils"
        ),
        EssentialNutrientInfo(
            id = "nut_cl",
            symbol = "Cl",
            name = "Chlorine",
            group = "Micro",
            uptakeForms = "Cl⁻ (chloride)",
            mobility = "Mobile",
            symptomLocation = "Older / Lower Leaves",
            functions = "Osmotic balance, stomatal opening/closing alongside K⁺, water splitting in photosynthesis, and suppression of certain root/leaf diseases (notably helps coconut palms!).",
            deficiencySymptoms = "Rare outdoors; wilting leaf tips, bronze chlorosis, reduced root growth. In coconut: frond droop, premature nut drop, smaller copra size.",
            excessOrLookAlike = "High Cl⁻ causes salinity burn on sensitive crops (tobacco, avocado, strawberry) — use SOP instead of MOP!",
            commonSource = "Muriate of Potash (KCl), Sea spray, Table salt (NaCl used in coconut fertilization)"
        ),
        EssentialNutrientInfo(
            id = "nut_ni",
            symbol = "Ni",
            name = "Nickel",
            group = "Micro",
            uptakeForms = "Ni²⁺",
            mobility = "Mobile",
            symptomLocation = "Younger / Upper Leaves",
            functions = "The MOST RECENTLY recognized essential element (1987)! Core metal of UREASE enzyme, which breaks down urea into usable ammonium inside plant tissues.",
            deficiencySymptoms = "Toxic accumulation of urea at leaf tips causing tip burn/necrosis, stunted growth, and 'mouse-ear' deformed leaflets in pecan/tree crops.",
            excessOrLookAlike = "Very rarely deficient in field soils; required only in ultra-trace amounts (< 0.1 ppm).",
            commonSource = "Trace soil minerals, Nickel sulfate"
        )
    )
}
