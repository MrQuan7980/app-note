package com.example.noteapp.clear_architecture.presentation.auth.forgot_password.verify

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.clear_architecture.domain.usecase.ForgotPasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class VerifyOtpState {
    data object Idle : VerifyOtpState()
    data object Loading : VerifyOtpState()
    data object LoadingResendOtp : VerifyOtpState()
    data object Success : VerifyOtpState()
    data object ResendOtp : VerifyOtpState()
    data class Error (val error : String) : VerifyOtpState()
}

@HiltViewModel
class VerifyOtpViewModel @Inject constructor(
    private val forgotPasswordUseCase: ForgotPasswordUseCase
) : ViewModel() {
    private val _verifyOtpState = MutableStateFlow<VerifyOtpState>(VerifyOtpState.Idle)
    val verifyOtpState = _verifyOtpState.asStateFlow()

    fun verifyOtp (otp : String) {
        _verifyOtpState.value = VerifyOtpState.Loading
        viewModelScope.launch {
            try {
                val result = forgotPasswordUseCase.verifyOtp(otp)
                if (result) {
                    _verifyOtpState.value = VerifyOtpState.Success
                } else {
                    _verifyOtpState.value = VerifyOtpState.Error("Verify OTP failed")
                }
            }catch (e : Exception) {
                _verifyOtpState.value = VerifyOtpState.Error(e.message.toString())
            }
        }
    }

    fun sendBackOtp (email : String) {
        _verifyOtpState.value = VerifyOtpState.LoadingResendOtp
        viewModelScope.launch {
            try {
                val sendOtp = forgotPasswordUseCase.verifyEmailAndSendOtp(email)
                if (sendOtp) {
                    _verifyOtpState.value = VerifyOtpState.ResendOtp
                } else {
                    _verifyOtpState.value = VerifyOtpState.Error("Send OTP failed")
                }
            } catch (e : Exception) {
                _verifyOtpState.value = VerifyOtpState.Error(e.message.toString())
            }
        }
    }
}