package com.example.learningplatform.presentation.courseDetails

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningplatform.data.ApiState
import com.example.learningplatform.data.dataclasses.Course
import com.example.learningplatform.data.dataclasses.CourseElement
import com.example.learningplatform.data.dataclasses.CourseModule
import com.example.learningplatform.data.dataclasses.CourseQuiz
import com.example.learningplatform.data.repositories.AssignmentRepository
import com.example.learningplatform.data.repositories.CourseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CourseDetailViewModel @Inject constructor(
    private val courseRepository: CourseRepository,
    private val assignmentRepository: AssignmentRepository
) : ViewModel() {
    private val _course = MutableLiveData<ApiState<Course>>(ApiState.Loading)
    val course: LiveData<ApiState<Course>> = _course

    private val _courseElements = MutableLiveData<ApiState<List<CourseElement>>>(ApiState.Loading)
    val courseElements: LiveData<ApiState<List<CourseElement>>> = _courseElements

    fun getCourseDetails(courseId: Int) {
        viewModelScope.launch {
            try {
                val courseResult = courseRepository.fetchCourseDetails(courseId)
                _course.value = ApiState.Success(courseResult)
            } catch (e: Exception) {
                _course.value = ApiState.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun getCourseElements(courseId: Int) {
        viewModelScope.launch {
            try {
                val courseElementsResult = assignmentRepository.fetchCourseContent(courseId)
                val courseElementsSorted = courseElementsResult.sortedBy { it.order_number }
                _courseElements.value = ApiState.Success(courseElementsSorted)
            } catch (e: Exception) {
                _courseElements.value = ApiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}