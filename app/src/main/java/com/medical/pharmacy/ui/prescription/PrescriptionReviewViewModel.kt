package com.medical.pharmacy.ui.prescription

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medical.pharmacy.data.model.Prescription
import com.medical.pharmacy.data.model.PrescriptionStatus
import com.medical.pharmacy.data.repository.PrescriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PrescriptionReviewViewModel @Inject constructor(
    private val prescriptionRepository: PrescriptionRepository
) : ViewModel() {
    
    private val _prescriptions = MutableLiveData<List<Prescription>>()
    val prescriptions: LiveData<List<Prescription>> = _prescriptions

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadPrescriptions()
    }

    fun loadPrescriptions() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                prescriptionRepository.getAllPrescriptions().collect {
                    _prescriptions.value = it
                }
            } catch (e: Exception) {
                // 处理错误
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun filterByStatus(status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                prescriptionRepository.getAllPrescriptions().collect {
                    val filteredPrescriptions = when (status) {
                        "PENDING" -> it.filter { prescription -> prescription.status == PrescriptionStatus.DOCTOR_REVIEW }
                        "APPROVED" -> it.filter { prescription -> prescription.status == PrescriptionStatus.APPROVED }
                        else -> it
                    }
                    _prescriptions.value = filteredPrescriptions
                }
            } catch (e: Exception) {
                // 处理错误
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun approvePrescription(prescriptionId: String) {
        viewModelScope.launch {
            try {
                val prescription = prescriptionRepository.getPrescriptionById(prescriptionId)
                prescription?.let {
                    val updatedPrescription = it.copy(status = PrescriptionStatus.APPROVED)
                    prescriptionRepository.updatePrescription(updatedPrescription)
                    loadPrescriptions() // 重新加载列表
                }
            } catch (e: Exception) {
                // 处理错误
            }
        }
    }

    fun rejectPrescription(prescriptionId: String, reason: String) {
        viewModelScope.launch {
            try {
                val prescription = prescriptionRepository.getPrescriptionById(prescriptionId)
                prescription?.let {
                    val updatedPrescription = it.copy(status = PrescriptionStatus.CANCELLED)
                    prescriptionRepository.updatePrescription(updatedPrescription)
                    loadPrescriptions() // 重新加载列表
                }
            } catch (e: Exception) {
                // 处理错误
            }
        }
    }
}
