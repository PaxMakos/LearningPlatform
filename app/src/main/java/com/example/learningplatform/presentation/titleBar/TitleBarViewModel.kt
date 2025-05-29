package com.example.learningplatform.presentation.titleBar

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TitleBarViewModel @Inject constructor(

) : ViewModel() {
    private val _title = MutableLiveData<String>();
    val title = _title

    fun updateTitle(newTitle: String) {
        _title.value = newTitle
    }
}