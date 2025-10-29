package com.example.noteapp.clear_architecture.data.repository

import com.example.noteapp.clear_architecture.data.datasource.UserDataSource
import com.example.noteapp.clear_architecture.data.db.local.entity.UserEntity
import com.example.noteapp.clear_architecture.domain.model.UserModel
import com.example.noteapp.clear_architecture.domain.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDataSource: UserDataSource
) : UserRepository {
    override suspend fun addUser(user: UserModel): Long = withContext(Dispatchers.IO) {
        return@withContext userDataSource.addUser(mapToEntity(user))
    }

    override suspend fun loginUser(email: String, password: String): UserModel? = withContext(Dispatchers.IO) {
        return@withContext userDataSource.loginUser(email, password)?.let {
            mapToModel(it)
        }
    }

    override suspend fun checkExitsEmail(email: String): Boolean {
        return userDataSource.checkExitsEmail(email)
    }

    override suspend fun checkExitsPhone(phone: String): Boolean {
        return userDataSource.checkExitsPhone(phone)
    }

    private fun mapToEntity (user : UserModel) : UserEntity {
        return UserEntity(
            id = user.id,
            firstName = user.firstName,
            lastName = user.lastName,
            email = user.email,
            phone = user.phone,
            password = user.password,
            isSecondPassword = user.isSecondPassword,
            secondPassword = user.secondPassword
        )
    }

    private fun mapToModel (user : UserEntity) : UserModel {
        return UserModel(
            id = user.id,
            firstName = user.firstName,
            lastName = user.lastName,
            email = user.email,
            phone = user.phone,
            password = user.password,
            isSecondPassword = user.isSecondPassword,
            secondPassword = user.secondPassword
        )
    }
}