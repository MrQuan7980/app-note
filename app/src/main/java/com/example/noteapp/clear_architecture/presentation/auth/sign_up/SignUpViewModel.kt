package com.example.noteapp.clear_architecture.presentation.auth.sign_up

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.clear_architecture.domain.model.UserModel
import com.example.noteapp.clear_architecture.domain.usecase.UserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SignUpState {
    data object Idle : SignUpState()
    data object Loading : SignUpState()
    data object Success : SignUpState()
    data class Error(val message : String) : SignUpState()
}

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val userUseCase : UserUseCase
) : ViewModel() {
    private val _stateSignUp = MutableStateFlow<SignUpState>(SignUpState.Idle)
    val stateSignUp = _stateSignUp.asStateFlow()

    fun addUser (userModel : UserModel) {
        _stateSignUp.value = SignUpState.Loading
        viewModelScope.launch {
            try {
                val checkEmail = userUseCase.checkExitsEmail(userModel.email.toString())
                val checkPhone = userUseCase.checkExitsPhone(userModel.phone.toString())
                if (checkEmail) {
                    _stateSignUp.value = SignUpState.Error("Email already exists")
                    return@launch
                }
                if (checkPhone) {
                    _stateSignUp.value = SignUpState.Error("Phone already exists")
                    return@launch
                }
                val result = userUseCase.addUser(userModel)
                if (result > 0) {
                    _stateSignUp.value = SignUpState.Success
                } else {
                    _stateSignUp.value = SignUpState.Error("Registration failed")
                }
            }catch (e : Exception) {
                _stateSignUp.value = SignUpState.Error(e.message.toString())
            }
        }
    }
}