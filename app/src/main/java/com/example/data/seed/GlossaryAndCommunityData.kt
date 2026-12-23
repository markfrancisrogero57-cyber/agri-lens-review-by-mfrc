package com.example.data.seed

import com.example.data.model.AudioLessonItem
import com.example.data.model.GlossaryTerm
import com.example.data.model.QaItem
import com.example.data.model.ScientificNameEntry
import com.example.data.model.StudyTip

object GlossaryAndCommunityData {

    val glossaryTerms: List<GlossaryTerm> = listOf(
        GlossaryTerm("g1", "Agronomy", "Science and technology of producing and using field crops for food, fuel, fiber, and land restoration.", "Agham ng pagpapalaki ng mga field crops tulad ng palay at mais.", "crop_science"),
        GlossaryTerm("g2", "Alluvium", "Soil parent material transported and deposited by flowing river water.", "Lupaing dala at iniwan ng agos ng ilog.", "soil_science"),
        GlossaryTerm("g3", "Apical Dominance", "Inhibition of lateral bud growth by auxin produced at the shoot tip.", "Pagpigil ng tuktok ng tangkay sa paglaki ng mga sanga sa gilid.", "crop_science"),
        GlossaryTerm("g4", "Biosecurity", "Preventive practices designed to keep diseases and pests out of livestock and crop farms.", "Mga hakbang upang mapigilan ang pagpasok ng sakit sa bukid.", "animal_science"),
        GlossaryTerm("g5", "Bulk Density", "Mass of oven-dry soil per unit of total bulk volume, including pore spaces.", "Bigat ng tuyong lupa bawat yunit ng kabuuang volume nito.", "soil_science"),
        GlossaryTerm("g6", "Cation Exchange Capacity (CEC)", "Soil's capacity to hold and exchange positively charged nutrient ions like Ca²⁺, Mg²⁺, and K⁺.", "Kakayahan ng lupa na humawak ng mga sustansyang may positibong karga.", "soil_science"),
        GlossaryTerm("g7", "Chlorosis", "Yellowing of green plant tissue caused by lack of chlorophyll, nutrients, or viral disease.", "Paninilaw ng dahon dulot ng kakulangan sa sustansya o sakit.", "crop_protection"),
        GlossaryTerm("g8", "Colostrum", "First milk produced after birth, rich in immunoglobulins (antibodies) vital for newborn livestock.", "Unang gatas ng ina na nagbibigay ng resistensya sa bagong silang na hayop.", "animal_science"),
        GlossaryTerm("g9", "Economic Threshold (ET)", "Pest population level at which control measures must begin to avoid economic injury.", "Antas ng peste kung kailan dapat simulan ang pagkontrol.", "crop_protection"),
        GlossaryTerm("g10", "Elasticity", "Responsiveness of quantity demanded or supplied to a change in price or income.", "Bilis ng pagbabago ng demand o supply kapag nagbago ang presyo.", "agri_economics"),
        GlossaryTerm("g11", "Eluviation", "Removal and downward movement of suspended clay, iron, or organic materials out of a soil layer.", "Paghugas at pagbaba ng mga mineral palabas sa isang patong ng lupa.", "soil_science"),
        GlossaryTerm("g12", "Extension Education", "Non-formal, practical out-of-school education empowering rural families to improve farming and livelihoods.", "Di-pormal na pagtuturo upang tulungan ang magsasaka na umunlad.", "agri_extension"),
        GlossaryTerm("g13", "Farmer Field School (FFS)", "Season-long, hands-on participatory training where farmers learn eco-friendly crop management in real fields.", "Isang buong panahong pagsasanay ng mga magsasaka sa aktwal na bukid.", "agri_extension"),
        GlossaryTerm("g14", "Feed Conversion Ratio (FCR)", "Ratio of total feed consumed to live weight gained; lower values show higher feed efficiency.", "Tumbasan ng dami ng patuka sa nadagdag na timbang ng hayop.", "animal_science"),
        GlossaryTerm("g15", "Heterosis (Hybrid Vigor)", "Improved performance of crossbred offspring over the average of both parent breeds.", "Mas malakas at mahusay na katangian ng hybrid na supling.", "animal_science"),
        GlossaryTerm("g16", "Hopperburn", "Yellowing, drying, and scorched appearance of rice patches from heavy brown planthopper feeding.", "Pagsunog at pagkatuyo ng palay dulot ng brown planthopper.", "crop_protection"),
        GlossaryTerm("g17", "Humus", "Stable, dark organic matter formed after extensive microbial decomposition in soil.", "Maitim at matatag na organikong bagay sa lupa na nagpapataba dito.", "soil_science"),
        GlossaryTerm("g18", "Innovation Diffusion", "Process by which a new agricultural technology spreads through social channels over time.", "Pagkalat ng bagong teknolohiya sa mga magsasaka sa paglipas ng panahon.", "agri_extension"),
        GlossaryTerm("g19", "Marketing Margin", "Price difference between what the final consumer pays and what the farmer receives at farmgate.", "Agwat sa presyo ng pamilihan at presyo mula sa bukid.", "agri_economics"),
        GlossaryTerm("g20", "Method Demonstration", "Extension teaching method showing farmers step-by-step how to carry out a specific skill.", "Pagpapakita nang hakbang-hakbang kung paano gawin ang isang teknik.", "agri_extension"),
        GlossaryTerm("g21", "Opportunity Cost", "Value of the next best alternative foregone when choosing one farm enterprise over another.", "Halaga ng pinakamagandang alternatibong hindi napili.", "agri_economics"),
        GlossaryTerm("g22", "Parasitoid", "Beneficial insect (like Trichogramma) whose larva develops inside and eventually kills a pest host.", "Kapaki-pakinabang na insekto na pumupuksa sa peste mula sa loob.", "crop_protection"),
        GlossaryTerm("g23", "Photoperiodism", "Plant flowering and growth response triggered by the relative length of day and night.", "Pagtugon ng halaman sa haba ng araw at gabi.", "crop_science"),
        GlossaryTerm("g24", "Ratooning", "Allowing a new crop to regrow from the stubble left after harvesting the first crop.", "Muling pagpapatubo ng pananim mula sa pinagputulan pagkatapos mag-ani.", "crop_science"),
        GlossaryTerm("g25", "Rumination", "Regurgitating, re-chewing, and re-swallowing fibrous feed (cud) in ruminants.", "Muling pagnguya ng damo sa mga ruminant tulad ng baka.", "animal_science")
    )

