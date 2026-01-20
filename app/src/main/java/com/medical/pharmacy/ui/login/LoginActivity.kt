package com.medical.pharmacy.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import com.medical.pharmacy.R
import com.medical.pharmacy.data.model.UserRole
import com.medical.pharmacy.databinding.ActivityLoginBinding
import com.medical.pharmacy.ui.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 设置角色选择按钮点击事件
        binding.btnPharmacist.setOnClickListener {
            setSelectedRole(UserRole.PHARMACIST)
        }

        binding.btnDoctor.setOnClickListener {
            setSelectedRole(UserRole.DOCTOR)
        }

        // 默认选择药师端
        setSelectedRole(UserRole.PHARMACIST)

        // 登录按钮点击事件
        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val selectedRole = viewModel.selectedRole.value ?: UserRole.PHARMACIST

            if (username.isEmpty()) {
                binding.etUsername.error = "请输入用户名"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.etPassword.error = "请输入密码"
                return@setOnClickListener
            }

            viewModel.login(username, password)
        }
    }

    /**
     * 设置选中的角色，并更新按钮样式
     */
    private fun setSelectedRole(role: UserRole) {
        viewModel.setRole(role)
        
        // 更新按钮样式以反映选中状态
        when (role) {
            UserRole.PHARMACIST -> {
                binding.btnPharmacist.isSelected = true
                binding.btnDoctor.isSelected = false
            }
            UserRole.DOCTOR -> {
                binding.btnPharmacist.isSelected = false
                binding.btnDoctor.isSelected = true
            }
        }
    }

    private fun observeViewModel() {
        viewModel.loginState.observe(this, { state: LoginViewModel.LoginState ->
            when (state) {
                is LoginViewModel.LoginState.Success -> {
                    Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, MainActivity::class.java).apply {
                        putExtra("user_id", state.user.id)
                        putExtra("user_role", state.user.role.name)
                    }
                    startActivity(intent)
                    finish()
                }
                is LoginViewModel.LoginState.Error -> {
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                    binding.btnLogin.isEnabled = true
                    binding.btnLogin.text = "登录"
                }
                is LoginViewModel.LoginState.Loading -> {
                    binding.btnLogin.isEnabled = false
                    binding.btnLogin.text = "登录中..."
                }
                is LoginViewModel.LoginState.Idle -> {
                    binding.btnLogin.isEnabled = true
                    binding.btnLogin.text = "登录"
                }
            }
        })
    }
}
