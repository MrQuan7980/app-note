package com.example.noteapp.clear_architecture.domain.repository

interface ForgotPasswordRepository {
    suspend fun verifyEmailAndSendOtp (email : String) : Boolean
    suspend fun verifyOtp (otp : String) : Boolean
    suspend fun updatePassword (email: String, password : String) : Int
}