    val scientificNames: List<ScientificNameEntry> = listOf(
        // Crops
        ScientificNameEntry("sn1", "Rice", "Oryza sativa", "Crop", "Poaceae", "Staple C3 grain crop of the Philippines."),
        ScientificNameEntry("sn2", "Corn / Maize", "Zea mays", "Crop", "Poaceae", "Major C4 cereal for food and livestock feed."),
        ScientificNameEntry("sn3", "Coconut", "Cocos nucifera", "Crop", "Arecaceae", "Tree of Life; major export palm."),
        ScientificNameEntry("sn4", "Mango", "Mangifera indica", "Crop", "Anacardiaceae", "Carabao mango is a flagship Philippine fruit."),
        ScientificNameEntry("sn5", "Banana", "Musa acuminata / balbisiana", "Crop", "Musaceae", "Propagated via suckers or tissue culture."),
        ScientificNameEntry("sn6", "Abaca", "Musa textilis", "Crop", "Musaceae", "World's strongest natural leaf fiber."),
        ScientificNameEntry("sn7", "Sugarcane", "Saccharum officinarum", "Crop", "Poaceae", "C4 sucrose crop often managed via ratooning."),
        ScientificNameEntry("sn8", "Mungbean (Mungo)", "Vigna radiata", "Crop", "Fabaceae", "Nitrogen-fixing legume ideal for crop rotation."),
        ScientificNameEntry("sn9", "Cassava", "Manihot esculenta", "Crop", "Euphorbiaceae", "Drought-tolerant root crop."),
        ScientificNameEntry("sn10", "Cacao", "Theobroma cacao", "Crop", "Malvaceae", "High-value shade-tolerant perennial."),
        ScientificNameEntry("sn11", "Pineapple", "Ananas comosus", "Crop", "Bromeliaceae", "Classic CAM photosynthesis fruit crop."),
        ScientificNameEntry("sn12", "Eggplant (Talong)", "Solanum melongena", "Crop", "Solanaceae", "Top Philippine vegetable crop."),

        // Animals
        ScientificNameEntry("sn13", "Carabao (Water Buffalo)", "Bubalus bubalis", "Animal", "Bovidae", "Gestation ~315 days; draft and dairy animal."),
        ScientificNameEntry("sn14", "Cattle (Brahman/Zebu)", "Bos indicus", "Animal", "Bovidae", "Heat-tolerant tropical cattle; gestation ~283 days."),
        ScientificNameEntry("sn15", "Cattle (European)", "Bos taurus", "Animal", "Bovidae", "Temperate dairy/beef breeds (Holstein, Angus)."),
        ScientificNameEntry("sn16", "Domestic Pig / Swine", "Sus domesticus", "Animal", "Suidae", "Gestation 114 days (3-3-3)."),
        ScientificNameEntry("sn17", "Goat", "Capra hircus", "Animal", "Bovidae", "Small ruminant; gestation ~150 days."),
        ScientificNameEntry("sn18", "Sheep", "Ovis aries", "Animal", "Bovidae", "Gestation ~147–150 days."),
        ScientificNameEntry("sn19", "Chicken", "Gallus gallus domesticus", "Animal", "Phasianidae", "Incubation period 21 days."),
        ScientificNameEntry("sn20", "Muscovy Duck", "Cairina moschata", "Animal", "Anatidae", "Incubation period 35 days."),

        // Pests
        ScientificNameEntry("sn21", "Brown Planthopper (BPH)", "Nilaparvata lugens", "Pest", "Delphacidae", "Causes hopperburn & vectors Grassy Stunt."),
        ScientificNameEntry("sn22", "Green Leafhopper (GLH)", "Nephotettix virescens", "Pest", "Cicadellidae", "Vector of Rice Tungro virus."),
        ScientificNameEntry("sn23", "Yellow Stem Borer", "Scirpophaga incertulas", "Pest", "Crambidae", "Causes deadhearts & whiteheads in rice."),
        ScientificNameEntry("sn24", "Fall Armyworm", "Spodoptera frugiperda", "Pest", "Noctuidae", "Destructive invasive pest of corn."),
        ScientificNameEntry("sn25", "Coconut Rhinoceros Beetle", "Oryctes rhinoceros", "Pest", "Scarabaeidae", "V-shaped cuts on coconut fronds."),
        ScientificNameEntry("sn26", "Golden Apple Snail (Kuhol)", "Pomacea canaliculata", "Pest", "Ampullariidae", "Serious pest of young transplanted rice."),
        ScientificNameEntry("sn27", "Purple Nutsedge (Mutha)", "Cyperus rotundus", "Pest", "Cyperaceae", "World's worst perennial sedge weed."),

        // Diseases
        ScientificNameEntry("sn28", "Rice Blast", "Magnaporthe oryzae", "Disease", "Fungus", "Diamond-shaped leaf lesions & neck blast."),
        ScientificNameEntry("sn29", "Bacterial Leaf Blight", "Xanthomonas oryzae pv. oryzae", "Disease", "Bacteria", "Wavy straw-yellow margins; ooze positive."),
        ScientificNameEntry("sn30", "Panama Wilt (Banana)", "Fusarium oxysporum f. sp. cubense", "Disease", "Fungus", "Soil-borne vascular wilt fungus."),
        ScientificNameEntry("sn31", "Bacterial Wilt (Solanaceous)", "Ralstonia solanacearum", "Disease", "Bacteria", "Sudden green wilt with milky ooze stream."),
        ScientificNameEntry("sn32", "Coconut Cadang-Cadang", "CCCvd (Viroid)", "Disease", "Viroid", "Lethal viroid affecting Bicol & Visayas palms.")
    )

