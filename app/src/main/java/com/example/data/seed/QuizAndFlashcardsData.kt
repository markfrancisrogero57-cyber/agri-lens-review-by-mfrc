package com.example.data.seed

import com.example.data.model.FlashcardItem
import com.example.data.model.QuizQuestion
import com.example.data.seed.questions.agriEconomicsQuestions
import com.example.data.seed.questions.agriExtensionQuestions
import com.example.data.seed.questions.animalScienceQuestions
import com.example.data.seed.questions.cropProtectionQuestions
import com.example.data.seed.questions.cropScienceQuestions
import com.example.data.seed.questions.soilScienceQuestions

object QuizAndFlashcardsData {

    val quizQuestions: List<QuizQuestion> by lazy {
        (cropScienceQuestions +
            soilScienceQuestions +
            cropProtectionQuestions +
            animalScienceQuestions +
            agriEconomicsQuestions +
            agriExtensionQuestions).map(QuestionDifficultyClassifier::classify)
    }

    val defaultFlashcards: List<FlashcardItem> = listOf(
        // Crop Science
        FlashcardItem("fc_1", "crop_science", "Oryza sativa", "Scientific name of Asian cultivated Rice (C3 grass, family Poaceae).", "Scientific Name"),
        FlashcardItem("fc_2", "crop_science", "Zea mays", "Scientific name of Corn / Maize (C4 grass, Kranz anatomy).", "Scientific Name"),
        FlashcardItem("fc_3", "crop_science", "Seed Tag Color Order", "Breeder = White • Foundation = Red • Registered = Green • Certified = Blue", "Memory Aid"),
        FlashcardItem("fc_4", "crop_science", "LER Formula", "LER = (Intercrop A ÷ Sole A) + (Intercrop B ÷ Sole B). LER > 1.0 is advantageous.", "Formula"),
        FlashcardItem("fc_5", "crop_science", "Abscisic Acid (ABA)", "Plant stress hormone that closes stomata during drought & enforces seed dormancy.", "Definition"),
        FlashcardItem("fc_6", "crop_science", "Epigeal vs Hypogeal", "Epigeal: cotyledons pushed ABOVE soil (beans). Hypogeal: stay BELOW soil (rice, corn).", "Definition"),

        // Soil Science
        FlashcardItem("fc_7", "soil_science", "CLORPT", "Hans Jenny's 5 soil-forming factors: Climate, Organisms, Relief, Parent material, Time.", "Memory Aid"),
        FlashcardItem("fc_8", "soil_science", "Eluviation vs Illuviation", "E horizon = Exit / Leaching loss. B horizon = Bank / Accumulation zone.", "Definition"),
        FlashcardItem("fc_9", "soil_science", "Ideal Soil Volume", "45% Mineral • 5% Organic Matter • 25% Air • 25% Water (50% solids, 50% pores).", "Formula"),
        FlashcardItem("fc_10", "soil_science", "Porosity Formula", "% Porosity = [1 − (Bulk Density ÷ Particle Density)] × 100 (Dp avg = 2.65 g/cm³).", "Formula"),
        FlashcardItem("fc_11", "soil_science", "Fertilizer Rate Formula", "Fertilizer (kg) = Recommended Nutrient (kg/ha) ÷ (% Nutrient as decimal). Urea = 46-0-0.", "Formula"),
        FlashcardItem("fc_12", "soil_science", "Optimal Soil pH", "6.0 to 7.0 (slightly acidic to neutral) for maximum availability of N, P, K & micros.", "Definition"),

        // Crop Protection
        FlashcardItem("fc_13", "crop_protection", "ET vs EIL", "ET (Action Threshold) is where you START control so pests never reach EIL (Economic Injury Level).", "Definition"),
        FlashcardItem("fc_14", "crop_protection", "FPA Color Bands", "Red = Cat I (Extreme) • Yellow = Cat II (Moderate) • Blue = Cat III (Slight) • Green = Cat IV (Least).", "Memory Aid"),
        FlashcardItem("fc_15", "crop_protection", "Nilaparvata lugens", "Brown Planthopper (BPH) — piercing-sucking rice pest causing 'hopperburn'.", "Scientific Name"),
        FlashcardItem("fc_16", "crop_protection", "Magnaporthe oryzae", "Fungus causing Rice Blast — diamond/spindle leaf lesions & neck rot.", "Scientific Name"),
        FlashcardItem("fc_17", "crop_protection", "Nephotettix virescens", "Green Leafhopper (GLH) — insect vector of Rice Tungro virus complex.", "Scientific Name"),
        FlashcardItem("fc_18", "crop_protection", "Disease Triangle", "Disease occurs ONLY when Susceptible Host + Virulent Pathogen + Favorable Environment meet.", "Definition"),

        // Animal Science
        FlashcardItem("fc_19", "animal_science", "Ruminant 4 Chambers", "Rumen (fermentation) → Reticulum (honeycomb) → Omasum (water absorption) → Abomasum (true stomach).", "Memory Aid"),
        FlashcardItem("fc_20", "animal_science", "Swine Gestation Rule", "3 months, 3 weeks, 3 days = 114 days average.", "Memory Aid"),
        FlashcardItem("fc_21", "animal_science", "Chicken vs Duck Incubation", "Chicken: 21 days • Mallard/Peking Duck: 28 days • Muscovy Duck: 35 days.", "Definition"),
        FlashcardItem("fc_22", "animal_science", "FCR Formula", "FCR = Total Feed Consumed (kg) ÷ Total Weight Gain (kg). Lower FCR = higher efficiency!", "Formula"),
        FlashcardItem("fc_23", "animal_science", "Crude Protein Factor", "% Crude Protein = % Nitrogen × 6.25 (proteins average ~16% N).", "Formula"),
        FlashcardItem("fc_24", "animal_science", "Bubalus bubalis", "Scientific name of domestic Water Buffalo / Carabao (gestation ~315 days).", "Scientific Name"),

        // Agricultural Economics
        FlashcardItem("fc_25", "agri_economics", "Ceteris Paribus", "Latin for 'all other things held equal / constant.'", "Definition"),
        FlashcardItem("fc_26", "agri_economics", "Stage II Production", "Rational zone between max APP and MPP = 0. Profit maximized where MR = MC.", "Definition"),
        FlashcardItem("fc_27", "agri_economics", "4 Marketing Utilities", "Form (processing) • Place (transport) • Time (storage) • Possession (ownership).", "Memory Aid"),
        FlashcardItem("fc_28", "agri_economics", "Marketing Margin", "Marketing Margin = Consumer (Retail) Price − Farmgate Price.", "Formula"),
        FlashcardItem("fc_29", "agri_economics", "ROI Formula", "ROI (%) = (Net Income ÷ Total Cost) × 100.", "Formula"),
        FlashcardItem("fc_30", "agri_economics", "RA 9520", "Philippine Cooperative Code — democratic principle of 'One member, one vote.'", "Definition"),

        // Agricultural Extension
        FlashcardItem("fc_31", "agri_extension", "AIETA Stages", "Awareness → Interest → Evaluation → Trial → Adoption (Rogers).", "Memory Aid"),
        FlashcardItem("fc_32", "agri_extension", "Adopter Percentages", "Innovators 2.5% • Early Adopters 13.5% • Early Maj 34% • Late Maj 34% • Laggards 16%.", "Formula"),
        FlashcardItem("fc_33", "agri_extension", "Method vs Result Demo", "Method Demo shows HOW (skill). Result Demo proves WHY (outcome comparison).", "Definition"),
        FlashcardItem("fc_34", "agri_extension", "SMCR Model", "Berlo's Communication Model: Source → Message → Channel → Receiver (+ Feedback).", "Memory Aid"),
        FlashcardItem("fc_35", "agri_extension", "RA 7160", "Local Government Code of 1991 — devolved extension services to LGUs.", "Definition"),
        FlashcardItem("fc_36", "agri_extension", "Extension Philosophy", "'Helping people help themselves' — non-formal education starting where people are.", "Definition")
    )
}
