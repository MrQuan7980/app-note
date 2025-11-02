package com.example.noteapp.clear_architecture.domain.model

data class NoteModel (
    val id : Long = 0,
    val userId : Long = 0,
    val title : String ?= null,
    val content : String ?= null,
    val createdAt : Long,
    val updatedAt : Long,
    val purpose : String,
    val color : Int ?= null,
    val isPinned : Boolean = false, // có ghim lên đầu ko
    val isArchived : Boolean = false, // có lưu trữ không,
    val isDeleted : Boolean = false, // có xóa không
)