package com.example.noteapp.clear_architecture.presentation.note.activity

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.noteapp.R
import com.example.noteapp.clear_architecture.domain.model.ColorModel
import com.example.noteapp.clear_architecture.presentation.note.adapter.ColorAdapter
import com.example.noteapp.databinding.ActivityAddNoteBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddNoteActivity : AppCompatActivity() {
    private lateinit var binding : ActivityAddNoteBinding
    private lateinit var colorAdapter : ColorAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setUpColor()
    }
    private fun setUpColor() {
        val colors = listOf(
            ColorModel(1, R.color.color_yellow),
            ColorModel(2, R.color.color_yellow),
            ColorModel(3, R.color.color_yellow),
            ColorModel(4, R.color.color_yellow),
            ColorModel(5, R.color.color_black),
            ColorModel(6, R.color.color_primary),
            ColorModel(7, R.color.color_background_primary),
        )

        colorAdapter = ColorAdapter(colors)

        binding.recyclerViewColor.apply {
            layoutManager = LinearLayoutManager(
                this@AddNoteActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = colorAdapter
        }
    }
}