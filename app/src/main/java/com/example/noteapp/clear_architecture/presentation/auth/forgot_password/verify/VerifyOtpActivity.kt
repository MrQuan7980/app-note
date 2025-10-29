package com.example.noteapp.clear_architecture.presentation.auth.forgot_password.verify

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.R
import com.example.noteapp.clear_architecture.presentation.auth.forgot_password.password.ResetPasswordActivity
import com.example.noteapp.component.intentActivity
import com.example.noteapp.component.intentActivityAndData
import com.example.noteapp.component.setMessage
import com.example.noteapp.component.setProgressbar
import com.example.noteapp.component.sumOtp
import com.example.noteapp.databinding.ActivityVerifyOtpBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class VerifyOtpActivity : AppCompatActivity() {
    private lateinit var binding : ActivityVerifyOtpBinding
    private val verifyOtpViewModel : VerifyOtpViewModel by viewModels()
    private lateinit var email : String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        email = intent.getStringExtra("email") ?: ""
        Log.d("isSendEmailState", "Sending email: ${email}")
        binding.inputNumberOne.requestFocus()
        init()
        setUpOtpInputs()
        observeVerifyOtpState()
    }
    private fun init() {
        binding.iconBack.setOnClickListener { finish() }
        binding.btnSendBack.setOnClickListener {
            verifyOtpViewModel.sendBackOtp(email = email)
        }
        binding.btnVerifyOtp.setOnClickListener {
            val numberOne = binding.inputNumberOne.text.toString()
            val numberTwo = binding.inputNumberTwo.text.toString()
            val numberThree = binding.inputNumberThree.text.toString()
            val numberFour = binding.inputNumberFour.text.toString()
            val numberFive = binding.inputNumberFive.text.toString()

            val otp = sumOtp(numberOne, numberTwo, numberThree, numberFour, numberFive)
            verifyOtpViewModel.verifyOtp(otp)
        }
    }
    private fun setUpOtpInputs() {
        binding.inputNumberOne.addTextChangedListener {
            if (it?.length == 1) binding.inputNumberTwo.requestFocus()
        }
        binding.inputNumberTwo.addTextChangedListener {
            if (it?.length == 1) binding.inputNumberThree.requestFocus()
        }
        binding.inputNumberThree.addTextChangedListener {
            if (it?.length == 1) binding.inputNumberFour.requestFocus()
        }
        binding.inputNumberFour.addTextChangedListener {
            if (it?.length == 1) binding.inputNumberFive.requestFocus()
        }
        binding.inputNumberFive.addTextChangedListener {
            if (it?.length == 0) binding.inputNumberFour.requestFocus()
        }
        binding.inputNumberFour.addTextChangedListener {
            if (it?.length == 0) binding.inputNumberThree.requestFocus()
        }
        binding.inputNumberThree.addTextChangedListener {
            if (it?.length == 0) binding.inputNumberTwo.requestFocus()
        }
        binding.inputNumberTwo.addTextChangedListener {
            if (it?.length == 0) binding.inputNumberOne.requestFocus()
        }
    }
    private fun observeVerifyOtpState() {
        lifecycleScope.launchWhenCreated {
            verifyOtpViewModel.verifyOtpState.collect { state ->
                when (state) {
                    is VerifyOtpState.Idle -> {}
                    is VerifyOtpState.LoadingResendOtp -> {
                        setProgressbar(binding.btnSendBack, binding.progressbarSendOtp, true)
                    }
                    is VerifyOtpState.Loading -> {
                        setProgressbar(binding.btnVerifyOtp, binding.progressbarVerifyOtp, true)
                    }
                    is VerifyOtpState.Success -> {
                        setProgressbar(binding.btnVerifyOtp, binding.progressbarVerifyOtp, false)
                        intentActivityAndData<ResetPasswordActivity>(
                            this@VerifyOtpActivity,
                            "email",
                            email
                        )
                    }
                    is VerifyOtpState.ResendOtp -> {
                        setMessage("Resend OTP successfully")
                        setProgressbar(binding.btnSendBack, binding.progressbarSendOtp, false)
                    }
                    is VerifyOtpState.Error -> {
                        setProgressbar(binding.btnVerifyOtp, binding.progressbarVerifyOtp, false)
                        setProgressbar(binding.btnSendBack, binding.progressbarSendOtp, false)
                    }
                }
            }
        }
    }

}