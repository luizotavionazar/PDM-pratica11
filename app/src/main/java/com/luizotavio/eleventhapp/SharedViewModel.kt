package com.luizotavio.eleventhapp

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel: ViewModel() {
    val mutableNome = MutableLiveData<String>()
}