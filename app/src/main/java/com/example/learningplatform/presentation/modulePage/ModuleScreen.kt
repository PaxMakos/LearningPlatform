package com.example.learningplatform.presentation.modulePage

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun ModuleScreen(moduleId: Int, navController: NavController, viewModel: ModuleViewModel = hiltViewModel())
{
    // Fetch module details when the screen is first composed
    viewModel.getModuleDetails(moduleId)

    // Get the module and lessons from the ViewModel
    val module = viewModel.module.value
    val lessons = viewModel.lessons

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (module == null) {
            Text(
                text = "Loading module details...",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        else {
            Text(
                text = module.module_name ,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn {
                items(lessons.size) { index ->
                    val element = lessons[index]
                    if( element != null) {
                        Row (
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 2.dp, end = 2.dp)
                                .border(
                                    width = 0.5.dp,
                                    color = Color.Black
                                ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = element.lesson_name,
                                style = TextStyle(
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium
                                ),
                                modifier = Modifier.padding(start = 16.dp)
                            )
                            Button (
                                onClick = {
                                    navController.navigate("lesson/${element.lesson_ID}")
                                },
                                modifier = Modifier.padding(end = 16.dp, top =4.dp, bottom = 4.dp)
                            ) {
                                Text(text = "Details")
                            }
                        }
                    } else {
                        Text(
                            text = "Element ${index + 1}: No details available",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                }
            }

        }

    }
}