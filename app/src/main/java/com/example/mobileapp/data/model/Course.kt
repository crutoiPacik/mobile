package com.example.mobileapp.data.model

data class Course(
    val id: Int,
    val title: String,
    val shortTitle: String,
    val courseNumber: String,
    val imageBackground: String,
    val imageText: String,
    val description: String = ""
)

object CourseRepository {
    fun getAllCourses(): List<Course> = listOf(
        Course(
            id = 1,
            title = "Дискретная математика",
            shortTitle = "Дискретная математика",
            courseNumber = "1 курс",
            imageBackground = "brown_board",
            imageText = "ДИСКРЕТНАЯ МАТЕМАТИКА"
        ),
        Course(
            id = 2,
            title = "Теория вероятностей",
            shortTitle = "Теория вероятностей",
            courseNumber = "2 курс",
            imageBackground = "blue_gradient",
            imageText = "ТЕОРИЯ ВЕРОЯТНОСТЕЙ И МАТЕМАТИЧЕСКАЯ СТАТИСТИКА ДЛЯ ИНЖЕНЕРОВ"
        ),
        Course(
            id = 3,
            title = "Линейная алгебра",
            shortTitle = "Линейная алгебра",
            courseNumber = "1 курс",
            imageBackground = "green_gradient",
            imageText = "ЛИНЕЙНАЯ АЛГЕБРА"
        ),
        Course(
            id = 4,
            title = "Математический анализ",
            shortTitle = "Математический анализ",
            courseNumber = "1 курс",
            imageBackground = "purple_gradient",
            imageText = "МАТЕМАТИЧЕСКИЙ АНАЛИЗ"
        ),
        Course(
            id = 5,
            title = "Физика",
            shortTitle = "Физика",
            courseNumber = "1 курс",
            imageBackground = "orange_gradient",
            imageText = "ФИЗИКА"
        ),
        Course(
            id = 6,
            title = "Программирование",
            shortTitle = "Программирование",
            courseNumber = "2 курс",
            imageBackground = "dark_blue",
            imageText = "ПРОГРАММИРОВАНИЕ"
        ),
        Course(
            id = 7,
            title = "Базы данных",
            shortTitle = "Базы данных",
            courseNumber = "3 курс",
            imageBackground = "teal_gradient",
            imageText = "БАЗЫ ДАННЫХ"
        )
    )
}
