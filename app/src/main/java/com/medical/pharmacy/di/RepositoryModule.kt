package com.medical.pharmacy.di

import com.medical.pharmacy.data.database.ChatDao
import com.medical.pharmacy.data.database.MessageDao
import com.medical.pharmacy.data.database.PatientDao
import com.medical.pharmacy.data.database.PrescriptionDao
import com.medical.pharmacy.data.database.WorkOrderDao
import com.medical.pharmacy.data.database.*
import com.medical.pharmacy.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepository(userDao)
    }

    @Provides
    @Singleton
    fun providePatientRepository(patientDao: PatientDao): PatientRepository {
        return PatientRepository(patientDao)
    }

    @Provides
    @Singleton
    fun providePrescriptionRepository(prescriptionDao: PrescriptionDao): PrescriptionRepository {
        return PrescriptionRepository(prescriptionDao)
    }

    @Provides
    @Singleton
    fun provideWorkOrderRepository(workOrderDao: WorkOrderDao): WorkOrderRepository {
        return WorkOrderRepository(workOrderDao)
    }

    @Provides
    @Singleton
    fun provideChatRepository(chatDao: ChatDao, messageDao: MessageDao): ChatRepository {
        return ChatRepository(chatDao, messageDao)
    }
}