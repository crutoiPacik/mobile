package com.example.mobileapp.data.model

data class EducationCenter(
    val id: Int,
    val name: String,
    val address: String,
    val phone: String,
    val email: String,
    val website: String,
    val description: String,
    val programs: List<String>,
    val workingHours: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String = "",
    val rating: Double = 0.0,
    val reviewsCount: Int = 0
)

object EducationCenterRepository {
    fun getAllCenters(): List<EducationCenter> = listOf(
        EducationCenter(
            id = 1,
            name = "Центр дополнительного образования \"Знание\"",
            address = "ул. Ленина, 15, Москва",
            phone = "+7 (495) 123-45-67",
            email = "info@znanie-center.ru",
            website = "www.znanie-center.ru",
            description = "Современный образовательный центр, специализирующийся на подготовке к экзаменам и повышении квалификации. Мы предлагаем качественное образование с использованием инновационных методик обучения.",
            programs = listOf(
                "Подготовка к ЕГЭ",
                "Подготовка к ОГЭ", 
                "Курсы программирования",
                "Изучение иностранных языков",
                "Математика для всех уровней",
                "Физика и химия"
            ),
            workingHours = "Пн-Пт: 9:00-21:00, Сб-Вс: 10:00-18:00",
            latitude = 55.7558,
            longitude = 37.6176,
            rating = 4.8,
            reviewsCount = 127
        ),
        EducationCenter(
            id = 2,
            name = "Академия \"Будущее\"",
            address = "пр. Мира, 42, Москва",
            phone = "+7 (495) 234-56-78",
            email = "contact@budushee-academy.ru",
            website = "www.budushee-academy.ru",
            description = "Инновационная академия, объединяющая традиционные методы обучения с современными технологиями. Наша цель - подготовить студентов к успешной карьере в быстро меняющемся мире.",
            programs = listOf(
                "IT-курсы",
                "Дизайн и графика",
                "Маркетинг и реклама",
                "Бизнес-аналитика",
                "Веб-разработка",
                "Мобильная разработка"
            ),
            workingHours = "Пн-Пт: 8:00-22:00, Сб-Вс: 9:00-20:00",
            latitude = 55.7617,
            longitude = 37.6256,
            rating = 4.9,
            reviewsCount = 89
        ),
        EducationCenter(
            id = 3,
            name = "Учебный центр \"Эксперт\"",
            address = "ул. Тверская, 8, Москва",
            phone = "+7 (495) 345-67-89",
            email = "info@expert-center.ru",
            website = "www.expert-center.ru",
            description = "Профессиональный учебный центр с многолетним опытом подготовки специалистов различных направлений. Мы гордимся высоким качеством образования и индивидуальным подходом к каждому студенту.",
            programs = listOf(
                "Бухгалтерский учет",
                "1С: Предприятие",
                "Кадровое делопроизводство",
                "Финансовый анализ",
                "Управление проектами",
                "Психология управления"
            ),
            workingHours = "Пн-Пт: 9:00-20:00, Сб: 10:00-16:00",
            latitude = 55.7522,
            longitude = 37.6156,
            rating = 4.7,
            reviewsCount = 156
        ),
        EducationCenter(
            id = 4,
            name = "Школа \"Интеллект\"",
            address = "ул. Арбат, 25, Москва",
            phone = "+7 (495) 456-78-90",
            email = "school@intellect-school.ru",
            website = "www.intellect-school.ru",
            description = "Частная школа с углубленным изучением точных наук. Мы готовим будущих ученых, инженеров и IT-специалистов с детства, развивая логическое мышление и творческие способности.",
            programs = listOf(
                "Математика для школьников",
                "Физика и астрономия",
                "Химия и биология",
                "Информатика и программирование",
                "Робототехника",
                "Научные проекты"
            ),
            workingHours = "Пн-Пт: 8:00-19:00, Сб: 9:00-15:00",
            latitude = 55.7520,
            longitude = 37.5926,
            rating = 4.9,
            reviewsCount = 203
        ),
        EducationCenter(
            id = 5,
            name = "Центр языков \"Полиглот\"",
            address = "ул. Кузнецкий мост, 12, Москва",
            phone = "+7 (495) 567-89-01",
            email = "info@polyglot-center.ru",
            website = "www.polyglot-center.ru",
            description = "Специализированный центр изучения иностранных языков. Мы используем коммуникативную методику и современные технологии для эффективного изучения языков в комфортной атмосфере.",
            programs = listOf(
                "Английский язык",
                "Немецкий язык",
                "Французский язык",
                "Испанский язык",
                "Китайский язык",
                "Японский язык"
            ),
            workingHours = "Пн-Пт: 9:00-21:00, Сб-Вс: 10:00-18:00",
            latitude = 55.7617,
            longitude = 37.6256,
            rating = 4.8,
            reviewsCount = 178
        )
    )
    
    fun getCenterById(id: Int): EducationCenter? {
        return getAllCenters().find { it.id == id }
    }
    
    fun getCentersNearby(latitude: Double, longitude: Double, radiusKm: Double = 5.0): List<EducationCenter> {
        return getAllCenters().filter { center ->
            val distance = calculateDistance(latitude, longitude, center.latitude, center.longitude)
            distance <= radiusKm
        }
    }
    
    private fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val earthRadius = 6371.0 // Радиус Земли в километрах
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
        return earthRadius * c
    }
}


