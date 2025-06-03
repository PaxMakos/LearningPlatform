package com.example.learningplatform.presentation.lessonPage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.learningplatform.data.dataclasses.Lesson
import com.example.learningplatform.data.dataclasses.LessonPreProcessed
import com.halilibo.richtext.commonmark.CommonmarkAstNodeParser
import com.halilibo.richtext.markdown.BasicMarkdown
import com.halilibo.richtext.ui.RichTextScope
import com.halilibo.richtext.ui.material3.RichText

@Composable
fun LessonPageScreen(LessonId: Int, viewModel: LessonViewModel = hiltViewModel()) {
    viewModel.getLessonDetails(LessonId)

    val lesson: LessonPreProcessed? = viewModel.lesson.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        if (lesson != null) {
            RichText(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                val parser = CommonmarkAstNodeParser()
                val astNode = parser.parse(lesson.lesson_content)

                RichTextScope.BasicMarkdown(astNode)
            }
        } else {
            // Handle the case where the lesson is not available
        }
    }
}