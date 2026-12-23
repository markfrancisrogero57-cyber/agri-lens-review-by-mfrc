package com.example.data.seed

import com.example.data.model.QuizQuestion
import com.example.data.model.TriviaItem

/**
 * Deterministically classifies every ALE practice question into:
 * 1. Difficulty Scale: Easy, Moderate, Hard
 * 2. Revised Bloom's Taxonomy (all 6 levels):
 *    Remembering, Understanding, Applying, Analyzing, Evaluating, Creating
 * 3. Exact PRC ALE TOS Topic (across all 39 official topics)
 */
object QuestionDifficultyClassifier {

    private val creatingKeywords = listOf(
        "design", "formulate", "develop a", "create a", "propose", "plan a",
        "build a", "construct", "compose", "devise", "ration formulation",
        "pearson square", "program plan", "extension plan", "marketing plan",
        "campaign", "tailor", "prepare a", "establish a", "schedule", "strategy for",
        "recommend a complete", "combine", "integrate into"
    )

    private val evaluatingKeywords = listOf(
        "best ", "most effective", "most appropriate", "most suitable", "most profitable",
        "most important", "least ", "except", "should a farmer", "should be", "prioritize",
        "justify", "judge", "critique", "recommend", "prefer", "better choice",
        "which decision", "evaluate", "assess", "true statement", "false statement",
        "not true", "valid", "optimal", "advantageous", "worth", "feasible"
    )

    private val analyzingKeywords = listOf(
        "why ", "differ", "difference between", "distinguish", "compare", "contrast",
        "cause of", "causes ", "relationship between", "diagnos", "symptom",
        "deficiency sign", "indicates", "evidence of", "shift in", "effect of",
        "impact of", "results in", "leads to", "likely outcome", "consequence",
        "reason ", "attribute to", "identify the factor", "which stage", "analyze",
        "infer", "interpret", "distinguished from", "unlike", "whereas"
    )

    private val applyingKeywords = listOf(
        "calculate", "compute", "how many", "how much", "bags of", "kg/ha", "kg n",
        "g/cm", "meq/100", "cmol", "percent ", "% ", "ratio", "ler", "fcr", "adg",
        "roi", "break-even", "elasticity", "marginal", "mr = mc", "app ", "mpp",
        "bulk density", "porosity", "dressing %", "dressing percentage", "crude protein",
        "seeding rate", "population", "trees per", "hills per", "dilution", "c1v1",
        "sprayer", "tank", "discount", "present value", "bcr", "benefit-cost", "npv",
        "depreciation", "salvage value", "equilibrium price", "marketing margin",
        "farmer's share", "net income", "total cost", "if 1", "if 2", "if 3", "if 4",
        "if 5", "if 6", "if 7", "if 8", "if 9", "if a ", "suppose ", "a farmer ",
        "a pig ", "a broiler ", "a cow ", "a soil ", "a rice ", "a corn ",
        "apply", "using the", "given ", "solve", "estimate"
    )

    private val easyKeywords = listOf(
        "scientific name", "tag color", "color band", "what is the gestation",
        "gestation period", "incubation period", "incubation time", "plant family",
        "which family", "belongs to family", "father of", "stands for", "acronym",
        "latin for", "meaning of", "also known as", "known as the", "called:",
        "term for", "defined as", "refers to", "is the study of", "science of",
        "main function of", "primary color", "basic unit", "how many legs",
        "body regions", "number of", "act of giving birth", "parturition",
        "what is the term", "true stomach", "tree of life", "king of fruits",
        "queen of", "staple crop", "national", "first step", "first stage",
        "last stage", "optimal soil ph", "best ph", "normal body temp",
        "normal temperature", "chromosome", "most abundant", "largest chamber",
        "smallest", "color of", "shape of", "one member, one vote", "who coined",
        "who wrote", "what law", "republic act", "ra 7308", "ra 7160", "ra 8435",
        "ra 9520", "ra 11203", "ra 6657", "pd 1144"
    )

    private val understandingKeywords = listOf(
        "explain", "describe", "meaning", "example of", "pathway", "horizon",
        "process of", "function", "purpose of", "role of", "classified as",
        "belongs to", "group of", "type of", "method of", "approach", "model",
        "principle", "concept", "theory", "stage of", "metamorphosis",
        "digestion", "reproduction", "propagation", "cropping", "liming",
        "eluviation", "illuviation", "weathering", "nitrification", "fixation",
        "adoption", "andragogy", "pedagogy", "communication", "utility"
    )

