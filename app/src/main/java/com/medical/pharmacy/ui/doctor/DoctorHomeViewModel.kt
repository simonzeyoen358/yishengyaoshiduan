package com.medical.pharmacy.ui.doctor

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class DoctorHomeViewModel : ViewModel() {

    private val _pendingReviewCount = MutableLiveData<Int>()
    val pendingReviewCount: LiveData<Int> = _pendingReviewCount

    private val _highRiskCaseCount = MutableLiveData<Int>()
    val highRiskCaseCount: LiveData<Int> = _highRiskCaseCount

    private val _pendingSignatureCount = MutableLiveData<Int>()
    val pendingSignatureCount: LiveData<Int> = _pendingSignatureCount

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        // 模拟加载数据
        viewModelScope.launch {
            // 实际应用中应该从数据库或API获取数据
            _pendingReviewCount.value = 5
            _highRiskCaseCount.value = 2
            _pendingSignatureCount.value = 3
        }
    }
}