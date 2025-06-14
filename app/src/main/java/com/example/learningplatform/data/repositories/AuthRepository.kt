package com.example.learningplatform.data.repositories

import android.util.Log
import com.example.learningplatform.data.AuthService
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val apiService: AuthService
) {
    suspend fun login(username: String, password: String): Boolean {
        val usernameBody = username.toRequestBody("multipart/form-data".toMediaTypeOrNull())
        val passwordBody = password.toRequestBody("multipart/form-data".toMediaTypeOrNull())

        val response = apiService.login(usernameBody, passwordBody)

        //Log.d("AuthRepository", "Login response: ${response.code()} - ${response.message()}")

        if (response.isSuccessful) {
            response.body()?.let {
                return it.status == "success"
            }
        }
        throw Exception("Failed to login, response code: ${response.code()}, message: ${response.message()}")
    }
}