    val audioLessons: List<AudioLessonItem> = listOf(
        AudioLessonItem(
            "aud_1", "crop_science",
            "MFRC Quick Audio: C3, C4 & CAM Plants",
            "Mark Francis R. Cosme, RAgr",
            "2 min audio",
            "Welcome to Agri Lens Review Audio Mode! Today let us lock in C3, C4, and CAM plants. First, C3 plants like rice and potato make a three-carbon sugar called 3-PGA. They love cool weather. Second, C4 plants like corn and sugarcane make a four-carbon compound called oxaloacetate. They have special Kranz anatomy, so they handle strong Philippine sunshine with very little water loss. Third, CAM plants like pineapple open their stomata at night to save water! Remember: C3 Rice, C4 Corn, CAM Pineapple. Keep pushing, future Agriculturist!"
        ),
        AudioLessonItem(
            "aud_2", "soil_science",
            "Commute Review: CLORPT & Soil Horizons",
            "Mark Francis R. Cosme, RAgr",
            "2 min audio",
            "Close your eyes and picture digging a soil pit. From the very top down: O is organic leaves, A is dark fertile topsoil, E stands for Exit where clay and iron wash away, B stands for Bank where those materials collect, C is crumbled parent rock, and R is hard solid bedrock. Now remember the five soil-forming factors with CLORPT: Climate, Organisms, Relief, Parent Material, and Time. You just mastered two high-yield Soil Science questions!"
        ),
        AudioLessonItem(
            "aud_3", "crop_protection",
            "FPA Color Bands & IPM Pyramid",
            "Mark Francis R. Cosme, RAgr",
            "2 min audio",
            "In Integrated Pest Management, chemical spraying is always the last resort. Start with healthy cultural practices, resistant varieties, and friendly natural enemies like lady beetles and Trichogramma wasps. Only act when pests reach the Economic Threshold, which is always lower than the Economic Injury Level. If you must read a pesticide bottle, remember the Philippine FPA bands: Red is most toxic, Yellow is moderately toxic, Blue is slightly toxic, and Green is least toxic."
        ),
        AudioLessonItem(
            "aud_4", "animal_science",
            "Numbers to Memorize: Gestation & Incubation",
            "Mark Francis R. Cosme, RAgr",
            "2 min audio",
            "Let us drill the favorite Animal Science numbers! Pig gestation: three months, three weeks, three days — that is 114 days! Goats and sheep: about 150 days. Cattle: 283 days. Carabao: 315 days. Chicken eggs hatch in 21 days, Peking duck in 28 days, and Muscovy duck in 35 days. And never forget FCR: total feed eaten divided by total weight gained. Lower FCR means better farm profit!"
        ),
        AudioLessonItem(
            "aud_5", "agri_economics",
            "4 Marketing Utilities Made Simple",
            "Mark Francis R. Cosme, RAgr",
            "2 min audio",
            "Picture a sack of palay becoming steamed rice on a family table in Manila. Milling palay into polished rice creates Form utility. Moving sacks by truck from Leyte or Nueva Ecija to the city creates Place utility. Keeping harvest safe in a warehouse until next season creates Time utility. Selling it from farmer to trader to customer creates Possession utility. Form, Place, Time, Possession — easy four points!"
        ),
        AudioLessonItem(
            "aud_6", "agri_extension",
            "AIETA & Rogers Adopter Curve",
            "Mark Francis R. Cosme, RAgr",
            "2 min audio",
            "How do farmers adopt a new technology? Spell AIETA: Awareness, Interest, Evaluation, Trial, and Adoption! First they hear about it on radio, then they ask questions, weigh the cost, try it on a small corner plot, and finally adopt it. Remember Rogers' five groups: Innovators 2.5 percent, Early Adopters 13.5 percent, Early Majority 34 percent, Late Majority 34 percent, and Laggards 16 percent. You are on your way to earning your license!"
        )
    )

