package org.cheburnet.passdpi.main.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {
    private val _proxyRunning = MutableStateFlow(false)
    val proxyRunning = _proxyRunning.asStateFlow()

    fun onButtonClick() {
        _proxyRunning.update { !it }
    }
}