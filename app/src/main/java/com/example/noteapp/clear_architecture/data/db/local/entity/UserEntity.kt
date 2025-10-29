package com.example.noteapp.clear_architecture.data.db.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0,
    @ColumnInfo(name = "firstName")
    val firstName : String ?= null,
    @ColumnInfo(name = "lastName")
    val lastName : String ?= null,
    @ColumnInfo(name = "email")
    val email : String ?= null,
    @ColumnInfo(name = "phone")
    val phone : String ?= null,
    @ColumnInfo(name = "password")
    val password : String ?= null,
    @ColumnInfo(name = "isSecondPassword")
    val isSecondPassword : Boolean ?= false,
    @ColumnInfo(name = "secondPassword")
    val secondPassword : String ?= null,
)
