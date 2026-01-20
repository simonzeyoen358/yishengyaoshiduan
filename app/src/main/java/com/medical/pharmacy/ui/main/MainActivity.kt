package com.medical.pharmacy.ui.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.medical.pharmacy.R
import com.medical.pharmacy.data.model.UserRole
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val userRole = intent.getStringExtra("user_role")?.let { UserRole.valueOf(it) }
            ?: UserRole.PHARMACIST

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // 根据用户角色设置不同的导航图
        val navGraphResId = when (userRole) {
            UserRole.PHARMACIST -> R.navigation.nav_pharmacist
            UserRole.DOCTOR -> R.navigation.nav_doctor
        }
        navController.setGraph(navGraphResId)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setupWithNavController(navController)
    }
}
