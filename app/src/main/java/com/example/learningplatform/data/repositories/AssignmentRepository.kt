package com.example.learningplatform.data.repositories

import com.example.learningplatform.data.CourseService
import com.example.learningplatform.data.ModuleService
import com.example.learningplatform.data.dataclasses.CourseElement
import javax.inject.Inject

class AssignmentRepository @Inject constructor(
    private val courseApiService: CourseService,
    private val moduleApiService: ModuleService
) {
    suspend fun fetchCourseContent(courseId: Int): List<CourseElement> {
        val response = courseApiService.getCourseElements(courseId)
        if (response.isSuccessful) {
            response.body()?.let {
                // Return the list of course elements
                return it
            }
        }
        // If the response is not successful, handle the error
        throw Exception("Failed to fetch course content, response code: ${response.code()}, message: ${response.message()}")
    }
}