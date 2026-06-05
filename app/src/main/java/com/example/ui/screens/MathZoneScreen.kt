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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.GradeOneData
import com.example.data.MathGameQuestion
import com.example.data.QuestionType
import com.example.data.UserManager
import com.example.ui.components.*
import com.example.utils.SpeechHelper

import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathZoneScreen(
    userManager: UserManager,
    speechHelper: SpeechHelper,
    onBack: () -> Unit
) {
    var selectedTopicId by remember { mutableStateOf<String?>(null) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var userStars by remember { mutableStateOf(userManager.getStars()) }
    var showFeedbackCorrect by remember { mutableStateOf<Boolean?>(null) }

    fun checkAnswer(answer: String, correct: String) {
        if (answer == correct) {
            userManager.addStars(2)
            userStars = userManager.getStars()
            showFeedbackCorrect = true
            speechHelper.speak("Đúng rồi, bé thật giỏi!")
        } else {
            showFeedbackCorrect = false
            speechHelper.speak("Chưa đúng rồi, bé hãy nghĩ lại một chút nhé!")
        }
    }
    
    // Filter questions based on topic/type
    val quizQuestions = remember(selectedTopicId) {
        when (selectedTopicId) {
            "m1" -> GradeOneData.mathQuestions.filter { it.type == QuestionType.COUNTING || it.type == QuestionType.COMPARISON }
            "m2" -> GradeOneData.mathQuestions.filter { it.type == QuestionType.ARITHMETIC }
            "m3" -> GradeOneData.mathQuestions.filter { it.type == QuestionType.GEOMETRY }
            "m4" -> GradeOneData.mathQuestions.filter { it.type == QuestionType.MEASUREMENT }
            else -> GradeOneData.mathQuestions
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = "Vương Quốc Toán Học 📐", 
                        fontWeight = FontWeight.ExtraBold,
                        color = TextSlate900
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { 
                        if (selectedTopicId != null) {
                            selectedTopicId = null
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
            if (selectedTopicId == null) {
                // Topic Selector
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Bé Muốn Học Bài Nào? 👇",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = TextSlate900,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    GradeOneData.topics.filter { it.subject == com.example.data.Subject.MATH }.forEach { topic ->
                        val isCompleted = userManager.isTopicCompleted(topic.id)
                        
                        Card(
                            shape = RoundedCornerShape(32.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCompleted) Color(0xFFE8F5E9) else Color.White
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .border(1.5.dp, NaturalBorder, RoundedCornerShape(32.dp))
                                .clickable {
                                    selectedTopicId = topic.id
                                    currentQuestionIndex = 0
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(18.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(CircleShape)
                                        .background(PastelOrange),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = topic.emoji, fontSize = 28.sp)
                                }
                                
                                Spacer(modifier = Modifier.width(16.dp))
                                
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = topic.title,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.DarkGray
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = topic.subtitle,
                                        fontSize = 13.sp,
                                        color = Color.Gray
                                    )
                                }
                                
                                if (isCompleted) {
                                    Text(
                                        text = "✅ Xong",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF2E7D32),
                                        fontSize = 14.sp
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.PlayArrow,
                                        contentDescription = "Bắt đầu",
                                        tint = DeepOrange
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                // Main Math Question Page / Game Engine
                if (quizQuestions.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Dữ liệu đang được bổ sung!", fontSize = 18.sp)
                    }
                } else if (currentQuestionIndex >= quizQuestions.size) {
                    // Completed current topic
                    LaunchedEffect(Unit) {
                        selectedTopicId?.let { userManager.setTopicCompleted(it) }
                        speechHelper.speak("Thật là xuất sắc, bé đã hoàn thành bài học Toán")
                    }
                    
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "👑", fontSize = 72.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "CHÚC MỪNG BÉ!",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Bé đã chinh phục thành công bài học này và nhận vô vàn những ngôi sao thông thái!",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Button(
                            onClick = { selectedTopicId = null },
                            colors = ButtonDefaults.buttonColors(containerColor = DeepOrange),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.height(56.dp)
                        ) {
                            Text(text = "Quay về Bài học khác 🏠", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    val question = quizQuestions[currentQuestionIndex]
                    
                    // Keep reading the question if we just loaded it
                    LaunchedEffect(question.id) {
                        val prompt = question.speechPrompt.ifEmpty { question.questionPrompt }
                        speechHelper.speak(prompt)
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Progress bar bubbles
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
                                            if (idx < currentQuestionIndex) Color(0xFF4CAF50)
                                            else if (idx == currentQuestionIndex) DeepOrange
                                            else Color.LightGray
                                        )
                                )
                            }
                        }

                        // Question Board
                        Card(
                            shape = RoundedCornerShape(28.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Câu Hỏi ${currentQuestionIndex + 1}/${quizQuestions.size}",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Gray
                                    )
                                    
                                    IconButton(
                                        onClick = {
                                            val prompt = question.speechPrompt.ifEmpty { question.questionPrompt }
                                            speechHelper.speak(prompt)
                                        },
                                        modifier = Modifier
                                            .background(PastelOrange, CircleShape)
                                            .size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.VolumeUp,
                                            contentDescription = "Đọc câu hỏi",
                                            tint = Color.White,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = question.questionPrompt,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF424242),
                                    textAlign = TextAlign.Center
                                )

                                if (question.illustrationText.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    // Kids visual box
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(Color(0xFFFFFDE7))
                                            .padding(horizontal = 24.dp, vertical = 12.dp)
                                    ) {
                                        Text(
                                            text = question.illustrationText,
                                            fontSize = 32.sp,
                                            textAlign = TextAlign.Center,
                                            letterSpacing = 4.sp
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = "🎈 CHỌN BONG BÓNG ĐÚNG ĐỂ BẬT CÙNG SAO: 🎈",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // 4 Interactive Pop Bubble Options
                        val options = listOf(question.optionA, question.optionB, question.optionC, question.optionD)
                        val bubbleColors = listOf(PastelBlue, PastelPink, SoftPurple, PastelGreen)
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                OptionBubble(options[0], bubbleColors[3]) { checkAnswer(options[0], question.correctAnswer) }
                                Spacer(modifier = Modifier.height(16.dp))
                                OptionBubble(options[1], bubbleColors[1]) { checkAnswer(options[1], question.correctAnswer) }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                OptionBubble(options[2], bubbleColors[2]) { checkAnswer(options[2], question.correctAnswer) }
                                Spacer(modifier = Modifier.height(16.dp))
                                OptionBubble(options[3], bubbleColors[0]) { checkAnswer(options[3], question.correctAnswer) }
                            }
                        }
                    }
                }
            }

            // Feedback overlays
            FeedbackOverlay(
                isCorrect = showFeedbackCorrect,
                onDismiss = {
                    if (showFeedbackCorrect == true) {
                        currentQuestionIndex += 1
                    }
                    showFeedbackCorrect = null
                }
            )
        }
    }
}

@Composable
fun OptionBubble(
    text: String,
    bubbleColor: Color,
    onPop: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "bubble_bounce")
    val animatedY by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bubble_y"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .graphicsLayer {
                translationY = animatedY
            }
            .clip(RoundedCornerShape(32.dp))
            .background(
                Brush.radialGradient(
                    listOf(Color.White, bubbleColor)
                )
            )
            .clickable { onPop() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF37474F),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(8.dp)
        )
    }
}

// Logic helper
private fun MathZoneScreenScope_Check(
    answer: String,
    correct: String,
    userManager: UserManager,
    speechHelper: SpeechHelper,
    onSuccess: (Boolean) -> Unit
) {
    if (answer == correct) {
        userManager.addStars(5)
        speechHelper.speak("Đúng rồi, bé thật tuyệt vời")
        onSuccess(true)
    } else {
        speechHelper.speak("Chưa đúng rồi, bé hãy thử lại nhé")
        onSuccess(false)
    }
}
