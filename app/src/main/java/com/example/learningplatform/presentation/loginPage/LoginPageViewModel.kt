package com.example.learningplatform.presentation.loginPage

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningplatform.data.repositories.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginPageViewModel @Inject constructor(
    private val authRepository: AuthRepository
): ViewModel() {
    private val _loginResult = MutableLiveData<Boolean>()
    val loginResult = _loginResult

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                val result = authRepository.login(username, password)
                _loginResult.value = result
            } catch (e: Exception) {
                Log.d("LoginPageViewModel", "Login failed: ${e.message}")
                _loginResult.value = false
            }
        }
    }
}