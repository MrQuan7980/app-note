package com.example.noteapp.clear_architecture.presentation.auth.forgot_password.forgot

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.broadcast_received.NetworkStatus
import com.example.noteapp.clear_architecture.presentation.auth.forgot_password.verify.VerifyOtpActivity
import com.example.noteapp.component.intentActivityAndData
import com.example.noteapp.component.setMessage
import com.example.noteapp.component.setProgressbar
import com.example.noteapp.databinding.ActivityForgotPasswordBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ForgotPasswordActivity : AppCompatActivity() {
    private lateinit var binding : ActivityForgotPasswordBinding
    private val forgotPasswordViewModel : ForgotPasswordViewModel by viewModels()
    private lateinit var network : NetworkStatus
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        network = NetworkStatus(this)
        init()
        observeStateForgotPassword()
    }
    override fun onStart() {
        super.onStart()
        network.registerCallback()
    }
    private fun init() {
        binding.iconBack.setOnClickListener { finish() }
        binding.btnForgotPassword.setOnClickListener {
            val email = binding.inputEmail.text.toString()
            if (validateEmail(email)) {
                forgotPasswordViewModel.verifyEmailAndSendOtp(email)
            }
        }
    }
    private fun validateEmail (email : String) : Boolean {
        if (email.isEmpty()) {
            setMessage("Please enter first email")
            return false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            setMessage("Please enter valid email")
            return false
        } else {
            return true
        }
    }
    private fun observeStateForgotPassword() {
        lifecycleScope.launchWhenCreated {
            forgotPasswordViewModel.stateForgotPassword.collect { state ->
                when(state) {
                    is StateForgotPassword.Idle -> { }
                    is StateForgotPassword.Loading -> {
                        setProgressbar(binding.btnForgotPassword, binding.progressbarForgot, true)
                    }
                    is StateForgotPassword.Success -> {
                        setProgressbar(binding.btnForgotPassword, binding.progressbarForgot, false)
                        intentActivityAndData<VerifyOtpActivity>(
                            this@ForgotPasswordActivity,
                            "email",
                            binding.inputEmail.text.toString()
                        )
                    }
                    is StateForgotPassword.Error -> {
                        setProgressbar(binding.btnForgotPassword, binding.progressbarForgot, false)
                        setMessage(state.message)
                    }
                }
            }
        }
    }
    override fun onStop() {
        super.onStop()
        network.unregisterCallBack()
    }
}
