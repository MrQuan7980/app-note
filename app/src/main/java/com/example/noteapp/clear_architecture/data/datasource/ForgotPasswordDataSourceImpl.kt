package com.example.noteapp.clear_architecture.data.datasource

import com.example.noteapp.clear_architecture.data.db.local.dao.UserDao
import com.example.noteapp.component.OtpEmailSender
import javax.inject.Inject

class ForgotPasswordDataSourceImpl @Inject constructor(
    private val userDao : UserDao,
    private val senderEmail : String,
    private val senderPassword : String
) : ForgotPasswordDataSource {
    override suspend fun sendOTP(email: String, otp: String): Boolean {
        val gmail = OtpEmailSender(senderEmail, senderPassword)
        gmail.setTo(arrayOf(email))
        gmail.setSub("Mã OTP đặt lại mật khẩu NoteApp của bạn")
        gmail.setBody("Xin chào!" +
                "Mã OTP của bạn là: $otp")
        return gmail.sendEmail()
    }

    override suspend fun updatePassword(email: String, password: String): Int {
        return userDao.updatePassword(email, password)
    }
}