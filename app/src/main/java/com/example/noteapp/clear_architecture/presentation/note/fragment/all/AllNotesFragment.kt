package com.example.noteapp.clear_architecture.presentation.note.fragment.all

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.noteapp.clear_architecture.domain.model.NoteModel
import com.example.noteapp.clear_architecture.presentation.note.activity.AddNoteActivity
import com.example.noteapp.clear_architecture.presentation.note.adapter.NoteAdapter
import com.example.noteapp.component.intentActivityAndData
import com.example.noteapp.databinding.FragmentAllNotesBinding

class AllNotesFragment : Fragment() {
    private lateinit var binding : FragmentAllNotesBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAllNotesBinding.inflate(inflater, container, false)
        init()

        return binding.root
    }
    private fun init() {
        binding.btnAddNote.setOnClickListener {
            val intent = Intent(requireContext(), AddNoteActivity::class.java)
            startActivity(intent)
        }
    }
    private fun testRecyclerView() {

    }
}