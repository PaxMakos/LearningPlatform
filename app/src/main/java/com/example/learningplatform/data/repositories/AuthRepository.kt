package com.example.learningplatform.data.repositories

class AuthRepository {
    fun login(username: String, password: String): Boolean {
        // Simulate a login operation
        return username == "user" && password == "password"
    }
}