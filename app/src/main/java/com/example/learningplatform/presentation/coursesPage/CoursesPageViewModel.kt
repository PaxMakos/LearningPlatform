package com.example.learningplatform.presentation.coursesPage

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningplatform.data.ApiState
import com.example.learningplatform.data.dataclasses.Course
import com.example.learningplatform.data.repositories.CourseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoursesPageViewModel @Inject constructor(
    private val courseRepository: CourseRepository
) : ViewModel() {
    private val _courses = MutableLiveData<ApiState<List<Course>>>(ApiState.Loading)
    val courses: LiveData<ApiState<List<Course>>> = _courses


    fun getCourses(filter: String? = null) {
        viewModelScope.launch {
            try {
                val result = courseRepository.fetchCourses()

                if (!filter.isNullOrEmpty()) {
                    //filter the courses based on the provided filter
                }

                _courses.value = ApiState.Success(result)
            } catch (e: Exception) {
                _courses.value = ApiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}