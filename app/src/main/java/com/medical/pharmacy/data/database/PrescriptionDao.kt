package com.medical.pharmacy.data.database

import androidx.room.*
import com.medical.pharmacy.data.model.Prescription
import com.medical.pharmacy.data.model.PrescriptionStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface PrescriptionDao {
    
    @Query("SELECT * FROM prescriptions ORDER BY createdAt DESC")
    fun getAllPrescriptions(): Flow<List<Prescription>>
    
    @Query("SELECT * FROM prescriptions WHERE id = :prescriptionId")
    suspend fun getPrescriptionById(prescriptionId: String): Prescription?
    
    @Query("SELECT * FROM prescriptions WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getPrescriptionsByPatient(patientId: String): Flow<List<Prescription>>
    
    @Query("SELECT * FROM prescriptions WHERE pharmacistId = :pharmacistId ORDER BY createdAt DESC")
    fun getPrescriptionsByPharmacist(pharmacistId: String): Flow<List<Prescription>>
    
    @Query("SELECT * FROM prescriptions WHERE doctorId = :doctorId ORDER BY createdAt DESC")
    fun getPrescriptionsByDoctor(doctorId: String): Flow<List<Prescription>>
    
    @Query("SELECT * FROM prescriptions WHERE status = :status ORDER BY createdAt DESC")
    fun getPrescriptionsByStatus(status: PrescriptionStatus): Flow<List<Prescription>>
    
    @Query("SELECT * FROM prescriptions WHERE isHighRisk = 1 ORDER BY createdAt DESC")
    fun getHighRiskPrescriptions(): Flow<List<Prescription>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrescription(prescription: Prescription)
    
    @Update
    suspend fun updatePrescription(prescription: Prescription)
    
    @Delete
    suspend fun deletePrescription(prescription: Prescription)
    
    @Query("UPDATE prescriptions SET status = :status, updatedAt = :timestamp WHERE id = :prescriptionId")
    suspend fun updatePrescriptionStatus(prescriptionId: String, status: PrescriptionStatus, timestamp: Long = System.currentTimeMillis())
}
