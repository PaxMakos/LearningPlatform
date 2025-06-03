package com.example.learningplatform.data.dataclasses

import java.io.File

data class LessonsResponse(
    val status: String,
    val lessons: List<Lesson>
)

data class LessonResponse(
    val status: String,
    val lesson: Lesson
)

data class Lesson(
    val lesson_ID: Int,
    val lesson_name: String,
    val lesson_content: File
)

data class LessonPreProcessed(
    val lesson_ID: Int,
    val lesson_name: String,
    val lesson_content: String
)