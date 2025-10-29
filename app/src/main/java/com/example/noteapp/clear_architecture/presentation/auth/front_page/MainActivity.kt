package com.example.noteapp.clear_architecture.presentation.auth.front_page

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.noteapp.clear_architecture.presentation.auth.sign_in.SignInActivity
import com.example.noteapp.component.intentActivity
import com.example.noteapp.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.buttonGetStart.setOnClickListener {
            intentActivity<SignInActivity>()
        }
    }
}