    val qaItems: List<QaItem> = listOf(
        QaItem(
            "qa1",
            "How should I divide my daily study time among the 6 board exam subjects?",
            "Under the official PRC ALE Table of Specifications (TOS), all 6 subjects carry equal weight — 16.67% (100 items each = 600 items total). Aim for a balanced rotation across all 6 subjects, giving extra time to your weakest area since you must achieve a 75% general average with no subject below 50%.",
            "Mark Francis R. Cosme, RAgr",
            "agri_extension",
            "TOS-Aligned Advice"
        ),
        QaItem(
            "qa2",
            "I always confuse Epigeal and Hypogeal germination. Any easy trick?",
            "Look at the word 'HYPO' — think 'below' (like hypothermia = low). So in Hypogeal germination, cotyledons stay BELOW the ground (corn, rice). 'EPI' means 'upon/above' (like epidermis = outer skin), so cotyledons rise ABOVE the soil (beans, mungbean).",
            "Mark Francis R. Cosme, RAgr",
            "crop_science",
            "MFRC Memory Trick"
        ),
        QaItem(
            "qa3",
            "How do I quickly compute Urea bags needed without a calculator?",
            "Remember Urea is 46-0-0 (roughly 0.46, a little under half). So dividing N by 0.46 is just slightly MORE than double the N! Example: 90 kg N ÷ 0.46 ≈ 196 kg (about 4 bags of 50 kg). That quick sanity check catches careless decimal mistakes during timed mock exams.",
            "Mark Francis R. Cosme, RAgr",
            "soil_science",
            "MFRC Exam Hack"
        ),
        QaItem(
            "qa4",
            "Is this app really friendly for blind and low-vision reviewees?",
            "Yes! Every screen supports TalkBack labels, built-in Text-to-Speech Read-Aloud with speed and pitch controls, Yellow-on-Black and White-on-Black high-contrast modes, up to 175% text scaling, large buttons, tap audio feedback, and Voice Commands.",
            "Mark Francis R. Cosme, RAgr",
            "agri_extension",
            "Inclusive Education Note"
        )
    )

