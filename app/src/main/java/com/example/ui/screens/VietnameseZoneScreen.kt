package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.GradeOneData
import com.example.data.Subject
import com.example.data.UserManager
import com.example.ui.components.*
import com.example.utils.SpeechHelper

import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VietnameseZoneScreen(
    userManager: UserManager,
    speechHelper: SpeechHelper,
    onBack: () -> Unit
) {
    var selectedMode by remember { mutableStateOf<String?>(null) } // "ALPHABET" or "SPELLING_GAME"
    var currentWordIndex by remember { mutableStateOf(0) }
    var userStars by remember { mutableStateOf(userManager.getStars()) }
    var showFeedbackCorrect by remember { mutableStateOf<Boolean?>(null) }

    val alphabetList = listOf(
        "A", "Ă", "Â", "B", "C", "D", "Đ", "E", "Ê", "G", "H", "I", "K", "L", "M", 
        "N", "O", "Ô", "Ơ", "P", "Q", "R", "S", "T", "U", "Ư", "V", "X", "Y"
    )
    val toneList = listOf(
        "Ngang" to "a", 
        "Huyền ( ` )" to "à", 
        "Sắc ( ' )" to "á", 
        "Hỏi ( ? )" to "ả", 
        "Ngã ( ~ )" to "ã", 
        "Nặng ( . )" to "ạ"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = "Vườn Chữ Tiếng Việt 🍐", 
                        fontWeight = FontWeight.ExtraBold,
                        color = TextSlate900
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { 
                        if (selectedMode != null) {
                            selectedMode = null
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack, 
                            contentDescription = "Quay lại",
                            tint = TextSlate800
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NaturalCream
                ),
                actions = {
                    StarDisplay(stars = userStars, modifier = Modifier.padding(end = 8.dp))
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(NaturalBackground)
                .padding(innerPadding)
        ) {
            if (selectedMode == null) {
                // Select Activity
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Bé Thích Chơi Trò Nào Nhất? 🍎",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = TextSlate900,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    // Card 1: Alphabet Board
                    BouncyCard(
                        onClick = { 
                            selectedMode = "ALPHABET" 
                            speechHelper.speak("Học bảng chữ cái thôi nào bé yêu")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                            .border(1.5.dp, NaturalBorder, RoundedCornerShape(32.dp)),
                        backgroundColor = Color.White
                    ) {
                        Text(text = "🅰️🎈", fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Bảng Chữ Cái Thần Kỳ",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextSlate900
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Nhấn từng chữ cái để nghe phát âm chuẩn nhé!",
                            fontSize = 14.sp,
                            color = TextSlate500,
                            textAlign = TextAlign.Center
                        )
                    }

                    // Card 2: Fruit spelling match
                    BouncyCard(
                        onClick = { 
                            selectedMode = "SPELLING_GAME" 
                            currentWordIndex = 0
                            speechHelper.speak("Cùng gieo hạt, gặt táo ngọt chính tả nha")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                            .border(1.5.dp, NaturalBorder, RoundedCornerShape(32.dp)),
                        backgroundColor = Color.White
                    ) {
                        Text(text = "🌳🍎", fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Hái Quả Ghép Vần",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextSlate900
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Thay vần bị mất để tạo chữ có nghĩa cực hay!",
                            fontSize = 14.sp,
                            color = TextSlate500,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else if (selectedMode == "ALPHABET") {
                // Alphabet Audio Grid
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Bé Nhấn Chữ Để Nghe Đọc:",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF880E4F),
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    // Custom grid using FlowRow-like structure (Row of Columns)
                    val rowsCount = 8
                    val itemsPerRow = 4
                    
                    for (row in 0 until rowsCount) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            for (col in 0 until itemsPerRow) {
                                val index = row * itemsPerRow + col
                                if (index < alphabetList.size) {
                                    val char = alphabetList[index]
                                    Box(
                                        modifier = Modifier
                                            .padding(6.dp)
                                            .size(68.dp)
                                            .clip(RoundedCornerShape(20.dp))
                                            .background(
                                                Brush.radialGradient(
                                                    listOf(Color.White, PastelPink)
                                                )
                                            )
                                            .clickable {
                                                speechHelper.speak(char.lowercase())
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = char,
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color(0xFFC2185B)
                                        )
                                    }
                                } else {
                                    Spacer(modifier = Modifier.size(68.dp))
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "5 Dấu Điệu Biến Hóa:",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF880E4F),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    toneList.chunked(2).forEach { pairs ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            pairs.forEach { (name, sample) ->
                                Card(
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(6.dp)
                                        .clickable {
                                            speechHelper.speak(sample)
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(text = sample, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(text = name, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (selectedMode == "SPELLING_GAME") {
                // Spelling Interactive Game
                val games = GradeOneData.vietnameseWordGames
                if (currentWordIndex >= games.size) {
                    // Win state
                    LaunchedEffect(Unit) {
                        userManager.setTopicCompleted("v2")
                        speechHelper.speak("Bé chúc mừng! Bé đã học xong đánh vần rực rỡ")
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "👑🍐", fontSize = 72.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "BÉ LÀ DŨNG SĨ TIẾNG VIỆT!",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFC2185B),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Bé đã ghép đúng tất cả các từ vựng chính tả rực rỡ! Ba mẹ tự hào về bé lắm nhé!",
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.height(32.dp))

                        Button(
                            onClick = { selectedMode = null },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC2185B)),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.height(56.dp)
                        ) {
                            Text(text = "Chọn Trò Khác 🏡", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    val wordGame = games[currentWordIndex]

                    LaunchedEffect(wordGame.id) {
                        speechHelper.speak("Hãy giúp bé tìm vần điền vào chỗ trống nhé")
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Progress points
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            games.forEachIndexed { idx, _ ->
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 4.dp)
                                        .size(14.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (idx < currentWordIndex) Color(0xFF4CAF50)
                                            else if (idx == currentWordIndex) Color(0xFFC2185B)
                                            else Color.LightGray
                                        )
                                )
                            }
                        }

                        // Big Board Visual clue
                        Card(
                            shape = RoundedCornerShape(32.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Nhóm âm vần: ${wordGame.syllableClue}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFC2185B)
                                    )
                                    
                                    IconButton(
                                        onClick = {
                                            speechHelper.speak(wordGame.targetWord)
                                        },
                                        modifier = Modifier
                                            .background(PastelPink, CircleShape)
                                            .size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.VolumeUp,
                                            contentDescription = "Đọc từ",
                                            tint = Color.White,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Image emoji clue
                                Text(
                                    text = wordGame.clueImageDesc,
                                    fontSize = 80.sp,
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // Missing syllable word
                                Text(
                                    text = wordGame.incompleteWord,
                                    fontSize = 36.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.DarkGray,
                                    letterSpacing = 2.sp,
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Gợi ý: ${wordGame.helpText}",
                                    fontSize = 14.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "CHỌN QUẢ TÁO CÓ CHỨA CHỮ ĐÚNG:",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF880E4F),
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        // 2 option swinging orchard buttons
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            // Fruit option 1
                            FruitOption(letter = wordGame.missingOption1, color = Color(0xFFFF5252)) {
                                playSpellCheck(
                                    chosen = wordGame.missingOption1,
                                    correct = wordGame.missingOptionChosen,
                                    wordGame.targetWord
                                ) { isCorrect ->
                                    if (isCorrect) {
                                        userManager.addStars(2)
                                        userStars = userManager.getStars()
                                        showFeedbackCorrect = true
                                    } else {
                                        showFeedbackCorrect = false
                                    }
                                }
                            }

                            // Fruit option 2
                            FruitOption(letter = wordGame.missingOption2, color = Color(0xFFFFD740)) {
                                playSpellCheck(
                                    chosen = wordGame.missingOption2,
                                    correct = wordGame.missingOptionChosen,
                                    wordGame.targetWord
                                ) { isCorrect ->
                                    if (isCorrect) {
                                        userManager.addStars(2)
                                        userStars = userManager.getStars()
                                        showFeedbackCorrect = true
                                    } else {
                                        showFeedbackCorrect = false
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Correct feedback popup
            FeedbackOverlay(
                isCorrect = showFeedbackCorrect,
                onDismiss = {
                    if (showFeedbackCorrect == true) {
                        currentWordIndex += 1
                    }
                    showFeedbackCorrect = null
                }
            )
        }
    }
}

@Composable
fun RowScope.FruitOption(
    letter: String,
    color: Color,
    onTap: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "fruit_swing")
    val swingRotation by infiniteTransition.animateFloat(
        initialValue = -12f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "fruit_rotation"
    )

    Box(
        modifier = Modifier
            .weight(1f)
            .padding(horizontal = 16.dp)
            .graphicsLayer {
                rotationZ = swingRotation
                transformOrigin = TransformOrigin(0.5f, 0f)
            }
            .clip(RoundedCornerShape(32.dp))
            .background(
                Brush.verticalGradient(
                    listOf(color, Color.White)
                )
            )
            .clickable { onTap() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "🍎", fontSize = 28.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = letter,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black
            )
        }
    }
}

private fun playSpellCheck(
    chosen: String,
    correct: String,
    fullWord: String,
    onFinished: (Boolean) -> Unit
) {
    if (chosen == correct) {
        onFinished(true)
    } else {
        onFinished(false)
    }
}
