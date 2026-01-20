package com.medical.pharmacy.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medical.pharmacy.data.model.User
import com.medical.pharmacy.data.model.UserRole
import com.medical.pharmacy.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState

    private val _currentUser = MutableLiveData<User?>()
    val currentUser: LiveData<User?> = _currentUser

    private val _selectedRole = MutableLiveData<UserRole>()
    val selectedRole: LiveData<UserRole> = _selectedRole

    fun setRole(role: UserRole) {
        _selectedRole.value = role
    }

    fun login(username: String, password: String) {
        val role = _selectedRole.value ?: UserRole.PHARMACIST
        if (username.isBlank() || password.isBlank()) {
            _loginState.value = LoginState.Error("用户名和密码不能为空")
            return
        }

        _loginState.value = LoginState.Loading

        viewModelScope.launch {
            try {
                val user = userRepository.authenticateUser(username, password)
                if (user != null && user.role == role) {
                    _currentUser.value = user
                    _loginState.value = LoginState.Success(user)
                } else {
                    _loginState.value = LoginState.Error("用户名、密码或角色不正确")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error("登录失败: ${e.message}")
            }
        }
    }

    fun clearLoginState() {
        _loginState.value = LoginState.Idle
    }

    sealed class LoginState {
        object Idle : LoginState()
        object Loading : LoginState()
        data class Success(val user: User) : LoginState()
        data class Error(val message: String) : LoginState()
    }
}
