package com.example.a98811_lab_week11

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class PreferenceViewModel(private val preferenceWrapper: PreferenceWrapper)
    : ViewModel() {
    // Save the text to the shared preferences
    fun saveText(text: String) {
        preferenceWrapper.saveText(text)
    }
    // Get the text from the shared preferences
    fun getText(): LiveData<String> {
        return preferenceWrapper.getText()
    }
}
