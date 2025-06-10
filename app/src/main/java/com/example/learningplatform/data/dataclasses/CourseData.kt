package com.example.learningplatform.data.dataclasses

data class CourseResponse(
    val status: String,
    val course: Course
)

data class Course(
    val course_ID: Int,
    val course_name: String,
    val course_description: String?,
    val course_price: Float,
    val course_practical: Boolean?,
    val course_practical_location: String?
)