    val studyTips: List<StudyTip> = listOf(
        StudyTip("tip1", "Active Recall Beats Rereading", "Close your notes and explain the concept out loud or take a 5-question quiz immediately after each lesson."),
        StudyTip("tip2", "Use Commute Time with Audio Mode", "Turn on Read-Aloud Mode while riding the jeepney or walking so your ears reinforce what your eyes read."),
        StudyTip("tip3", "Master One Computation Daily", "Solve just one Fertilizer, FCR, LER, or ROI problem every morning. Consistency beats cramming."),
        StudyTip("tip4", "Bookmark & Revisit Hard Items", "Tap the bookmark icon on missed quiz questions and review only your difficult deck before exam day."),
        StudyTip("tip5", "Keep It Simple First", "Toggle Simple Mode when tired to lock in the big idea before reading the full detailed lecture."),
        StudyTip("q1", "Inclusive Dreams", "Agriculture is more than just a profession — it is a calling to feed the nation, uplift farming communities, and empower the next generation.", true, "Mark Francis R. Cosme, RAgr"),
        StudyTip("q2", "Every Small Step Counts", "You do not need an expensive review center to earn your license. Focus, discipline, and faith in your daily progress will bring you home.", true, "MFRC Motivation"),
        StudyTip("q3", "Equal Access for All", "True education leaves no one behind — whether you study by sight, by touch, or by sound, your dream of becoming a Registered Agriculturist matters.", true, "Agri Lens Review Mission")
    )
}
