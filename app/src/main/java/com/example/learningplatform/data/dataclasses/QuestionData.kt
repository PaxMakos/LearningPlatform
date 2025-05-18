package com.example.learningplatform.data.dataclasses

data class QuestionsResponse(
    val status: String,
    val questions: List<Question>
)

data class QuestionResponse(
    val status: String,
    val question: Question
)

data class Question (
    val question_ID: Int,
    val quiz: Int,
    val question_text: String,
    val answer_choices: List<String>,
    val correct_answer: String
)
