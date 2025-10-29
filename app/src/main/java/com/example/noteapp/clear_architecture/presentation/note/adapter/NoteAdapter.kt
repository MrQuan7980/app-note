package com.example.noteapp.clear_architecture.presentation.note.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.clear_architecture.domain.model.NoteModel
import com.example.noteapp.databinding.ItemNotesBinding

class NoteAdapter (private val notes : List<NoteModel>) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNotesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.bind(notes[position])
    }

    override fun getItemCount(): Int {
        return notes.size
    }

    inner class NoteViewHolder(val binding : ItemNotesBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(note : NoteModel) {
            binding.titleNote.text = note.title
            binding.textNote.text = note.text
            binding.date.text = note.date
            binding.purpose.text = note.purpose
        }
    }
}