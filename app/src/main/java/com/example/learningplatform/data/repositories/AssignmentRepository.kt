package com.example.learningplatform.data.repositories

import com.example.learningplatform.data.CourseService
import com.example.learningplatform.data.ModuleService
import com.example.learningplatform.data.dataclasses.CourseElement
import com.example.learningplatform.data.dataclasses.ModuleLesson
import javax.inject.Inject

class AssignmentRepository @Inject constructor(
    private val courseApiService: CourseService,
    private val moduleApiService: ModuleService
) {
    suspend fun fetchCourseContent(courseId: Int): List<CourseElement> {
        val response = courseApiService.getCourseElements(courseId)
        if (response.isSuccessful) {
            response.body()?.let {
                return it
            }
        }

        throw Exception("Failed to fetch course content, response code: ${response.code()}, message: ${response.message()}")
    }

    suspend fun fetchModuleLessons(moduleId: Int): List<ModuleLesson> {
        val response = moduleApiService.getModuleLessons(moduleId)
        if (response.isSuccessful) {
            response.body()?.let {
                return it
            }
        }

        throw Exception("Failed to fetch module lessons, response code: ${response.code()}, message: ${response.message()}")
    }
}