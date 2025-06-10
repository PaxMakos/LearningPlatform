package com.example.learningplatform.presentation.modulePage

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningplatform.data.ApiState
import com.example.learningplatform.data.dataclasses.Module
import com.example.learningplatform.data.dataclasses.ModuleLesson
import com.example.learningplatform.data.repositories.AssignmentRepository
import com.example.learningplatform.data.repositories.ModuleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ModuleViewModel @Inject constructor(
    private val moduleRepository: ModuleRepository,
    private val assignmentRepository: AssignmentRepository
) : ViewModel() {
    private val _module = MutableLiveData<ApiState<Module>>(ApiState.Loading)
    val module: LiveData<ApiState<Module>> = _module

    private val _lessons = MutableLiveData<ApiState<List<ModuleLesson>>>(ApiState.Loading)
    val lessons: LiveData<ApiState<List<ModuleLesson>>> = _lessons


    fun getModuleDetails(moduleId: Int) {
        viewModelScope.launch {
            try {
                val moduleResult = moduleRepository.fetchModule(moduleId)
                _module.value = ApiState.Success(moduleResult)
            } catch (e: Exception) {
                _module.value = ApiState.Error(e.message ?: "An error occurred while fetching module details")
            }
        }
    }

    fun getModuleLessons(moduleId: Int) {
        viewModelScope.launch {
            try {
                val lessonsResult = assignmentRepository.fetchModuleLessons(moduleId)
                _lessons.value = ApiState.Success(lessonsResult)
            } catch (e: Exception) {
                _lessons.value = ApiState.Error(e.message ?: "An error occurred while fetching module lessons")
            }
        }
    }
}