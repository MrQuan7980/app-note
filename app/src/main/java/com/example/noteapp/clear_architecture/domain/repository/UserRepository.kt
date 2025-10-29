package com.example.noteapp.clear_architecture.domain.repository

import com.example.noteapp.clear_architecture.domain.model.UserModel

interface UserRepository {
    suspend fun addUser (user : UserModel) : Long

    suspend fun loginUser (email : String, password : String) : UserModel?

    suspend fun checkExitsEmail (email : String) : Boolean

    suspend fun checkExitsPhone (phone : String) : Boolean

}