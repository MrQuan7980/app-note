package com.example.noteapp.clear_architecture.domain.repository

import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import kotlinx.coroutines.flow.Flow

interface UserSessionRepository {
    suspend fun saveUserInfo (user : UserInfo)
    fun getUserInfo () : Flow<UserInfo?>
    suspend fun clearUser()
    fun isLoggedIn() : Flow<Boolean>
}