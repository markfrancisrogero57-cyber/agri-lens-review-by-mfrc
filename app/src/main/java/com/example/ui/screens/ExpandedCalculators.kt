package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui.components.ReadAloudPill
import com.example.ui.theme.LocalAgriColors
import java.util.Locale
import kotlin.math.abs

private fun fmtNum(value: Double, decimals: Int = 2): String =
    String.format(Locale.US, "%.${decimals}f", value)

@Composable
private fun ExpandedNumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    allowNegative: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = { next ->
            val pattern = if (allowNegative) Regex("""^-?\d*\.?\d*$""") else Regex("""^\d*\.?\d*$""")
            if (next.isEmpty() || next.matches(pattern)) onValueChange(next)
        },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (allowNegative) KeyboardType.Text else KeyboardType.Decimal
        ),
        modifier = modifier
    )
}

@Composable
private fun ExpandedResultBox(
    headline: String,
    lines: List<String>,
    onReadResult: (String) -> Unit,
    isWarning: Boolean = false
) {
    val extra = LocalAgriColors.current
    val bg = if (isWarning) extra.goldContainer else extra.successContainer
    val fg = if (isWarning) extra.onGoldContainer else extra.onSuccessContainer
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = bg,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = headline,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = fg
            )
            lines.forEach { line ->
                Text(
                    text = line,
                    style = MaterialTheme.typography.bodySmall,
                    color = fg
                )
            }
            Spacer(Modifier.height(4.dp))
            ReadAloudPill(
                isSpeaking = false,
                label = "Read Result",
                onClick = { onReadResult("$headline. ${lines.joinToString(". ")}") }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExpandedSoilScienceCalculator(onReadResult: (String) -> Unit) {
    var mode by remember { mutableIntStateOf(0) } // 0 = N-P-K Blend, 1 = Single Grade & Physical

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = mode == 0,
            onClick = { mode = 0 },
            label = { Text("N-P-K Blend (Bags)") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("soil_calc_mode_npk")
        )
        FilterChip(
            selected = mode == 1,
            onClick = { mode = 1 },
            label = { Text("Single Grade / Db / %MC") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("soil_calc_mode_phys")
        )
    }

    if (mode == 0) {
        var areaHa by remember { mutableStateOf("1.0") }
        var recN by remember { mutableStateOf("90") }
        var recP by remember { mutableStateOf("60") }
        var recK by remember { mutableStateOf("30") }
        var useComplete by remember { mutableStateOf(true) }

        val area = (areaHa.toDoubleOrNull() ?: 1.0).coerceAtLeast(0.0)
        val nNeed = (recN.toDoubleOrNull() ?: 0.0) * area
        val pNeed = (recP.toDoubleOrNull() ?: 0.0) * area
        val kNeed = (recK.toDoubleOrNull() ?: 0.0) * area

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = useComplete,
                onClick = { useComplete = true },
                label = { Text("14-14-14 + 16-20-0 + 46-0-0") },
                modifier = Modifier.heightIn(min = 48.dp)
            )
            FilterChip(
                selected = !useComplete,
                onClick = { useComplete = false },
                label = { Text("Straight: 46-0-0 + 16-20-0 + 0-0-60") },
                modifier = Modifier.heightIn(min = 48.dp)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Area (ha)", areaHa, { areaHa = it }, Modifier.weight(1f))
            ExpandedNumberField("Rec. N (kg/ha)", recN, { recN = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Rec. P₂O₅ (kg/ha)", recP, { recP = it }, Modifier.weight(1f))
            ExpandedNumberField("Rec. K₂O (kg/ha)", recK, { recK = it }, Modifier.weight(1f))
        }

        val lines = mutableListOf<String>()
        val headline: String
        if (useComplete) {
            val completeKg = (kNeed / 0.14).coerceAtLeast(0.0)
            val nFromComp = completeKg * 0.14
            val pFromComp = completeKg * 0.14
            val remP = (pNeed - pFromComp).coerceAtLeast(0.0)
            val ammophosKg = remP / 0.20
            val nFromAmmo = ammophosKg * 0.16
            val remN = (nNeed - nFromComp - nFromAmmo).coerceAtLeast(0.0)
            val ureaKg = remN / 0.46

            headline = "Total: ${fmtNum(completeKg + ammophosKg + ureaKg, 1)} kg (${fmtNum((completeKg + ammophosKg + ureaKg) / 50.0, 2)} bags)"
            lines += "Total nutrient need for ${fmtNum(area, 2)} ha: ${fmtNum(nNeed, 1)}-${fmtNum(pNeed, 1)}-${fmtNum(kNeed, 1)} kg (N-P₂O₅-K₂O)"
            lines += "• Complete (14-14-14): ${fmtNum(completeKg, 1)} kg (${fmtNum(completeKg / 50.0, 2)} bags) — covers all K₂O"
            lines += "• Ammophos (16-20-0): ${fmtNum(ammophosKg, 1)} kg (${fmtNum(ammophosKg / 50.0, 2)} bags) — covers remaining P₂O₅"
            lines += "• Urea (46-0-0): ${fmtNum(ureaKg, 1)} kg (${fmtNum(ureaKg / 50.0, 2)} bags) — tops up remaining N"
            if (pFromComp > pNeed + 0.01) {
                lines += "Note: 14-14-14 already supplied ${fmtNum(pFromComp, 1)} kg P₂O₅ (above target ${fmtNum(pNeed, 1)} kg)."
            }
        } else {
            val ammophosKg = pNeed / 0.20
            val nFromAmmo = ammophosKg * 0.16
            val remN = (nNeed - nFromAmmo).coerceAtLeast(0.0)
            val ureaKg = remN / 0.46
            val mopKg = kNeed / 0.60

            headline = "Total: ${fmtNum(ammophosKg + ureaKg + mopKg, 1)} kg (${fmtNum((ammophosKg + ureaKg + mopKg) / 50.0, 2)} bags)"
            lines += "Total nutrient need for ${fmtNum(area, 2)} ha: ${fmtNum(nNeed, 1)}-${fmtNum(pNeed, 1)}-${fmtNum(kNeed, 1)} kg (N-P₂O₅-K₂O)"
            lines += "• Ammophos (16-20-0): ${fmtNum(ammophosKg, 1)} kg (${fmtNum(ammophosKg / 50.0, 2)} bags) — basal P₂O₅"
            lines += "• Urea (46-0-0): ${fmtNum(ureaKg, 1)} kg (${fmtNum(ureaKg / 50.0, 2)} bags) — remaining N"
            lines += "• MOP (0-0-60): ${fmtNum(mopKg, 1)} kg (${fmtNum(mopKg / 50.0, 2)} bags) — all K₂O"
        }

        ExpandedResultBox(headline = headline, lines = lines, onReadResult = onReadResult)
    } else {
        var nutrientKg by remember { mutableStateOf("90") }
        var gradePct by remember { mutableStateOf("46") }
        var bulkDensity by remember { mutableStateOf("1.33") }
        var freshWt by remember { mutableStateOf("120") }
        var dryWt by remember { mutableStateOf("100") }

        val presets = listOf("Urea (46%)" to "46", "Ammosul (21%)" to "21", "Complete (14%)" to "14", "Ammophos P (20%)" to "20", "MOP K (60%)" to "60")
        val fertKg = if ((gradePct.toDoubleOrNull() ?: 0.0) > 0.0) {
            (nutrientKg.toDoubleOrNull() ?: 0.0) / ((gradePct.toDoubleOrNull() ?: 1.0) / 100.0)
        } else 0.0
        val porosity = (1.0 - ((bulkDensity.toDoubleOrNull() ?: 0.0) / 2.65)) * 100.0
        val mc = if ((dryWt.toDoubleOrNull() ?: 0.0) > 0.0) {
            (((freshWt.toDoubleOrNull() ?: 0.0) - (dryWt.toDoubleOrNull() ?: 0.0)) / (dryWt.toDoubleOrNull() ?: 1.0)) * 100.0
        } else 0.0

        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            presets.forEach { (label, pct) ->
                FilterChip(
                    selected = gradePct == pct,
                    onClick = { gradePct = pct },
                    label = { Text(label) },
                    modifier = Modifier.heightIn(min = 48.dp)
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Nutrient Needed (kg)", nutrientKg, { nutrientKg = it }, Modifier.weight(1f))
            ExpandedNumberField("Grade (%)", gradePct, { gradePct = it }, Modifier.weight(1f))
        }
        ExpandedNumberField("Bulk Density Db (g/cm³)", bulkDensity, { bulkDensity = it }, Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Fresh Soil (g)", freshWt, { freshWt = it }, Modifier.weight(1f))
            ExpandedNumberField("Oven-Dry Soil (g)", dryWt, { dryWt = it }, Modifier.weight(1f))
        }
        ExpandedResultBox(
            headline = "${fmtNum(fertKg)} kg (${fmtNum(fertKg / 50.0)} bags of 50 kg)",
            lines = listOf(
                "Porosity (Dp = 2.65 g/cm³): ${fmtNum(porosity.coerceIn(0.0, 100.0), 1)}% pore space",
                "Gravimetric Moisture (%MC): ${fmtNum(mc, 1)}% (divided by oven-dry weight)"
            ),
            onReadResult = onReadResult
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExpandedCropProtectionCalculator(onReadResult: (String) -> Unit) {
    var mode by remember { mutableIntStateOf(0) } // 0 = Dilution, 1 = Sprayer Calibration

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = mode == 0,
            onClick = { mode = 0 },
            label = { Text("Dilution (C₁V₁=C₂V₂) & %Inc") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("cp_calc_mode_dilution")
        )
        FilterChip(
            selected = mode == 1,
            onClick = { mode = 1 },
            label = { Text("Sprayer Calibration") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("cp_calc_mode_cal")
        )
    }

    if (mode == 0) {
        var c1 by remember { mutableStateOf("10") }
        var c2 by remember { mutableStateOf("0.1") }
        var tankL by remember { mutableStateOf("16") }
        var infected by remember { mutableStateOf("18") }
        var sampled by remember { mutableStateOf("100") }

        val tankMl = (tankL.toDoubleOrNull() ?: 0.0) * 1000.0
        val productMl = if ((c1.toDoubleOrNull() ?: 0.0) > 0.0) {
            ((c2.toDoubleOrNull() ?: 0.0) * tankMl) / (c1.toDoubleOrNull() ?: 1.0)
        } else 0.0
        val incidence = if ((sampled.toDoubleOrNull() ?: 0.0) > 0.0) {
            ((infected.toDoubleOrNull() ?: 0.0) / (sampled.toDoubleOrNull() ?: 1.0)) * 100.0
        } else 0.0

        Text("1) Spray Dilution (C₁ × V₁ = C₂ × V₂)", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Product C₁ (%)", c1, { c1 = it }, Modifier.weight(1f))
            ExpandedNumberField("Target C₂ (%)", c2, { c2 = it }, Modifier.weight(1f))
            ExpandedNumberField("Tank (L)", tankL, { tankL = it }, Modifier.weight(1f))
        }
        Text("2) Disease / Pest Incidence", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Infected Plants", infected, { infected = it }, Modifier.weight(1f))
            ExpandedNumberField("Total Sampled", sampled, { sampled = it }, Modifier.weight(1f))
        }
        ExpandedResultBox(
            headline = "Measure ${fmtNum(productMl, 1)} mL  •  Incidence: ${fmtNum(incidence, 1)}%",
            lines = listOf(
                "For ${fmtNum(tankL.toDoubleOrNull() ?: 0.0, 1)} L tank: mix ${fmtNum(productMl, 1)} mL of ${fmtNum(c1.toDoubleOrNull() ?: 0.0, 2)}% product.",
                "Always check FPA color band & Pre-Harvest Interval (PHI) before spraying."
            ),
            onReadResult = onReadResult
        )
    } else {
        var testVolL by remember { mutableStateOf("2.5") }
        var swathM by remember { mutableStateOf("2.0") }
        var distM by remember { mutableStateOf("50") }
        var tankL by remember { mutableStateOf("16") }
        var recRatePerHa by remember { mutableStateOf("500") } // mL or g per ha
        var areaHa by remember { mutableStateOf("1.0") }

        val testAreaM2 = (swathM.toDoubleOrNull() ?: 0.0) * (distM.toDoubleOrNull() ?: 0.0)
        val sprayVolLHa = if (testAreaM2 > 0.0) ((testVolL.toDoubleOrNull() ?: 0.0) / testAreaM2) * 10000.0 else 0.0
        val tankCap = (tankL.toDoubleOrNull() ?: 0.0)
        val tanksPerHa = if (tankCap > 0.0) sprayVolLHa / tankCap else 0.0
        val productPerTank = if (tanksPerHa > 0.0) (recRatePerHa.toDoubleOrNull() ?: 0.0) / tanksPerHa else 0.0
        val totalProduct = (recRatePerHa.toDoubleOrNull() ?: 0.0) * (areaHa.toDoubleOrNull() ?: 1.0)
        val totalTanks = tanksPerHa * (areaHa.toDoubleOrNull() ?: 1.0)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Water Used (L)", testVolL, { testVolL = it }, Modifier.weight(1f))
            ExpandedNumberField("Swath (m)", swathM, { swathM = it }, Modifier.weight(1f))
            ExpandedNumberField("Walk Dist (m)", distM, { distM = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Tank Size (L)", tankL, { tankL = it }, Modifier.weight(1f))
            ExpandedNumberField("Rate (mL or g/ha)", recRatePerHa, { recRatePerHa = it }, Modifier.weight(1f))
            ExpandedNumberField("Area (ha)", areaHa, { areaHa = it }, Modifier.weight(1f))
        }
        ExpandedResultBox(
            headline = "Output: ${fmtNum(sprayVolLHa, 1)} L/ha  •  ${fmtNum(tanksPerHa, 1)} tanks/ha",
            lines = listOf(
                "Test area = ${fmtNum(testAreaM2, 0)} m² (${fmtNum(swathM.toDoubleOrNull() ?: 0.0, 1)} m × ${fmtNum(distM.toDoubleOrNull() ?: 0.0, 0)} m)",
                "Product per ${fmtNum(tankCap, 0)} L tank: ${fmtNum(productPerTank, 1)} mL (or g)",
                "For ${fmtNum(areaHa.toDoubleOrNull() ?: 1.0, 2)} ha total: ${fmtNum(totalTanks, 1)} tanks & ${fmtNum(totalProduct, 1)} mL (or g) product"
            ),
            onReadResult = onReadResult
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExpandedAnimalScienceCalculator(onReadResult: (String) -> Unit) {
    var mode by remember { mutableIntStateOf(0) } // 0 = Pearson Square, 1 = FCR / ADG / Dressing / CP

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = mode == 0,
            onClick = { mode = 0 },
            label = { Text("Feed Formulation (Pearson Square)") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("as_calc_mode_pearson")
        )
        FilterChip(
            selected = mode == 1,
            onClick = { mode = 1 },
            label = { Text("FCR / ADG / Dressing / CP") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("as_calc_mode_fcr")
        )
    }

    if (mode == 0) {
        var energyCp by remember { mutableStateOf("8.5") }   // e.g., yellow corn
        var proteinCp by remember { mutableStateOf("44.0") } // e.g., soybean meal
        var targetCp by remember { mutableStateOf("16.0") }  // e.g., hog grower
        var batchKg by remember { mutableStateOf("100") }

        val eVal = energyCp.toDoubleOrNull() ?: 0.0
        val pVal = proteinCp.toDoubleOrNull() ?: 0.0
        val tVal = targetCp.toDoubleOrNull() ?: 0.0
        val batch = batchKg.toDoubleOrNull() ?: 0.0

        val low = minOf(eVal, pVal)
        val high = maxOf(eVal, pVal)
        val valid = tVal > low && tVal < high && high > low

        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FilterChip(selected = false, onClick = { energyCp = "8.5"; proteinCp = "44.0"; targetCp = "18.0" }, label = { Text("Swine Starter 18%") }, modifier = Modifier.heightIn(min = 48.dp))
            FilterChip(selected = false, onClick = { energyCp = "8.5"; proteinCp = "44.0"; targetCp = "16.0" }, label = { Text("Hog Grower 16%") }, modifier = Modifier.heightIn(min = 48.dp))
            FilterChip(selected = false, onClick = { energyCp = "8.5"; proteinCp = "44.0"; targetCp = "20.0" }, label = { Text("Broiler Finisher 20%") }, modifier = Modifier.heightIn(min = 48.dp))
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Energy CP% (Corn)", energyCp, { energyCp = it }, Modifier.weight(1f))
            ExpandedNumberField("Protein CP% (SBM)", proteinCp, { proteinCp = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Target CP%", targetCp, { targetCp = it }, Modifier.weight(1f))
            ExpandedNumberField("Total Batch (kg)", batchKg, { batchKg = it }, Modifier.weight(1f))
        }

        if (valid) {
            val partsEnergy = abs(pVal - tVal)
            val partsProtein = abs(tVal - eVal)
            val totalParts = partsEnergy + partsProtein
            val pctEnergy = (partsEnergy / totalParts) * 100.0
            val pctProtein = (partsProtein / totalParts) * 100.0
            val kgEnergy = (pctEnergy / 100.0) * batch
            val kgProtein = (pctProtein / 100.0) * batch
            val checkCp = (kgEnergy * eVal + kgProtein * pVal) / batch.coerceAtLeast(1.0)

            ExpandedResultBox(
                headline = "${fmtNum(pctEnergy, 1)}% Energy  +  ${fmtNum(pctProtein, 1)}% Protein",
                lines = listOf(
                    "Parts: ${fmtNum(partsEnergy, 2)} parts Energy + ${fmtNum(partsProtein, 2)} parts Protein = ${fmtNum(totalParts, 2)} total parts",
                    "Mix for ${fmtNum(batch, 0)} kg: ${fmtNum(kgEnergy, 2)} kg Energy feed + ${fmtNum(kgProtein, 2)} kg Protein meal",
                    "Verification check: (${fmtNum(kgEnergy, 1)}×${fmtNum(eVal, 1)}% + ${fmtNum(kgProtein, 1)}×${fmtNum(pVal, 1)}%) ÷ ${fmtNum(batch, 0)} = ${fmtNum(checkCp, 2)}% CP"
                ),
                onReadResult = onReadResult
            )
        } else {
            ExpandedResultBox(
                headline = "Target CP% must sit between the two feeds",
                lines = listOf("Enter a target CP% strictly between ${fmtNum(low, 1)}% and ${fmtNum(high, 1)}% so the Pearson Square can balance."),
                onReadResult = onReadResult,
                isWarning = true
            )
        }
    } else {
        var feedKg by remember { mutableStateOf("270") }
        var initWt by remember { mutableStateOf("10") }
        var finalWt by remember { mutableStateOf("100") }
        var days by remember { mutableStateOf("120") }
        var carcassWt by remember { mutableStateOf("72") }
        var pctN by remember { mutableStateOf("7.0") }

        val gain = (finalWt.toDoubleOrNull() ?: 0.0) - (initWt.toDoubleOrNull() ?: 0.0)
        val fcr = if (gain > 0.0) (feedKg.toDoubleOrNull() ?: 0.0) / gain else 0.0
        val adg = if ((days.toDoubleOrNull() ?: 0.0) > 0.0 && gain > 0.0) gain / (days.toDoubleOrNull() ?: 1.0) else 0.0
        val dressing = if ((finalWt.toDoubleOrNull() ?: 0.0) > 0.0) ((carcassWt.toDoubleOrNull() ?: 0.0) / (finalWt.toDoubleOrNull() ?: 1.0)) * 100.0 else 0.0
        val cp = (pctN.toDoubleOrNull() ?: 0.0) * 6.25

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Feed Eaten (kg)", feedKg, { feedKg = it }, Modifier.weight(1f))
            ExpandedNumberField("Days Fed", days, { days = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Initial Wt (kg)", initWt, { initWt = it }, Modifier.weight(1f))
            ExpandedNumberField("Final Wt (kg)", finalWt, { finalWt = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Carcass Wt (kg)", carcassWt, { carcassWt = it }, Modifier.weight(1f))
            ExpandedNumberField("Feed % Nitrogen", pctN, { pctN = it }, Modifier.weight(1f))
        }
        ExpandedResultBox(
            headline = "FCR: ${fmtNum(fcr)}  •  ADG: ${fmtNum(adg)} kg/d",
            lines = listOf(
                "Dressing %: ${fmtNum(dressing, 1)}%  •  Crude Protein (%N × 6.25): ${fmtNum(cp, 2)}%"
            ),
            onReadResult = onReadResult
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExpandedAgriEconomicsCalculator(onReadResult: (String) -> Unit) {
    var mode by remember { mutableIntStateOf(0) } // 0 = Profit/Margin/BCR, 1 = Depreciation & Elasticity

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = mode == 0,
            onClick = { mode = 0 },
            label = { Text("Farm Profit, BCR & Margin") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("ae_calc_mode_profit")
        )
        FilterChip(
            selected = mode == 1,
            onClick = { mode = 1 },
            label = { Text("Depreciation & Elasticity") },
            modifier = Modifier.heightIn(min = 48.dp).testTag("ae_calc_mode_dep")
        )
    }

    if (mode == 0) {
        var farmgate by remember { mutableStateOf("20") }
        var retail by remember { mutableStateOf("50") }
        var revenue by remember { mutableStateOf("120000") }
        var varCost by remember { mutableStateOf("55000") }
        var fixedCost by remember { mutableStateOf("25000") }
        var yieldKg by remember { mutableStateOf("4000") }
        var sellingPrice by remember { mutableStateOf("30") }

        val fg = farmgate.toDoubleOrNull() ?: 0.0
        val rt = retail.toDoubleOrNull() ?: 0.0
        val margin = rt - fg
        val farmerShare = if (rt > 0.0) (fg / rt) * 100.0 else 0.0
        val rev = revenue.toDoubleOrNull() ?: 0.0
        val vc = varCost.toDoubleOrNull() ?: 0.0
        val fc = fixedCost.toDoubleOrNull() ?: 0.0
        val tc = vc + fc
        val grossMargin = rev - vc
        val net = rev - tc
        val roi = if (tc > 0.0) (net / tc) * 100.0 else 0.0
        val bcr = if (tc > 0.0) rev / tc else 0.0
        val bep = if ((yieldKg.toDoubleOrNull() ?: 0.0) > 0.0) tc / (yieldKg.toDoubleOrNull() ?: 1.0) else 0.0
        val bey = if ((sellingPrice.toDoubleOrNull() ?: 0.0) > 0.0) tc / (sellingPrice.toDoubleOrNull() ?: 1.0) else 0.0

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Farmgate (₱/kg)", farmgate, { farmgate = it }, Modifier.weight(1f))
            ExpandedNumberField("Retail (₱/kg)", retail, { retail = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Revenue (₱)", revenue, { revenue = it }, Modifier.weight(1f))
            ExpandedNumberField("Price (₱/kg)", sellingPrice, { sellingPrice = it }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Variable Cost (₱)", varCost, { varCost = it }, Modifier.weight(1f))
            ExpandedNumberField("Fixed Cost (₱)", fixedCost, { fixedCost = it }, Modifier.weight(1f))
        }
        ExpandedNumberField("Total Yield (kg)", yieldKg, { yieldKg = it }, Modifier.fillMaxWidth())

        ExpandedResultBox(
            headline = "Net: ₱${fmtNum(net, 0)}  •  ROI: ${fmtNum(roi, 1)}%  •  BCR: ${fmtNum(bcr, 2)}",
            lines = listOf(
                "Total Cost = ₱${fmtNum(tc, 0)}  •  Gross Margin (Rev − VC) = ₱${fmtNum(grossMargin, 0)}",
                "Break-Even Price: ₱${fmtNum(bep)}/kg  •  Break-Even Yield: ${fmtNum(bey, 0)} kg",
                "Marketing Margin: ₱${fmtNum(margin)}/kg  •  Farmer's Share: ${fmtNum(farmerShare, 1)}%"
            ),
            onReadResult = onReadResult
        )
    } else {
        var assetCost by remember { mutableStateOf("180000") }
        var salvageVal by remember { mutableStateOf("30000") }
        var lifeYears by remember { mutableStateOf("10") }
        var pctDq by remember { mutableStateOf("-4") }
        var pctDp by remember { mutableStateOf("10") }

        val cost = assetCost.toDoubleOrNull() ?: 0.0
        val salvage = salvageVal.toDoubleOrNull() ?: 0.0
        val life = (lifeYears.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
        val annualDep = if (life > 0.0) (cost - salvage) / life else 0.0

        val dq = pctDq.toDoubleOrNull() ?: 0.0
        val dp = pctDp.toDoubleOrNull() ?: 0.0
        val ed = if (abs(dp) > 0.0) dq / dp else 0.0
        val edAbs = abs(ed)
        val edLabel = when {
            edAbs > 1.0 -> "Elastic (luxury / many substitutes)"
            abs(edAbs - 1.0) < 0.001 -> "Unit Elastic"
            else -> "Inelastic (staple food like rice)"
        }

        Text("1) Straight-Line Depreciation (Machinery/Buildings)", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("Asset Cost (₱)", assetCost, { assetCost = it }, Modifier.weight(1f))
            ExpandedNumberField("Salvage (₱)", salvageVal, { salvageVal = it }, Modifier.weight(1f))
            ExpandedNumberField("Life (yrs)", lifeYears, { lifeYears = it }, Modifier.weight(1f))
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
        Text("2) Price Elasticity of Demand (Ed = %ΔQ ÷ %ΔP)", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ExpandedNumberField("% Δ Quantity", pctDq, { pctDq = it }, Modifier.weight(1f), allowNegative = true)
            ExpandedNumberField("% Δ Price", pctDp, { pctDp = it }, Modifier.weight(1f), allowNegative = true)
        }
        ExpandedResultBox(
            headline = "Dep: ₱${fmtNum(annualDep, 0)}/yr  •  |Ed| = ${fmtNum(edAbs, 2)}",
            lines = listOf(
                "Straight-Line = (Cost − Salvage) ÷ Useful Life = ₱${fmtNum(annualDep / 12.0, 0)}/month",
                "Demand Classification: $edLabel (raw Ed = ${fmtNum(ed, 2)})"
            ),
            onReadResult = onReadResult
        )
    }
}
