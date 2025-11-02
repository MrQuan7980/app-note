package com.example.noteapp.clear_architecture.data.datasource

import com.example.noteapp.clear_architecture.data.db.local.entity.UserEntity

interface UserDataSource {
    suspend fun addUser (user : UserEntity) : Long

    suspend fun loginUser (email : String, password : String) : UserEntity?

    suspend fun checkExitsEmail (email : String) : Boolean

    suspend fun checkExitsPhone (phone : String) : Boolean

    suspend fun setUpPassword (email: String) : Int
}