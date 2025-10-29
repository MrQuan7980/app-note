package com.example.noteapp.clear_architecture.data.datasource

interface ForgotPasswordDataSource {
    suspend fun sendOTP (email : String, otp : String) : Boolean
    suspend fun updatePassword (email: String, password : String) : Int
}