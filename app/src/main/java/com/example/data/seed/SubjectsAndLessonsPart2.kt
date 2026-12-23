package com.example.data.seed

import com.example.data.model.Lesson

val lessonsPart2: List<Lesson> = listOf(
    // --- ANIMAL SCIENCE ---
    Lesson(
        id = "as_1",
        subjectId = "animal_science",
        order = 1,
        titleEn = "Ruminant Digestion & Animal Nutrition",
        titleFil = "Panunaw ng Ruminant at Nutrisyon ng Hayop",
        readMinutes = 6,
        shortNotesEn = "Ruminants (cattle, carabao, goats) have 4 stomach compartments: Rumen, Reticulum, Omasum, and Abomasum (true stomach). Monogastrics (swine, poultry) have a single glandular stomach.",
        shortNotesFil = "May 4 na sikmura ang ruminant (baka, kalabaw, kambing): Rumen, Reticulum, Omasum, at Abomasum (tunay na sikmura).",
        simpleNotesEn = "Cows and goats eat grass and chew cud. Their stomach has 4 rooms. The biggest room is the Rumen. It holds tiny helpers (microbes) that break down tough grass into energy.",
        simpleNotesFil = "Ang baka at kambing ay kumakain ng damo. May 4 na bahagi ang sikmura nila. Ang Rumen ang pinakamalaki kung saan tinutunaw ang damo.",
        detailedLecture = """Four Compartments of the Ruminant Stomach:
1. Rumen (Paunch): Largest (~80% capacity); anaerobic microbial fermentation vat producing Volatile Fatty Acids (VFAs: acetate, propionate, butyrate) and microbial protein.
2. Reticulum (Honeycomb): Hardware compartment; helps form the cud for regurgitation (rumination).
3. Omasum (Manyplies): Absorbs water and electrolytes; grinds digesta.
4. Abomasum (True Stomach): Secretes HCl and pepsin for enzymatic protein digestion (equivalent to human/swine stomach).

Poultry Digestive Specialties:
• Crop: Temporary feed storage and moistening.
• Proventriculus: True glandular stomach.
• Gizzard (Ventriculus): Muscular grinding organ (uses grit).
• Ceca (pair): Minor microbial fermentation.

Six Essential Nutrient Classes:
Water (most critical), Carbohydrates, Lipids (2.25× energy of carbs), Proteins (measured as Crude Protein = %N × 6.25), Vitamins, and Minerals.""",
        stepByStepGuide = listOf(
            "Step 1: Remember food order in cows: Mouth → Rumen → Reticulum → Omasum → Abomasum.",
            "Step 2: Memorize nicknames: Rumen = Fermentation vat; Reticulum = Honeycomb; Omasum = Book; Abomasum = True stomach.",
            "Step 3: For Crude Protein calculation, multiply % Nitrogen by 6.25.",
            "Step 4: Fat gives 2.25 times more energy than carbohydrates."
        ),
        keyTerms = listOf("Rumen", "Abomasum", "VFAs", "Crude Protein", "Gizzard"),
        diagramCaption = "Animated pathway showing forage moving through the 4 ruminant stomach chambers."
    ),
    Lesson(
        id = "as_2",
        subjectId = "animal_science",
        order = 2,
        titleEn = "Animal Breeding, Genetics & Reproduction",
        titleFil = "Pagpapalahi, Henetika at Reproduksyon",
        readMinutes = 6,
        shortNotesEn = "Key gestation lengths: Cattle ~283 days, Carabao ~315 days, Swine ~114 days (3 months, 3 weeks, 3 days), Goat/Sheep ~150 days. Poultry incubation: Chicken 21 days, Duck 28 days.",
        shortNotesFil = "Tagal ng pagbubuntis: Baka ~283 araw, Kalabaw ~315 araw, Baboy ~114 araw, Kambing ~150 araw. Itlog ng manok: 21 araw.",
        simpleNotesEn = "Good breeding produces healthier, faster-growing animals. Memorize the easy swine rule: 3 months, 3 weeks, 3 days (114 days). Chicken eggs hatch in 21 days!",
        simpleNotesFil = "Tandaan ang madaling bilang sa baboy: 3 buwan, 3 linggo, 3 araw (114 araw). Napipisa ang itlog ng manok sa loob ng 21 araw.",
        detailedLecture = """Board Exam Must-Know Gestation & Estrous Data:
• Cattle (Bos taurus / indicus): Gestation = 280–283 days | Estrous cycle = 21 days
• Carabao (Bubalus bubalis): Gestation = 310–320 days | Estrous cycle = 21 days
• Swine (Sus domesticus): Gestation = 114 days (3 mos, 3 wks, 3 days) | Estrous cycle = 21 days
• Goat (Capra hircus): Gestation = 148–150 days | Estrous cycle = 21 days
• Sheep (Ovis aries): Gestation = 147–150 days | Estrous cycle = 17 days
• Horse (Equus caballus): Gestation = 336–340 days

Avian Incubation Periods:
• Chicken (Gallus gallus): 21 days
• Mallard / Peking Duck: 28 days
• Muscovy Duck: 35 days
• Quail: 16–18 days
• Turkey: 28 days

Breeding Systems:
• Inbreeding: Mating related animals (increases homozygosity, risk of inbreeding depression).
• Crossbreeding: Mating different breeds to maximize Heterosis (Hybrid Vigor).
• Upgrading: Repeatedly mating native females with purebred sires.""",
        stepByStepGuide = listOf(
            "Step 1: Swine rule: 3-3-3 = 114 days.",
            "Step 2: Goats and sheep are easy: about 5 months (150 days).",
            "Step 3: Cattle = ~9.3 months (283 days); Carabao = ~10.5 months (315 days).",
            "Step 4: Chicken eggs hatch in 3 weeks (21 days)."
        ),
        keyTerms = listOf("Heterosis", "Gestation", "Estrous cycle", "Upgrading", "Incubation"),
        diagramCaption = "Compare gestation lengths and hybrid vigor benefits across Philippine livestock."
    ),
    Lesson(
        id = "as_3",
        subjectId = "animal_science",
        order = 3,
        titleEn = "Livestock Health, Biosecurity & FCR",
        titleFil = "Kalusugan ng Hayop, Biosecurity at FCR",
        readMinutes = 5,
        shortNotesEn = "Feed Conversion Ratio (FCR) measures efficiency: FCR = Total Feed Consumed ÷ Total Weight Gain. Lower FCR means better profitability. Biosecurity prevents diseases like ASF and Avian Influenza.",
        shortNotesFil = "Ang FCR ay Total Feed ÷ Total Weight Gain. Mas mababang FCR, mas matipid at mas malaki ang kita. Mahalaga ang biosecurity laban sa ASF at bird flu.",
        simpleNotesEn = "FCR tells how much feed gives 1 kilo of meat. Lower FCR saves money! Always keep farm shoes clean and separate sick animals right away to stop disease.",
        simpleNotesFil = "Sinasabi ng FCR kung ilang kilo ng patuka ang kailangan para sa 1 kilong karne. Mas mababa, mas maganda! Panatilihing malinis ang kulungan.",
        detailedLecture = """Key Production Efficiency Metrics:
• Feed Conversion Ratio (FCR) = Total Feed Consumed (kg) ÷ Total Weight Gain (kg)
  Example: Broiler eats 3.2 kg feed to gain 2.0 kg → FCR = 1.60 (excellent!)
• Average Daily Gain (ADG) = (Final Weight − Initial Weight) ÷ Number of Days
• Dressing Percentage = (Carcass Weight ÷ Live Weight) × 100

Core Biosecurity Principles (Three Levels):
1. Isolation: Quarantine newly purchased animals (14–30 days), perimeter fencing, footbaths.
2. Traffic Control: Limit visitors, disinfect vehicles/boots, separate clean vs. dirty zones.
3. Sanitation: Clean water, proper waste disposal, all-in/all-out housing schedules.

Major Animal Diseases to Know:
• African Swine Fever (ASF): Viral hemorrhagic disease; high mortality, no widely available commercial cure — strict biosecurity!
• Newcastle Disease (Avian Pest): Viral poultry disease; respiratory & nervous signs (torticollis); prevented by vaccination.
• Foot-and-Mouth Disease (FMD): Viral disease in cloven-hoofed animals (Philippines is FMD-free without vaccination).""",
        stepByStepGuide = listOf(
            "Step 1: Weigh the animal at start and end to compute Weight Gain.",
            "Step 2: Add up all feed eaten during the period.",
            "Step 3: Divide Feed ÷ Gain to get FCR (lower is better!).",
            "Step 4: Practice isolation, footbaths, and vaccination for biosecurity."
        ),
        keyTerms = listOf("FCR", "ADG", "Dressing %", "ASF", "Newcastle Disease", "Biosecurity"),
        diagramCaption = "Lower Feed Conversion Ratio means higher meat output per bag of feed."
    ),

    // --- AGRICULTURAL ECONOMICS & MARKETING ---
    Lesson(
        id = "ae_1",
        subjectId = "agri_economics",
        order = 1,
        titleEn = "Supply, Demand & Market Equilibrium",
        titleFil = "Supply, Demand at Ekwilibriyo ng Pamilihan",
        readMinutes = 6,
        shortNotesEn = "Law of Demand: Price ↑ → Quantity Demanded ↓ (inverse). Law of Supply: Price ↑ → Quantity Supplied ↑ (direct). Market equilibrium occurs where Qd = Qs.",
        shortNotesFil = "Batas ng Demand: kapag tumaas ang presyo, bumababa ang demand. Batas ng Supply: kapag tumaas ang presyo, tumataas ang supply. Ekwilibriyo kapag Qd = Qs.",
        simpleNotesEn = "When rice price goes UP, buyers buy less (Demand drops), but farmers want to sell more (Supply rises). The crossing point is the fair market price called Equilibrium.",
        simpleNotesFil = "Kapag mahal ang bigas, kaunti ang bumibili pero maraming gustong magbenta. Ang tagpuan ng dalawa ay ang ekwilibriyong presyo.",
        detailedLecture = """Core Market Laws (ceteris paribus — all else constant):
• Law of Demand: Inverse relationship between price and quantity demanded (downward-sloping curve).
• Law of Supply: Direct relationship between price and quantity supplied (upward-sloping curve).
• Equilibrium Price (P*): Where Qd = Qs. No shortage, no surplus.
• Above P*: Surplus (Qs > Qd) pushes prices down.
• Below P*: Shortage (Qd > Qs) pushes prices up.

Non-Price Shifters (shift the WHOLE curve):
• Demand Shifters: Consumer income, tastes/preferences, population, price of substitutes/complements, expectations.
• Supply Shifters: Input prices, technology, weather/typhoons, subsidies/taxes, number of producers.

Price Elasticity of Demand (Ed = %ΔQ ÷ %ΔP):
• |Ed| > 1: Elastic (luxuries, many substitutes)
• |Ed| < 1: Inelastic (staple food like rice, salt — small % drop in Q when P rises!)
• |Ed| = 1: Unitary elastic""",
        stepByStepGuide = listOf(
            "Step 1: Draw the downward line for Demand (D) and upward line for Supply (S).",
            "Step 2: Mark the crossing point as Equilibrium (P*, Q*).",
            "Step 3: Above the cross = Surplus; Below the cross = Shortage.",
            "Step 4: Staple foods like rice are INELASTIC (|Ed| < 1) because families still need them."
        ),
        keyTerms = listOf("Equilibrium", "Ceteris paribus", "Elasticity", "Surplus", "Shortage"),
        diagramCaption = "Animated Supply & Demand curves illustrating market equilibrium, surplus, and shortage."
    ),
    Lesson(
        id = "ae_2",
        subjectId = "agri_economics",
        order = 2,
        titleEn = "Production Economics & Farm Management",
        titleFil = "Ekonomiya ng Produksyon at Pamamahala ng Bukid",
        readMinutes = 6,
        shortNotesEn = "Law of Diminishing Marginal Returns: adding more variable input to a fixed input eventually decreases Marginal Product. Economically rational production occurs in Stage II.",
        shortNotesFil = "Habang dinadagdagan ang isang variable input (tulad ng abono) sa isang fixed na lupa, dumarating ang puntong bumababa ang dagdag na ani. Ang Stage II ang pinakamainam.",
        simpleNotesEn = "Putting a little fertilizer boosts harvest a lot. Putting way too much wastes money and can even hurt crops! The sweet spot is Stage II — maximize profit where extra cost equals extra income.",
        simpleNotesFil = "Makatutulong ang tamang dami ng abono, pero ang sobra ay aksaya sa pera. Ang pinakamagandang yugto ay Stage II.",
        detailedLecture = """Three Stages of Production (TPP, APP, MPP):
• Stage I (Irrational): APP is rising; MPP > APP. Underutilizing fixed resources — keep adding input!
• Stage II (Rational Zone): Begins where APP is maximum (MPP = APP) and ends where TPP is maximum (MPP = 0). Profit is maximized here where MVP = MFC (or MR = MC)!
• Stage III (Irrational): TPP declines; MPP < 0 (negative returns from over-application, e.g., fertilizer burn).

Cost Definitions:
• Total Fixed Cost (TFC): Does not vary with output (land rent, depreciation).
• Total Variable Cost (TVC): Varies directly with output (seeds, fertilizer, hired labor).
• Total Cost (TC) = TFC + TVC
• Break-Even Price = Total Cost ÷ Total Output
• ROI (%) = (Net Income ÷ Total Cost) × 100""",
        stepByStepGuide = listOf(
            "Step 1: Add Fixed Costs (rent) + Variable Costs (seeds, fertilizer) = Total Cost.",
            "Step 2: Calculate Gross Income = Yield × Price per kilo.",
            "Step 3: Net Income = Gross Income − Total Cost.",
            "Step 4: Always operate in Stage II where MR = MC (Marginal Revenue = Marginal Cost)."
        ),
        keyTerms = listOf("Stage II", "MPP", "APP", "MR = MC", "TFC", "TVC", "ROI"),
        diagramCaption = "Profit is maximized inside Stage II where marginal returns cover marginal costs."
    ),
    Lesson(
        id = "ae_3",
        subjectId = "agri_economics",
        order = 3,
        titleEn = "Agricultural Marketing & Cooperatives",
        titleFil = "Marketing sa Agrikultura at Kooperatiba",
        readMinutes = 5,
        shortNotesEn = "Four Utilities of Marketing: Form (processing), Place (transport), Time (storage), and Possession (buying/selling). Cooperative principles empower smallholders through collective bargaining.",
        shortNotesFil = "Apat na Utility ng Marketing: Form (pagproseso), Place (transportasyon), Time (imbakan), at Possession (bentahan).",
        simpleNotesEn = "Marketing moves food from farm to table. Turning palay into milled rice creates Form. Storing onions for next month creates Time. Moving bananas to the city creates Place.",
        simpleNotesFil = "Dinadala ng marketing ang ani mula bukid papuntang hapag-kainan. Nagdadagdag ng halaga ang paggiling, pag-iimbak, at pagbibiyahe.",
        detailedLecture = """Four Marketing Utilities:
1. Form Utility: Changing raw product shape (e.g., milling palay to rice, making jam from mangoes).
2. Place Utility: Transporting goods from surplus farms to deficit urban markets.
3. Time Utility: Storing seasonal harvests (cold storage, drying, warehousing) for year-round supply.
4. Possession Utility: Transferring ownership via wholesale, retail, or direct farmer-to-consumer sales.

Marketing Margins & Farmer's Share:
• Marketing Margin = Consumer Price − Farmgate Price
• Farmer's Share (%) = (Farmgate Price ÷ Retail Price) × 100

Cooperatives & RA 9520 (Philippine Cooperative Code):
Voluntary, autonomous, democratically controlled ("One member, one vote") enterprises allowing smallholder farmers to buy inputs cheaper and sell harvests at fairer prices.

4 Ps of Marketing:
Product, Price, Place, Promotion.""",
        stepByStepGuide = listOf(
            "Step 1: Remember the 4 Utilities: Form, Place, Time, Possession.",
            "Step 2: Marketing Margin = Retail Price − Farmgate Price.",
            "Step 3: Farmer's Share = (Farmgate ÷ Retail) × 100.",
            "Step 4: Cooperatives follow 'One member, one vote' under RA 9520."
        ),
        keyTerms = listOf("Form Utility", "Marketing Margin", "Farmer's Share", "RA 9520", "4 Ps"),
        diagramCaption = "Strengthening cooperatives increases the farmer's share of the final consumer peso."
    ),

    // --- AGRICULTURAL EXTENSION & COMMUNICATION ---
    Lesson(
        id = "ex_1",
        subjectId = "agri_extension",
        order = 1,
        titleEn = "Extension Principles & Philosophy",
        titleFil = "Mga Prinsipyo at Pilosopiya ng Ekstensyon",
        readMinutes = 5,
        shortNotesEn = "Extension is non-formal, out-of-school education that 'helps farmers help themselves.' Core motto: Start where the people are, with what they have.",
        shortNotesFil = "Ang ekstensyon ay di-pormal na edukasyon na tumutulong sa mga magsasaka na tulungan ang kanilang sarili. Magsimula kung nasaan ang tao.",
        simpleNotesEn = "Extension workers are teachers in the field. They listen to farmers, respect local culture, and guide communities to solve problems together — not just give orders.",
        simpleNotesFil = "Ang extension worker ay guro sa bukid. Nakikinig sa magsasaka at tumutulong na humanap ng solusyon nang sama-sama.",
        detailedLecture = """Core Philosophy & Characteristics of Agricultural Extension:
• Philosophy: "Helping people help themselves." Empower decision-making rather than creating dependency.
• Principle of Cultural Difference: Tailor programs to local traditions, language, and beliefs.
• Principle of Grassroots Organization: Work with existing farmer associations, LGUs, and cooperatives.
• Principle of Cooperation: Extension succeeds through partnership — farmer, researcher, LGU, and private sector.
• Learning by Doing: Adults retain far more through hands-on demonstrations than lectures alone.

Philippine Legal Anchor:
• RA 7160 (Local Government Code of 1991): Devolved agricultural extension services from DA to Local Government Units (LGUs) — Municipal/City Agriculturists & ATs.
• ATI (Agricultural Training Institute): Lead training and extension arm of the Department of Agriculture.""",
        stepByStepGuide = listOf(
            "Step 1: Listen first and respect the community's local knowledge.",
            "Step 2: Start where the people are, using resources they already have.",
            "Step 3: Use hands-on 'learning by doing' activities instead of only talking.",
            "Step 4: Remember RA 7160 devolved extension to LGUs; ATI leads DA training."
        ),
        keyTerms = listOf("Non-formal education", "RA 7160", "ATI", "Grassroots", "Learning by doing"),
        diagramCaption = "Extension bridges agricultural research stations and rural farming families."
    ),
    Lesson(
        id = "ex_2",
        subjectId = "agri_extension",
        order = 2,
        titleEn = "Extension Teaching Methods & Communication",
        titleFil = "Mga Paraan ng Pagtuturo at Komunikasyon",
        readMinutes = 6,
        shortNotesEn = "Teaching methods are Individual (farm visit), Group (method vs. result demonstration), and Mass (radio, TV, leaflets). Shannon-Weaver / SMCR model: Source → Message → Channel → Receiver + Feedback.",
        shortNotesFil = "May tatlong paraan: Indibidwal (bisita sa bukid), Grupo (demo), at Pangmasa (radyo, TV). Modelo ng komunikasyon: SMCR + Feedback.",
        simpleNotesEn = "Method Demo shows HOW to do something step-by-step (like pruning). Result Demo shows PROOF that a new method works better. Feedback tells us if the farmer understood the message.",
        simpleNotesFil = "Ipinapakita ng Method Demo kung PAANO gawin. Ipinapakita ng Result Demo ang PATUNAY na mas maganda ang ani.",
        detailedLecture = """Classification of Extension Teaching Methods:
1. Individual Contacts: Farm & home visits, office calls, phone/SMS, personal letters. High trust, high cost per farmer.
2. Group Contacts:
   • Method Demonstration: Shows HOW to perform a skill step-by-step (e.g., grafting, preparing organic fertilizer).
   • Result Demonstration: Proves WHY a new practice is superior by comparing new vs. traditional side-by-side over time.
   • Farmer Field School (FFS): Season-long participatory agro-ecosystem learning.
3. Mass Contacts: Farm radio, TV, printed leaflets, posters, social media. Reaches thousands quickly at low cost per head.

Berlo's SMCR Communication Model:
Source (Extension Worker) → Message (Encoded Info) → Channel (Medium) → Receiver (Farmer) + Feedback (completes the cycle) — Noise can disrupt any stage!

Cone of Experience (Edgar Dale):
Learners remember roughly 10% of what they read, 50% of what they see & hear, and 90% of what they say and DO.""",
        stepByStepGuide = listOf(
            "Step 1: Choose method by goal: Individual = trust; Group = skills; Mass = awareness.",
            "Step 2: Method Demo = HOW to do it; Result Demo = PROOF it works.",
            "Step 3: Trace the SMCR model: Source → Message → Channel → Receiver.",
            "Step 4: Always ask for FEEDBACK to make sure your message was clear."
        ),
        keyTerms = listOf("Method Demo", "Result Demo", "FFS", "SMCR Model", "Cone of Experience"),
        diagramCaption = "Animated SMCR Communication & Adoption flow with Feedback loop."
    ),
    Lesson(
        id = "ex_3",
        subjectId = "agri_extension",
        order = 3,
        titleEn = "Innovation Adoption & Diffusion (Rogers)",
        titleFil = "Pagtanggap at Pagkalat ng Inobasyon (Rogers)",
        readMinutes = 6,
        shortNotesEn = "Everett Rogers' 5 Adoption Stages: Awareness → Interest → Evaluation → Trial → Adoption (AIETA). Five Adopter Categories: Innovators (2.5%), Early Adopters (13.5%), Early Majority (34%), Late Majority (34%), Laggards (16%).",
        shortNotesFil = "Limang yugto (AIETA): Kamalayan, Interes, Pagsusuri, Pagsubok, Pagtanggap. Mga kategorya: Innovators (2.5%), Early Adopters (13.5%), Early Majority (34%), Late Majority (34%), Laggards (16%).",
        simpleNotesEn = "People accept new farming ideas at different speeds. A few brave farmers try first (Innovators 2.5%). Most wait until neighbors succeed (Majority 68%). Remember AIETA for the 5 steps!",
        simpleNotesFil = "Magkakaiba ang bilis ng pagtanggap sa bagong teknolohiya. Tandaan ang AIETA: Awareness, Interest, Evaluation, Trial, Adoption.",
        detailedLecture = """AIETA — 5 Stages of the Adoption Process:
1. Awareness: First hears about the new idea (mass media works best).
2. Interest: Seeks more details and asks questions.
3. Evaluation: Mentally weighs costs, risks, and benefits.
4. Trial: Tests on a small plot to verify local performance.
5. Adoption: Full, continued use of the innovation.

Rogers' 5 Adopter Categories (Classic Bell Curve — 100%):
• Innovators (2.5%): Venturesome risk-takers with wide networks.
• Early Adopters (13.5%): Respected opinion leaders — prime allies for extension workers!
• Early Majority (34%): Deliberate; adopt just before average peers.
• Late Majority (34%): Skeptical; adopt after economic pressure or peer proof.
• Laggards (16%): Traditional; adopt last.

5 Attributes That Speed Up Adoption:
Relative Advantage, Compatibility, Low Complexity, Trialability, and Observability.""",
        stepByStepGuide = listOf(
            "Step 1: Memorize AIETA: Awareness → Interest → Evaluation → Trial → Adoption.",
            "Step 2: Memorize percentages: 2.5% – 13.5% – 34% – 34% – 16%.",
            "Step 3: Work closely with Early Adopters (13.5%) because peers trust them.",
            "Step 4: Keep innovations simple, affordable, and easy to test on a small plot."
        ),
        keyTerms = listOf("AIETA", "Early Adopters", "Trialability", "Observability", "Rogers"),
        diagramCaption = "Everett Rogers' bell curve showing how agricultural innovations spread across communities."
    )
)
