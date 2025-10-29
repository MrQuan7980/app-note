package com.example.noteapp.clear_architecture.presentation.auth.forgot_password.forgot

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.clear_architecture.domain.usecase.ForgotPasswordUseCase
import com.example.noteapp.clear_architecture.domain.usecase.UserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class StateForgotPassword {
    data object Idle : StateForgotPassword()
    data object Loading : StateForgotPassword()
    data object Success : StateForgotPassword()
    data class Error(val message : String) : StateForgotPassword()
}

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(
    private val userUseCase : UserUseCase,
    private val forgotPasswordUseCase: ForgotPasswordUseCase
) : ViewModel() {
    private val _stateForgotPassword = MutableStateFlow<StateForgotPassword>(StateForgotPassword.Idle)
    val stateForgotPassword = _stateForgotPassword.asStateFlow()

    fun verifyEmailAndSendOtp(email : String) {
        _stateForgotPassword.value = StateForgotPassword.Loading
        viewModelScope.launch {
            try {
                val verify = userUseCase.checkExitsEmail(email)
                if (verify) {
                    val sendOtp = forgotPasswordUseCase.verifyEmailAndSendOtp(email)
                    if (sendOtp) {
                        _stateForgotPassword.value = StateForgotPassword.Success
                    } else {
                        _stateForgotPassword.value = StateForgotPassword.Error("Send OTP failed")
                    }
                } else {
                    _stateForgotPassword.value = StateForgotPassword.Error("Email does not exist")
                }
            }catch (e : Exception) {
                _stateForgotPassword.value = StateForgotPassword.Error(e.message.toString())
            }
        }
    }
}