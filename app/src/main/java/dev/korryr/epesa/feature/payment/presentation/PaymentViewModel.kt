package dev.korryr.epesa.feature.payment.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PaymentUiState {
    object Idle : PaymentUiState()
    object Loading : PaymentUiState()
    data class Success(val message: String, val transactionId: String) : PaymentUiState()
    data class Error(val message: String) : PaymentUiState()
}

@HiltViewModel
class PaymentViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<PaymentUiState>(PaymentUiState.Idle)
    val uiState: StateFlow<PaymentUiState> = _uiState.asStateFlow()

    fun initiatePayment(phoneNumber: String, amount: String) {
        viewModelScope.launch {
            _uiState.value = PaymentUiState.Loading
            // TODO: Implement actual M-Pesa STK Push logic here
            // For now, let's simulate a success
            _uiState.value = PaymentUiState.Success("Payment initiated successfully", "CH_" + System.currentTimeMillis())
        }
    }

    fun resetState() {
        _uiState.value = PaymentUiState.Idle
    }
}
