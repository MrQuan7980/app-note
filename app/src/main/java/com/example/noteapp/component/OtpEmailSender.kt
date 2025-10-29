package com.example.noteapp.component

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Properties
import javax.mail.*
import javax.mail.internet.InternetAddress
import javax.mail.internet.MimeMessage
import javax.mail.Transport

class OtpEmailSender (
    private val email : String,
    private val password : String
) {
    private val session: Session = run {
        val props = Properties().apply {
            put("mail.smtp.host", "smtp.gmail.com")
            put("mail.smtp.port", "465")
            put("mail.smtp.ssl.enable", "true")
            put("mail.smtp.auth", "true")
            put("mail.smtp.socketFactory.port", "465")
            put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory")
        }
        Session.getInstance(props, object : Authenticator() {
            override fun getPasswordAuthentication(): PasswordAuthentication {
                return PasswordAuthentication(email, password)
            }
        })
    }
    private var subject: String = ""
    private var body: String = ""
    private var to: Array<String> = emptyArray()

    fun setSub (sub : String) {
        subject = sub
    }
    fun setBody (bod : String) {
        body = bod
    }
    fun setTo (recipients: Array<String>) {
        to = recipients
    }
    suspend fun sendEmail(): Boolean = withContext(Dispatchers.IO) {
        try {
            val message = MimeMessage(session).apply {
                setFrom(InternetAddress(email))
                setRecipients(
                    Message.RecipientType.TO,
                    to.map { InternetAddress(it) }.toTypedArray()
                )
                setSubject(subject)
                setText(body)
            }
            Transport.send(message)
            true
        } catch (e: Exception) {
            Log.e("OTP", "Failed to send email: ${e.message}", e)
            false
        }
    }

}