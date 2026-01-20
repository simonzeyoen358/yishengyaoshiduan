package com.medical.pharmacy.data.database

import android.content.Context
import android.content.ContentValues
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.medical.pharmacy.data.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Patient::class,
        Prescription::class,
        WorkOrder::class,
        Chat::class,
        Message::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun patientDao(): PatientDao
    abstract fun prescriptionDao(): PrescriptionDao
    abstract fun workOrderDao(): WorkOrderDao
    abstract fun chatDao(): ChatDao
    abstract fun messageDao(): MessageDao

    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        initializeData(database)
                        Log.d("AppDatabase", "数据库初始化数据插入成功")
                    } catch (e: Exception) {
                        Log.e("AppDatabase", "数据库初始化数据插入失败: ${e.message}")
                        e.printStackTrace()
                    }
                }
            }
        }

        private suspend fun initializeData(database: AppDatabase) {
            val userDao = database.userDao()

            // 只插入基本的用户数据，确保应用能正常启动
            val doctor = User(
                id = "1",
                username = "doctor",
                password = "123456",
                name = "张医生",
                role = UserRole.DOCTOR,
                email = "doctor@example.com",
                phone = "13800138001"
            )
            val pharmacist = User(
                id = "2",
                username = "pharmacist",
                password = "123456",
                name = "李药师",
                role = UserRole.PHARMACIST,
                email = "pharmacist@example.com",
                phone = "13900139001"
            )
            userDao.insertUser(doctor)
            userDao.insertUser(pharmacist)
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "medical_pharmacy_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseCallback())
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
