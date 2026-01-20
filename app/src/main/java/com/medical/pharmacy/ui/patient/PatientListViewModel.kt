package com.medical.pharmacy.ui.patient

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.medical.pharmacy.data.model.Patient
import com.medical.pharmacy.data.repository.PatientRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PatientListViewModel @Inject constructor(
    private val patientRepository: PatientRepository
) : ViewModel() {
    
    private val _patients = MutableLiveData<List<Patient>>()
    val patients: LiveData<List<Patient>> get() = _patients
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading
    
    init {
        loadPatients()
    }
    
    fun loadPatients() {
        viewModelScope.launch {
            _isLoading.value = true
            patientRepository.getAllPatients().collect {
                _patients.value = it
                _isLoading.value = false
            }
        }
    }
    
    fun searchPatients(query: String) {
        viewModelScope.launch {
            patientRepository.searchPatients(query).collect {
                _patients.value = it
            }
        }
    }
}