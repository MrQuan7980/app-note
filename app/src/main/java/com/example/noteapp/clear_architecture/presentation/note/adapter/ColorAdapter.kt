package com.example.noteapp.clear_architecture.presentation.note.adapter

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.clear_architecture.domain.model.ColorModel
import com.example.noteapp.databinding.ItemColorBinding

class ColorAdapter (private val colors : List<ColorModel>) : RecyclerView.Adapter<ColorAdapter.ColorViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ColorViewHolder {
        val binding = ItemColorBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ColorViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ColorViewHolder,
        position: Int
    ) {
        holder.bind(colors[position])
    }

    override fun getItemCount(): Int {
        return colors.size
    }

    inner class ColorViewHolder (val binding: ItemColorBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind (color : ColorModel) {
            val shape = GradientDrawable()
            shape.shape = GradientDrawable.OVAL
            shape.setColor(color.colorInt)

            binding.viewOnClickColor.visibility = if (color.isSelect) View.VISIBLE else View.GONE

            binding.viewColor.background = shape

            binding.root.setOnClickListener {

            }
        }
    }
}