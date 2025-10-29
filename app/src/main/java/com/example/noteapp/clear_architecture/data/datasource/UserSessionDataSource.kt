package com.example.noteapp.clear_architecture.data.datasource

import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import kotlinx.coroutines.flow.Flow

interface UserSessionDataSource {
    suspend fun saveUserInfo(user : UserInfo)
    fun getUserInfo() : Flow<UserInfo?>
    suspend fun clearUser()
    fun isUserLoggedIn() : Flow<Boolean>
}