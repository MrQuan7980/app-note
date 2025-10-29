package com.example.noteapp.clear_architecture.presentation.auth.sign_up

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.component.validateSignUp
import com.example.noteapp.databinding.ActivitySignUpBinding
import com.example.noteapp.clear_architecture.domain.model.UserModel
import com.example.noteapp.clear_architecture.presentation.auth.sign_in.SignInActivity
import com.example.noteapp.component.intentActivity
import com.example.noteapp.component.setMessage
import com.example.noteapp.component.setProgressbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SignUpActivity : AppCompatActivity() {
    private lateinit var binding : ActivitySignUpBinding
    private val signUpViewModel : SignUpViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        init()
        observeStateSignUp()
    }
    private fun init() {
        binding.iconBack.setOnClickListener { finish() }
        binding.btnSignUp.setOnClickListener {
            val firstName = binding.inputFirstName.text.toString()
            val lastName = binding.inputLastName.text.toString()
            val email = binding.inputEmail.text.toString()
            val phone = binding.inputPhone.text.toString()
            val password = binding.inputPassword.text.toString()

            if (validateSignUp(firstName, lastName, email, phone, password)) {
                val userModel = UserModel(
                    firstName = firstName,
                    lastName = lastName,
                    email =  email,
                    phone = phone,
                    password =  password,
                    isSecondPassword =  false,
                    secondPassword =  null
                )
                signUpViewModel.addUser(userModel)
            }
        }
    }
    private fun observeStateSignUp() {
        lifecycleScope.launchWhenCreated {
            signUpViewModel.stateSignUp.collect { state ->
                when (state) {
                    is SignUpState.Idle -> { }
                    is SignUpState.Loading -> {
                        setProgressbar(binding.btnSignUp, binding.progressbarSignUp, true)
                    }
                    is SignUpState.Success -> {
                        setProgressbar(binding.btnSignUp, binding.progressbarSignUp, false)
                        setMessage("Sign Up success")
                        intentActivity<SignInActivity>()
                    }
                    is SignUpState.Error -> {
                        setProgressbar(binding.btnSignUp, binding.progressbarSignUp, false)
                        setMessage(state.message)
                        Log.d("ERROR_SIGN_UP", "observeStateSignUp: ${state.message}")
                    }
                }
            }
        }
    }
}