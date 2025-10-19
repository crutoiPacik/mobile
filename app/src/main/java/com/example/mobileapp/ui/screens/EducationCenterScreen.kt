package com.example.mobileapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobileapp.data.model.EducationCenter
import com.example.mobileapp.ui.theme.MobileAppTheme

@Composable
fun EducationCenterScreen(
    center: EducationCenter,
    onBackClick: () -> Unit = {},
    onCallClick: (String) -> Unit = {},
    onEmailClick: (String) -> Unit = {},
    onWebsiteClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Заголовок с кнопкой назад
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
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
                text = "Образовательный центр",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D3748)
            )
            
            Spacer(modifier = Modifier.width(80.dp))
        }
        
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Название центра
                Text(
                    text = center.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2D3748)
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Рейтинг
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(5) { index ->
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < center.rating.toInt()) Color(0xFFFFD700) else Color(0xFFE2E8F0),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${center.rating} (${center.reviewsCount} отзывов)",
                        fontSize = 14.sp,
                        color = Color(0xFF718096)
                    )
                }
            }
            
            item {
                // Описание
                InfoCard(
                    title = "О центре",
                    content = center.description
                )
            }
            
            item {
                // Программы обучения
                ProgramsCard(programs = center.programs)
            }
            
            item {
                // Контактная информация
                ContactInfoCard(
                    center = center,
                    onCallClick = onCallClick,
                    onEmailClick = onEmailClick,
                    onWebsiteClick = onWebsiteClick
                )
            }
            
            item {
                // Режим работы
                InfoCard(
                    title = "Режим работы",
                    content = center.workingHours
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun InfoCard(
    title: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7FAFC))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D3748)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = content,
                fontSize = 16.sp,
                color = Color(0xFF4A5568),
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun ProgramsCard(
    programs: List<String>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7FAFC))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Программы обучения",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D3748)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            programs.forEach { program ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF10B981),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = program,
                        fontSize = 16.sp,
                        color = Color(0xFF4A5568)
                    )
                }
            }
        }
    }
}

@Composable
fun ContactInfoCard(
    center: EducationCenter,
    onCallClick: (String) -> Unit,
    onEmailClick: (String) -> Unit,
    onWebsiteClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7FAFC))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Контактная информация",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D3748)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Адрес
            ContactItem(
                icon = Icons.Default.LocationOn,
                text = center.address,
                onClick = { /* Можно добавить открытие карт */ }
            )
            
            // Телефон
            ContactItem(
                icon = Icons.Default.Phone,
                text = center.phone,
                onClick = { onCallClick(center.phone) }
            )
            
            // Email
            ContactItem(
                icon = Icons.Default.Email,
                text = center.email,
                onClick = { onEmailClick(center.email) }
            )
            
            // Веб-сайт
            ContactItem(
                icon = Icons.Default.Language,
                text = center.website,
                onClick = { onWebsiteClick(center.website) }
            )
        }
    }
}

@Composable
fun ContactItem(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFFE53E3E),
            modifier = Modifier.size(20.dp)
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Text(
            text = text,
            fontSize = 16.sp,
            color = Color(0xFF4A5568),
            modifier = Modifier.weight(1f)
        )
        
        TextButton(onClick = onClick) {
            Text(
                text = "Открыть",
                color = Color(0xFFE53E3E),
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EducationCenterScreenPreview() {
    MobileAppTheme {
        val center = EducationCenter(
            id = 1,
            name = "Центр дополнительного образования \"Знание\"",
            address = "ул. Ленина, 15, Москва",
            phone = "+7 (495) 123-45-67",
            email = "info@znanie-center.ru",
            website = "www.znanie-center.ru",
            description = "Современный образовательный центр, специализирующийся на подготовке к экзаменам и повышении квалификации.",
            programs = listOf("Подготовка к ЕГЭ", "Курсы программирования", "Изучение иностранных языков"),
            workingHours = "Пн-Пт: 9:00-21:00, Сб-Вс: 10:00-18:00",
            latitude = 55.7558,
            longitude = 37.6176,
            rating = 4.8,
            reviewsCount = 127
        )
        EducationCenterScreen(center = center)
    }
}


