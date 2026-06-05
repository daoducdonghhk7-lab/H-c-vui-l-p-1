package com.example.data

// Subject enum
enum class Subject {
    MATH,          // Toán
    VIETNAMESE,    // Tiếng Việt
    ENGLISH        // Tiếng Anh
}

// Data models for interactive items
data class LessonTopic(
    val id: String,
    val subject: Subject,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val info: String
)

data class MathGameQuestion(
    val id: String,
    val type: QuestionType,
    val questionPrompt: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctAnswer: String,
    val illustrationText: String = "", // Visual rendering metadata
    val speechPrompt: String = "" // Vietnamese TTS read-aloud prompt
)

enum class QuestionType {
    COUNTING,     // Đếm số lượng vẽ trên Canvas
    ARITHMETIC,   // Phép tính cộng trừ
    COMPARISON,   // So sánh lớn bé bằng
    GEOMETRY,     // Nhận dạng hình khối
    MEASUREMENT   // Đo độ dài, xem đồng hồ
}

data class VietnameseWordGame(
    val id: String,
    val targetWord: String,      // Ví dụ: "BÓNG"
    val clueImageDesc: String,   // Mô tả hình ảnh, ví dụ: "CHƠI BÓNG"
    val incompleteWord: String,  // Ví dụ: "_Ó_G" hoặc "B_N_"
    val missingOption1: String,  // Ví dụ: "b"
    val missingOption2: String,  // Ví dụ: "n"
    val missingOptionChosen: String, // option correct
    val syllableClue: String,    // Tiếng Việt âm vần học tập: vần "ONG"
    val helpText: String
)

data class EnglishVocabCard(
    val englishWord: String,
    val vietnameseMeaning: String,
    val category: String, // "Animals", "Colors", "Family", "Numbers", "School"
    val emoji: String
)

object GradeOneData {

    // List of topics displayed under each subject dashboard
    val topics = listOf(
        // MATH TOPICS
        LessonTopic("m1", Subject.MATH, "Đếm số & So Sánh", "Học đếm con vật và so sánh lớn, bé, bằng", "🦁", "Phạm vi số từ 1 đến 100"),
        LessonTopic("m2", Subject.MATH, "Phép Cộng & Phép Trừ", "Cộng trừ vui vẻ trong phạm vi 10, 20, 100", "➕", "Giúp bé làm chủ kỹ năng tính toán"),
        LessonTopic("m3", Subject.MATH, "Hình học vui nhộn", "Nhận dạng hình tròn, vuông, tam giác, chữ nhật", "📐", "Phát triển tư duy hình học không gian"),
        LessonTopic("m4", Subject.MATH, "Đo lường & Xem Giờ", "Thời gian, các ngày trong tuần và đo độ dài cm", "⏰", "Ứng dụng thực tế đời sống"),

        // VIETNAMESE TOPICS
        LessonTopic("v1", Subject.VIETNAMESE, "Bảng Chữ Cái & Dấu Thanh", "Học phát âm bảng chữ cái và 5 thanh điệu tiếng Việt", "🅰️", "A, Ă, Â, B, C... Huyền, Sắc, Hỏi, Ngã, Nặng"),
        LessonTopic("v2", Subject.VIETNAMESE, "Đánh Vần & Ghép Âm", "Thực hành ghép phụ âm đầu với vần để tạo từ", "🍐", "Ví dụ: l + ê = lê, c + á = cá"),
        LessonTopic("v3", Subject.VIETNAMESE, "Phân Biệt Vần Khó", "Vượt qua thử thách với các vần ong/ông, anh/ach, en/eng", "🧩", "Bài tập tránh nhầm lẫn chính tả"),

        // ENGLISH TOPICS
        LessonTopic("e1", Subject.ENGLISH, "Numbers (Số Đếm)", "Học đếm tiếng Anh vui từ một tới mười", "🔟", "Numbers 1-10"),
        LessonTopic("e2", Subject.ENGLISH, "My Family (Gia Đình)", "Từ vựng về các thành viên yêu thương trong nhà", "🏡", "Father, Mother, Brother, Sister, Baby"),
        LessonTopic("e3", Subject.ENGLISH, "Cute Animals (Động Vật)", "Tên gọi các loài thú nuôi và động vật rừng quen thuộc", "🐶", "Cat, Dog, Bird, Fish, Monkey, Lion"),
        LessonTopic("e4", Subject.ENGLISH, "Sweet Colors (Màu Sắc)", "Phát âm các mảng màu rực rỡ xung quanh bé", "🎨", "Red, Blue, Green, Yellow, Orange, Pink")
    )

