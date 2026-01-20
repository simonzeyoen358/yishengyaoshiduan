package com.medical.pharmacy.data.repository

import com.medical.pharmacy.data.database.PatientDao
import com.medical.pharmacy.data.model.Patient
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PatientRepository @Inject constructor(
    private val patientDao: PatientDao
) {
    
    fun getAllPatients(): Flow<List<Patient>> = patientDao.getAllPatients()
    
    suspend fun getPatientById(patientId: String): Patient? = patientDao.getPatientById(patientId)
    
    fun searchPatients(query: String): Flow<List<Patient>> = patientDao.searchPatients(query)
    
    suspend fun insertPatient(patient: Patient) = patientDao.insertPatient(patient)
    
    suspend fun updatePatient(patient: Patient) = patientDao.updatePatient(patient)
    
    suspend fun deletePatient(patient: Patient) = patientDao.deletePatient(patient)
    
    suspend fun deactivatePatient(patientId: String) = patientDao.deactivatePatient(patientId)
}
