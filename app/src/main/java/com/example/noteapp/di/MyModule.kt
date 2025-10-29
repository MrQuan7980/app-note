package com.example.noteapp.di

import android.content.Context
import androidx.room.Room
import com.example.noteapp.BuildConfig
import com.example.noteapp.clear_architecture.data.datasource.UserDataSource
import com.example.noteapp.clear_architecture.data.datasource.UserDataSourceImpl
import com.example.noteapp.clear_architecture.data.datasource.ForgotPasswordDataSource
import com.example.noteapp.clear_architecture.data.datasource.ForgotPasswordDataSourceImpl
import com.example.noteapp.clear_architecture.data.datasource.UserSessionDataSource
import com.example.noteapp.clear_architecture.data.datasource.UserSessionDataSourceImpl
import com.example.noteapp.clear_architecture.data.db.local.dao.UserDao
import com.example.noteapp.clear_architecture.data.db.local.room.AppDatabase
import com.example.noteapp.clear_architecture.data.repository.ForgotPasswordRepositoryImpl
import com.example.noteapp.clear_architecture.data.repository.UserRepositoryImpl
import com.example.noteapp.clear_architecture.data.repository.UserSessionRepositoryImpl
import com.example.noteapp.clear_architecture.domain.repository.ForgotPasswordRepository
import com.example.noteapp.clear_architecture.domain.repository.UserRepository
import com.example.noteapp.clear_architecture.domain.repository.UserSessionRepository
import com.example.noteapp.clear_architecture.domain.usecase.ForgotPasswordUseCase
import com.example.noteapp.clear_architecture.domain.usecase.UserSessionUseCase
import com.example.noteapp.clear_architecture.domain.usecase.UserUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MyModule {

    @Provides
    @Singleton
    fun providesAppDatabase (@ApplicationContext context: Context) : AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, "app_database").fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun providesUserDao (db : AppDatabase) : UserDao {
        return db.userDao()
    }

    @Provides
    @Singleton
    fun providesUserRepositoryImpl (userDataSource: UserDataSource) : UserRepository {
        return UserRepositoryImpl(userDataSource)
    }

    @Provides
    @Singleton
    fun providesUserDataSourceImpl (userDao: UserDao) : UserDataSource {
        return UserDataSourceImpl(userDao)
    }

    @Provides
    @Singleton
    fun providesUserUseCase (userRepository: UserRepository) : UserUseCase {
        return UserUseCase(userRepository)
    }

    @Singleton
    @Provides
    fun providesForgotPasswordRepositoryImpl (user: ForgotPasswordDataSource) : ForgotPasswordRepository {
        return ForgotPasswordRepositoryImpl(user)
    }

    @Singleton
    @Provides
    fun providesForgotPasswordDataSourceImpl (userDao: UserDao) : ForgotPasswordDataSource {
        return ForgotPasswordDataSourceImpl(userDao, BuildConfig.SENDER_EMAIL, BuildConfig.SENDER_PASSWORD)
    }

    @Singleton
    @Provides
    fun providesForgotPasswordUseCase (repository: ForgotPasswordRepository) : ForgotPasswordUseCase {
        return ForgotPasswordUseCase(repository)
    }

    @Singleton
    @Provides
    fun providesUserSessionUseCase (userSessionRepository: UserSessionRepository) : UserSessionUseCase {
        return UserSessionUseCase(userSessionRepository)
    }

    @Singleton
    @Provides
    fun providesUserSessionRepositoryImpl (userSessionDataSource: UserSessionDataSource) : UserSessionRepository {
        return UserSessionRepositoryImpl (userSessionDataSource)
    }

    @Singleton
    @Provides
    fun providesUserSessionDataSourceImpl (@ApplicationContext context: Context) : UserSessionDataSource {
        return UserSessionDataSourceImpl(context)
    }
}