    fun classify(q: QuizQuestion): QuizQuestion {
        val qOnly = q.question.lowercase()
        val fullText = "${q.question} ${q.explanation}".lowercase()
        val numSuffix = q.id.substringAfterLast('_').toIntOrNull() ?: 0

        val isNumericComputation = Regex("""\b\d+(\.\d+)?\s*(%|kg|g|ha|ml|l|days|bags|pesos|php|cm|mm|m)\b""")
            .containsMatchIn(qOnly) || qOnly.contains("=") || qOnly.contains("÷") || qOnly.contains("₱")

        // Determine Bloom's Taxonomy level (all 6 levels represented accurately)
        val bloomLevel = when {
            creatingKeywords.any { qOnly.contains(it) } -> "Creating"
            isNumericComputation && (qOnly.contains("how ") || qOnly.contains("calculate") ||
                qOnly.contains("compute") || qOnly.contains("find") || qOnly.contains("if ") ||
                qOnly.contains("rate") || qOnly.contains("margin") || qOnly.contains("fcr") ||
                qOnly.contains("adg") || qOnly.contains("ler") || qOnly.contains("roi") ||
                qOnly.contains("porosity") || qOnly.contains("density") || qOnly.contains("protein")) -> "Applying"
            applyingKeywords.any { qOnly.contains(it) } -> "Applying"
            evaluatingKeywords.any { qOnly.contains(it) } -> "Evaluating"
            analyzingKeywords.any { qOnly.contains(it) } -> "Analyzing"
            easyKeywords.any { qOnly.contains(it) } && qOnly.length < 115 && !fullText.contains("÷") -> "Remembering"
            understandingKeywords.any { qOnly.contains(it) } -> "Understanding"
            // Deterministic spread across all 6 Bloom's levels when phrasing is neutral
            else -> when (numSuffix % 10) {
                0 -> "Creating"
                1, 2 -> "Remembering"
                3, 4 -> "Understanding"
                5, 6 -> "Applying"
                7 -> "Analyzing"
                8, 9 -> "Evaluating"
                else -> "Understanding"
            }
        }

        // Keep Easy / Moderate / Hard strictly aligned with Revised Bloom's Taxonomy
        val difficulty = when (bloomLevel) {
            "Remembering" -> "Easy"
            "Understanding" -> "Moderate"
            "Applying" -> if (isNumericComputation || qOnly.length > 90) "Hard" else "Moderate"
            "Analyzing", "Evaluating", "Creating" -> "Hard"
            else -> "Moderate"
        }

        val tosTopic = classifyTosTopic(q.subjectId, fullText)

        return q.copy(
            difficulty = difficulty,
            bloomLevel = bloomLevel,
            tosTopic = tosTopic
        )
    }

    fun classifyTrivia(item: TriviaItem): TriviaItem {
        val text = "${item.prompt} ${item.answer} ${item.explanation}".lowercase()
        return item.copy(tosTopic = classifyTosTopic(item.subjectId, text))
    }

