package com.example.noteapp.clear_architecture.presentation.auth.forgot_password.password

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.clear_architecture.domain.usecase.ForgotPasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ResetPasswordState {
    data object Idle : ResetPasswordState()
    data object Loading : ResetPasswordState()
    data object Success : ResetPasswordState()
    data class Error (val error : String) : ResetPasswordState()
}

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    private val forgotPasswordUseCase: ForgotPasswordUseCase
) : ViewModel() {
    private val _resetPasswordState = MutableStateFlow<ResetPasswordState>(ResetPasswordState.Idle)
    val resetPasswordState = _resetPasswordState.asStateFlow()

    fun resetPassword (email : String, password : String) {
        _resetPasswordState.value = ResetPasswordState.Loading
        viewModelScope.launch {
            try {
                val reset = forgotPasswordUseCase.updatePassword(email, password)
                if (reset > 0) {
                    _resetPasswordState.value = ResetPasswordState.Success
                } else {
                    _resetPasswordState.value = ResetPasswordState.Error("Reset password failed")
                }
            }catch (e : Exception) {
                _resetPasswordState.value = ResetPasswordState.Error(e.message ?: "Unknown error")
            }
        }
    }
}