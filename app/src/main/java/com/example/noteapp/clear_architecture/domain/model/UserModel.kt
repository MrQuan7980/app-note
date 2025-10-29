package com.example.noteapp.clear_architecture.domain.model

data class UserModel(
    val id : Long = 0,
    val firstName : String ?= null,
    val lastName : String ?= null,
    val email : String ?= null,
    val phone : String ?= null,
    val password : String ?= null,
    val isSecondPassword : Boolean ?= false,
    val secondPassword : String ?= null
)
