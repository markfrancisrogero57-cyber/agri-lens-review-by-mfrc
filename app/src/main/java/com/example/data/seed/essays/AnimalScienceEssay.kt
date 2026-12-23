package com.example.data.seed.essays

import com.example.data.model.SubjectEssaySection
import com.example.data.model.SubjectFullEssay

object AnimalScienceEssay {
    val essay = SubjectFullEssay(
        subjectId = "animal_science",
        title = "Animal Science: Complete Comprehensive Essay Lecture",
        subtitle = "Covers all 6 PRC ALE TOS domains • 16.67% weight • 100 exam items",
        introduction = "Animal Science transforms fibrous crop residues, forage grasses, and feed grains into nutrient-dense eggs, milk, and meat essential to human growth and rural livelihoods. In the Philippine Agriculturists Licensure Examination (ALE), this 100-item subject consistently rewards candidates who master anatomical systems, exact reproductive and gestation figures, breed hallmarks, feed formulation math (especially Pearson Square and Crude Protein), slaughter terminology, and practical management of poultry, swine, and ruminants. This essay integrates all six official TOS domains into a single flowing study narrative.",
        sections = listOf(
            SubjectEssaySection(
                number = 1,
                heading = "Role, Economic Value, and Industry Situation",
                tosLabel = "Introduction (8 items)",
                paragraphs = listOf(
                    "Domesticated animals fulfill indispensable ecological and economic roles in Philippine farming. Ecologically, ruminants convert non-edible cellulosic grasses, rice straw, and corn stover into meat, milk, and nutrient-rich organic manure that closes farm nutrient cycles and sustains soil fertility. Economically, livestock and poultry supply daily cash flow, employment across feed mills and slaughterhouses, draft power in upland terraces (notably the Philippine carabao, Bubalus bubalis), and cultural value during fiestas and family celebrations.",
                    "Despite strong consumer demand, the Philippine livestock industry confronts acute pressures: devastating transboundary diseases—especially African Swine Fever (ASF, caused by a hardy DNA virus with no widely available commercial vaccine) and Highly Pathogenic Avian Influenza (HPAI)—alongside volatile imported corn and soybean meal prices, limited cold-chain infrastructure, low genetic merit in backyard herds, and extreme tropical heat stress. Effective biosecurity, local feed substitution, breed upgrading, and climate-smart housing form the core national strategy."
                ),
                examTakeaway = "Remember ASF (DNA virus, no vaccine—strict biosecurity & swill ban) and how ruminants upcycle low-grade fibrous crop residues into high-quality animal protein."
            ),
            SubjectEssaySection(
                number = 2,
                heading = "Anatomy and Physiology of Domestic Animals",
                tosLabel = "Anatomy and Physiology (12 items)",
                paragraphs = listOf(
                    "Anatomical orientation allows precise communication: dorsal (back/top), ventral (belly/underneath), cranial/anterior (toward head), caudal/posterior (toward tail), medial (toward midline), and lateral (away from midline). Inside the body, tightly coordinated physiological systems sustain homeostasis. The nervous system relays rapid electrical signals via the central (brain and spinal cord) and peripheral networks, whereas the endocrine system releases slower, longer-acting chemical hormones from ductless glands—for example, FSH and LH from the anterior pituitary drive follicle growth and ovulation; oxytocin from the posterior pituitary triggers both milk let-down and uterine contractions (blocked by stress-induced adrenaline!); progesterone sustains pregnancy; and estrogen sparks standing heat behavior.",
                    "The cardiovascular system circulates oxygen, absorbed nutrients, and waste through a four-chambered heart, while the respiratory system exchanges O₂ and CO₂ across alveolar membranes (birds uniquely use rigid lungs linked to air sacs for unidirectional airflow!). Thermoregulation separates homeothermic mammals and birds from cold-blooded animals: tropical pigs and poultry struggle with heat stress because swine possess virtually no functional sweat glands and rely on panting, wallowing, or evaporative misting, whereas zebu cattle (Bos indicus) tolerate heat thanks to loose dewlap skin and pale coats.",
                    "Digestive anatomy defines feeding strategy. Monogastric animals (swine, dogs) possess a single simple stomach and digest concentrates efficiently. Avian species feature a beak, crop (feed storage/moistening), proventriculus (glandular true stomach), gizzard/ventriculus (muscular grinder replacing teeth), paired ceca, and cloaca (shared digestive/urinary/reproductive exit). Ruminants (cattle, carabao, goats, sheep) boast a four-chambered stomach—Rumen (largest microbial fermentation vat producing Volatile Fatty Acids: acetate, propionate, butyrate), Reticulum (honeycomb 'hardware stomach' trapping nails/wire), Omasum ('manyplies' absorbing water), and Abomasum (true enzymatic/acid stomach). In the female hen's reproductive tract, remember the 24-hour egg-assembly line: Infundibulum (fertilization) → Magnum (thick albumen) → Isthmus (shell membranes) → Uterus/Shell Gland (calcium carbonate shell, ~19–20 hours!) → Vagina."
                ),
                examTakeaway = "Memorize R-R-O-A stomach chambers (Abomasum = true stomach; Reticulum = hardware stomach), hen oviduct order (Uterus makes shell!), and Oxytocin (milk let-down)."
            ),
            SubjectEssaySection(
                number = 3,
                heading = "Genetics, Breeding Systems, Gestation, and ART",
                tosLabel = "Genetics and Breeding (10 items)",
                paragraphs = listOf(
                    "Animal breeding improves herd productivity permanently across generations using heritability (the proportion of phenotypic variation due to additive genetics—traits like carcass leanness have high heritability, whereas litter size and fertility have low heritability and respond strongly to management and crossbreeding!). Inbreeding mates closely related individuals to concentrate uniform traits but risks inbreeding depression; outbreeding and crossbreeding mate unrelated breeds to unlock heterosis (hybrid vigor), exemplified in Philippine swine farms crossing Duroc boars onto F1 Landrace × Large White sows.",
                    "Every ALE examinee MUST memorize core reproductive figures, estrus cycles, parturition verbs, and gestation/incubation periods: Sow (Swine) averages 114 days (3 months + 3 weeks + 3 days = '3-3-3') with a 21-day estrus cycle and gives birth via farrowing; Doe (Goat) and Ewe (Sheep) average ~150 days (5 months) via kidding and lambing; Cow (Cattle) averages ~283 days (21-day estrus cycle) via calving; Carabao averages ~315 days (~1 full month longer than cattle!) via calving; and Mare (Horse) averages ~336 days (~11 months) via foaling. For poultry incubation, remember the +7-day ladder: Quail 17 days, Chicken 21 days, Peking/Mallard Duck & Turkey 28 days, and Muscovy Duck (bibe) 35 days.",
                    "Assisted Reproductive Technology (ART) accelerates genetic gain safely: Artificial Insemination (AI) spreads elite semen widely—remember the AM-PM rule in cattle (if observed in standing heat in the morning, inseminate in the afternoon!). Complementary tools include estrus synchronization (PGF₂α), Multiple Ovulation and Embryo Transfer (MOET), and sexed semen."
                ),
                examTakeaway = "Lock in Swine 114d (3-3-3), Goat/Sheep 150d, Cattle 283d, Carabao 315d, Chicken 21d, Peking Duck 28d, Muscovy 35d, Quail 17d, and the AM-PM AI rule."
            ),
            SubjectEssaySection(
                number = 4,
                heading = "Animal Nutrition, Proximate Analysis, and Feed Formulation",
                tosLabel = "Animal Nutrition (12 items)",
                paragraphs = listOf(
                    "Feed typically accounts for 65–75% of total swine and poultry production costs, making nutrition mastery directly decisive for farm profit. Six essential nutrient classes sustain life: water (most critical—animals die fastest without water!), carbohydrates (primary quick energy), lipids/fats (2.25× more energy per gram than carbs), proteins (chains of amino acids; lysine and methionine are top limiting amino acids in swine/poultry), vitamins (fat-soluble ADEK stored in body fat vs. water-soluble B-complex and C), and minerals (macrominerals Ca, P, Na, Cl, K, Mg, S vs. microminerals Fe, Zn, Cu, I, Se, Mn, Co). Remember why newborn piglets always receive an Iron Dextran injection on Day 3: sow's milk lacks iron, preventing Baby Pig Anemia!",
                    "The Weende System of Proximate Analysis breaks any feedstuff into six fractions: Moisture, Ash (total minerals), Crude Protein (CP = % Nitrogen × 6.25, because average protein contains ~16% N!), Ether Extract (crude fat), Crude Fiber (poorly digestible cellulose/lignin), and Nitrogen-Free Extract (NFE, calculated by difference representing soluble sugars and starches). Feedstuffs split into roughages (>18% crude fiber, e.g., Napier grass, Madre de cacao) and concentrates (<18% crude fiber, split into energy feeds like yellow corn/rice bran and protein supplements like soybean meal/fish meal).",
                    "Balancing rations cleanly in the board exam uses the Pearson Square method. Place the desired target Crude Protein % in the center, place the energy feed CP% on the upper-left corner, and place the protein supplement CP% on the lower-left corner (target MUST fall strictly between the two feeds!). Subtract diagonally and take absolute values to find parts of each feed on the right side, divide each part by Total Parts to obtain percent inclusion, and multiply by desired batch weight (kg). Verify every time by multiplying ingredient weights back by their CP%!"
                ),
                examTakeaway = "Always compute CP = %N × 6.25, fat energy = 2.25× carbs, Day-3 Iron Dextran for piglets, and practice Pearson Square subtraction diagonally and reading straight across."
            ),
            SubjectEssaySection(
                number = 5,
                heading = "Slaughtering, Meat Fabrication, and Food Safety",
                tosLabel = "Slaughtering and Processing (8 items)",
                paragraphs = listOf(
                    "Humane, hygienic slaughtering protects meat quality, shelf life, and public health under National Meat Inspection Service (NMIS) supervision. Pre-slaughter steps include fasting animals for 12–24 hours (water always available!) to empty digestive tracts, calm handling to prevent dark, firm, dry (DFD) meat in stressed cattle or pale, soft, exudative (PSE) meat in stressed pigs, and ante-mortem veterinary inspection. Standard slaughter proceeds through stunning (loss of consciousness), sticking/bleeding (exsanguination), scalding/dehairing (swine) or flaying/skinning (cattle) or plucking (poultry), evisceration, splitting, washing, post-mortem inspection, and chilling at 0–4°C.",
                    "Know exact meat terms: Beef (mature cattle), Veal (calf), Pork (swine), Chevon (goat), Mutton (mature sheep), Lamb (young sheep), Carabeef (carabao), and Poultry. Dressing Percentage equals (Chilled Carcass Weight ÷ Live Weight) × 100—typically highest in swine and broilers (~70–75%), moderate in cattle (~55–62%), and lower in carabao and goats (~45–52%) due to heavier hides, heads, and GI tracts. Milk composition tests check butterfat (Babcock test), specific gravity/adulteration (lactometer), and pasteurization efficiency (phosphatase test). Egg quality evaluates exterior shell integrity and interior Haugh Unit (albumen height vs. egg weight), while spoilage prevention combines chilling, curing, salting, smoking, fermentation, and vacuum packaging."
                ),
                examTakeaway = "Fast 12–24 hrs with water before slaughter; know DFD vs. PSE meat defects, exact meat terms (Chevon/Carabeef/Mutton), and Dressing % benchmarks."
            ),
            SubjectEssaySection(
                number = 6,
                heading = "Production and Management: Poultry, Swine, and Ruminants",
                tosLabel = "Production and Management (50 items)",
                paragraphs = listOf(
                    "Accounting for half of the Animal Science board exam, applied management covers breeds, housing, nutrition, health, and waste handling across three animal groups. In Poultry (15 items), recognize the earlobe rule: white earlobes (Single Comb White Leghorn, top white-egg layer) generally yield white eggs, whereas red earlobes (Rhode Island Red, Barred Plymouth Rock) yield brown eggs. Broilers reach market weight in ~28–35 days with FCR ~1.5–1.8, requiring warm brooding temperatures (~32–35°C week 1, dropping ~3°C weekly), proper lighting programs for layers (16 hrs light peak), and vaccination against Newcastle Disease (NCD), Infectious Bursal Disease (Gumboro), and Fowl Pox.",
                    "In Swine (15 items), master the iconic breeds: Large White / Yorkshire ('Mother Breed', solid white, erect ears), Landrace (white, long body, drooping ears covering eyes), Duroc ('Red Power', cherry-red terminal sire prized for marbling and ADG), Hampshire (black with white belt), and Pietrain (black-and-white spotted 'Muscular Breed', lean carcass yet susceptible to Porcine Stress Syndrome!). Critical piglet management ensures colostrum intake within 24 hours (passive immunity before gut closure), navel dipping, teeth clipping/iron injection on Day 3, weaning around 28 days, and strict farm-gate biosecurity with waste treatment via anaerobic biogas digesters.",
                    "In Ruminants (20 items), cattle split into dairy leaders—Holstein Friesian (highest milk volume, black-and-white) and Jersey (highest butterfat %, golden-brown)—and heat-tolerant beef/tropics icons like Brahman (prominent hump, loose dewlap) and Philippine Native Cattle. Goats include Anglo-Nubian ('Jersey Cow of the Goat World', long pendulous ears, Roman nose, high butterfat milk), Saanen (all-white high-volume dairy doe), and Boer (white body, red-brown head meat goat). Philippine Carabao (swamp type, Bubalus bubalis) thrives in wet rice terraces while Murrah/Bulgarian riverine buffalo boost dairy milk yields. Rotational pasture grazing, urea-molasses mineral blocks (UMMB), strategic deworming, and composting/biogas waste systems ensure profitable, sustainable ruminant enterprises."
                ),
                examTakeaway = "Master breed hallmarks (Large White erect ears, Landrace drooping ears, Duroc red, Pietrain PSS, Holstein volume vs. Jersey fat, Anglo-Nubian Roman nose, Saanen milk, Boer meat)."
            )
        ),
        conclusion = "Animal Science is remarkably high-scoring once you link anatomy, breeds, reproduction numbers, and nutrition formulas together. Pair this essay with the Animal Science Gestation & Meat Cuts Guide, the Visual ID Breed cards, and the Pearson Square Feed Formulation Calculator."
    )
}
