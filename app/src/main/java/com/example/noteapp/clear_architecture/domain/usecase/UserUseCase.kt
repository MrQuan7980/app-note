package com.example.noteapp.clear_architecture.domain.usecase

import com.example.noteapp.clear_architecture.domain.model.UserModel
import com.example.noteapp.clear_architecture.domain.repository.UserRepository
import javax.inject.Inject

class UserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun addUser(user: UserModel): Long {
        return userRepository.addUser(user)
    }

    suspend fun loginUser(email: String, password: String): UserModel? {
        return userRepository.loginUser(email, password)
    }

    suspend fun checkExitsEmail(email: String): Boolean {
        return userRepository.checkExitsEmail(email)
    }

    suspend fun checkExitsPhone(phone: String): Boolean {
        return userRepository.checkExitsPhone(phone)
    }
}