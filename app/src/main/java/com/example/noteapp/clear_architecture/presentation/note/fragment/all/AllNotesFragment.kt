package com.example.noteapp.clear_architecture.presentation.note.fragment.all

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.noteapp.clear_architecture.domain.model.NoteModel
import com.example.noteapp.clear_architecture.presentation.note.adapter.NoteAdapter
import com.example.noteapp.databinding.FragmentAllNotesBinding

class AllNotesFragment : Fragment() {
    private lateinit var binding : FragmentAllNotesBinding
    private lateinit var adapter : NoteAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAllNotesBinding.inflate(inflater, container, false)
        testRecyclerView()

        return binding.root
    }
    private fun testRecyclerView() {
        val notes = listOf(
            NoteModel(1, "Title 1", "Text 1", "Date 1", "Purpose 1"),
            NoteModel(2, "Title 2", "Text 2", "Date 2", "Purpose 2"),
            NoteModel(3, "Title 3", "Text 3", "Date 3", "Purpose 3"),
            NoteModel(4, "Title 3", "Text 3", "Date 3", "Purpose 3"),
            NoteModel(2, "Title 2", "Text 2", "Date 2", "Purpose 2"),
            NoteModel(3, "Title 3", "Text 3", "Date 3", "Purpose 3"),
            NoteModel(4, "Title 3", "Text 3", "Date 3", "Purpose 3"),
            NoteModel(2, "Title 2", "Text 2", "Date 2", "Purpose 2"),
            NoteModel(3, "Title 3", "Text 3", "Date 3", "Purpose 3"),
            NoteModel(4, "Title 3", "Text 3", "Date 3", "Purpose 3"),
        )
        adapter = NoteAdapter(notes)
        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@AllNotesFragment.adapter
        }
    }
}