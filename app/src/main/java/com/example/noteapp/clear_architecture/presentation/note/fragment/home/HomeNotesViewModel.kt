package com.example.noteapp.clear_architecture.presentation.note.fragment.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import com.example.noteapp.clear_architecture.domain.usecase.UserSessionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class HomeState {
    data object Idle : HomeState()
    data object Loading : HomeState()
    data object ClearDataStore : HomeState()
    data class Success (val user : UserInfo) : HomeState()
    data class Error (val error : String) : HomeState()
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userSessionUseCase: UserSessionUseCase
) : ViewModel() {
    private val _homeState = MutableStateFlow<HomeState>(HomeState.Idle)
    val homeState = _homeState.asStateFlow()

    fun init() {
        _homeState.value = HomeState.Idle
        viewModelScope.launch {
            try {
                userSessionUseCase.isLoggedIn().collect { isLoggedIn ->
                    if (isLoggedIn) {
                        userSessionUseCase.getUserInfo().collect { userInfo ->
                            if (userInfo != null) {
                                _homeState.value = HomeState.Success(userInfo)
                            } else {
                                _homeState.value = HomeState.Error("User info is null")
                            }
                        }
                    }
                }
            }catch (e : Exception) {
                _homeState.value = HomeState.Error(e.message.toString())
            }
        }
    }

    fun clearDataStore() {
        viewModelScope.launch {
            userSessionUseCase.clearUser()
            _homeState.value = HomeState.ClearDataStore
        }
    }
 }