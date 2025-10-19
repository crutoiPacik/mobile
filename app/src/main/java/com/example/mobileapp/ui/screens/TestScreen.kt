package com.example.mobileapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobileapp.data.model.Course
import com.example.mobileapp.data.model.Question
import com.example.mobileapp.data.model.QuestionRepository
import com.example.mobileapp.ui.theme.MobileAppTheme

@Composable
fun TestScreen(
    course: Course,
    onBackClick: () -> Unit = {},
    onTestComplete: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val questions = QuestionRepository.getQuestionsForCourse(course.id)
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var userAnswer by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }
    var testCompleted by remember { mutableStateOf(false) }
    
    val currentQuestion = questions[currentQuestionIndex]
    val totalQuestions = questions.size
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        // Заголовок с кнопкой назад
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBackClick) {
                Text(
                    text = "← Назад",
                    color = Color(0xFFE53E3E),
                    fontSize = 16.sp
                )
            }
            
            Text(
                text = course.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D3748)
            )
            
            Spacer(modifier = Modifier.width(80.dp)) // Для центрирования заголовка
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Прогресс бар (5 сегментов)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            repeat(totalQuestions) { index ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (index <= currentQuestionIndex) Color(0xFFE53E3E) 
                            else Color(0xFFE2E8F0)
                        )
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        if (testCompleted) {
            // Экран завершения теста
            TestCompletionScreen(
                course = course,
                onBackClick = onBackClick
            )
        } else {
            // Текст вопроса
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF7FAFC))
            ) {
                Text(
                    text = currentQuestion.questionText,
                    modifier = Modifier.padding(24.dp),
                    fontSize = 16.sp,
                    color = Color(0xFF2D3748),
                    lineHeight = 24.sp
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Поле для ввода ответа
            OutlinedTextField(
                value = userAnswer,
                onValueChange = { 
                    userAnswer = it
                    showError = false
                },
                placeholder = {
                    Text(
                        text = "Введите ответ",
                        color = Color(0xFFA0AEC0),
                        fontSize = 16.sp
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF7FAFC),
                    unfocusedContainerColor = Color(0xFFF7FAFC),
                    focusedBorderColor = if (showError) Color(0xFFE53E3E) else Color.Transparent,
                    unfocusedBorderColor = if (showError) Color(0xFFE53E3E) else Color.Transparent,
                    cursorColor = Color(0xFF2D3748)
                ),
                singleLine = true
            )
            
            // Сообщение об ошибке
            if (showError) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Неправильный ответ. Попробуйте еще раз.",
                    color = Color(0xFFE53E3E),
                    fontSize = 14.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Кнопка "Ответить"
            Button(
                onClick = {
                    if (userAnswer.isBlank()) {
                        showError = true
                        return@Button
                    }
                    
                    val isCorrect = checkAnswer(userAnswer.trim(), currentQuestion.correctAnswer)
                    
                    if (isCorrect) {
                        if (currentQuestionIndex < totalQuestions - 1) {
                            currentQuestionIndex++
                            userAnswer = ""
                            showError = false
                        } else {
                            testCompleted = true
                        }
                    } else {
                        showError = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE53E3E)
                )
            ) {
                Text(
                    text = "Ответить",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun TestCompletionScreen(
    course: Course,
    onBackClick: () -> Unit
) {
    val uniqueCode = remember { generateUniqueCode() }
    
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Уникальный код с иконками
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "✨",
                fontSize = 24.sp
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Text(
                text = uniqueCode,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D3748)
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Text(
                text = "✨",
                fontSize = 24.sp
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Поздравление
        Text(
            text = "Поздравляю, вы прошли тест!",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF4A5568),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Сообщение о розыгрыше
        Text(
            text = "Теперь вам доступен уникальный код для участия в розыгрыше",
            fontSize = 16.sp,
            color = Color(0xFF4A5568),
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Кнопка "Главное меню"
        Button(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE53E3E)
            )
        ) {
            Text(
                text = "Главное меню",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

fun generateUniqueCode(): String {
    val letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val numbers = "0123456789"
    
    val code = StringBuilder()
    
    // Добавляем 4 буквы
    repeat(4) {
        code.append(letters.random())
    }
    
    // Добавляем 4 цифры
    repeat(4) {
        code.append(numbers.random())
    }
    
    return code.toString()
}

fun checkAnswer(userAnswer: String, correctAnswer: String): Boolean {
    val normalizedUserAnswer = userAnswer.lowercase().trim()
    val normalizedCorrectAnswer = correctAnswer.lowercase().trim()
    
    return normalizedUserAnswer == normalizedCorrectAnswer ||
           normalizedUserAnswer.contains(normalizedCorrectAnswer) ||
           normalizedCorrectAnswer.contains(normalizedUserAnswer)
}

@Preview(showBackground = true)
@Composable
fun TestScreenPreview() {
    MobileAppTheme {
        val course = Course(
            id = 1,
            title = "Дискретная математика",
            shortTitle = "Дискретная математика",
            courseNumber = "1 курс",
            imageBackground = "brown_board",
            imageText = "ДИСКРЕТНАЯ МАТЕМАТИКА"
        )
        TestScreen(course = course)
    }
}
