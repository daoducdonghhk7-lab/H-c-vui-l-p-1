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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.EnglishVocabCard
import com.example.data.GradeOneData
import com.example.data.UserManager
import com.example.ui.components.*
import com.example.utils.SpeechHelper
import kotlin.random.Random

import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishZoneScreen(
    userManager: UserManager,
    speechHelper: SpeechHelper,
    onBack: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf<String?>(null) } // null means show category list
    var isQuizMode by remember { mutableStateOf(false) }
    var currentQuizIndex by remember { mutableStateOf(0) }
    var userStars by remember { mutableStateOf(userManager.getStars()) }
    var showFeedbackCorrect by remember { mutableStateOf<Boolean?>(null) }

    // Categories available
    val categories = listOf(
        Pair("Animals", "🦁 Thú Cưng & Động Vật"),
        Pair("Colors", "🎨 Thế Giới Màu Sắc"),
        Pair("Family", "🏡 Gia Đình Thân Thương"),
        Pair("Numbers", "🔟 Số Đếm Học Vui")
    )

    // Current vocab dataset for the selected category
    val currentVocabs = remember(selectedCategory) {
        if (selectedCategory == null) emptyList()
        else GradeOneData.englishVocables.filter { it.category == selectedCategory }
    }

    // Quiz generator: random quiz questions for selectedCategory
    val quizQuestions = remember(selectedCategory, isQuizMode) {
        if (!isQuizMode || selectedCategory == null) emptyList()
        else {
            val list = GradeOneData.englishVocables.filter { it.category == selectedCategory }
            list.shuffled().take(5) // Create a 5-question trivia
         }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = "Vương Quốc Tiếng Anh 🇬🇧", 
                        fontWeight = FontWeight.ExtraBold,
                        color = TextSlate900
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { 
                        if (isQuizMode) {
                            isQuizMode = false
                        } else if (selectedCategory != null) {
                            selectedCategory = null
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
            if (selectedCategory == null) {
                // Category Dashboard selector
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Chọn Chủ Đề Tiếng Anh Học Vui: 🇬🇧",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = TextSlate900,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    categories.forEach { (catId, displayName) ->
                        Card(
                            shape = RoundedCornerShape(32.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .border(1.5.dp, NaturalBorder, RoundedCornerShape(32.dp))
                                .clickable {
                                    selectedCategory = catId
                                    isQuizMode = false
                                    speechHelper.speak("Let's learn $catId", isEnglish = true)
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(20.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = displayName,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextSlate900
                                )
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = "Bắt đầu",
                                    tint = NaturalGreen
                                )
                            }
                        }
                    }
                }
            } else if (!isQuizMode) {
                // Flashcards Explorer Mode
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Thẻ Từ Vựng: ${selectedCategory}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(13, 71, 161)
                        )
                        
                        Button(
                            onClick = {
                                isQuizMode = true
                                currentQuizIndex = 0
                                speechHelper.speak("Time for English quiz! Let's play!", isEnglish = true)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = "Chơi Trò Chơi 🎮", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    currentVocabs.forEach { vocab ->
                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clickable {
                                    speechHelper.speak(vocab.englishWord, isEnglish = true)
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = vocab.emoji, fontSize = 48.sp)
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = vocab.englishWord,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFF1565C0)
                                    )
                                    Text(
                                        text = "Nghĩa: ${vocab.vietnameseMeaning}",
                                        fontSize = 14.sp,
                                        color = Color.Gray,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                IconButton(
                                    onClick = { speechHelper.speak(vocab.englishWord, isEnglish = true) },
                                    modifier = Modifier
                                        .background(PastelBlue, CircleShape)
                                        .size(40.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.VolumeUp,
                                        contentDescription = "Phát âm tiếng Anh",
                                        tint = Color(0xFF0D47A1),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                // Interactive Trivia Quiz Game mode
                if (quizQuestions.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = "Có lỗi xảy ra, thử lại sau!")
                    }
                } else if (currentQuizIndex >= quizQuestions.size) {
                    // Quiz won
                    LaunchedEffect(Unit) {
                        selectedCategory?.let { userManager.setTopicCompleted("e_$it") }
                        speechHelper.speak("Great job! You answered all English questions perfectly!", isEnglish = true)
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "🏅🎓", fontSize = 72.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "EXCELLENT WORK!",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Bé đã ghép đúng hết câu hỏi trắc nghiệm tiếng Anh cho chủ đề ${selectedCategory}. Bé tuyệt lắm!",
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.height(32.dp))

                        Button(
                            onClick = { 
                                isQuizMode = false 
                                selectedCategory = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D47A1)),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.height(56.dp)
                        ) {
                            Text(text = "Học Chủ Đề Khác 🏠", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    val vocab = quizQuestions[currentQuizIndex]
                    
                    // Generate 3 random other meanings from other cards as wrong answers
                    val options = remember(currentQuizIndex) {
                        val incorrect = GradeOneData.englishVocables
                            .filter { it.englishWord != vocab.englishWord }
                            .shuffled()
                            .take(3)
                            .map { it.vietnameseMeaning }
                        
                        (incorrect + vocab.vietnameseMeaning).shuffled()
                    }

                    LaunchedEffect(vocab.englishWord) {
                        speechHelper.speak("What is this? This is ${vocab.englishWord}", isEnglish = true)
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Progress state bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            quizQuestions.forEachIndexed { idx, _ ->
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 4.dp)
                                        .size(14.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (idx < currentQuizIndex) Color(0xFF4CAF50)
                                            else if (idx == currentQuizIndex) Color(0xFF0D47A1)
                                            else Color.LightGray
                                        )
                                )
                            }
                        }

                        // Question Board with Emoji
                        Card(
                            shape = RoundedCornerShape(32.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp)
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
                                        text = "Câu Hỏi ${currentQuizIndex + 1}/${quizQuestions.size}",
                                        fontSize = 15.sp,
                                        color = Color.Gray,
                                        fontWeight = FontWeight.Bold
                                    )
                                    
                                    IconButton(
                                        onClick = {
                                            speechHelper.speak(vocab.englishWord, isEnglish = true)
                                        },
                                        modifier = Modifier
                                            .background(PastelBlue, CircleShape)
                                            .size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.VolumeUp,
                                            contentDescription = "Nghe âm thanh",
                                            tint = Color.White,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = vocab.emoji,
                                    fontSize = 90.sp,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Từ tiếng Anh: \" ${vocab.englishWord} \"",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(13, 71, 161),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Từ này dịch sang tiếng Việt mang nghĩa là gì?",
                                    fontSize = 14.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "CHỌN NGHĨA CHÍNH XÁC CỦA TỪ VỰNG:",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(13, 71, 161),
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        // Multiple choices vertically
                        options.forEach { optionText ->
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clickable {
                                        val isCorrect = optionText == vocab.vietnameseMeaning
                                        if (isCorrect) {
                                            userManager.addStars(2)
                                            userStars = userManager.getStars()
                                            showFeedbackCorrect = true
                                            speechHelper.speak("Yes! Correct!", isEnglish = true)
                                        } else {
                                            showFeedbackCorrect = false
                                            speechHelper.speak("No! Try again!", isEnglish = true)
                                        }
                                    }
                            ) {
                                Text(
                                    text = optionText,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.DarkGray,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Feedback popping dialog
            FeedbackOverlay(
                isCorrect = showFeedbackCorrect,
                onDismiss = {
                    if (showFeedbackCorrect == true) {
                        currentQuizIndex += 1
                    }
                    showFeedbackCorrect = null
                }
            )
        }
    }
}
