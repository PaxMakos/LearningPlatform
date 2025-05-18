package com.example.learningplatform.data.dataclasses

data class CoursesResponse(
    val status: String,
    val courses: List<Course>
)

data class CourseResponse(
    val status: String,
    val course: Course
)

data class Course(
    val couse_ID: Int,
    val course_name: String,
    val course_description: String?,
    val course_price: Float,
    val course_practical: Boolean?,
    val course_practical_location: String?
)