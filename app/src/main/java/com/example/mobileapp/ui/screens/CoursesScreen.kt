package com.example.mobileapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobileapp.data.model.Course
import com.example.mobileapp.data.model.CourseRepository
import com.example.mobileapp.ui.theme.MobileAppTheme

@Composable
fun CoursesScreen(
    onCourseClick: (Course) -> Unit = {},
    onMapClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val courses = CourseRepository.getAllCourses()
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(60.dp))
        
        // Заголовок "Курсы"
        Text(
            text = "Курсы",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2D3748),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Описание
        Text(
            text = "Для прохождения теста выберите предмет, которой вы сейчас пересдаете",
            fontSize = 16.sp,
            color = Color(0xFF718096),
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Кнопка "Карта"
        Button(
            onClick = onMapClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE53E3E)
            )
        ) {
            Text(
                text = "Карта",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Список курсов
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            items(courses) { course ->
                CourseCard(
                    course = course,
                    onClick = { onCourseClick(course) }
                )
            }
        }
    }
}

@Composable
fun CourseCard(
    course: Course,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // Изображение курса
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(getCourseBackground(course.imageBackground)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = course.imageText,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }
            
            // Описание курса
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = course.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2D3748)
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = course.courseNumber,
                    fontSize = 14.sp,
                    color = Color(0xFF718096)
                )
            }
        }
    }
}

@Composable
fun getCourseBackground(backgroundType: String): Brush {
    return when (backgroundType) {
        "brown_board" -> Brush.verticalGradient(
            colors = listOf(Color(0xFF8B4513), Color(0xFF654321))
        )
        "blue_gradient" -> Brush.verticalGradient(
            colors = listOf(Color(0xFF3B82F6), Color(0xFF1E40AF))
        )
        "green_gradient" -> Brush.verticalGradient(
            colors = listOf(Color(0xFF10B981), Color(0xFF047857))
        )
        "purple_gradient" -> Brush.verticalGradient(
            colors = listOf(Color(0xFF8B5CF6), Color(0xFF7C3AED))
        )
        "orange_gradient" -> Brush.verticalGradient(
            colors = listOf(Color(0xFFF59E0B), Color(0xFFD97706))
        )
        "dark_blue" -> Brush.verticalGradient(
            colors = listOf(Color(0xFF1E3A8A), Color(0xFF1E40AF))
        )
        "teal_gradient" -> Brush.verticalGradient(
            colors = listOf(Color(0xFF14B8A6), Color(0xFF0D9488))
        )
        else -> Brush.verticalGradient(
            colors = listOf(Color(0xFF6B7280), Color(0xFF4B5563))
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CoursesScreenPreview() {
    MobileAppTheme {
        CoursesScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun CourseCardPreview() {
    MobileAppTheme {
        val course = Course(
            id = 1,
            title = "Дискретная математика",
            shortTitle = "Дискретная математика",
            courseNumber = "1 курс",
            imageBackground = "brown_board",
            imageText = "ДИСКРЕТНАЯ МАТЕМАТИКА"
        )
        CourseCard(course = course, onClick = {})
    }
}
