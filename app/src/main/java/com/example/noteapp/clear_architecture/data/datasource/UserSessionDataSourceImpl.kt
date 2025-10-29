package com.example.noteapp.clear_architecture.data.datasource

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import com.example.noteapp.component.AppDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore : DataStore<Preferences> by preferencesDataStore(name = AppDataStore.APP_NAME)

class UserSessionDataSourceImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : UserSessionDataSource {

    companion object {
        private val USER_ID = longPreferencesKey(AppDataStore.USER_ID)
        private val USER_FIRST_NAME = stringPreferencesKey(AppDataStore.USER_FIRST_NAME)
        private val USER_LAST_NAME = stringPreferencesKey(AppDataStore.USER_LAST_NAME)
        private val USER_EMAIL = stringPreferencesKey(AppDataStore.USER_EMAIL)
        private val USER_PHONE = stringPreferencesKey(AppDataStore.USER_PHONE)
        private val IS_LOGGED_IN = booleanPreferencesKey(AppDataStore.IS_LOGGED_IN)
    }
    override suspend fun saveUserInfo(user: UserInfo) {
        context.dataStore.edit { preferences ->
            preferences[USER_ID] = user.id ?: 0L
            preferences[USER_FIRST_NAME] = user.firstName ?: ""
            preferences[USER_LAST_NAME] = user.lastName ?: ""
            preferences[USER_EMAIL] = user.email ?: ""
            preferences[USER_PHONE] = user.phone ?: ""
            preferences[IS_LOGGED_IN] = true
        }
    }

    override fun getUserInfo(): Flow<UserInfo?> {
        return context.dataStore.data.map { preferences ->
            val isLoggedIn = preferences[IS_LOGGED_IN] == true
            if (isLoggedIn) {
                UserInfo(
                    id = preferences[USER_ID] ?: 0L,
                    firstName = preferences[USER_FIRST_NAME],
                    lastName = preferences[USER_LAST_NAME],
                    email = preferences[USER_EMAIL],
                    phone = preferences[USER_PHONE]
                )
            } else {
                null
            }
        }
    }

    override suspend fun clearUser() {
        context.dataStore.edit {  preferences ->
            preferences.clear()
        }
    }

    override fun isUserLoggedIn(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[IS_LOGGED_IN] == true
        }
    }
}