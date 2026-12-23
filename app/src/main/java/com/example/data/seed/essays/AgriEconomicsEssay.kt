package com.example.data.seed.essays

import com.example.data.model.SubjectEssaySection
import com.example.data.model.SubjectFullEssay

object AgriEconomicsEssay {
    val essay = SubjectFullEssay(
        subjectId = "agri_economics",
        title = "Agricultural Economics & Marketing: Complete Essay Lecture",
        subtitle = "Covers all 5 PRC ALE TOS domains • 16.7% weight • 100 exam items",
        introduction = "Technical excellence in growing rice or raising hogs still fails to lift farmers out of poverty if production costs outweigh revenue or intermediaries capture nearly every peso of retail value. Agricultural Economics and Marketing applies the core logic of scarcity, choice, markets, national policy, and value-chain strategy to food and fiber systems. Across 100 PRC ALE exam items, candidates who grasp the intuition behind curves, elasticities, farm budgets, Philippine agricultural laws, and the 4 Ps can reason cleanly through even unfamiliar scenario questions.",
        sections = listOf(
            SubjectEssaySection(
                number = 1,
                heading = "Introduction, Basic Concepts, and Economic Systems",
                tosLabel = "Introduction (5 items)",
                paragraphs = listOf(
                    "Economics is the social science studying how society allocates scarce resources (land, labor, capital, and entrepreneurship/management) among competing uses to satisfy virtually unlimited human wants. Every decision carries an opportunity cost—the net benefit of the next best alternative sacrificed (for instance, choosing corn over mungbean forfeits whatever net income mungbean would have earned). Microeconomics zooms in on individual farms, households, and single commodity markets, whereas macroeconomics studies economy-wide aggregates such as GDP, inflation, unemployment, and exchange rates.",
                    "Societies answer the three basic economic questions—what to produce, how to produce, and for whom to produce—through distinct economic systems: traditional (custom-based subsistence), command/centralized (state planning), pure market/capitalist (price mechanism guided by Adam Smith's 'invisible hand' in The Wealth of Nations, 1776), and mixed economies like the Philippines, which blend private agribusiness enterprise with public regulation, tariffs, subsidies, and safety nets."
                ),
                examTakeaway = "Know the 4 factors of production (Land→Rent, Labor→Wages, Capital→Interest, Management→Profit), Opportunity Cost, and Adam Smith's invisible hand."
            ),
            SubjectEssaySection(
                number = 2,
                heading = "Microeconomics: Production, Costs, Demand, Supply, and Elasticity",
                tosLabel = "Microeconomics (30 items)",
                paragraphs = listOf(
                    "Production economics revolves around the short-run production function where at least one input (like land) stays fixed while a variable input (like fertilizer) rises. The Law of Diminishing Marginal Returns states that adding extra units of a variable input to fixed land eventually causes extra output (Marginal Physical Product, MPP) to decline. This partitions production into three classic stages: Stage I (irrational—Average Physical Product APP is still rising, so adding input pays off), Stage II (RATIONAL profit zone—starts where APP peaks and equals MPP, ends where MPP hits zero at maximum Total Physical Product TPP!), and Stage III (irrational—MPP turns negative, meaning excessive input actively harms yield!). Golden profit-maximizing rule: keep adding input until Marginal Revenue (MR) equals Marginal Cost (MC), or value of marginal product equals input price.",
                    "Short-run farm costs split into Fixed Costs (independent of output: land rent, depreciation, taxes) and Variable Costs (scale with output: seed, fertilizer, fuel, hired harvest labor). Crucial farm-management equations include Gross Margin = Revenue − Variable Cost, Net Farm Income = Revenue − (Variable + Fixed Cost), Break-Even Price = Total Cost ÷ Total Yield, Break-Even Yield = Total Cost ÷ Selling Price, ROI = (Net Income ÷ Total Cost) × 100, and Benefit-Cost Ratio (BCR) = Gross Revenue ÷ Total Cost (profitable if BCR > 1.0). Straight-line depreciation spreads machinery wear evenly: (Asset Cost − Salvage Value) ÷ Useful Life.",
                    "In markets, remember the Latin phrase ceteris paribus ('all else held constant'). The Law of Demand shows price and quantity demanded move inversely (downward-sloping curve); the Law of Supply shows price and quantity supplied move positively (upward-sloping curve). Distinguish movement ALONG a curve (triggered solely by the good's OWN price) from a SHIFT of the entire curve (triggered by income, tastes, population, prices of substitutes/complements, input costs, weather, or technology). Price Elasticity of Demand (Ed = %ΔQ ÷ %ΔP) guides policy: basic food staples like rice exhibit INELASTIC demand (|Ed| < 1) because buyers lack substitutes, so bumper harvests can paradoxically lower farmer revenues if prices tumble steeply! Luxury/specialty foods display elastic demand (|Ed| > 1). Finally, distinguish the four market structures: pure competition (many price-takers, identical palay), monopolistic competition (differentiated brands), oligopoly (few dominant firms), and monopoly (single seller)."
                ),
                examTakeaway = "Stage II is the ONLY rational production zone (APP peak → MPP = 0). Profit maximizes at MR = MC. Rice is INELASTIC (|Ed| < 1). Own price = movement along curve; non-price factors = shift."
            ),
            SubjectEssaySection(
                number = 3,
                heading = "Macroeconomics, Monetary vs. Fiscal Policy, and Banking",
                tosLabel = "Macroeconomics (15 items)",
                paragraphs = listOf(
                    "Macroeconomics tracks the overall health of the national economy through Gross Domestic Product (GDP—market value of all final goods and services produced inside the country's borders in one year, calculated via Expenditure: C + I + G + [X − M]) versus Gross National Income/Product (GNI/GNP—adding net income earned by Filipino citizens abroad such as OFWs). Persistent rising general price levels define inflation (eroding purchasing power), while falling prices denote deflation. Unemployment appears as frictional (between jobs), structural (skills mismatch), cyclical (recession), and seasonal (common in rainfed agriculture between planting and harvest!).",
                    "Governments stabilize economies using two distinct toolkits. Fiscal policy, directed by Congress and the Department of Finance, adjusts government spending and taxation (expansionary: spend more or cut taxes during slowdowns). Monetary policy, directed by the Bangko Sentral ng Pilipinas (BSP), controls money supply and interest rates through reserve requirements, policy interest rates, and open-market operations. Accessible rural banking, microfinance, and the Agricultural Credit Policy Council (ACPC) channel affordable working capital so farmers avoid predatory informal '5-6' lending."
                ),
                examTakeaway = "Differentiate Fiscal Policy (taxes & gov't spending) vs. Monetary Policy (BSP interest rates & money supply), and GDP (within borders) vs. GNI (by citizens)."
            ),
            SubjectEssaySection(
                number = 4,
                heading = "Economic Growth, Philippine Farm Laws, Trade, and Exchange",
                tosLabel = "Economic Growth (20 items)",
                paragraphs = listOf(
                    "Agricultural growth unfolds via either extensive farming (expanding cultivated land area) or intensive farming (boosting yield per hectare via irrigation, hybrids, mechanization, and science). In the Philippines, major statutory landmarks reshape rural growth. Republic Act 6657 (Comprehensive Agrarian Reform Law / CARL, 1988) redistributed farmland to landless tenants. Republic Act 9520 (Philippine Cooperative Code of 2008) governs farmer cooperatives under the signature democratic rule 'One member, one vote' regardless of capital shares owned. Republic Act 11203 (Rice Tariffication Law, 2019) replaced quantitative import quotas (QR) with tariffs—channeling revenues into the Rice Competitiveness Enhancement Fund (RCEF) for seeds, machinery, credit, and farmer training.",
                    "Internationally, trade rests on David Ricardo's principle of Comparative Advantage: countries gain by exporting goods they produce at lower relative opportunity cost and importing goods where they hold a comparative disadvantage. Under GATT-WTO agreements, nations shifted away from opaque quotas toward transparent tariffs. A tariff is a tax on imports raising domestic price; a quota caps physical import volume. Monitor foreign exchange impacts closely: a weaker Philippine Peso (peso depreciation, e.g., ₱50 → ₱58/$1) makes Philippine agricultural exports (banana, pineapple, coconut oil) cheaper and more competitive abroad, while simultaneously inflating the peso cost of imported Urea fertilizer and wheat!"
                ),
                examTakeaway = "Master RA 11203 (Rice Tariffication + RCEF), RA 9520 ('one member, one vote'), RA 6657 (CARL), Comparative Advantage, and how peso depreciation helps exports while raising import/fertilizer costs."
            ),
            SubjectEssaySection(
                number = 5,
                heading = "Agricultural Marketing: Utilities, Margins, Channels, and the 4 Ps",
                tosLabel = "Agricultural Marketing (30 items)",
                paragraphs = listOf(
                    "Agricultural marketing bridges the gap from farmgate to dinner plate by creating four core utilities (remember F-P-T-P): Form Utility (processing palay into milled rice or fresh milk into cheese), Place Utility (transporting produce from Mindanao farms to Manila markets), Time Utility (storing grains or curing onions until off-season scarcity), and Possession Utility (transferring legal ownership through buying and selling). Core marketing functions encompass exchange (buying/selling), physical (storage, transportation, processing), and facilitating (grading/standardization, packaging, financing, risk-bearing, and market intelligence).",
                    "Two quantitative marketing indicators appear almost every year on the ALE: Marketing Margin (MM) = Retail Price − Farmgate Price, representing the total peso spread covering transport, processing, spoilage, and trader profit; and Farmer's Share = (Farmgate Price ÷ Retail Price) × 100. Highly perishable, heavily processed items (leafy greens, canned goods) naturally display larger margins and lower farmer's shares than raw fresh staples sold locally. Finally, agribusinesses integrate the 4 Ps Marketing Mix: Product (quality, variety, branding, shelf life), Price (cost-plus, competitive, penetration pricing), Place (direct farm-to-consumer vs. intermediaries like barangay traders, viajeros, wholesalers, retailers), and Promotion (advertising, demos, social media, trade fairs)."
                ),
                examTakeaway = "Memorize the 4 Utilities (Form, Place, Time, Possession), Marketing Margin (Retail − Farmgate), Farmer's Share (Farmgate ÷ Retail × 100), and the 4 Ps."
            )
        ),
        conclusion = "Economics turns agricultural science into sustainable farmer livelihoods. Revisit the Computation Lab's Farm Profit, BCR, Break-Even, Depreciation, and Elasticity calculators to reinforce every single formula alongside these essay principles."
    )
}
