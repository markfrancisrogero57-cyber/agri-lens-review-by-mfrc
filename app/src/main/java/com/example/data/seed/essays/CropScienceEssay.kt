package com.example.data.seed.essays

import com.example.data.model.SubjectEssaySection
import com.example.data.model.SubjectFullEssay

object CropScienceEssay {
    val essay = SubjectFullEssay(
        subjectId = "crop_science",
        title = "Crop Science: Complete Comprehensive Essay Lecture",
        subtitle = "Covers all 9 PRC ALE TOS domains • 16.7% weight • 100 exam items",
        introduction = "Crop Science forms the biological and agronomic bedrock of the Philippine Agriculturists Licensure Examination (ALE). Rather than memorizing isolated lists of scientific names or disconnected cultural practices, a future Licensed Agriculturist must view crop production as a unified system expressed by the foundational yield equation: Y = f(G × E × M). Here, final harvestable yield (Y) emerges from the continuous interaction between the plant's genetic blueprint (G), the surrounding physical and biological environment (E), and the human management decisions applied from seed selection to postharvest handling (M). This comprehensive essay walks smoothly through all nine Table of Specifications (TOS) domains of Crop Science so that every concept connects logically in your memory.",
        sections = listOf(
            SubjectEssaySection(
                number = 1,
                heading = "Nature of Agriculture, History, and Philippine Programs",
                tosLabel = "Nature of Agriculture (9 items)",
                paragraphs = listOf(
                    "Agriculture evolved from early hunting-and-gathering bands into settled agrarian societies following the domestication of cereal grasses, legumes, and root crops. Over millennia, manual hand tools gave way to draft animals, irrigation engineering, and ultimately the mid-twentieth-century Green Revolution. For the Philippines, a defining milestone occurred in 1966 at the International Rice Research Institute (IRRI) in Los Baños, Laguna, when researchers released IR8—affectionately known as 'Miracle Rice.' Bred by crossing the tall tropical cultivar Peta with the semi-dwarf Dee-geo-woo-gen, IR8 transformed Asian cereal yields because its shorter, stiffer straw resisted lodging even under heavy nitrogen fertilization.",
                    "Despite these historic breakthroughs, contemporary Philippine agriculture faces persistent structural realities: small average farm sizes (often under two hectares), an aging farming population, vulnerability to twenty or more typhoons annually, high postharvest losses, and dependence on imported inputs. To modernize the sector, landmark statutes anchor public policy. Republic Act 8435, the Agriculture and Fisheries Modernization Act (AFMA) of 1997, mandated investments in research, extension, irrigation, credit, and Strategic Agriculture and Fisheries Development Zones (SAFDZ). Republic Act 7308 established the National Seed Industry Council (NSIC) and formalized quality seed certification, while Republic Act 9168 enacted Plant Variety Protection (PVP) so breeders receive intellectual property rights for varieties proven New, Distinct, Uniform, and Stable (DUS). Meanwhile, Republic Act 10068 (amended by RA 11511) promotes Organic Agriculture and Participatory Guarantee Systems (PGS).",
                    "Modern biotechnology complements traditional agriculture through tissue culture for rapid disease-free propagation (notably banana and abaca), Marker-Assisted Selection (MAS) to accelerate breeding without altering genomes externally, and carefully regulated genetically modified crops such as Bt corn and beta-carotene-enriched Golden Rice. Understanding how science, biosafety regulations, and national support programs intersect equips agriculturists to navigate both food security and farmer profitability."
                ),
                examTakeaway = "Remember the key crop laws (RA 7308 Seeds, RA 9168 PVP with DUS criteria, RA 8435 AFMA, RA 10068/11511 Organic) and IRRI's IR8 semi-dwarf breakthrough."
            ),
            SubjectEssaySection(
                number = 2,
                heading = "Crop Classification, Taxonomy, and Centers of Origin",
                tosLabel = "Crop Classification (9 items)",
                paragraphs = listOf(
                    "Standardized botanical classification prevents the confusion created by dozens of regional common names across Philippine islands. Developed by Carolus Linnaeus, the binomial system assigns every species a two-part Latinized name consisting of a capitalized Genus followed by a lowercase specific epithet, both italicized or underlined (for example, Oryza sativa for Asian rice and Cocos nucifera for coconut). Understanding major botanical families reveals shared growth habits, pests, and crop rotation compatibility. Poaceae (grasses) encompasses staple cereals and sugarcane—rice, corn (Zea mays), and sugarcane (Saccharum officinarum). Fabaceae (legumes) unites nitrogen-fixing crops including mungbean (Vigna radiata), peanut (Arachis hypogaea), soybean (Glycine max), and six classic Bahay Kubo plants. Solanaceae groups tomato, eggplant, potato, and pepper, while Cucurbitaceae contains squash, bottle gourd, winter melon, and ridge gourd.",
                    "In practical agriculture, crops are also divided into agronomic crops (extensive field crops such as cereals, pulses, fiber, and oilseeds harvested mature at low moisture) and horticultural crops (intensive high-value crops including vegetables/olericulture, fruits/pomology, ornamentals/floriculture, and plantation crops). Nikolai Vavilov's theory of Centers of Origin further guides breeders searching for wild resistance genes. Southeast Asia and Indo-Burma gave rise to rice, banana, mango relatives, and citrus; China contributed soybean and peach; the Mediterranean yielded cabbage and olive; and the Americas gifted corn, potato, sweet potato, tomato, peanut, cacao, and rubber."
                ),
                examTakeaway = "Pair family traits with rotation planning: avoid planting two Solanaceae crops consecutively, and memorize the Vavilov centers of origin for major Philippine staples."
            ),
            SubjectEssaySection(
                number = 3,
                heading = "Plant Composition: Cells, Tissues, and Organs",
                tosLabel = "Plant Composition (9 items)",
                paragraphs = listOf(
                    "Unlike animal cells, plant cells are enclosed by a rigid cellulose cell wall, hold a large central vacuole that maintains turgor pressure and stores pigments or toxins, and contain plastids such as chloroplasts for photosynthesis. Coordinated groups of cells organize into three primary tissue systems. The dermal tissue (epidermis and waxy cuticle) guards against desiccation and pathogen entry while regulating gas exchange through stomata flanked by paired guard cells. The vascular tissue serves as the plant's internal plumbing: xylem uses dead hollow vessels and tracheids to pull water and dissolved mineral nutrients upward from roots via transpiration pull, whereas phloem relies on living sieve tubes and companion cells to translocate manufactured sugars (photosynthates) from source leaves to developing sinks such as fruits, grains, and storage roots.",
                    "Between dermal and vascular layers sits the ground tissue system. Parenchyma cells are thin-walled, living, and metabolically active—performing photosynthesis in leaf mesophyll and storing starch in roots and tubers. Collenchyma provides flexible structural support to young growing stems and petioles, while sclerenchyma possesses thick lignified walls that lend rigid strength to seed coats, nut shells, and commercial fibers like abaca (Musa textilis). At the organ level, vegetative organs (roots, stems, leaves) capture water, minerals, and sunlight, while reproductive organs (flowers, fruits, seeds) ensure genetic continuity and supply most of humanity's harvestable food. Watch closely for modified organs frequently tested in the ALE: ginger (Luya) is a rhizome (underground stem), potato is a stem tuber, onion and garlic are true bulbs made of fleshy leaf bases, sweet potato is a storage root, and peanut exhibits geocarpy by pushing fertilized pegs beneath the soil."
                ),
                examTakeaway = "Xylem pulls water UP; Phloem moves sugars from source to sink. Distinguish modified stems (ginger rhizome, potato tuber, taro corm, onion bulb) from true storage roots (sweet potato, cassava, radish)."
            ),
            SubjectEssaySection(
                number = 4,
                heading = "Growth, Development, and Core Plant Physiology",
                tosLabel = "Growth and Development (9 items)",
                paragraphs = listOf(
                    "Growth refers to an irreversible increase in physical size, mass, or volume driven by cell division and elongation, whereas development encompasses qualitative progression through distinct life stages—germination, vegetative growth, flowering, fruiting, and senescence. During germination, seed imbibition activates enzymes (such as alpha-amylase in cereals) that break stored starch into sugars to fuel embryo emergence. Dicots like mungbean and lima bean commonly show epigeal germination, raising cotyledons above the soil surface, while monocots such as rice and corn display hypogeal germination, keeping the cotyledon underground.",
                    "Three interconnected physiological processes power plant growth. First, photosynthesis converts solar energy, carbon dioxide, and water into carbohydrates and oxygen inside chloroplasts. Light-dependent reactions split water in the thylakoid membranes to generate ATP and NADPH; the Calvin cycle uses those energy carriers in the stroma to fix CO₂. Plants diverge in carbon fixation pathways: C3 crops (rice, wheat, potato) form a 3-carbon compound first and suffer photorespiration under intense heat; C4 crops (corn, sugarcane, sorghum) employ Kranz leaf anatomy to concentrate CO₂ and thrive in hot, bright tropical climates; and CAM plants (pineapple, cactus) open stomata at night to store CO₂ as malic acid and conserve water during scorching days. Second, respiration breaks down stored glucose to release usable ATP—excessive night temperatures inflate dark respiration and drain net yield. Third, transpiration cools leaves and maintains xylem nutrient flow.",
                    "Internal chemical messengers called phytohormones coordinate these responses. Auxin drives cell elongation, apical dominance, and adventitious rooting. Gibberellins stimulate stem elongation, break seed dormancy, and boost fruit size. Cytokinins promote cell division and delay leaf senescence. Abscisic acid (ABA) acts as the stress hormone, closing stomata during drought and enforcing dormancy. Finally, ethylene—the only gaseous plant hormone—triggers fruit ripening, abscission, and uniform flowering in pineapple (and is mimicked locally by calcium carbide, or kalburo)."
                ),
                examTakeaway = "Link pathways to Philippine crops: C3 Rice, C4 Corn/Sugarcane, CAM Pineapple. Know all 5 plant hormones (Auxin, Gibberellin, Cytokinin, ABA, Ethylene) and their signature roles."
            ),
            SubjectEssaySection(
                number = 5,
                heading = "Abiotic, Biotic, and Genetic Production Factors",
                tosLabel = "Production Factors (15 items)",
                paragraphs = listOf(
                    "Crops never grow inside a laboratory vacuum; yield is constantly shaped by abiotic (non-living) and biotic (living) production factors. Abiotic climate drivers include solar radiation, temperature, rainfall distribution, wind, relative humidity, and day length (photoperiod). In the Philippines, the Modified Coronas Classification divides rainfall into four types—from Type I's pronounced dry and wet seasons in western Luzon to Type IV's evenly distributed rainfall in parts of Bicol, Samar, and Mindanao. Understanding crop critical growth stages prevents costly mistakes: moisture deficit during rice panicle initiation, booting, or flowering—or during corn tasseling and silking—causes severe spikelet sterility and irreversible yield collapse.",
                    "Temperature governs physiological limits defined by the cardinal temperatures (minimum, optimum, and maximum). Warm-season tropical crops like rice and banana stall under cool highland conditions, whereas temperate vegetables like cabbage and lettuce thrive in Benguet and Bukidnon. Biotic and genetic factors encompass varietal potential, insect pests, plant pathogens, weeds, and beneficial organisms such as pollinators and nitrogen-fixing rhizobia. Selecting a certified variety matched to local stresses—such as submergence tolerance (Sub1 rice), drought tolerance, or bacterial leaf blight resistance—remains the single most cost-effective defense available to smallholder farmers."
                ),
                examTakeaway = "Remember critical moisture stages (rice flowering/booting, corn silking/tasseling) and the 4 Modified Coronas climate types when matching crops to Philippine regions."
            ),
            SubjectEssaySection(
                number = 6,
                heading = "Crop Improvement, Genetics, and Seed Quality Certification",
                tosLabel = "Crop Improvement (16 items)",
                paragraphs = listOf(
                    "Crop improvement harnesses heritable genetic variation to develop cultivars with higher yield, superior eating quality, and resilience against pests and climate extremes. Classical Mendelian genetics explains dominance, segregation, and independent assortment, while quantitative genetics addresses polygenic traits such as grain yield and plant height. Breeders adjust their methods according to mating systems: self-pollinated crops (rice, mungbean, tomato) are improved through introduction, pure-line selection, pedigree, bulk, or backcross breeding; cross-pollinated crops (corn, onion, cabbage) benefit strongly from mass selection, recurrent selection, and hybrid vigor (heterosis) achieved by crossing genetically distinct inbred lines. Asexually propagated crops (potato, sugarcane, cassava) undergo clonal selection to preserve elite genotypes instantaneously.",
                    "Because even the finest genetics fail if poor seed reaches the field, Republic Act 7308 enforces a strict four-class Philippine seed certification ladder remembered by the acronym W-R-G-B ('We Really Grow Best'). Breeder Seed carries a White tag and represents the original pure stock maintained by the plant breeder. Foundation Seed bears a Red tag and serves as the direct progeny of breeder seed. Registered Seed displays a Green tag and is multiplied by accredited seed growers. Certified Seed carries a Blue tag and is the standard high-purity class sold commercially to farmers. Standard germination testing checks whether seeds sprout into normal healthy seedlings—if germination falls below 100%, farmers must adjust seeding rate upward by dividing recommended rate by decimal germination."
                ),
                examTakeaway = "Memorize W-R-G-B seed tags (White Breeder, Red Foundation, Green Registered, Blue Certified) and match breeding methods to self-pollinated vs. cross-pollinated crops."
            ),
            SubjectEssaySection(
                number = 7,
                heading = "Sustainable Production, Biodiversity, and Climate Adaptation",
                tosLabel = "Sustainable Production (9 items)",
                paragraphs = listOf(
                    "Sustainable crop production meets present food and income needs without degrading the soil, water, biodiversity, or atmosphere required by future generations. Core ecological practices include diverse crop rotation (breaking pest cycles and balancing nutrient removal), cover cropping and green manuring (such as planting legumes or aquatic Azolla in flooded paddies), integrated nutrient management combining organic compost with judicious mineral fertilizer, and conservation tillage to preserve soil organic matter and prevent erosion.",
                    "Agroforestry and multi-story cropping mimic natural tropical forest canopies—pairing coconut with cacao, coffee, banana, and black pepper—to maximize light capture, shelter biodiversity, buffer microclimates, and stabilize household income across multiple harvest calendars. Under accelerating climate change, Philippine agriculture relies on Climate-Smart Agriculture (CSA) pillars: productivity, adaptation, and mitigation. Practical field examples include Alternate Wetting and Drying (AWD) in irrigated rice (slashing irrigation water and methane emissions without reducing yield), Salt- and Submergence-tolerant varieties, rainwater harvesting, and early-warning weather advisories."
                ),
                examTakeaway = "Connect sustainability to measurable practices: AWD cuts methane & water use in rice; legume rotations and multi-story coconut systems enhance biodiversity and soil health."
            ),
            SubjectEssaySection(
                number = 8,
                heading = "Production Practices, Propagation, and Postharvest Handling",
                tosLabel = "Production Practices (15 items)",
                paragraphs = listOf(
                    "Sound cultural management begins with selecting quality planting materials and mastering propagation. Sexual propagation via seeds promotes genetic diversity and convenient storage, whereas asexual (vegetative) propagation—cuttings, layering/marcotting, grafting, budding, and tissue culture—reproduces exact clones of the mother plant, bypasses long juvenile periods in fruit trees, and allows grafting onto disease-resistant rootstocks. A notable Philippine horticultural triumph is National Scientist Dr. Ramon Barba's discovery that foliar potassium nitrate (KNO₃) reliably induces off-season flowering in Carabao mango.",
                    "Accurate field math prevents wasted seed and overcrowding: plant population per hectare equals 10,000 m² divided by the product of row spacing and plant spacing in meters (multiplied by 1.155 for triangular/hexagonal planting, which fits roughly 15.5% more trees per hectare). At harvest, timing depends on physiological vs. horticultural maturity indices—calendar days, grain moisture (20–24% for palay harvest, dried down to ~14% for safe storage), soluble solids (°Brix), or external color change. Afterward, remember the fundamental postharvest distinction: climacteric fruits (banana, mango, papaya, tomato) continue ripening after harvest with a surge in respiration and ethylene, while non-climacteric fruits (citrus, pineapple, grape, watermelon) stop sweetening once detached and must be picked fully ripe. Proper cooling, gentle packaging, curing (for onions/garlic), and moisture control curb postharvest losses that frequently erase 15–30% of farm output."
                ),
                examTakeaway = "Master triangular layout (+15.5%), adjusted seeding rate math, safe rice storage moisture (~14%), and climacteric vs. non-climacteric fruit ripening behavior."
            ),
            SubjectEssaySection(
                number = 9,
                heading = "Site Selection and Cropping Systems Design",
                tosLabel = "Site Selection (9 items)",
                paragraphs = listOf(
                    "Even flawless cultural inputs cannot redeem a poorly matched planting site. Comprehensive site selection evaluates biophysical traits—topography, elevation, soil texture and drainage, water availability, flood or salt risk, and microclimate—alongside socio-economic realities such as road access, proximity to markets, labor supply, and land tenure. Heavy, poorly drained lowland clays retain standing water ideal for transplanted paddy rice, whereas sloping upland loams favor corn, cassava, root crops, or perennial fruit trees paired with contour hedgerows (Sloping Agricultural Land Technology, or SALT).",
                    "Once a site is selected, farmers design optimal planting setups and cropping patterns. Multiple cropping strategies maximize land use over space and time, measured quantitatively by the Land Equivalent Ratio (LER): (Intercrop A ÷ Sole A) + (Intercrop B ÷ Sole B). An LER exceeding 1.0 confirms that intercropping captures light, water, or nutrients more efficiently than growing the crops separately—for instance, planting nitrogen-fixing mungbean between rows of wide-spaced corn or young fruit trees."
                ),
                examTakeaway = "Always match crop ecology to site hydrology and slope; use LER > 1.0 to justify advantageous intercropping and contour hedges (SALT) on sloping lands."
            )
        ),
        conclusion = "Mastering Crop Science becomes effortless when you tie every single detail back to the living plant interacting with Philippine climates, soils, laws, and markets. Re-read this essay alongside the Formula Lab (seeding rate, plant population, LER, Harvest Index), the Philippine Money Plants and Bahay Kubo guides, and the Bloom's Taxonomy quizzes to turn understanding into confident board exam mastery."
    )
}
