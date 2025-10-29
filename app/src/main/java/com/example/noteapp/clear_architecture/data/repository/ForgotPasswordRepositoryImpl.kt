package com.example.noteapp.clear_architecture.data.repository

import com.example.noteapp.clear_architecture.data.datasource.ForgotPasswordDataSource
import com.example.noteapp.clear_architecture.domain.repository.ForgotPasswordRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ForgotPasswordRepositoryImpl @Inject constructor(
    private val userForgotDataSource: ForgotPasswordDataSource
) : ForgotPasswordRepository {
    private var code : String = ""
    private var currentEmail : String = ""
    override suspend fun verifyEmailAndSendOtp(email: String): Boolean {
        code = (10000..99999).random().toString()
        currentEmail = email
        return userForgotDataSource.sendOTP(email, code)
    }

    override suspend fun verifyOtp(otp: String): Boolean {
        return code == otp
    }

    override suspend fun updatePassword(email: String, password: String): Int = withContext(Dispatchers.IO) {
        return@withContext userForgotDataSource.updatePassword(email, password)
    }
}