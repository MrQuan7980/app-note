package com.example.noteapp.clear_architecture.data.db.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.noteapp.clear_architecture.data.db.local.dao.UserDao
import com.example.noteapp.clear_architecture.data.db.local.entity.UserEntity

@Database(entities = [UserEntity::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
}