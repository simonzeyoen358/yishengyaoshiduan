package com.medical.pharmacy.data.repository

import com.medical.pharmacy.data.database.UserDao
import com.medical.pharmacy.data.model.User
import com.medical.pharmacy.data.model.UserRole
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userDao: UserDao
) {
    
    fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers()
    
    suspend fun getUserById(userId: String): User? = userDao.getUserById(userId)
    
    suspend fun authenticateUser(username: String, password: String): User? = 
        userDao.authenticateUser(username, password)
    
    fun getUsersByRole(role: UserRole): Flow<List<User>> = userDao.getUsersByRole(role)
    
    suspend fun insertUser(user: User) = userDao.insertUser(user)
    
    suspend fun updateUser(user: User) = userDao.updateUser(user)
    
    suspend fun deleteUser(user: User) = userDao.deleteUser(user)
    
    suspend fun deactivateUser(userId: String) = userDao.deactivateUser(userId)
}
