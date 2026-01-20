package com.medical.pharmacy.ui.pharmacist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PharmacistHomeViewModel @Inject constructor() : ViewModel() {
    
    private val _workOrderCount = MutableLiveData<Int>()
    val workOrderCount: LiveData<Int> get() = _workOrderCount
    
    private val _pendingPrescriptionCount = MutableLiveData<Int>()
    val pendingPrescriptionCount: LiveData<Int> get() = _pendingPrescriptionCount
    
    private val _highRiskCaseCount = MutableLiveData<Int>()
    val highRiskCaseCount: LiveData<Int> get() = _highRiskCaseCount
    
    init {
        loadDashboardData()
    }
    
    private fun loadDashboardData() {
        viewModelScope.launch {
            // 这里应该从Repository获取实际数据
            // 暂时使用模拟数据
            _workOrderCount.value = 12
            _pendingPrescriptionCount.value = 8
            _highRiskCaseCount.value = 3
        }
    }
}