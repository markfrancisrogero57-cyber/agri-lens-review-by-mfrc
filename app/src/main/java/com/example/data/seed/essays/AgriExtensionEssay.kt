package com.example.data.seed.essays

import com.example.data.model.SubjectEssaySection
import com.example.data.model.SubjectFullEssay

object AgriExtensionEssay {
    val essay = SubjectFullEssay(
        subjectId = "agri_extension",
        title = "Agricultural Extension & Communication: Complete Essay Lecture",
        subtitle = "Covers all 8 PRC ALE TOS domains • 16.7% weight • 100 exam items",
        introduction = "No hybrid seed, soil amendment, or IPM technology improves food security if it remains locked inside research journals or university thesis shelves. Agricultural Extension and Communication is the vital human bridge translating science into everyday farmer action—guided by its timeless four-word philosophy: 'Helping people help themselves.' Rather than imposing top-down orders, extension empowers rural men, women, and youth through non-formal education, participatory learning, clear communication, and adult-friendly training. This essay weaves together all eight official PRC ALE TOS domains.",
        sections = listOf(
            SubjectEssaySection(
                number = 1,
                heading = "Historical Roots, Philosophy, and Philippine Extension Laws",
                tosLabel = "Extension Overview (9 items)",
                paragraphs = listOf(
                    "The term 'extension' originated in 19th-century England (Cambridge University, 1873) when universities extended knowledge beyond campus walls to working citizens. In the United States, the Morrill Acts established land-grant colleges, the Hatch Act founded agricultural experiment stations, and the Smith-Lever Act of 1914 institutionalized the Cooperative Extension Service. In the Philippines, structured extension traces from Spanish-era model farms (Granjas Modelos) and the American-era Bureau of Agriculture (1902), maturing under the Bureau of Agricultural Extension (BAEx, created by RA 680 in 1952).",
                    "Two modern Philippine statutes define contemporary extension more than any others on the ALE. First, Republic Act 7160—the Local Government Code of 1991—devolved frontline agricultural extension services from the national Department of Agriculture (DA) down to Local Government Units (LGUs), placing Municipal/City Agriculturists and Agricultural Extension Workers (AEWs) directly inside every municipality and barangay. Second, Republic Act 8435 (AFMA of 1997) reaffirmed the Agricultural Training Institute (ATI) as the DA's national apex agency coordinating extension policy, capacity-building, and accreditation of Learning Sites for Agriculture (LSAs)."
                ),
                examTakeaway = "Top 2 laws: RA 7160 (1991 Local Government Code — devolved extension to LGUs) and RA 8435 (AFMA — ATI coordinates training). Core philosophy: 'Helping people help themselves.'"
            ),
            SubjectEssaySection(
                number = 2,
                heading = "Extension Frameworks, Approaches, and Teaching Methods",
                tosLabel = "Frameworks (20 items)",
                paragraphs = listOf(
                    "Extension organizations select approaches tailored to community goals: the General Agricultural Extension approach (broad public advisory), Commodity Specialized approach (focused on one crop like coconut or tobacco), Training and Visit (T&V—rigid scheduled visits to contact farmers), Participatory approach (bottom-up farmer-led problem solving), Project approach (time-bound donor-funded targets), Farming Systems Development (holistic whole-farm analysis), and the Cost-Sharing or Educational Institution approach (university-led outreach).",
                    "Equally critical is matching extension teaching methods to desired K-S-A behavioral changes (Knowledge = head, Skills = hands, Attitudes = heart). Methods split by audience reach into three groups. Individual methods (farm and home visits, office calls, personal SMS/phone consultations) excel at building deep trust and solving complex personal farm issues, though they are costly per farmer reached. Group methods (lectures, method demonstrations, result demonstrations, Farmer Field Schools, field days, study tours) balance interactive learning with broad reach. Always separate the classic pair: a Method Demonstration teaches HOW to perform a practical skill step-by-step (e.g., grafting or calibrating a sprayer), whereas a Result Demonstration proves WHY a practice works by comparing old versus new methods side-by-side over an entire season! Mass methods (radio, TV, print leaflets, posters, Facebook/digital videos) spread rapid awareness cheaply to thousands, though two-way feedback is lowest."
                ),
                examTakeaway = "Method Demo = HOW (skill, minutes/hours); Result Demo = WHY (proof of yield, full season). Match K-S-A: lecture builds Knowledge, demo builds Skills, field trip shapes Attitudes."
            ),
            SubjectEssaySection(
                number = 3,
                heading = "Core Roles and Duties of the Agricultural Extension Worker",
                tosLabel = "Extension Practice (9 items)",
                paragraphs = listOf(
                    "A modern Agricultural Extension Worker (AEW) serves far beyond delivering free fertilizer bags or reciting technical flyers. Key professional roles include educator/trainer (translating research jargon into plain local dialect), facilitator (guiding group consensus rather than dominating discussions), catalyst/motivator (sparking farmer confidence to experiment), communicator/broker (linking farmers to credit, inputs, markets, and researchers), diagnostician (identifying soil, pest, or enterprise bottlenecks in the field), and change agent (championing ethical, sustainable innovations). Effective AEWs embody empathy, cultural humility, technical credibility, active listening, and consistent follow-through."
                ),
                examTakeaway = "A strong change agent acts as a facilitator and educator—NOT a dictator or simple handout distributor."
            ),
            SubjectEssaySection(
                number = 4,
                heading = "Attributes of Agricultural Technologies",
                tosLabel = "Technology Attributes (8 items)",
                paragraphs = listOf(
                    "Why do farmers eagerly adopt some technologies overnight while ignoring others for decades? Everett M. Rogers identified five perceived innovation attributes that explain up to 87% of adoption rate variance: Relative Advantage (is it clearly better or more profitable than what farmers already use?), Compatibility (does it fit existing local beliefs, farming calendars, tastes, and resources?), Complexity (how hard is it to understand and apply?—higher complexity SLOWS adoption!), Trialability (can farmers test it cheaply on a small corner plot before committing the whole farm?), and Observability (can neighbors clearly SEE improved yields or greener plants over the fence?). Designing recommendations that maximize advantage, compatibility, trialability, and observability—while minimizing complexity—dramatically accelerates rural impact."
                ),
                examTakeaway = "Remember the 5 traits: Relative Advantage, Compatibility, Trialability, Observability (increase adoption) vs. Complexity (DECREASES adoption)."
            ),
            SubjectEssaySection(
                number = 5,
                heading = "Communication Elements, Models, and Outreach Strategy",
                tosLabel = "Communication (20 items)",
                paragraphs = listOf(
                    "Communication is the purposeful sharing of ideas, feelings, and skills to achieve common understanding (from the Latin communis, meaning 'common'). David Berlo's classic SMCR Model outlines four essential elements: Source (communicator—shaped by communication skills, attitudes, knowledge, social system, and culture), Message (content, code, and treatment), Channel (sensory/medium pathway—radio, visual aids, SMS, demonstration), and Receiver (farmer audience). Adding Feedback (receiver's response returning to the source) closes the loop into true two-way communication—allowing AEWs to detect confusion, skepticism, or local noise (physical static, language mismatch, distrust, or information overload).",
                    "Targeted outreach combines visual, auditory, and kinesthetic media because people retain roughly 10% of what they read, 20% of what they hear, 30% of what they see, and up to 70–90% of what they discuss and actually DO with their own hands. Always respect local dialect, literacy levels, gender roles, and trusted community opinion leaders when crafting extension messages."
                ),
                examTakeaway = "Know Berlo's SMCR model + Feedback + Noise. Always aim for two-way communication using local language and hands-on visuals."
            ),
            SubjectEssaySection(
                number = 6,
                heading = "Diffusion of Innovations, Adoption Stages, and Adopter Categories",
                tosLabel = "Diffusion and Adoption (12 items)",
                paragraphs = listOf(
                    "Diffusion is the macro-level spread of an innovation through a social system over time, whereas adoption is the individual mental decision to make full use of that innovation. Remember the classic five-step AIETA adoption process: Awareness (first hears of the idea), Interest (seeks practical details), Evaluation (mentally weighs costs, risks, and benefits), Trial (tests on a small plot), and Adoption (continues full-scale use). Modern Rogers' Innovation-Decision Process parallels this as Knowledge → Persuasion → Decision → Implementation → Confirmation.",
                    "Because individuals embrace change at different speeds, Rogers mapped five adopter categories across a normal bell-shaped curve totaling 100%: Innovators (2.5%—venturesome risk-takers linked outside the village), Early Adopters (13.5%—respected local opinion leaders whom neighbors watch closely; KEY target for demonstrations!), Early Majority (34%—deliberate pragmatists who follow once peers succeed), Late Majority (34%—skeptical adopters pressured by necessity or norm), and Laggards (16%—most traditional, resource-constrained, or risk-averse). Notice that Early Adopters + Early Majority are the tipping point that carries an innovation mainstream!"
                ),
                examTakeaway = "Memorize AIETA (Awareness-Interest-Evaluation-Trial-Adoption) and Rogers' exact percentages: 2.5% / 13.5% / 34% / 34% / 16% (sums to 100%). Target Early Adopters first!"
            ),
            SubjectEssaySection(
                number = 7,
                heading = "Participatory Program Planning and Monitoring & Evaluation (M&E)",
                tosLabel = "Program Management (10 items)",
                paragraphs = listOf(
                    "Successful extension programs are never written strictly behind an office desk. Participatory Rural Appraisal (PRA) tools—such as community resource mapping, seasonal calendars, problem trees, and Venn diagrams—involve farmers directly in diagnosing root causes and prioritizing solutions. Clear objectives follow the SMART checklist: Specific, Measurable, Attainable, Realistic/Relevant, and Time-bound (e.g., '80% of barangay irrigated rice farmers adopt AWD within one cropping season').",
                    "Monitoring tracks ongoing routine progress ('are activities happening on schedule and within budget?'), whereas Evaluation assesses broader worth, outcomes, and long-term impact ('did yields, incomes, or skills genuinely improve?'). Logical Frameworks (LogFrame) connect Inputs → Activities → Outputs → Outcomes → Impact, while pre-test vs. post-test comparisons measure immediate learning gains inside training sessions: Gain (%) = [(Post-Test − Pre-Test) ÷ Pre-Test] × 100."
                ),
                examTakeaway = "Remember SMART objectives, Monitoring (ongoing tracking) vs. Evaluation (results/impact), and LogFrame chain (Input→Activity→Output→Outcome→Impact)."
            ),
            SubjectEssaySection(
                number = 8,
                heading = "Adult Learning: Andragogy vs. Pedagogy in Farmer Training",
                tosLabel = "Adult Learning (12 items)",
                paragraphs = listOf(
                    "Popularized by Malcolm Knowles, andragogy (the art and science of helping adults learn) differs fundamentally from pedagogy (child-focused, teacher-directed schooling). Adult farmers are self-directed learners who bring decades of lived field experience as a valuable classroom resource—they despise being lectured to like children! Farmers learn best when training solves immediate real-life problems (problem-centered rather than subject-centered), when motivation comes intrinsically (higher income, healthier family, lower risk), and when instructors honor mutual respect.",
                    "David Kolb's Experiential Learning Cycle captures ideal Farmer Field School (FFS) training: Concrete Experience (observe pests in the real paddy) → Reflective Observation (draw and discuss in small groups) → Abstract Conceptualization (connect counts to ETL/predator balance) → Active Experimentation (decide and test next week's action). Applying andragogy transforms passive listeners into confident, lifelong farm innovators."
                ),
                examTakeaway = "Pedagogy = child-focused/teacher-led; Andragogy = adult-focused/self-directed/experience-rich/problem-centered. Pair with Kolb's 4-step Experiential Learning Cycle."
            )
        ),
        conclusion = "Agricultural Extension & Communication is the human heart of Philippine agriculture—and one of the highest-yielding subjects on the board exam when you connect laws (RA 7160, RA 8435), models (SMCR, AIETA, Rogers), and adult learning principles. Re-read this essay and test yourself with the Extension Bloom's Taxonomy quizzes!"
    )
}
