package com.example.noteapp.clear_architecture.presentation.auth.forgot_password.password

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.clear_architecture.presentation.auth.sign_in.SignInActivity
import com.example.noteapp.component.setMessage
import com.example.noteapp.component.setProgressbar
import com.example.noteapp.component.validatePassword
import com.example.noteapp.databinding.ActivityResetPasswordBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ResetPasswordActivity : AppCompatActivity() {
    private lateinit var binding : ActivityResetPasswordBinding
    private val resetPasswordViewModel : ResetPasswordViewModel by viewModels()
    private lateinit var email : String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResetPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        email = intent.getStringExtra("email") ?: ""
        init()
        observeResetPasswordState()
    }
    private fun init() {
        binding.btnResetPassword.setOnClickListener {
            val password = binding.inputPassword.text.toString()
            if (validatePassword(password)) {
                resetPasswordViewModel.resetPassword(email, password)
            }
        }
    }
    private fun observeResetPasswordState() {
        lifecycleScope.launchWhenCreated {
            resetPasswordViewModel.resetPasswordState.collect { state ->
                when (state) {
                    is ResetPasswordState.Idle -> {}
                    is ResetPasswordState.Loading -> {
                        setProgressbar(binding.btnResetPassword, binding.progressbarReset, true)
                    }
                    is ResetPasswordState.Success -> {
                        setProgressbar(binding.btnResetPassword, binding.progressbarReset, true)
                        setMessage("Reset password successfully")
                        val intent = Intent(this@ResetPasswordActivity, SignInActivity::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                        startActivity(intent)
                        finish()
                    }
                    is ResetPasswordState.Error -> {
                        setProgressbar(binding.btnResetPassword, binding.progressbarReset, true)
                        setMessage(state.error)
                    }
                }
            }
        }
    }
}