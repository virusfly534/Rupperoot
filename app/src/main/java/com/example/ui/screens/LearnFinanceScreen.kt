package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonEntity
import com.example.data.QuizQuestion
import com.example.ui.RupeeRootsViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnFinanceScreen(
    viewModel: RupeeRootsViewModel,
    lessons: List<LessonEntity>
) {
    var activeReadingLesson by remember { mutableStateOf<LessonEntity?>(null) }
    val activeQuizLesson by viewModel.activeLessonForQuiz.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Learn Financial Roots 📚", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Hero Banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = NavyDark)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(GoldAccent),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.School, contentDescription = null, tint = NavyDark, modifier = Modifier.size(32.dp))
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {
                            Text(
                                text = "Youth Financial Curriculum",
                                style = MaterialTheme.typography.labelMedium.copy(color = Color.White.copy(alpha = 0.7f))
                            )
                            Text(
                                text = "Master Money Skills 🌱",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                            Text(
                                text = "Bite-sized lessons & quizzes for ages 10–18",
                                style = MaterialTheme.typography.labelSmall.copy(color = GoldAccent)
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Modules & Quizzes (${lessons.size})",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }

            items(lessons) { lesson ->
                LessonCardItem(
                    lesson = lesson,
                    onReadClick = { activeReadingLesson = lesson },
                    onQuizClick = { viewModel.openQuizDialog(lesson) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // Lesson Reader Modal
    activeReadingLesson?.let { lesson ->
        LessonReaderDialog(
            lesson = lesson,
            onDismiss = { activeReadingLesson = null },
            onStartQuiz = {
                activeReadingLesson = null
                viewModel.openQuizDialog(lesson)
            }
        )
    }

    // Quiz Dialog
    activeQuizLesson?.let { lesson ->
        QuizModalDialog(
            lesson = lesson,
            onDismiss = { viewModel.dismissQuizDialog() },
            onQuizSubmit = { score ->
                viewModel.submitQuizScore(lesson.id, score, lesson.title)
            }
        )
    }
}

@Composable
fun LessonCardItem(
    lesson: LessonEntity,
    onReadClick: () -> Unit,
    onQuizClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onReadClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (lesson.isCompleted) EmeraldContainer.copy(alpha = 0.4f) else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = EmeraldContainer
                ) {
                    Text(
                        text = "${lesson.category} • ${lesson.readingTimeMinutes} min read",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = OnEmeraldContainer
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                if (lesson.isCompleted) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldPrimary, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${lesson.quizScore}% Score",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = EmeraldDark)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = lesson.summary,
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onReadClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Read Lesson")
                }

                Button(
                    onClick = onQuizClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (lesson.isCompleted) GoldAccent else EmeraldPrimary
                    )
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null, tint = if (lesson.isCompleted) NavyDark else Color.White, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (lesson.isCompleted) "Retake Quiz" else "Take Quiz", color = if (lesson.isCompleted) NavyDark else Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun LessonReaderDialog(
    lesson: LessonEntity,
    onDismiss: () -> Unit,
    onStartQuiz: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(lesson.title, fontWeight = FontWeight.Bold)
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = EmeraldContainer
                ) {
                    Text(
                        text = "Category: ${lesson.category} • ${lesson.readingTimeMinutes} Minutes",
                        style = MaterialTheme.typography.labelSmall.copy(color = OnEmeraldContainer, fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Text(
                    text = lesson.content,
                    style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onStartQuiz,
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
            ) {
                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Start Quiz Challenge (+100 XP)")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun QuizModalDialog(
    lesson: LessonEntity,
    onDismiss: () -> Unit,
    onQuizSubmit: (score: Int) -> Unit
) {
    val sampleQuestions = remember(lesson.id) {
        when (lesson.id) {
            1L -> listOf(
                QuizQuestion(
                    id = 1,
                    lessonId = 1,
                    questionText = "Which of the following is considered a NEED rather than a WANT?",
                    options = listOf("Video game console", "School textbooks", "Branded sneakers", "Movie cinema ticket"),
                    correctOptionIndex = 1,
                    explanation = "School textbooks are essential for education (Need). Video games and cinema tickets are Wants!"
                ),
                QuizQuestion(
                    id = 2,
                    lessonId = 1,
                    questionText = "What question should you ask yourself before spending pocket money?",
                    options = listOf("Is this on sale?", "Will I be okay tomorrow without this item?", "Do my friends have it?", "Is it expensive?"),
                    correctOptionIndex = 1,
                    explanation = "Asking 'Will I be okay tomorrow without this?' helps separate true Needs from Wants."
                )
            )
            2L -> listOf(
                QuizQuestion(
                    id = 1,
                    lessonId = 2,
                    questionText = "What is compound interest?",
                    options = listOf("Interest paid only on original principal", "Interest earned on both principal and accumulated interest", "A fee paid to open a bank account", "Tax charged on shopping"),
                    correctOptionIndex = 1,
                    explanation = "Compound interest lets your savings grow faster because interest earns interest!"
                ),
                QuizQuestion(
                    id = 2,
                    lessonId = 2,
                    questionText = "If you save early in life, what happens to your compound growth?",
                    options = listOf("It slows down", "It stays constant", "It grows into a much larger snowball", "It disappears"),
                    correctOptionIndex = 2,
                    explanation = "Time is the secret ingredient of compound growth—starting young multiplies savings!"
                )
            )
            else -> listOf(
                QuizQuestion(
                    id = 1,
                    lessonId = 3,
                    questionText = "Under the 50/30/20 rule, how much of your allowance should go to Savings?",
                    options = listOf("50%", "30%", "20%", "10%"),
                    correctOptionIndex = 2,
                    explanation = "20% is recommended for savings goals and emergency roots!"
                )
            )
        }
    }

    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var isSubmitted by remember { mutableStateOf(false) }
    var correctAnswersCount by remember { mutableIntStateOf(0) }

    val currentQ = sampleQuestions[currentQuestionIndex]

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Quiz: ${lesson.title}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(
                    text = "Question ${currentQuestionIndex + 1} of ${sampleQuestions.size}",
                    style = MaterialTheme.typography.labelSmall.copy(color = EmeraldPrimary, fontWeight = FontWeight.Bold)
                )

                Text(
                    text = currentQ.questionText,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    currentQ.options.forEachIndexed { index, option ->
                        val isSelected = selectedOption == index
                        val isCorrect = index == currentQ.correctOptionIndex

                        val containerColor = when {
                            isSubmitted && isCorrect -> EmeraldContainer
                            isSubmitted && isSelected && !isCorrect -> RedExpense.copy(alpha = 0.2f)
                            isSelected -> MaterialTheme.colorScheme.surfaceVariant
                            else -> MaterialTheme.colorScheme.surface
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isSubmitted) { selectedOption = index },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, EmeraldPrimary) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { if (!isSubmitted) selectedOption = index }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }

                if (isSubmitted) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedOption == currentQ.correctOptionIndex) EmeraldContainer else RedExpense.copy(alpha = 0.15f)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = if (selectedOption == currentQ.correctOptionIndex) "Correct! 🎉" else "Incorrect ❌",
                                fontWeight = FontWeight.Bold,
                                color = if (selectedOption == currentQ.correctOptionIndex) OnEmeraldContainer else RedExpense
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(currentQ.explanation, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        },
        confirmButton = {
            if (!isSubmitted) {
                Button(
                    onClick = {
                        if (selectedOption != -1) {
                            isSubmitted = true
                            if (selectedOption == currentQ.correctOptionIndex) {
                                correctAnswersCount++
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                    enabled = selectedOption != -1
                ) {
                    Text("Submit Answer")
                }
            } else {
                Button(
                    onClick = {
                        if (currentQuestionIndex < sampleQuestions.size - 1) {
                            currentQuestionIndex++
                            selectedOption = -1
                            isSubmitted = false
                        } else {
                            val finalScore = ((correctAnswersCount.toDouble() / sampleQuestions.size) * 100).toInt()
                            onQuizSubmit(finalScore)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                ) {
                    Text(if (currentQuestionIndex < sampleQuestions.size - 1) "Next Question" else "Finish & View XP")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
