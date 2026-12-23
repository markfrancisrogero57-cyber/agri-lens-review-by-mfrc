package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalAgriColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class DiagramMetadata(
    val id: String,
    val title: String,
    val summary: String,
    val accessibilityDescription: String,
    val steps: List<String>
)

val allDiagrams = listOf(
    DiagramMetadata(
        id = "plant_cycle",
        title = "Photosynthesis & Growth Cycle",
        summary = "Animated energy flow inside the crop leaf: sunlight, CO₂, and water produce glucose and oxygen.",
        accessibilityDescription = "Animated diagram showing a sun sending golden light rays to a green leaf, blue water drops rising from soil roots, gray CO2 entering, and oxygen bubbles rising out.",
        steps = listOf("Sun emits light energy", "Roots absorb H₂O", "Leaf fixes CO₂", "Releases O₂ + Glucose")
    ),
    DiagramMetadata(
        id = "soil_profile",
        title = "Soil Formation & Master Horizons",
        summary = "Weathering rain washes clay and minerals through horizons O, A, E, B, C, down to bedrock R.",
        accessibilityDescription = "Animated vertical soil profile divided into 6 colored bands labeled O organic top, A topsoil, E leaching zone, B subsoil accumulation, C parent material, and R solid bedrock, with animated droplets percolating down.",
        steps = listOf("O: Organic litter", "A: Fertile topsoil", "E: Leaching (Exit)", "B: Accumulation (Bank)", "C: Parent rock", "R: Solid bedrock")
    ),
    DiagramMetadata(
        id = "ipm_cycle",
        title = "Integrated Pest Management (IPM) Cycle",
        summary = "Prevent first, monitor pests, compare with Economic Threshold, and spray only as a last resort.",
        accessibilityDescription = "Animated circular diagram with five connected nodes around a leaf: Monitor, Identify, Threshold, Act, and Evaluate, with a glowing dot traveling along the loop.",
        steps = listOf("Monitor Field", "Identify Pest", "Check ET", "Act (Last Resort: Chemical)", "Evaluate")
    ),
    DiagramMetadata(
        id = "ruminant_digest",
        title = "Ruminant 4-Chamber Digestion",
        summary = "Follow the path of forage through Rumen, Reticulum, Omasum, and Abomasum.",
        accessibilityDescription = "Animated flow diagram showing 4 connected stomach chambers labeled Rumen fermentation vat, Reticulum honeycomb, Omasum water absorption, and Abomasum true stomach, with a moving food particle.",
        steps = listOf("1. Rumen (Fermentation)", "2. Reticulum (Cud)", "3. Omasum (Water)", "4. Abomasum (True Stomach)")
    ),
    DiagramMetadata(
        id = "supply_demand",
        title = "Supply & Demand Equilibrium",
        summary = "Downward Demand meets upward Supply at equilibrium price (P*, Q*).",
        accessibilityDescription = "Animated graph plotting a downward sloping Demand line crossing an upward sloping Supply line, with a pulsing dot highlighting Equilibrium where quantity demanded equals quantity supplied.",
        steps = listOf("Above P*: Surplus (Qs > Qd)", "At P*: Equilibrium (Qd = Qs)", "Below P*: Shortage (Qd > Qs)")
    ),
    DiagramMetadata(
        id = "adoption_model",
        title = "Rogers' Innovation Adoption & SMCR",
        summary = "Visual bell curve of adopter categories: 2.5%, 13.5%, 34%, 34%, 16%.",
        accessibilityDescription = "Animated bell curve showing Everett Rogers adopter categories sweeping from Innovators 2.5 percent, Early Adopters 13.5 percent, Early Majority 34 percent, Late Majority 34 percent, to Laggards 16 percent.",
        steps = listOf("Innovators 2.5%", "Early Adopters 13.5%", "Early Majority 34%", "Late Majority 34%", "Laggards 16%")
    )
)