    // Mathematics Questions
    val mathQuestions = listOf(
        MathGameQuestion(
            id = "mq1",
            type = QuestionType.COUNTING,
            questionPrompt = "Hãy đếm số lượng quả táo bên dưới rồi chọn số đúng:",
            optionA = "3", optionB = "5", optionC = "4", optionD = "6",
            correctAnswer = "5",
            illustrationText = "🍎🍎🍎🍎🍎",
            speechPrompt = "Hãy đếm số lượng quả táo bên dưới rồi chọn số đúng"
        ),
        MathGameQuestion(
            id = "mq2",
            type = QuestionType.COMPARISON,
            questionPrompt = "Hãy so sánh hai số:  8  ...  5.  Dấu nào là đúng?",
            optionA = "> (Lớn hơn)", optionB = "< (Nhỏ hơn)", optionC = "= (Bằng nhau)", optionD = "Không xác định",
            correctAnswer = "> (Lớn hơn)",
            speechPrompt = "Tám lớn hơn hay nhỏ hơn năm nào?"
        ),
        MathGameQuestion(
            id = "mq3",
            type = QuestionType.ARITHMETIC,
            questionPrompt = "Bạn Sóc có 4 hạt dẻ, mẹ cho thêm 3 hạt dẻ. Hỏi bạn Sóc có tất cả bao nhiêu hạt dẻ?",
            optionA = "6", optionB = "7", optionC = "8", optionD = "9",
            correctAnswer = "7",
            illustrationText = "🌰🌰🌰🌰 + 🌰🌰🌰",
            speechPrompt = "Bạn Sóc có bốn hạt dẻ, mẹ cho thêm ba hạt dẻ. Hỏi sóc có tất cả mấy hạt dẻ?"
        ),
        MathGameQuestion(
            id = "mq4",
            type = QuestionType.ARITHMETIC,
            questionPrompt = "Tính nhẩm phép tính sau: 10 - 4 = ?",
            optionA = "5", optionB = "6", optionC = "7", optionD = "4",
            correctAnswer = "6",
            speechPrompt = "Mười trừ bốn bằng mấy bé ơi?"
        ),
        MathGameQuestion(
            id = "mq5",
            type = QuestionType.GEOMETRY,
            questionPrompt = "Hình dạng của chiếc bánh trưng xanh ngày Tết là hình gì?",
            optionA = "Hình Tròn", optionB = "Hình Tam Giác", optionC = "Hình Vuông", optionD = "Hình Chữ Nhật",
            correctAnswer = "Hình Vuông",
            speechPrompt = "Hình dạng của chiếc bánh trưng xanh ngày Tết là hình gì?"
        ),
        MathGameQuestion(
            id = "mq6",
            type = QuestionType.MEASUREMENT,
            questionPrompt = "Một tuần lễ có bao nhiêu ngày?",
            optionA = "5 ngày", optionB = "6 ngày", optionC = "7 ngày", optionD = "8 ngày",
            correctAnswer = "7 ngày",
            speechPrompt = "Một tuần lễ có bao nhiêu ngày?"
        ),
        MathGameQuestion(
            id = "mq7",
            type = QuestionType.ARITHMETIC,
            questionPrompt = "Tính nhẩm nhanh: 12 + 6 = ?",
            optionA = "16", optionB = "17", optionC = "18", optionD = "19",
            correctAnswer = "18",
            speechPrompt = "Mười hai cộng sáu bằng bao nhiêu?"
        ),
        MathGameQuestion(
            id = "mq8",
            type = QuestionType.GEOMETRY,
            questionPrompt = "Mặt trời rực rỡ chiếu sáng bầu trời có hình dáng giống hình gì?",
            optionA = "Hình Tròn", optionB = "Hình Tam Giác", optionC = "Hình Chữ Nhật", optionD = "Hình Vuông",
            correctAnswer = "Hình Tròn",
            speechPrompt = "Mặt trời rực rỡ có hình gì nào?"
        ),
        MathGameQuestion(
            id = "mq9",
            type = QuestionType.MEASUREMENT,
            questionPrompt = "Đồng hồ chỉ kim ngắn vào số 9, kim dài vào số 12. Hỏi là mấy giờ đúng?",
            optionA = "9 giờ đúng", optionB = "12 giờ đúng", optionC = "3 giờ đúng", optionD = "6 giờ đúng",
            correctAnswer = "9 giờ đúng",
            speechPrompt = "Đồng hồ có kim ngắn chỉ số chín, kim dài chỉ số mười hai. Là mấy giờ đúng hả bé?"
        ),
        MathGameQuestion(
            id = "mq10",
            type = QuestionType.COMPARISON,
            questionPrompt = "Trọng lượng sô cô la: 15 cm có dài hơn 10 cm không?",
            optionA = "Có dài hơn", optionB = "Bằng nhau", optionC = "Ngắn hơn", optionD = "Không xác định",
            correctAnswer = "Có dài hơn",
            speechPrompt = "Mười lăm xăng ti mét có dài hơn mười xăng ti mét không?"
        )
    )

