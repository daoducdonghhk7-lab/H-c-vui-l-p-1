package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeMute
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UserManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.utils.SpeechHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboard(
    userManager: UserManager,
    speechHelper: SpeechHelper,
    onNavigateToSubject: (String) -> Unit
) {
    var userStars by remember { mutableStateOf(userManager.getStars()) }
    var soundEnabled by remember { mutableStateOf(userManager.getSoundEnabled()) }
    var currentAvatar by remember { mutableStateOf("🐱") } // Kids tap to switch avatars
    var showResetDialog by remember { mutableStateOf(false) }

    val avatars = listOf("🐱", "🐶", "🦁", "🐵", "🦊", "🐼", "🦄", "🍒")

    // Update state when we enter dashboard
    LaunchedEffect(Unit) {
        userStars = userManager.getStars()
    }

    // Daily progress percentage calculation based on stars
    val calculatedProgress = remember(userStars) {
        ((userStars * 5).coerceAtMost(100))
    }

    Scaffold(
        bottomBar = {
            // Elegant Navigation Bar in standard M3 style from HTML Mockup
            Column(
                modifier = Modifier
                    .background(Color.White)
                    .navigationBarsPadding()
            ) {
                Divider(color = Color(0xFFF1F1F1), thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Home tab
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { }
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFFE8F5E9))
                                .padding(horizontal = 20.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🏠", fontSize = 20.sp)
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "Trang chủ",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalGreen
                        )
                    }

                    // Lessons tab
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                speechHelper.speak("Hãy nhấn vào các môn học bên dưới để bắt đầu bài học nhé!")
                            }
                    ) {
                        Text("📚", fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Bài học",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSlate500
                        )
                    }

                    // Rankings tab
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                speechHelper.speak("Bé đang tích lũy được $userStars sao! Hãy học thật chăm chỉ để đứng đầu lớp nhé!")
                            }
                    ) {
                        Text("🏆", fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Xếp hạng",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSlate500
                        )
                    }

                    // Settings Tab (Parent reset trigger)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { showResetDialog = true }
                    ) {
                        Text("⚙️", fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Cài đặt",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSlate500
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(NaturalBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // Elegant HTML-styled App Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Header context & names
                Column {
                    Text(
                        text = "KẾT NỐI TRI THỨC",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextGreen700,
                        letterSpacing = 1.sp,
                        modifier = Modifier.scale(1f)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Chào Bé Yêu! $currentAvatar",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        color = TextSlate900,
                        letterSpacing = (-0.5).sp
                    )
                }

                // Interactive Audio and Avatar Area
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            val nextVal = !soundEnabled
                            soundEnabled = nextVal
                            userManager.setSoundEnabled(nextVal)
                            if (nextVal) {
                                speechHelper.speak("Đã bật bộc bạch tiếng")
                            } else {
                                speechHelper.speak("") // Stops voice
                            }
                        },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White, CircleShape)
                            .border(1.dp, NaturalBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = if (soundEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeMute,
                            contentDescription = "Cài đặt âm thanh",
                            tint = if (soundEnabled) NaturalGreen else TextSlate500,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Circular colorful profile avatar
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(NaturalGreen)
                            .border(4.dp, Color.White, CircleShape)
                            .clickable {
                                val nextIdx = (avatars.indexOf(currentAvatar) + 1) % avatars.size
                                currentAvatar = avatars[nextIdx]
                                speechHelper.speak("Xin chào người bạn đáng yêu mới!")
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = currentAvatar,
                            fontSize = 22.sp
                        )
                    }
                }
            }

            // Daily Progress Area (HTML Styled Card)
            Box(modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(NaturalCream, RoundedCornerShape(30.dp))
                        .border(1.5.dp, NaturalBorder, RoundedCornerShape(30.dp))
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tiến độ hôm nay",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSlate800
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFE8F5E9))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "$calculatedProgress%",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextGreen700
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Progress Track Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE2E8F0))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(calculatedProgress / 100f)
                                .clip(CircleShape)
                                .background(NaturalRed)
                        )
                    }
                }
            }

            // Section Label
            Text(
                text = "MÔN HỌC CỦA EM",
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextSlate500,
                letterSpacing = 1.5.sp,
                modifier = Modifier.padding(horizontal = 26.dp, vertical = 16.dp)
            )

            // Subject 1: Tiếng Việt (📖 Icon, coral red background)
            SubjectNaturalCard(
                title = "Tiếng Việt",
                description = "Học vần, tập đọc & viết chữ",
                iconEmoji = "📖",
                iconBgColor = NaturalRed,
                onClick = { onNavigateToSubject("VIETNAMESE") }
            )

            // Subject 2: Toán Học (🧮 Icon, soft light blue background)
            SubjectNaturalCard(
                title = "Toán Học",
                description = "Cộng trừ trong phạm vi 10",
                iconEmoji = "🧮",
                iconBgColor = NaturalBlue,
                onClick = { onNavigateToSubject("MATH") }
            )

            // Subject 3: Tiếng Anh (🇬🇧 Icon, green background)
            SubjectNaturalCard(
                title = "Tiếng Anh",
                description = "Hello, Numbers & Colors",
                iconEmoji = "🇬🇧",
                iconBgColor = NaturalGreen,
                onClick = { onNavigateToSubject("ENGLISH") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Star Counter Badge
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                StarDisplay(stars = userStars)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Bottom Game Portal CTA Button ("Vào Khu Trò Chơi")
            Box(modifier = Modifier.padding(horizontal = 24.dp)) {
                Button(
                    onClick = {
                        val choices = listOf("MATH", "VIETNAMESE", "ENGLISH")
                        onNavigateToSubject(choices.random())
                        speechHelper.speak("Bộ ba câu đố thông minh bắt đầu!")
                    },
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NaturalRed),
                    contentPadding = PaddingValues(vertical = 16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text("🎮", fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Vào Khu Trò Chơi",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }

        // Parent Reset Confirmation dialog
        if (showResetDialog) {
            AlertDialog(
                onDismissRequest = { showResetDialog = false },
                title = { Text(text = "Dành Cho Ba Mẹ 🛡️", fontWeight = FontWeight.Bold) },
                text = {
                    Text(
                        text = "Tính năng này sẽ xóa sạch toàn bộ số Sao tích lũy và bài học cũ của bé để bé học lại từ đầu. Ba mẹ có chắc muốn xóa không?"
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            userManager.resetProgress()
                            userStars = 0
                            showResetDialog = false
                            speechHelper.speak("Đã dọn dẹp điểm học lại từ đầu")
                        }
                    ) {
                        Text(text = "Đúng thế, Xóa đi", color = Color.Red, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showResetDialog = false }) {
                        Text(text = "Giữ Lại")
                    }
                }
            )
        }
    }
}

@Composable
fun SubjectNaturalCard(
    title: String,
    description: String,
    iconEmoji: String,
    iconBgColor: Color,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "subject_card_scale"
    )

    Card(
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 6.dp)
            .scale(scale)
            .border(1.5.dp, NaturalBorder, RoundedCornerShape(32.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rounded square container for emoji icon
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Text(text = iconEmoji, fontSize = 26.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextSlate900
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = TextSlate500,
                    lineHeight = 16.sp
                )
            }

            // Standard elegant organic chevron
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Text("➔", color = TextSlate500, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
