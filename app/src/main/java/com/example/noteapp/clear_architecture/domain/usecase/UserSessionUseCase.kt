package com.example.noteapp.clear_architecture.domain.usecase

import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import com.example.noteapp.clear_architecture.domain.repository.UserSessionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserSessionUseCase @Inject constructor(
    private val userSessionRepository: UserSessionRepository
) {
    suspend fun saveUserInfo (user : UserInfo) {
        return userSessionRepository.saveUserInfo(user)
    }
    fun getUserInfo() : Flow<UserInfo?> {
        return userSessionRepository.getUserInfo()
    }
    suspend fun clearUser() {
        return userSessionRepository.clearUser()
    }
    fun isLoggedIn() : Flow<Boolean> {
        return userSessionRepository.isLoggedIn()
    }
}