    // Vietnamese Word Spelling Games
    val vietnameseWordGames = listOf(
        VietnameseWordGame(
            id = "vG1",
            targetWord = "CON CÁ",
            clueImageDesc = "🐟",
            incompleteWord = "CON C_",
            missingOption1 = "A",
            missingOption2 = "Á",
            missingOptionChosen = "Á",
            syllableClue = "Ă/À/Á",
            helpText = "Con vật bơi lội dưới nước rất nhanh là cá chép."
        ),
        VietnameseWordGame(
            id = "vG2",
            targetWord = "CÁI CÒ",
            clueImageDesc = "🦢",
            incompleteWord = "CÁI C_",
            missingOption1 = "O",
            missingOption2 = "Ò",
            missingOptionChosen = "Ò",
            syllableClue = "O/Ò/Ó",
            helpText = "Con cò có bộ lông trắng, bay lả bay la đón gió đồng."
        ),
        VietnameseWordGame(
            id = "vG3",
            targetWord = "CHIM SẺ",
            clueImageDesc = "🐦",
            incompleteWord = "CHIM S_",
            missingOption1 = "E",
            missingOption2 = "Ẻ",
            missingOptionChosen = "Ẻ",
            syllableClue = "E/È/Ẻ",
            helpText = "Chim sẻ hót líu lo đầu cành tre đón sớm mai."
        ),
        VietnameseWordGame(
            id = "vG4",
            targetWord = "QUẢ ME",
            clueImageDesc = "🥝",
            incompleteWord = "QUẢ M_",
            missingOption1 = "E",
            missingOption2 = "Ê",
            missingOptionChosen = "E",
            syllableClue = "E/Ê",
            helpText = "Quả dẹt dài, khi chín ăn chua chua ngọt ngọt rất thích."
        ),
        VietnameseWordGame(
            id = "vG5",
            targetWord = "CHONG CHÓNG",
            clueImageDesc = "🎡",
            incompleteWord = "CHONG CH_",
            missingOption1 = "ÓNG",
            missingOption2 = "ÔNG",
            missingOptionChosen = "ÓNG",
            syllableClue = "ONG/ÓNG",
            helpText = "Đồ chơi quay tròn vù vù trong làn gió chiều lộng lẫy."
        ),
        VietnameseWordGame(
            id = "vG6",
            targetWord = "HỌC HÀNH",
            clueImageDesc = "📚",
            incompleteWord = "HỌC H_",
            missingOption1 = "ANH",
            missingOption2 = "ÀNH",
            missingOptionChosen = "ÀNH",
            syllableClue = "ANH/ÀNH",
            helpText = "Các bé hằng ngày đến lớp để học tập chăm ngoan."
        ),
        VietnameseWordGame(
            id = "vG7",
            targetWord = "CÂY KHẾ",
            clueImageDesc = "⭐",
            incompleteWord = "CÂY KH_",
            missingOption1 = "Ẻ",
            missingOption2 = "Ế",
            missingOptionChosen = "Ế",
            syllableClue = "Ê/Ế",
            helpText = "Cây quả chia làm năm múi, ăn chua chua ngọt vàng mọng như ngôi sao lẻ."
        )
    )

    // English Vocabulary Cards for children
    val englishVocables = listOf(
        // Animals
        EnglishVocabCard("Cat", "Con mèo", "Animals", "🐱"),
        EnglishVocabCard("Dog", "Con chó", "Animals", "🐶"),
        EnglishVocabCard("Bird", "Con chim", "Animals", "🐦"),
        EnglishVocabCard("Fish", "Con cá", "Animals", "🐟"),
        EnglishVocabCard("Lion", "Sư tử", "Animals", "🦁"),
        EnglishVocabCard("Monkey", "Con khỉ", "Animals", "🐵"),
        
        // Colors
        EnglishVocabCard("Red", "Màu đỏ", "Colors", "🔴"),
        EnglishVocabCard("Blue", "Màu xanh dương", "Colors", "🔵"),
        EnglishVocabCard("Green", "Màu xanh lá", "Colors", "🟢"),
        EnglishVocabCard("Yellow", "Màu vàng", "Colors", "🟡"),
        EnglishVocabCard("Orange", "Màu cam", "Colors", "🟠"),
        EnglishVocabCard("Pink", "Màu hồng", "Colors", "🌸"),

        // Family
        EnglishVocabCard("Father", "Bố", "Family", "👨"),
        EnglishVocabCard("Mother", "Mẹ", "Family", "👩"),
        EnglishVocabCard("Brother", "Anh/Em trai", "Family", "👦"),
        EnglishVocabCard("Sister", "Chị/Em gái", "Family", "👧"),
        EnglishVocabCard("Baby", "Em bé", "Family", "👶"),

        // Numbers
        EnglishVocabCard("One", "Số một (1)", "Numbers", "①"),
        EnglishVocabCard("Two", "Số hai (2)", "Numbers", "②"),
        EnglishVocabCard("Three", "Số ba (3)", "Numbers", "③"),
        EnglishVocabCard("Four", "Số bốn (4)", "Numbers", "④"),
        EnglishVocabCard("Five", "Số năm (5)", "Numbers", "⑤"),
        EnglishVocabCard("Six", "Số sáu (6)", "Numbers", "⑥"),
        EnglishVocabCard("Seven", "Số bảy (7)", "Numbers", "⑦"),
        EnglishVocabCard("Eight", "Số tám (8)", "Numbers", "⑧"),
        EnglishVocabCard("Nine", "Số chín (9)", "Numbers", "⑨"),
        EnglishVocabCard("Ten", "Số mười (10)", "Numbers", "⑩")
    )
}
