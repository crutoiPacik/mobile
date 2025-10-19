package com.example.mobileapp.data.model

data class Question(
    val id: Int,
    val courseId: Int,
    val questionText: String,
    val correctAnswer: String,
    val explanation: String = ""
)

object QuestionRepository {
    fun getQuestionsForCourse(courseId: Int): List<Question> {
        return when (courseId) {
            1 -> getDiscreteMathQuestions()
            2 -> getProbabilityQuestions()
            3 -> getLinearAlgebraQuestions()
            4 -> getMathematicalAnalysisQuestions()
            5 -> getPhysicsQuestions()
            6 -> getProgrammingQuestions()
            7 -> getDatabaseQuestions()
            else -> getDiscreteMathQuestions()
        }
    }
    
    private fun getDiscreteMathQuestions(): List<Question> = listOf(
        Question(
            id = 1,
            courseId = 1,
            questionText = "В новом посёлке 7 домиков. Они уже стоят, а дорожки надо проложить. Нужно выбрать план, при котором бульдозер сможет расчистить все дорожки, проходя по каждой по одному разу и вернуться в начальную точку. Все варианты.",
            correctAnswer = "эйлеров цикл"
        ),
        Question(
            id = 2,
            courseId = 1,
            questionText = "Сколько существует способов расставить 5 различных книг на полке?",
            correctAnswer = "120"
        ),
        Question(
            id = 3,
            courseId = 1,
            questionText = "Что такое множество в дискретной математике?",
            correctAnswer = "коллекция элементов"
        ),
        Question(
            id = 4,
            courseId = 1,
            questionText = "Сколько подмножеств у множества из 3 элементов?",
            correctAnswer = "8"
        ),
        Question(
            id = 5,
            courseId = 1,
            questionText = "Что такое граф в дискретной математике?",
            correctAnswer = "множество вершин и рёбер"
        )
    )
    
    private fun getProbabilityQuestions(): List<Question> = listOf(
        Question(
            id = 6,
            courseId = 2,
            questionText = "Какова вероятность выпадения четного числа при броске игральной кости?",
            correctAnswer = "1/2"
        ),
        Question(
            id = 7,
            courseId = 2,
            questionText = "В урне 5 белых и 3 черных шара. Какова вероятность вытащить белый шар?",
            correctAnswer = "5/8"
        ),
        Question(
            id = 8,
            courseId = 2,
            questionText = "Что такое математическое ожидание?",
            correctAnswer = "среднее значение"
        ),
        Question(
            id = 9,
            courseId = 2,
            questionText = "Какова вероятность выпадения двух шестерок при броске двух костей?",
            correctAnswer = "1/36"
        ),
        Question(
            id = 10,
            courseId = 2,
            questionText = "Что такое дисперсия случайной величины?",
            correctAnswer = "мера разброса"
        )
    )
    
    private fun getLinearAlgebraQuestions(): List<Question> = listOf(
        Question(
            id = 11,
            courseId = 3,
            questionText = "Что такое определитель матрицы 2x2?",
            correctAnswer = "ad-bc"
        ),
        Question(
            id = 12,
            courseId = 3,
            questionText = "Что такое ранг матрицы?",
            correctAnswer = "максимальное число линейно независимых строк"
        ),
        Question(
            id = 13,
            courseId = 3,
            questionText = "Что такое собственный вектор матрицы?",
            correctAnswer = "ненулевой вектор"
        ),
        Question(
            id = 14,
            courseId = 3,
            questionText = "Как найти обратную матрицу?",
            correctAnswer = "через алгебраические дополнения"
        ),
        Question(
            id = 15,
            courseId = 3,
            questionText = "Что такое линейная комбинация векторов?",
            correctAnswer = "сумма векторов с коэффициентами"
        )
    )
    
    private fun getMathematicalAnalysisQuestions(): List<Question> = listOf(
        Question(
            id = 16,
            courseId = 4,
            questionText = "Что такое производная функции в точке?",
            correctAnswer = "предел отношения приращений"
        ),
        Question(
            id = 17,
            courseId = 4,
            questionText = "Что такое интеграл функции?",
            correctAnswer = "площадь под кривой"
        ),
        Question(
            id = 18,
            courseId = 4,
            questionText = "Что такое предел функции?",
            correctAnswer = "значение к которому стремится функция"
        ),
        Question(
            id = 19,
            courseId = 4,
            questionText = "Что такое непрерывность функции?",
            correctAnswer = "отсутствие разрывов"
        ),
        Question(
            id = 20,
            courseId = 4,
            questionText = "Что такое ряд Тейлора?",
            correctAnswer = "разложение функции в степенной ряд"
        )
    )
    
    private fun getPhysicsQuestions(): List<Question> = listOf(
        Question(
            id = 21,
            courseId = 5,
            questionText = "Какой закон описывает движение тела под действием силы?",
            correctAnswer = "второй закон ньютона"
        ),
        Question(
            id = 22,
            courseId = 5,
            questionText = "Что такое импульс тела?",
            correctAnswer = "произведение массы на скорость"
        ),
        Question(
            id = 23,
            courseId = 5,
            questionText = "Что такое кинетическая энергия?",
            correctAnswer = "энергия движения"
        ),
        Question(
            id = 24,
            courseId = 5,
            questionText = "Что такое потенциальная энергия?",
            correctAnswer = "энергия положения"
        ),
        Question(
            id = 25,
            courseId = 5,
            questionText = "Что такое закон сохранения энергии?",
            correctAnswer = "энергия не создается и не уничтожается"
        )
    )
    
    private fun getProgrammingQuestions(): List<Question> = listOf(
        Question(
            id = 26,
            courseId = 6,
            questionText = "Что такое переменная в программировании?",
            correctAnswer = "контейнер для данных"
        ),
        Question(
            id = 27,
            courseId = 6,
            questionText = "Что такое цикл в программировании?",
            correctAnswer = "повторение блока кода"
        ),
        Question(
            id = 28,
            courseId = 6,
            questionText = "Что такое функция в программировании?",
            correctAnswer = "блок кода с именем"
        ),
        Question(
            id = 29,
            courseId = 6,
            questionText = "Что такое массив в программировании?",
            correctAnswer = "коллекция элементов"
        ),
        Question(
            id = 30,
            courseId = 6,
            questionText = "Что такое рекурсия в программировании?",
            correctAnswer = "функция вызывает сама себя"
        )
    )
    
    private fun getDatabaseQuestions(): List<Question> = listOf(
        Question(
            id = 31,
            courseId = 7,
            questionText = "Что такое SQL запрос SELECT?",
            correctAnswer = "выборка данных"
        ),
        Question(
            id = 32,
            courseId = 7,
            questionText = "Что такое первичный ключ в базе данных?",
            correctAnswer = "уникальный идентификатор"
        ),
        Question(
            id = 33,
            courseId = 7,
            questionText = "Что такое внешний ключ в базе данных?",
            correctAnswer = "ссылка на другую таблицу"
        ),
        Question(
            id = 34,
            courseId = 7,
            questionText = "Что такое нормализация базы данных?",
            correctAnswer = "устранение избыточности"
        ),
        Question(
            id = 35,
            courseId = 7,
            questionText = "Что такое транзакция в базе данных?",
            correctAnswer = "последовательность операций"
        )
    )
}
