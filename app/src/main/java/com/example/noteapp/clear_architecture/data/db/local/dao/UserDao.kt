package com.example.noteapp.clear_architecture.data.db.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.noteapp.clear_architecture.data.db.local.entity.UserEntity
import com.example.noteapp.component.MyQuery

@Dao
interface UserDao {

    @Insert
    suspend fun addUser (user : UserEntity) : Long

    @Query(MyQuery.QUERY_LOGIN_ACCOUNT)
    suspend fun loginUser(email : String, password : String) : UserEntity?

    @Query(MyQuery.QUERY_EXISTS_EMAIL)
    suspend fun checkExitsEmail (email : String) : Boolean

    @Query(MyQuery.QUERY_EXISTS_PHONE)
    suspend fun checkExitsPhone (phone : String) : Boolean

    @Query(MyQuery.QUERY_UPDATE_PASSWORD)
    suspend fun updatePassword (email : String, password : String) : Int
}