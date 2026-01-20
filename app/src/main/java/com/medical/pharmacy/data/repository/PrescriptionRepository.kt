package com.medical.pharmacy.data.repository

import com.medical.pharmacy.data.database.PrescriptionDao
import com.medical.pharmacy.data.model.Prescription
import com.medical.pharmacy.data.model.PrescriptionStatus
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PrescriptionRepository @Inject constructor(
    private val prescriptionDao: PrescriptionDao
) {
    
    fun getAllPrescriptions(): Flow<List<Prescription>> = prescriptionDao.getAllPrescriptions()
    
    suspend fun getPrescriptionById(prescriptionId: String): Prescription? = 
        prescriptionDao.getPrescriptionById(prescriptionId)
    
    fun getPrescriptionsByPatient(patientId: String): Flow<List<Prescription>> = 
        prescriptionDao.getPrescriptionsByPatient(patientId)
    
    fun getPrescriptionsByPharmacist(pharmacistId: String): Flow<List<Prescription>> = 
        prescriptionDao.getPrescriptionsByPharmacist(pharmacistId)
    
    fun getPrescriptionsByDoctor(doctorId: String): Flow<List<Prescription>> = 
        prescriptionDao.getPrescriptionsByDoctor(doctorId)
    
    fun getPrescriptionsByStatus(status: PrescriptionStatus): Flow<List<Prescription>> = 
        prescriptionDao.getPrescriptionsByStatus(status)
    
    fun getHighRiskPrescriptions(): Flow<List<Prescription>> = 
        prescriptionDao.getHighRiskPrescriptions()
    
    suspend fun insertPrescription(prescription: Prescription) = 
        prescriptionDao.insertPrescription(prescription)
    
    suspend fun updatePrescription(prescription: Prescription) = 
        prescriptionDao.updatePrescription(prescription)
    
    suspend fun deletePrescription(prescription: Prescription) = 
        prescriptionDao.deletePrescription(prescription)
    
    suspend fun updatePrescriptionStatus(prescriptionId: String, status: PrescriptionStatus) = 
        prescriptionDao.updatePrescriptionStatus(prescriptionId, status)
}
