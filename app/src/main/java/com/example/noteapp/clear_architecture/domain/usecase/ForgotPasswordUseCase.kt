package com.example.noteapp.clear_architecture.domain.usecase

import com.example.noteapp.clear_architecture.domain.repository.ForgotPasswordRepository
import javax.inject.Inject

class ForgotPasswordUseCase @Inject constructor(
    private val userForgotRepository: ForgotPasswordRepository
){
    suspend fun verifyEmailAndSendOtp (email : String) : Boolean {
        return userForgotRepository.verifyEmailAndSendOtp(email)
    }
    suspend fun verifyOtp (otp : String) : Boolean {
        return userForgotRepository.verifyOtp(otp)
    }
    suspend fun updatePassword (email: String, password : String) : Int {
        return userForgotRepository.updatePassword(email, password)
    }
}