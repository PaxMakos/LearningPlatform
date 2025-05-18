package com.example.learningplatform.data.dataclasses

data class QuizzesResponse(
    val status: String,
    val quizzes: List<Quiz>
)

data class QuizResponse(
    val status: String,
    val quiz: Quiz
)

data class Quiz (
    val quiz_ID: Int,
    val quiz_name: String,
    val quiz_description: String?,
    val quiz_questions: Int,
    val quiz_pass_mark: Int
)