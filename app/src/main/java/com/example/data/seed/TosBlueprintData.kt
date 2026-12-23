package com.example.data.seed

import com.example.data.model.TosAreaSummary
import com.example.data.model.TosTopicSpec

/**
 * Authoritative Philippine Agriculturists Licensure Examination (ALE)
 * Table of Specifications (TOS) Blueprint — 6 Subjects × 100 Items = 600 Items (39 Topics).
 */
object TosBlueprintData {

    val tosAreas: List<TosAreaSummary> = listOf(
        TosAreaSummary(
            subjectId = "crop_science",
            subjectTitle = "Crop Science",
            weightPercent = 16.7,
            itemCount = 100,
            bloomEasyHint = "Remembering: taxonomy, binomial names, cells, tissues, plant organs, seed tags",
            bloomModerateHint = "Understanding: growth stages, C3/C4/CAM, biotic/abiotic factors, propagation",
            bloomHardHint = "Applying–Creating: seeding rate math, breeding selection, sustainable & site plans",
            coreCompetencies = listOf(
                "Nature of Agriculture & Philippine Programs (9)",
                "Crop Classification & Plant Composition (18)",
                "Growth, Development & Production Factors (24)",
                "Crop Improvement & Seed Certification (16)",
                "Sustainable Production, Practices & Site Selection (33)"
            ),
            topics = listOf(
                TosTopicSpec("Nature of Agriculture", 9, "Development, history, current Philippine situation, government programs, biotechnology, and patents."),
                TosTopicSpec("Crop Classification", 9, "Botanical taxonomy, binomial names, agricultural groupings, and geographic origins of local and high-value crops."),
                TosTopicSpec("Plant Composition", 9, "Plant cells, tissues, organs, and how vegetative and reproductive parts support growth and economic value."),
                TosTopicSpec("Growth and Development", 9, "Physiological stages, major plant processes, and how internal and external factors affect yield."),
                TosTopicSpec("Production Factors", 15, "Abiotic elements (climate, critical growth stages) and biotic or genetic factors (varietal choice)."),
                TosTopicSpec("Crop Improvement", 16, "Genetics, conventional vs. modern breeding methods, biotech tools, and seed quality certification."),
                TosTopicSpec("Sustainable Production", 9, "Eco-friendly farming concepts, biodiversity protection, and climate change adaptation."),
                TosTopicSpec("Production Practices", 15, "Planting material prep, propagation, seeding rate math, maturity indices, and postharvest handling."),
                TosTopicSpec("Site Selection", 9, "Matching crop needs to local land traits and choosing appropriate planting setups.")
            ),
            topReferences = listOf(
                "PRC ALE Board Resolution No. 04, s. 2024 TOS",
                "UPLB / PhilRice / BPI-NSQCS Manuals (RA 7308)",
                "Bautista — Introduction to Tropical Horticulture",
                "Lantican — The Science and Practice of Crop Production",
                "PCAARRD Philippine Recommends Series"
            )
        ),
        TosAreaSummary(
            subjectId = "soil_science",
            subjectTitle = "Soil Science",
            weightPercent = 16.7,
            itemCount = 100,
            bloomEasyHint = "Remembering: pedology vs. edaphology, horizons, nutrients, Soil Taxonomy orders",
            bloomModerateHint = "Understanding: upland vs. lowland texture, pH/liming, soil organisms, CLORPT",
            bloomHardHint = "Applying–Creating: Db/porosity & fertilizer math, deficiency diagnosis, erosion plans",
            coreCompetencies = listOf(
                "Soil Development & Tropical Horizons (25)",
                "Physical Properties & Coastal Soils (15)",
                "Chemical Properties, pH, Liming & Biota (27)",
                "Fertility, Management & Fertilizer Math (20)",
                "Soil Survey, CLORPT & 10 Taxonomy Orders (13)"
            ),
            topics = listOf(
                TosTopicSpec("Soil Development", 25, "Pedology vs. edaphology, mineral vs. organic soils, and tropical soil profile horizons."),
                TosTopicSpec("Physical Properties", 15, "Texture and structure for upland vs. lowland rice, bulk and particle density, and coastal soils."),
                TosTopicSpec("Chemical Properties", 27, "Macro- and micronutrient roles, deficiency signs in corn, soil pH, liming choices, and soil organisms."),
                TosTopicSpec("Fertility and Management", 20, "Fertility vs. productivity, root nutrient uptake, slope erosion control, and organic/inorganic fertilizer math."),
                TosTopicSpec("Survey and Classification", 13, "Soil survey benefits, soil-forming factors, and the 6 categories and 10 orders of Soil Taxonomy.")
            ),
            topReferences = listOf(
                "Brady & Weil — The Nature and Properties of Soils",
                "Cosico — Primer on Soil Science (UPLB)",
                "USDA-NRCS Keys to Soil Taxonomy (Orders & Suborders)",
                "DA-BSWM Philippine Soil Survey & Mapping Guides"
            )
        ),
        TosAreaSummary(
            subjectId = "crop_protection",
            subjectTitle = "Crop Protection",
            weightPercent = 16.7,
            itemCount = 100,
            bloomEasyHint = "Remembering: disease terms, insect orders, weed traits, FPA bands, invasive species",
            bloomModerateHint = "Understanding: Disease Triangle, metamorphosis, mites vs. insects, dispersal",
            bloomHardHint = "Applying–Creating: ETL/EIL & spray math, AESA, biocontrol, IPM program design",
            coreCompetencies = listOf(
                "Protection Overview & Economic Losses (3)",
                "Plant Pathogens, Vectors & Epidemiology (18)",
                "Arthropods, Vertebrates & Beneficials (17)",
                "Weeds & Invasive Species (12)",
                "Integrated Pest Management & Calculations (50)"
            ),
            topics = listOf(
                TosTopicSpec("Protection Overview", 3, "Role in food supply, economic pest losses, and core protection fields."),
                TosTopicSpec("Plant Pathogens", 18, "Disease terms, biotic agents (fungi, bacteria, nematodes), vectors, symptoms, fungicides, and epidemiology."),
                TosTopicSpec("Arthropods, Vertebrates, and Beneficials", 17, "Insect taxonomy, metamorphosis, mites vs. insects, birds and rodents, and biological control agents."),
                TosTopicSpec("Weeds", 9, "Weed traits, morphology, taxonomy, crop-weed competition, dispersal, and chemical/biological control."),
                TosTopicSpec("Invasive Species", 3, "Biology, spread, and eradication of invasive mollusks and scale insects."),
                TosTopicSpec("Pest Management", 50, "IPM frameworks, Economic Threshold Level (ETL), Economic Injury Level (EIL) math, Agro-Ecosystem Analysis (AESA), pesticide calculations, GM crops, AI, and urban farming.")
            ),
            topReferences = listOf(
                "Agrios — Plant Pathology",
                "Borror, Triplehorn & Johnson — Introduction to the Study of Insects",
                "DA-FPA Fertilizer and Pesticide Authority Guidelines (PD 1144)",
                "IRRI & PhilRice IPM / AESA Field Guides",
                "Mercado — Introduction to Weed Science"
            )
        ),
        TosAreaSummary(
            subjectId = "animal_science",
            subjectTitle = "Animal Science",
            weightPercent = 16.67,
            itemCount = 100,
            bloomEasyHint = "Remembering: breeds, body parts, gestation/incubation, meat terms, livestock stats",
            bloomModerateHint = "Understanding: body systems, digestion, breeding systems, slaughter & spoilage",
            bloomHardHint = "Applying–Creating: FCR/ADG/CP math, ration formulation, ART, species farm plans",
            coreCompetencies = listOf(
                "Introduction, Anatomy & Physiology (20)",
                "Genetics, Breeding & ART (10)",
                "Animal Nutrition & Ration Formulation (12)",
                "Slaughtering, Processing & Marketing (8)",
                "Poultry (15), Swine (15) & Ruminants (20) Production (50)"
            ),
            topics = listOf(
                TosTopicSpec("Introduction", 8, "Ecological role, economic value, local and global livestock numbers, and industry issues."),
                TosTopicSpec("Anatomy and Physiology", 12, "Anatomical terms, external parts, and internal body systems (nervous, endocrine, cardiovascular, respiratory, excretory, reproductive, thermoregulation)."),
                TosTopicSpec("Genetics and Breeding", 10, "Inheritance, selection methods, breeding systems, reproductive cycles, and Assisted Reproductive Technology (ART)."),
                TosTopicSpec("Animal Nutrition", 12, "Proximate feed analysis, nutrient classes and digestion, feedstuff groups, and ration formulation."),
                TosTopicSpec("Slaughtering and Processing", 8, "Slaughter steps, meat fabrication, milk/egg/meat composition tests, spoilage prevention, and livestock marketing."),
                TosTopicSpec(
                    "Production and Management",
                    50,
                    "Breeds, stage-specific nutrient needs, housing, health, and waste management across poultry, swine, and ruminants.",
                    "Poultry: 15 items • Swine: 15 items • Ruminants (cattle, carabao, goats & sheep): 20 items"
                )
            ),
            topReferences = listOf(
                "Philippine Animal Science Society / UPLB IAS Modules",
                "PHILSAN Feed Reference Standards",
                "NMIS Meat Inspection & Slaughtering Standards",
                "PCAARRD Swine, Poultry & Ruminant Guides",
                "PSA Livestock & Poultry Situationer"
            )
        ),
        TosAreaSummary(
            subjectId = "agri_economics",
            subjectTitle = "Agricultural Economics and Marketing",
            weightPercent = 16.7,
            itemCount = 100,
            bloomEasyHint = "Remembering: basic economic terms, economic systems, 4Ps, RA laws & GATT-WTO",
            bloomModerateHint = "Understanding: demand/supply shifts, monetary vs. fiscal policy, utilities",
            bloomHardHint = "Applying–Creating: elasticity, MR=MC, margins, trade analysis & marketing plans",
            coreCompetencies = listOf(
                "Introduction & Microeconomics (35)",
                "Macroeconomics, Inflation & Banking (15)",
                "Economic Growth, Laws & Global Trade (20)",
                "Agricultural Marketing, Margins & 4Ps (30)"
            ),
            topics = listOf(
                TosTopicSpec("Introduction", 5, "Basic economic terms, scope, agricultural economics subfields, and national economic systems."),
                TosTopicSpec("Microeconomics", 30, "Production functions, diminishing returns, short- vs. long-run costs, supply and demand shifts, elasticity policies, market pricing, and consumer utility."),
                TosTopicSpec("Macroeconomics", 15, "National income accounting, savings and investment, inflation, unemployment, monetary vs. fiscal policy, and banking."),
                TosTopicSpec("Economic Growth", 20, "Intensive vs. extensive farming, Philippine farm laws/programs, free trade, tariffs, GATT-WTO, balance of payments, and foreign exchange."),
                TosTopicSpec("Agricultural Marketing", 30, "Marketing functions (storage, grading, packaging, market intelligence), marketing margins, and the 4Ps (product, price, place/intermediaries, promotion).")
            ),
            topReferences = listOf(
                "Penson, Capps, Rosson & Woodward — Intro to Agricultural Economics",
                "Kohls & Uhl — Marketing of Agricultural Products",
                "Fajardo — Agricultural Economics / Microeconomics",
                "RA 11203 (Rice Tariffication), RA 9520 (Coop Code), RA 6657 (CARP)"
            )
        ),
        TosAreaSummary(
            subjectId = "agri_extension",
            subjectTitle = "Agricultural Extension and Communication",
            weightPercent = 16.7,
            itemCount = 100,
            bloomEasyHint = "Remembering: history, laws (RA 7160/8435), roles, SMCR elements, adopter groups",
            bloomModerateHint = "Understanding: extension models, teaching methods, technology traits, andragogy",
            bloomHardHint = "Applying–Creating: adoption campaigns, M&E frameworks & participatory farm plans",
            coreCompetencies = listOf(
                "Extension Overview, History & Policies (9)",
                "Frameworks, Approaches & Practice (29)",
                "Technology Attributes & Communication (28)",
                "Diffusion, Adoption & Adult Learning (24)",
                "Program Management, Planning & M&E (10)"
            ),
            topics = listOf(
                TosTopicSpec("Extension Overview", 9, "Historical roots in Europe, the US, and the Philippines, plus local extension policies and laws."),
                TosTopicSpec("Frameworks", 20, "Extension approaches/models and matching extension teaching methods to specific farm contexts."),
                TosTopicSpec("Extension Practice", 9, "Core roles and field duties of an agricultural extension worker."),
                TosTopicSpec("Technology Attributes", 8, "Traits and categories of modern farm technologies."),
                TosTopicSpec("Communication", 20, "Communication elements, feedback loops, communication models, and targeted outreach strategies."),
                TosTopicSpec("Diffusion and Adoption", 12, "Diffusion theories, adoption stages, and tailoring campaigns for different adopter categories."),
                TosTopicSpec("Program Management", 10, "Participatory program planning and Monitoring and Evaluation (M&E) models."),
                TosTopicSpec("Adult Learning", 12, "Andragogy vs. pedagogy principles and applying adult learning models in farmer training.")
            ),
            topReferences = listOf(
                "DA-ATI Agricultural Extension Manuals & Policy Guides",
                "RA 7160 (Local Government Code) & RA 8435 (AFMA)",
                "Everett Rogers — Diffusion of Innovations",
                "Malcolm Knowles — The Adult Learner (Andragogy)",
                "Suvedi & Kaplowitz — Process Skills & Competency Tools"
            )
        )
    )

    val areasBySubject: Map<String, TosAreaSummary> = tosAreas.associateBy { it.subjectId }
}
