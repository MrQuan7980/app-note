package com.example.noteapp.clear_architecture.data.db.local.entity

data class UserInfo(
    val id : Long ?= 0L,
    val firstName : String ?= null,
    val lastName : String ?= null,
    val email : String ?= null,
    val phone : String ?= null
)
