package com.example.noteapp.clear_architecture.data.datasource

import com.example.noteapp.clear_architecture.data.db.local.dao.UserDao
import com.example.noteapp.clear_architecture.data.db.local.entity.UserEntity
import javax.inject.Inject

class UserDataSourceImpl @Inject constructor(
    private val userDao: UserDao
) : UserDataSource {
    override suspend fun addUser(user: UserEntity): Long {
        return userDao.addUser(user)
    }

    override suspend fun loginUser(email: String, password: String): UserEntity? {
        return userDao.loginUser(email, password)
    }

    override suspend fun checkExitsEmail(email: String): Boolean {
        return userDao.checkExitsEmail(email)
    }

    override suspend fun checkExitsPhone(phone: String): Boolean {
        return userDao.checkExitsPhone(phone)
    }

    override suspend fun setUpPassword(email: String): Int {
        TODO("Not yet implemented")
    }
}