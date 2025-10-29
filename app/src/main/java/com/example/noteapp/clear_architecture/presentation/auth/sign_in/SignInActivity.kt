package com.example.noteapp.clear_architecture.presentation.auth.sign_in

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.clear_architecture.presentation.auth.forgot_password.forgot.ForgotPasswordActivity
import com.example.noteapp.clear_architecture.presentation.auth.sign_up.SignUpActivity
import com.example.noteapp.clear_architecture.presentation.note.fragment.home.HomeNotesActivity
import com.example.noteapp.component.displayPassword
import com.example.noteapp.component.intentActivity
import com.example.noteapp.component.setMessage
import com.example.noteapp.component.setProgressbar
import com.example.noteapp.component.validateSignIn
import com.example.noteapp.databinding.ActivitySignInBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SignInActivity : AppCompatActivity() {
    private lateinit var binding : ActivitySignInBinding
    private val viewModelSignIn : SignInViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        init()
        observeStateSignIn()
        viewModelSignIn.isLoggedIn()
    }
    private fun init() {
        binding.iconBack.setOnClickListener { finish() }
        binding.btnSignUp.setOnClickListener {
            intentActivity<SignUpActivity>()
        }
        binding.btnForgotPassword.setOnClickListener {
            intentActivity<ForgotPasswordActivity>()
        }
        displayPassword(binding.iconOffEye, binding.inputPassword)
        binding.btnSignIn.setOnClickListener {
            val email = binding.inputEmail.text.toString()
            val password = binding.inputPassword.text.toString()
            if (validateSignIn(email, password)) {
                viewModelSignIn.login(email, password)
            }
        }
    }
    private fun observeStateSignIn() {
        lifecycleScope.launchWhenCreated {
            viewModelSignIn.stateSignIn.collect { state ->
                when (state) {
                    is SignInState.Idle -> {}
                    is SignInState.Loading -> {
                        setProgressbar(binding.btnSignIn, binding.progressbarSignIn, true)
                    }
                    is SignInState.IsLoggedIn -> {
                        intentActivity<HomeNotesActivity>()
                    }
                    is SignInState.Success -> {
                        setProgressbar(binding.btnSignIn, binding.progressbarSignIn, false)
                        Log.d("USER_SIGN_IN_SUCCESS", state.user.toString())
                        intentActivity<HomeNotesActivity>()
                    }
                    is SignInState.Error -> {
                        setProgressbar(binding.btnSignIn, binding.progressbarSignIn, false)
                        setMessage(state.message)
                    }
                }
            }
        }
    }
}