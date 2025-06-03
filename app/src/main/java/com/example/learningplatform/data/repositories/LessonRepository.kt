package com.example.learningplatform.data.repositories

import android.content.Context
import com.example.learningplatform.R
import com.example.learningplatform.data.dataclasses.Lesson
import com.example.learningplatform.data.dataclasses.LessonPreProcessed
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject

class LessonRepository @Inject constructor(
    @ApplicationContext private val context: Context
){
    fun getLessonTest(): LessonPreProcessed {
        val lessonFile = context.resources.openRawResource(R.raw.test)

        return LessonPreProcessed(
            1,
            "Lesson 1",
            lessonFile.bufferedReader().use { it.readText() }
        )
    }
}