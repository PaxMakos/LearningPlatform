package com.example.learningplatform.data.repositories

import com.example.learningplatform.data.CourseService
import com.example.learningplatform.data.dataclasses.Course
import javax.inject.Inject

class CourseRepository @Inject constructor(
    private val apiService: CourseService
) {
    suspend fun fetchCourses(): List<Course> {
        val response = apiService.getCourses()
        if (response.isSuccessful) {
            response.body()?.let {
                return it
            }
        }

        // If the response is not successful, handle the error
        throw Exception("Failed to fetch courses, response code: ${response.code()}, message: ${response.message()}")
    }

    suspend fun fetchCourseDetails(courseId: Int): Course {
        val response = apiService.getCourseDetails(courseId)
        if (response.isSuccessful) {
            response.body()?.let {
                // Return the course details
                return it.course
            }
        }

        // If the response is not successful, handle the error
        throw Exception("Failed to fetch course details, response code: ${response.code()}, message: ${response.message()}")
    }
}