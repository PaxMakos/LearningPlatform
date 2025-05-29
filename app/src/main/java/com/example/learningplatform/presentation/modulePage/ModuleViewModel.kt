package com.example.learningplatform.presentation.modulePage

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.learningplatform.data.dataclasses.Lesson
import com.example.learningplatform.data.dataclasses.Module
import com.example.learningplatform.data.dataclasses.ModuleLesson
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ModuleViewModel @Inject constructor(

) : ViewModel() {
    private val _module = MutableLiveData<Module>()
    val module = _module

    private val _lessons = mutableListOf<ModuleLesson?>()
    val lessons: List<ModuleLesson?> = _lessons

    val placeholderModule: Module = Module(
        1,
        "Module 1",
        "Description of module 1",
    )

    val placeholderLessons: List<ModuleLesson> = listOf(
        ModuleLesson(1, "Lesson 1", 1),
        ModuleLesson(2, "Lesson 2", 2),
        ModuleLesson(3, "Lesson 3", 3),
        ModuleLesson(4, "Lesson 4", 4)
    )

    fun getModuleDetails(moduleId: Int) {
        // Simulate fetching module details
        _module.value = placeholderModule

        // Simulate fetching module lessons
        _lessons.clear()
        _lessons.addAll(placeholderLessons)

        // Additional logic to handle module details can be added here
    }
}