package com.example.data.seed

import com.example.data.model.ExamTipTrick

object ExamTipsData {

    val examDayChecklist: List<String> = listOf(
        "Printed PRC Notice of Admission (NOA)",
        "Valid Government-issued ID",
        "2–3 Mongol #2 (or approved) pencils + sharpener & soft eraser",
        "Clear / transparent envelope or plastic pouch",
        "Black ballpen for signature & attendance sheets",
        "Simple wristwatch (no smartwatch / phone inside room)",
        "Water bottle & light brain-boosting snack (nuts, banana, candy)",
        "Light jacket or sweater (testing rooms can get cold)",
        "Checked testing venue route & alarm set for early arrival",
        "At least 7–8 hours of calm sleep the night before"
    )

    val tipsAndTricks: List<ExamTipTrick> = listOf(
        // === ANSWERING TRICKS ===
        ExamTipTrick(
            "tt_1", "Answering Tricks",
            "Spot Trap Words: EXCEPT, NOT, LEAST, FALSE",
            "Circle or mentally shout negative words in the question stem before reading the choices. Thousands of board takers miss easy questions purely because they picked a true statement when the question asked for the exception.",
            "Example: 'All are C4 crops EXCEPT...' → Immediately look for the C3 plant (like Rice).",
            true
        ),
        ExamTipTrick(
            "tt_2", "Answering Tricks",
            "Predict the Answer Before Looking at Choices",
            "Cover or ignore options A–D while reading the question. Say your own answer first, then match it to the closest option. This shields you from clever distractors designed to confuse hesitant readers.",
            "Memory anchor: recall '3-3-3 = 114 days' first, then spot 114 in the choices."
        ),
        ExamTipTrick(
            "tt_3", "Answering Tricks",
            "Process of Elimination (POE)",
            "Cross out the two obviously wrong choices first. Turning a 4-choice question (25% odds) into a 2-choice question doubles your accuracy to 50% and cuts mental overload.",
            "Eliminate mismatched kingdoms/groups first (e.g., spiders have 8 legs, never insects!).",
            true
        ),
        ExamTipTrick(
            "tt_4", "Answering Tricks",
            "Sanity-Check Every Computation",
            "Before shading any number, estimate whether the answer makes biological or economic sense. Catching a misplaced decimal point or inverted fraction easily saves 10+ points across Soil, Animal, and Econ!",
            "Shortcuts: Urea (46%) weight is slightly MORE than 2× N needed. Lower FCR = better. Porosity of loam ≈ 50%.",
            true
        ),
        ExamTipTrick(
            "tt_5", "Answering Tricks",
            "Watch Out for Extreme Qualifiers",
            "Statements containing 'ALWAYS', 'NEVER', 'ONLY', or 'ALL' are often false in agriculture because biological systems have exceptions. More balanced terms like 'USUALLY', 'MOST', 'GENERALLY', or 'MAY' are frequently accurate.",
            "Check twice if a choice claims a single pesticide 'always' works on every crop stage."
        ),
        ExamTipTrick(
            "tt_6", "Answering Tricks",
            "Trust Your First Instinct (Unless You Catch a Real Error)",
            "Research shows that changing answers out of anxiety usually turns right answers wrong. Only switch your answer when you spot a misread trap word, a fresh calculation mistake, or a definite memory breakthrough.",
            "Rule: Calm certainty beats panic second-guessing."
        ),
        ExamTipTrick(
            "tt_7", "Answering Tricks",
            "Decode Latin & Greek Root Words",
            "Even if you forget a term, break it into roots! This unlocks dozens of unfamiliar Crop Science, Pathology, Entomology, and Soil terms.",
            "HYPO = below (Hypogeal) • EPI = above (Epigeal) • CHLORO = green • NECRO = dead • PHYTO = plant • XERO = dry."
        ),
        ExamTipTrick(
            "tt_8", "Answering Tricks",
            "Spot 'All of the Above' Clues",
            "If you are 100% sure TWO choices are correct and 'All of the above' is listed, then 'All of the above' is almost certainly the right answer—even if you are unsure about the third choice.",
            "Conversely, if even ONE choice is clearly false, eliminate 'All of the above' immediately."
        ),

        // === TIME & SHADING ===
        ExamTipTrick(
            "tt_9", "Time & Shading",
            "Use the Two-Pass Method",
            "Pass 1: Breeze through every item you know right away and shade carefully, skipping long computations or tough items (mark lightly on your questionnaire to return). Pass 2: Spend your remaining energy solving flagged items without panic.",
            "Never spend 5 minutes stuck on item #14 while easy points wait at #85–100!",
            true
        ),
        ExamTipTrick(
            "tt_10", "Time & Shading",
            "Check Alignment Every 10 Questions",
            "Every time you reach #10, #20, #30... confirm that the row number on your answer sheet matches the item number in your test booklet. This prevents the dreaded 'shifted answer sheet' disaster.",
            "Shade in clean, dark strokes—avoid heavy scrubbing that tears or smudges the paper.",
            true
        ),
        ExamTipTrick(
            "tt_11", "Time & Shading",
            "Never Leave Any Item Blank",
            "There is NO negative marking (right-minus-wrong) in the PRC Agriculturist Licensure Examination. A blank item guarantees 0 points; an educated guess gives you at least a 25%–50% chance!",
            "Use the last 5 minutes to ensure all 100 circles are neatly shaded."
        ),

        // === BEFORE EXAM ===
        ExamTipTrick(
            "tt_12", "Before Exam",
            "Rotate Equally Across All 6 Subjects",
            "Under the official PRC ALE TOS, every subject carries EQUAL weight (16.67% / 100 items each). Do not neglect your weakest subject—remember you must earn a 75% general average with NO subject below 50%.",
            "Weakest-subject focus protects you from the 50% disqualifying floor rule!",
            true
        ),
        ExamTipTrick(
            "tt_13", "Before Exam",
            "Do Active Recall, Not Passive Rereading",
            "Closing your notes to quiz yourself or explain a concept aloud builds much stronger memory than highlighting pages five times. Practice daily with Agri Lens quizzes, flashcards, and Audio Mode during commutes.",
            "Try: 1 lesson + 10 Easy/Moderate/Hard questions + 1 formula calculation every day."
        ),
        ExamTipTrick(
            "tt_14", "Before Exam",
            "Lock In High-Yield Numbers on Flashcards",
            "Dedicate a quick morning review strictly to repeat ALE numbers: seed tags, ideal soil %, gestation/incubation days, FPA color bands, Rogers' curve %, and Republic Acts.",
            "Reviewing numbers for just 10 minutes each morning makes them automatic on exam day."
        ),
        ExamTipTrick(
            "tt_15", "Before Exam",
            "Stop Heavy Cramming the Night Before",
            "Pulling an all-nighter hurts working memory, reading speed, and computation accuracy far more than gaining 1–2 random facts. Do a calm light scan of mnemonics & Bible verses, pack your bag, and sleep early.",
            "A rested brain beats a tired brain every single time."
        ),

        // === EXAM MORNING ===
        ExamTipTrick(
            "tt_16", "Exam Morning",
            "Arrive at Least 60 Minutes Early",
            "Give yourself plenty of buffer for traffic, room lookup, temperature checks, and seating. Calmly settling into your desk prevents adrenaline spikes before the booklet is even distributed.",
            "Visit or map out the testing center route a day or two ahead if unfamiliar."
        ),
        ExamTipTrick(
            "tt_17", "Exam Morning",
            "Eat a Steady, Familiar Breakfast",
            "Choose slow-release energy like eggs, rice/oats, and banana rather than overly spicy, oily, or unfamiliar street food. Sip water steadily so you stay alert without frequent restroom breaks.",
            "Avoid excess caffeine if coffee usually makes your hands shake or heart race."
        ),
        ExamTipTrick(
            "tt_18", "Exam Morning",
            "Step Away from Pre-Exam Panic Talks",
            "Right outside the room, some examinees love debating obscure topics loudly. Politely smile, keep your focus quiet, say a short prayer, and stay centered in what YOU prepared.",
            "Protect your peace in the final 30 minutes before entering."
        ),

        // === MINDSET ===
        ExamTipTrick(
            "tt_19", "Mindset",
            "Reset Between Exam Subjects with 4-4-4 Breathing",
            "After finishing one tough subject, do not obsess over items you already passed. Take 3 slow box breaths (inhale 4s, hold 4s, exhale 4s), stretch your shoulders, sip water, and treat the next subject as a fresh start.",
            "Many passers felt shaky on 1 subject and aced the next 5 to soar past 75%!"
        ),
        ExamTipTrick(
            "tt_20", "Mindset",
            "Celebrate Progress & Remember Your 'Why'",
            "You are not memorizing facts just for a number on paper—you are training to become a Registered Agriculturist who uplifts farmers and helps feed our nation. Believe in the seeds of effort you planted.",
            "You've got this, Future Registered Agriculturist!"
        )
    )
}
