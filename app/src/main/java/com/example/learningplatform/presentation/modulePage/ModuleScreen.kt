package com.example.learningplatform.presentation.modulePage

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun ModuleScreen(moduleId: Int, navController: NavController, viewModel: ModuleViewModel = hiltViewModel())
{
    // Fetch module details when the screen is first composed
    viewModel.getModuleDetails(moduleId)

    // Get the module and lessons from the ViewModel
    val module = viewModel.module.value ?: viewModel.placeholderModule
    val lessons = viewModel.lessons


}