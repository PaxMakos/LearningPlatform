package com.example.learningplatform.presentation.loginPage

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningplatform.data.repositories.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginPageViewModel @Inject constructor(

): ViewModel() {
    private val _loginResult = MutableLiveData<Boolean>()
    val loginResult = _loginResult

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                val result = username == "user" && password == "password" // Simulated login logic
                _loginResult.value = result
            } catch (e: Exception) {
                _loginResult.value = false
            }
        }
    }
}