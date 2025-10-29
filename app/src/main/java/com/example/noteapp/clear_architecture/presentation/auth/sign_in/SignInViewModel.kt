package com.example.noteapp.clear_architecture.presentation.auth.sign_in

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.clear_architecture.data.db.local.entity.UserInfo
import com.example.noteapp.clear_architecture.domain.model.UserModel
import com.example.noteapp.clear_architecture.domain.usecase.UserSessionUseCase
import com.example.noteapp.clear_architecture.domain.usecase.UserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SignInState {
    data object Idle : SignInState()
    data object Loading : SignInState()
    data class Success (val user : UserInfo) : SignInState()
    data object IsLoggedIn : SignInState()
    data class Error(val message: String) : SignInState()
}

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val userUseCase: UserUseCase,
    private val userSessionUseCase: UserSessionUseCase
) : ViewModel() {
    private val _stateSignIn = MutableStateFlow<SignInState>(SignInState.Idle)
    val stateSignIn = _stateSignIn.asStateFlow()

    fun isLoggedIn () {
        viewModelScope.launch {
            userSessionUseCase.isLoggedIn().collect { preferences ->
                if (preferences) {
                    _stateSignIn.value = SignInState.IsLoggedIn
                } else {
                    _stateSignIn.value = SignInState.Idle
                }
            }
        }
    }

    fun login(email : String, password : String) {
        _stateSignIn.value = SignInState.Loading
        viewModelScope.launch {
            try {
                val result = userUseCase.loginUser(email, password)
                if (result != null) {
                    val userInfo = UserInfo (
                        id = result.id,
                        firstName = result.firstName,
                        lastName = result.lastName,
                        email = result.email,
                        phone = result.phone
                    )
                    userSessionUseCase.saveUserInfo(userInfo)
                    _stateSignIn.value = SignInState.Success(userInfo)
                } else {
                    _stateSignIn.value = SignInState.Error("Invalid email or password")
                }
            }catch (e : Exception) {
                _stateSignIn.value = SignInState.Error(e.message.toString())
            }
        }
    }
}