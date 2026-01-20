package com.medical.pharmacy.data.database

import androidx.room.*
import com.medical.pharmacy.data.model.Patient
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    
    @Query("SELECT * FROM patients WHERE isActive = 1")
    fun getAllPatients(): Flow<List<Patient>>
    
    @Query("SELECT * FROM patients WHERE id = :patientId")
    suspend fun getPatientById(patientId: String): Patient?
    
    @Query("SELECT * FROM patients WHERE name LIKE '%' || :query || '%' AND isActive = 1")
    fun searchPatients(query: String): Flow<List<Patient>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPatient(patient: Patient)
    
    @Update
    suspend fun updatePatient(patient: Patient)
    
    @Delete
    suspend fun deletePatient(patient: Patient)
    
    @Query("UPDATE patients SET isActive = 0 WHERE id = :patientId")
    suspend fun deactivatePatient(patientId: String)
}
