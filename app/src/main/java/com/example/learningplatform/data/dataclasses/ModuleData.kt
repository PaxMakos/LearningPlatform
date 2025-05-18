package com.example.learningplatform.data.dataclasses

data class ModulesResponse(
    val status: String,
    val modules: List<Module>
)

data class ModuleResponse(
    val status: String,
    val module: Module
)

data class Module (
    val module_ID: Int,
    val module_name: String,
    val module_description: String?,
)