@Composable
fun AnimatedDiagramCard(
    diagramId: String,
    modifier: Modifier = Modifier,
    onReadAloud: ((String) -> Unit)? = null
) {
    val meta = allDiagrams.firstOrNull { it.id == diagramId } ?: allDiagrams.first()
    val extra = LocalAgriColors.current
    var playing by remember { mutableStateOf(true) }

    val transition = rememberInfiniteTransition(label = "diagram_anim")
    val rawPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )
    val phase = if (playing) rawPhase else 0.35f

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(extra.cardBorderWidth, extra.cardBorderColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = meta.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Interactive Animated Diagram",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = { playing = !playing }) {
                    Icon(
                        imageVector = if (playing) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (playing) "Pause diagram animation" else "Play diagram animation",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            val primary = MaterialTheme.colorScheme.primary
            val secondary = MaterialTheme.colorScheme.secondary
            val tertiary = MaterialTheme.colorScheme.tertiary
            val onSurface = MaterialTheme.colorScheme.onSurface
            val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
            val errorColor = extra.wrong
            val successColor = extra.success

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(176.dp)
                    .semantics {
                        contentDescription = meta.accessibilityDescription
                    }
            ) {
                drawRoundRect(
                    color = surfaceVariant.copy(alpha = 0.65f),
                    cornerRadius = CornerRadius(24f, 24f)
                )
                val w = size.width
                val h = size.height

                when (meta.id) {
                    "plant_cycle" -> {
                        // Sun
                        val sunCenter = Offset(w * 0.2f, h * 0.26f)
                        drawCircle(color = secondary, radius = 22f + sin(phase * 2 * PI).toFloat() * 3f, center = sunCenter)
                        // Animated rays toward leaf
                        val rayPos = Offset(
                            sunCenter.x + (w * 0.5f - sunCenter.x) * phase,
                            sunCenter.y + (h * 0.5f - sunCenter.y) * phase
                        )
                        drawCircle(color = secondary, radius = 7f, center = rayPos)
                        drawLine(secondary.copy(alpha = 0.45f), sunCenter, Offset(w * 0.48f, h * 0.48f), strokeWidth = 3f)

                        // Soil strip
                        drawRoundRect(Color(0xFF8D6E63), Offset(0f, h * 0.78f), Size(w, h * 0.22f), CornerRadius(18f, 18f))

                        // Stem & Leaf
                        drawLine(successColor, Offset(w * 0.5f, h * 0.78f), Offset(w * 0.5f, h * 0.42f), strokeWidth = 9f)
                        val leaf = Path().apply {
                            moveTo(w * 0.5f, h * 0.55f)
                            quadraticTo(w * 0.72f, h * 0.26f, w * 0.78f, h * 0.50f)
                            quadraticTo(w * 0.65f, h * 0.66f, w * 0.5f, h * 0.55f)
                        }
                        drawPath(leaf, color = primary)

                        // Water droplet rising
                        val wy = h * 0.85f - phase * h * 0.35f
                        drawCircle(color = Color(0xFF29B6F6), radius = 8f, center = Offset(w * 0.44f, wy))
                        // Oxygen bubble leaving
                        val oy = h * 0.45f - phase * h * 0.30f
                        drawCircle(color = tertiary, radius = 9f, center = Offset(w * 0.76f, oy), style = Stroke(3f))
                    }

                    "soil_profile" -> {
                        val layerColors = listOf(
                            Color(0xFF3E2723), // O
                            Color(0xFF5D4037), // A
                            Color(0xFFC7B299), // E
                            Color(0xFF9E5A32), // B
                            Color(0xFF8D7B68), // C
                            Color(0xFF616161)  // R
                        )
                        val layerH = (h - 24f) / 6f
                        layerColors.forEachIndexed { i, col ->
                            drawRect(
                                color = col,
                                topLeft = Offset(24f, 12f + i * layerH),
                                size = Size(w - 48f, layerH - 2f)
                            )
                        }
                        // Animated leaching droplets from O down to B
                        val dropY = 18f + phase * (layerH * 3.8f)
                        listOf(0.28f, 0.52f, 0.74f).forEachIndexed { idx, xRatio ->
                            val offsetPhase = ((phase + idx * 0.3f) % 1f)
                            drawCircle(
                                color = Color(0xFF81D4FA),
                                radius = 6f,
                                center = Offset(w * xRatio, 18f + offsetPhase * (layerH * 4.2f))
                            )
                        }
                        drawCircle(color = secondary, radius = 4f, center = Offset(w * 0.5f, dropY))
                    }

                    "ipm_cycle" -> {
                        val cx = w / 2f
                        val cy = h / 2f
                        val r = minOf(w, h) * 0.34f
                        drawCircle(color = primary.copy(alpha = 0.25f), radius = r, center = Offset(cx, cy), style = Stroke(6f))
                        for (i in 0 until 5) {
                            val angle = (i * 72 - 90) * PI / 180.0
                            val nx = cx + (r * cos(angle)).toFloat()
                            val ny = cy + (r * sin(angle)).toFloat()
                            drawCircle(color = if (i == 3) errorColor else primary, radius = 16f, center = Offset(nx, ny))
                        }
                        val movingAngle = (phase * 360 - 90) * PI / 180.0
                        drawCircle(
                            color = secondary,
                            radius = 10f,
                            center = Offset(cx + (r * cos(movingAngle)).toFloat(), cy + (r * sin(movingAngle)).toFloat())
                        )
                        drawCircle(color = successColor.copy(alpha = 0.22f), radius = 26f, center = Offset(cx, cy))
                    }

                    "ruminant_digest" -> {
                        val chambers = listOf(
                            Offset(w * 0.18f, h * 0.5f) to 30f,
                            Offset(w * 0.40f, h * 0.52f) to 22f,
                            Offset(w * 0.62f, h * 0.48f) to 24f,
                            Offset(w * 0.84f, h * 0.54f) to 22f
                        )
                        for (i in 0 until chambers.lastIndex) {
                            drawLine(primary.copy(alpha = 0.5f), chambers[i].first, chambers[i + 1].first, strokeWidth = 10f)
                        }
                        chambers.forEachIndexed { i, (center, rad) ->
                            drawCircle(color = if (i == 3) secondary else primary, radius = rad, center = center)
                        }
                        // Animated bolus particle
                        val bx = w * 0.18f + (w * 0.66f) * phase
                        val by = h * 0.5f + sin(phase * 4 * PI).toFloat() * 8f
                        drawCircle(color = Color.White, radius = 7f, center = Offset(bx, by))
                    }

                    "supply_demand" -> {
                        val pad = 42f
                        drawLine(onSurface, Offset(pad, 18f), Offset(pad, h - 24f), strokeWidth = 4f)
                        drawLine(onSurface, Offset(pad, h - 24f), Offset(w - 28f, h - 24f), strokeWidth = 4f)
                        // Demand (downward)
                        drawLine(errorColor, Offset(pad + 18f, 28f), Offset(w - 42f, h - 38f), strokeWidth = 6f)
                        // Supply (upward)
                        drawLine(primary, Offset(pad + 18f, h - 38f), Offset(w - 42f, 28f), strokeWidth = 6f)
                        // Equilibrium pulsing center
                        val eqX = (pad + 18f + w - 42f) / 2f
                        val eqY = (28f + h - 38f) / 2f
                        drawCircle(color = secondary.copy(alpha = 0.35f), radius = 14f + sin(phase * 2 * PI).toFloat() * 6f, center = Offset(eqX, eqY))
                        drawCircle(color = secondary, radius = 9f, center = Offset(eqX, eqY))
                    }

                    else -> {
                        // Rogers Bell Curve
                        val path = Path()
                        val startX = 28f
                        val endX = w - 28f
                        val baseY = h - 28f
                        val steps = 40
                        path.moveTo(startX, baseY)
                        for (i in 0..steps) {
                            val t = i.toFloat() / steps
                            val x = startX + (endX - startX) * t
                            val z = (t - 0.5f) * 4.5f
                            val bell = kotlin.math.exp(-0.5f * z * z)
                            val y = baseY - bell * (h - 54f)
                            path.lineTo(x, y)
                        }
                        drawPath(path, color = primary, style = Stroke(width = 6f))
                        // Sweeping adoption dot
                        val tx = startX + (endX - startX) * phase
                        val z = (phase - 0.5f) * 4.5f
                        val bell = kotlin.math.exp(-0.5f * z * z)
                        val ty = baseY - bell * (h - 54f)
                        drawCircle(color = secondary, radius = 10f, center = Offset(tx, ty))
                        drawLine(onSurface.copy(alpha = 0.3f), Offset(startX, baseY), Offset(endX, baseY), strokeWidth = 3f)
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                text = meta.summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                meta.steps.take(3).forEach { step ->
                    PillTag(
                        text = step,
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            if (onReadAloud != null) {
                Spacer(Modifier.height(10.dp))
                ReadAloudPill(
                    isSpeaking = false,
                    label = "Describe Diagram",
                    onClick = { onReadAloud("${meta.title}. ${meta.accessibilityDescription}. Steps: ${meta.steps.joinToString(", ")}") }
                )
            }
        }
    }
}