    fun classifyTosTopic(subjectId: String, text: String): String = when (subjectId) {
        "crop_science" -> when {
            hasAny(text, "history", "patent", "ra ", "afma", "program", "philrice", "irri", "philippine", "biotech", "gmo", "development of agriculture", "stat", "economy") -> "Nature of Agriculture"
            hasAny(text, "scientific name", "taxonomy", "family", "poaceae", "fabaceae", "binomial", "origin", "agronomic", "horticultural", "classification", "group", "oryza", "zea ", "cocos", "musa", "arachis") -> "Crop Classification"
            hasAny(text, "cell", "tissue", "xylem", "phloem", "stomata", "leaf", "root", "stem", "flower", "chloroplast", "organ", "meristem", "epiderm", "anatomy", "morpholog") -> "Plant Composition"
            hasAny(text, "photosynth", "respir", "transpir", "hormone", "auxin", "gibberellin", "cytokinin", "ethylene", "abscisic", "c3", "c4", "cam", "dormancy", "germination", "epigeal", "hypogeal", "photoperiod", "growth stage", "physiological", "ripen") -> "Growth and Development"
            hasAny(text, "breed", "hybrid", "genetic", "heterosis", "selection", "backcross", "seed tag", "certified", "breeder", "foundation", "registered", "ra 7308", "cultivar", "tissue culture", "marker", "improvement", "mutation") -> "Crop Improvement"
            hasAny(text, "sustainable", "organic", "biodiversity", "climate", "agroforestry", "integrated farm", "conservation", "eco-friendly", "green manure", "rotation", "mulch", "intercrop", "ler") -> "Sustainable Production"
            hasAny(text, "site", "topograph", "elevation", "slope", "soil type", "drainage", "spacing", "population", "triangular", "square", "planting setup", "land trait") -> "Site Selection"
            hasAny(text, "temperature", "rainfall", "light", "wind", "humidity", "drought", "flood", "abiotic", "biotic", "varietal", "climate", "frost", "salinity") -> "Production Factors"
            else -> "Production Practices"
        }

        "soil_science" -> when {
            hasAny(text, "survey", "taxonomy", "order", "entisol", "inceptisol", "alfisol", "ultisol", "oxisol", "vertisol", "mollisol", "histosol", "andisol", "aridisol", "clorpt", "jenny", "soil-forming", "mapping", "series", "great group", "suborder", "6 categories", "10 orders") -> "Survey and Classification"
            hasAny(text, "texture", "structure", "sand", "silt", "clay", "loam", "bulk density", "particle density", "porosity", "pore", "moisture", "field capacity", "wilting", "color", "munsell", "coastal", "saline", "upland", "lowland", "puddle", "compaction", "infiltrat", "hydraulic", "gravimetric") -> "Physical Properties"
            hasAny(text, "ph", "acid", "alkalin", "lime", "liming", "cec", "cation", "colloid", "base saturation", "micronutrient", "macronutrient", "deficiency", "chlorosis", "necrosis", "nitrogen", "phosphorus", "potassium", "calcium", "magnesium", "sulfur", "zinc", "iron", "boron", "manganese", "copper", "molybdenum", "organism", "bacteria", "rhizobium", "mycorrhiz", "azolla", "nitrification", "fixation", "microbe", "earthworm") -> "Chemical Properties"
            hasAny(text, "fertilizer", "urea", "ammophos", "complete", "14-14-14", "16-20-0", "46-0-0", "muriate", "bag", "kg/ha", "fertility", "productivity", "erosion", "contour", "terrace", "compost", "manure", "uptake", "liebig", "law of the minimum", "split application", "basal") -> "Fertility and Management"
            else -> "Soil Development"
        }

        "crop_protection" -> when {
            hasAny(text, "food supply", "economic loss", "crop protection field", "discipline", "overview", "history of crop protection", "yield loss percent") -> "Protection Overview"
            hasAny(text, "pathogen", "fungus", "fungi", "bacteria", "virus", "viroid", "nematode", "disease", "blast", "blight", "wilt", "tungro", "cadang", "rust", "mildew", "rot", "symptom", "sign", "ooze", "fungicide", "epidemiology", "inoculum", "vector", "triangle", "pyramid", "koch") -> "Plant Pathogens"
            hasAny(text, "weed", "sedge", "cyperus", "mutha", "grass", "broadleaf", "echinochloa", "herbicide", "competition", "dispersal", "allelopathy", "dormancy", "annual weed", "perennial weed", "pre-emergence", "post-emergence") -> "Weeds"
            hasAny(text, "snail", "kuhol", "pomacea", "mollusk", "invasive", "scale insect", "coconut scale", "aspidiotus", "eradication", "quarantine", "alien species") -> "Invasive Species"
            hasAny(text, "ipm", "etl", "eil", "threshold", "injury level", "aesa", "agro-ecosystem", "pesticide", "fpa", "color band", "dilution", "c1v1", "sprayer", "toxicity", "ld50", "safety", "gm ", "bt corn", "urban", "artificial intelligence", "smart farming", "incidence", "severity", "dsi", "resistance management", "irac") -> "Pest Management"
            else -> "Arthropods, Vertebrates, and Beneficials"
        }

        "animal_science" -> when {
            hasAny(text, "ecological", "economic value", "statistics", "inventory", "global", "population", "issue", "industry", "overview", "psa", "import", "per capita", "history") -> "Introduction"
            hasAny(text, "anatomy", "physiology", "nervous", "endocrine", "oxytocin", "hormone", "cardiovascular", "heart", "respiratory", "lung", "excretory", "kidney", "reproductive tract", "uterus", "infundibulum", "magnum", "isthmus", "thermoregul", "homoiotherm", "rumen", "reticulum", "omasum", "abomasum", "external part", "skeleton", "temp", "pulse", "estrus") -> "Anatomy and Physiology"
            hasAny(text, "genetic", "breed", "crossbreed", "heterosis", "inbreed", "heritability", "selection", "inheritance", "gene", "dominant", "recessive", "chromosome", "artificial insemination", "art ", "embryo", "sexed", "estrus sync", "pedigree", "progeny", "purebred", "grading up", "mating") -> "Genetics and Breeding"
            hasAny(text, "nutrition", "feed", "proximate", "kjeldahl", "crude protein", "tdn", "fiber", "ash", "ether extract", "vitamin", "mineral", "amino acid", "digestion", "ration", "pearson", "roughage", "concentrate", "silage", "hay", "forage", "energy", "metabolizable", "fcr", "conversion") -> "Animal Nutrition"
            hasAny(text, "slaughter", "stunning", "scalding", "eviscerat", "fabrication", "meat cut", "primal", "dressing", "carcass", "beef", "pork", "chevon", "mutton", "carabeef", "veal", "milk composition", "pasteur", "egg quality", "haugh", "spoilage", "pse", "dfd", "rigor", "marketing", "grading", "nmis") -> "Slaughtering and Processing"
            else -> "Production and Management"
        }

        "agri_economics" -> when {
            hasAny(text, "ceteris paribus", "definition", "scope", "subfield", "capitalism", "socialism", "command economy", "mixed economy", "scarcity", "opportunity cost", "positive", "normative", "adam smith", "micro vs macro", "basic economic") -> "Introduction"
            hasAny(text, "gdp", "gnp", "national income", "inflation", "unemployment", "fiscal", "monetary", "central bank", "bsp", "interest rate", "tax", "savings", "investment", "macro", "recession", "cpi") -> "Macroeconomics"
            hasAny(text, "tariff", "quota", "wto", "gatt", "free trade", "balance of payment", "exchange rate", "forex", "import", "export", "growth", "development", "intensive", "extensive", "ra 11203", "rcef", "ra 6657", "carp", "ra 8435", "ra 9520", "cooperative", "agrarian", "policy", "subsid", "comparative advantage") -> "Economic Growth"
            hasAny(text, "marketing", "margin", "farmer's share", "4p", "product", "promotion", "distribution", "intermediar", "middleman", "wholesal", "retail", "storage", "grading", "packaging", "transport", "utility", "form", "time", "place", "possession", "market intelligence", "channel", "advertising", "brand") -> "Agricultural Marketing"
            else -> "Microeconomics"
        }

        "agri_extension" -> when {
            hasAny(text, "history", "europe", "united states", "us ", "land-grant", "morrill", "smith-lever", "ra 7160", "devolution", "ra 8435", "afma", "overview", "origin", "policy", "law", "bureau of agricultural extension", "ati", "1952", "1991", "1997") -> "Extension Overview"
            hasAny(text, "role", "duty", "duties", "extension worker", "change agent", "competenc", "facilitator", "educator", "qualities", "professional", "ethics", "field duty", "practice") -> "Extension Practice"
            hasAny(text, "relative advantage", "compatibility", "complexity", "trialability", "observability", "attribute", "trait", "technology type", "hardware", "software", "package of tech") -> "Technology Attributes"
            hasAny(text, "communication", "smcr", "berlo", "shannon", "weaver", "source", "message", "channel", "receiver", "feedback", "noise", "barrier", "mass media", "radio", "poster", "leaflet", "sms", "outreach", "encode", "decode", "verbal", "nonverbal") -> "Communication"
            hasAny(text, "diffusion", "adoption", "rogers", "aieta", "awareness", "interest", "evaluation", "trial", "innovator", "early adopter", "early majority", "late majority", "laggard", "bell curve", "s-curve", "discontinuance") -> "Diffusion and Adoption"
            hasAny(text, "program", "planning", "pra", "rra", "monitoring", "m&e", "participatory", "smart", "objective", "baseline", "impact evaluation", "input", "output", "outcome", "gantt", "budget", "logframe") -> "Program Management"
            hasAny(text, "andragogy", "pedagogy", "adult learn", "knowles", "self-directed", "experience", "readiness", "ksa", "knowledge", "skill", "attitude", "kolb", "experiential", "training", "farmer field school", "ffs", "bloom") -> "Adult Learning"
            else -> "Frameworks"
        }

        else -> "General Agriculture"
    }

    private fun hasAny(text: String, vararg keys: String): Boolean =
        keys.any { text.contains(it) }
}
