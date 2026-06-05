package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random
import com.example.ui.theme.*

// Beautiful color palettes for widgets (Natural Tones themed)
val PastelYellow = Color(0xFFFEFDED)  // Ivory yellow cream
val PastelOrange = Color(0xFFFFF3CD)  // Soft light orange cream
val PastelPink = Color(0xFFFA7070)    // Beautiful coral red
val PastelBlue = Color(0xFFC6E7FF)    // Soft sky blue
val PastelGreen = Color(0xFFA1C398)   // Beautiful sage green
val DeepOrange = Color(0xFFE05252)    // Warm deep red/orange
val SoftPurple = Color(0xFFE2D4F0)    // Gentle lavender
val GoldenStar = Color(0xFFFFC107)    // Rich amber gold

@Composable
fun StarDisplay(stars: Int, modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "star_pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "star_scale"
    )

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(NaturalCream)
            .border(1.5.dp, NaturalBorder, RoundedCornerShape(24.dp))
            .padding(horizontal = 14.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Sao tích lũy",
            tint = GoldenStar,
            modifier = Modifier
                .size(24.dp)
                .scale(scale)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "$stars SAO",
            color = TextSlate800,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp
        )
    }
}

@Composable
fun BouncyCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = PastelBlue,
    content: @Composable ColumnScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "bouncy_card_scale"
    )

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = modifier
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick
            )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}

// Particle class for beautiful dynamic confetti explosions
data class ConfettiParticle(
    val id: Int,
    val initialX: Float,
    val initialY: Float,
    val color: Color,
    val size: Float,
    val destOffset: Offset
)

@Composable
fun ConfettiExplosion(trigger: Boolean) {
    if (!trigger) return

    val particles = remember {
        List(40) { i ->
            val angle = Random.nextFloat() * 2 * Math.PI
            val distance = Random.nextFloat() * 350f + 100f
            ConfettiParticle(
                id = i,
                initialX = 0f,
                initialY = 0f,
                color = listOf(
                    Color.Red, Color.Yellow, Color.Green, Color.Blue, 
                    Color(0xFFFF4081), Color(0xFF00E676), Color(0xFFE040FB), Color(0xFFFF9100)
                ).random(),
                size = Random.nextFloat() * 16f + 8f,
                destOffset = Offset(
                    (Math.cos(angle) * distance).toFloat(),
                    (Math.sin(angle) * distance).toFloat()
                )
            )
        }
    }

    val animProgress = remember { Animatable(0f) }

    LaunchedEffect(trigger) {
        animProgress.snapTo(0f)
        animProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(1500, easing = LinearOutSlowInEasing)
        )
    }

    if (animProgress.value < 0.95f) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.height / 2)
                particles.forEach { particle ->
                    val progress = animProgress.value
                    // Quadratic ease out path for gravity simulation
                    val currentX = center.x + particle.destOffset.x * progress
                    val currentY = center.y + particle.destOffset.y * progress + (150f * progress * progress) // Gravity falling
                    
                    drawCircle(
                        color = particle.color,
                        radius = particle.size * (1f - progress * 0.5f),
                        center = Offset(currentX, currentY)
                    )
                }
            }
        }
    }
}

@Composable
fun FeedbackOverlay(
    isCorrect: Boolean?,
    onDismiss: () -> Unit
) {
    if (isCorrect == null) return

    var visible by remember { mutableStateOf(true) }

    LaunchedEffect(isCorrect) {
        delay(1800)
        visible = false
        onDismiss()
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(300)),
        exit = fadeOut(animationSpec = tween(300))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
                .clickable { /* Block underlying touches */ },
            contentAlignment = Alignment.Center
        ) {
            if (isCorrect) {
                ConfettiExplosion(true)
            }

            val scaleSpec = rememberInfiniteTransition(label = "pulse_popup")
            val scale by scaleSpec.animateFloat(
                initialValue = 0.95f,
                targetValue = 1.05f,
                animationSpec = infiniteRepeatable(
                    animation = tween(600, easing = FastOutSlowInEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "popup_scale"
            )

            Card(
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCorrect) PastelGreen else PastelPink
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                modifier = Modifier
                    .width(300.dp)
                    .scale(scale)
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (isCorrect) "🌟 TUYỆT VỜI 🌟" else "🎉 THỬ LẠI NHÉ 🎉",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isCorrect) Color(0xFF1B5E20) else Color(0xFFB71C1C),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = if (isCorrect) "🌈 bé giỏi" else "💡 bé làm lại",
                        fontSize = 56.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = if (isCorrect) "Đúng rồi! Bạn nhỏ được thưởng quả táo ngọt và SAO!" else "Chưa chính xác thôi cứu tiếp, bé yêu ơi!",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
