package com.example.a98811_lab_week11
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.launch

class SettingsViewModel(private val settingsStore: SettingsStore) :
    ViewModel() {
// The text live data is used to notify the view model when the text

    private val _textLiveData = MutableLiveData<String>()
    val textLiveData: LiveData<String> = _textLiveData
    init {

        viewModelScope.launch {
            settingsStore.text.collect {
                _textLiveData.value = it
            }
        }
    }
    fun saveText(text: String) {
// launch a coroutine to save the text to the data store

        viewModelScope.launch {
            settingsStore.saveText(text)
        }
    }
}