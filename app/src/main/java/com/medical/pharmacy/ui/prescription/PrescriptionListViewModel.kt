package com.medical.pharmacy.ui.prescription

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medical.pharmacy.data.model.Prescription
import com.medical.pharmacy.data.model.PrescriptionType
import com.medical.pharmacy.data.repository.PrescriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PrescriptionListViewModel @Inject constructor(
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

    fun searchPrescriptions(patientId: String, doctorId: String, prescriptionType: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                prescriptionRepository.getAllPrescriptions().collect {
                    var filteredPrescriptions = it
                    
                    // 根据条件筛选
                    if (patientId.isNotEmpty()) {
                        filteredPrescriptions = filteredPrescriptions.filter { prescription -> prescription.patientId == patientId }
                    }
                    
                    if (doctorId.isNotEmpty()) {
                        filteredPrescriptions = filteredPrescriptions.filter { prescription -> prescription.doctorId == doctorId }
                    }
                    
                    if (prescriptionType > 0) {
                        val type = when (prescriptionType) {
                            1 -> com.medical.pharmacy.data.model.PrescriptionType.OUTPATIENT
                            2 -> com.medical.pharmacy.data.model.PrescriptionType.INPATIENT
                            3 -> com.medical.pharmacy.data.model.PrescriptionType.HOME
                            4 -> com.medical.pharmacy.data.model.PrescriptionType.PHARMACY
                            else -> null
                        }
                        if (type != null) {
                            filteredPrescriptions = filteredPrescriptions.filter { prescription -> prescription.prescriptionType == type }
                        }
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
}
