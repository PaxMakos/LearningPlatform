package com.example.learningplatform.data.dataclasses

data class CourseElementsResponse(
    val status: String,
    val elements: List<CourseElement>
)

data class CourseElement(
    val id: Int,
    val name: String,
    val quiz: Boolean,
    val order_number: Int
)

data class CourseModulesResponse(
    val status: String,
    val modules: List<CourseModule>
)

data class CourseModule (
    val module_ID: Int,
    val module_name: String,
    val order_number: Int
)

data class CourseQuizzesResponse(
    val status: String,
    val quizzes: List<CourseQuiz>
)

data class CourseQuiz (
    val quiz_ID: Int,
    val quiz_name: String,
    val order_number: Int
)

data class ModuleLessonsResponse(
    val status: String,
    val lessons: List<ModuleLesson>
)

data class ModuleLesson (
    val lesson_ID: Int,
    val lesson_name: String,
    val order_number: Int
)
