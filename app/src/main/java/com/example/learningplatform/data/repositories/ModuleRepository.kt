package com.example.learningplatform.data.repositories

import com.example.learningplatform.data.ModuleService
import com.example.learningplatform.data.dataclasses.Module
import javax.inject.Inject

class ModuleRepository @Inject constructor(
    private val apiService: ModuleService
) {
    suspend fun fetchModules(): List<Module> {
        val response = apiService.getModules()
        if (response.isSuccessful) {
            response.body()?.let {
                // Return the list of modules
                return it
            }
        }

        // If the response is not successful, handle the error
        throw Exception("Failed to fetch modules, response code: ${response.code()}, message: ${response.message()}")
    }

    suspend fun fetchModule(moduleId: Int): Module {
        val response = apiService.getModuleDetails(moduleId)
        if (response.isSuccessful) {
            response.body()?.let {
                return it
            }
        }

        throw Exception("Failed to fetch module, response code: ${response.code()}, message: ${response.message()}")
    }
}