package com.example.noteapp.clear_architecture.data.repository

import com.example.noteapp.clear_architecture.data.datasource.UserSessionDataSource
import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import com.example.noteapp.clear_architecture.domain.repository.UserSessionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserSessionRepositoryImpl @Inject constructor(
    private val userSessionDataSource: UserSessionDataSource
) : UserSessionRepository {
    override suspend fun saveUserInfo(user: UserInfo) {
        return userSessionDataSource.saveUserInfo(user)
    }

    override fun getUserInfo(): Flow<UserInfo?> {
        return userSessionDataSource.getUserInfo()
    }

    override suspend fun clearUser() {
        return userSessionDataSource.clearUser()
    }

    override fun isLoggedIn(): Flow<Boolean> {
        return userSessionDataSource.isUserLoggedIn()
    }
}