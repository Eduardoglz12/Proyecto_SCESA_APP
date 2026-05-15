package mx.edu.cetis24.scesa.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mx.edu.cetis24.scesa.data.EscaneoRequest
import mx.edu.cetis24.scesa.network.RetrofitClient

sealed class AsistenciaState {
    object Idle : AsistenciaState()
    object Loading : AsistenciaState()
    data class Success(val message: String) : AsistenciaState()
    data class Error(val message: String) : AsistenciaState()
}

class AsistenciaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<AsistenciaState>(AsistenciaState.Idle)
    val uiState = _uiState.asStateFlow()

    fun registrar(numeroControl: String) {
        viewModelScope.launch {
            _uiState.value = AsistenciaState.Loading
            try {
                val response = RetrofitClient.api.registrarAsistencia(EscaneoRequest(numeroControl))
                if (response.isSuccessful) {
                    _uiState.value = AsistenciaState.Success(response.body() ?: "Registro exitoso")
                } else {
                    _uiState.value = AsistenciaState.Error(response.errorBody()?.string() ?: "Error en el servidor")
                }
            } catch (e: Exception) {
                _uiState.value = AsistenciaState.Error("Fallo de conexión: ${e.message}")
            }
        }
    }

    fun resetState() {
        _uiState.value = AsistenciaState.Idle
    }
}