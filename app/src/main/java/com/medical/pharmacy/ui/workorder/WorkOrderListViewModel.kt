package com.medical.pharmacy.ui.workorder

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medical.pharmacy.data.model.WorkOrder
import com.medical.pharmacy.data.model.WorkOrderStatus
import com.medical.pharmacy.data.repository.WorkOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WorkOrderListViewModel @Inject constructor(
    private val workOrderRepository: WorkOrderRepository
) : ViewModel() {
    
    private val _workOrders = MutableLiveData<List<WorkOrder>>()
    val workOrders: LiveData<List<WorkOrder>> = _workOrders

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadWorkOrders()
    }

    fun loadWorkOrders() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                workOrderRepository.getAllWorkOrders().collect {
                    _workOrders.value = it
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
                workOrderRepository.getAllWorkOrders().collect {
                    val filteredWorkOrders = when (status) {
                        "PENDING" -> it.filter { workOrder -> workOrder.status == WorkOrderStatus.PENDING }
                        "IN_PROGRESS" -> it.filter { workOrder -> workOrder.status == WorkOrderStatus.IN_PROGRESS }
                        "COMPLETED" -> it.filter { workOrder -> workOrder.status == WorkOrderStatus.COMPLETED }
                        else -> it
                    }
                    _workOrders.value = filteredWorkOrders
                }
            } catch (e: Exception) {
                // 处理错误
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateWorkOrderStatus(workOrderId: String, newStatus: WorkOrderStatus) {
        viewModelScope.launch {
            try {
                val workOrder = workOrderRepository.getWorkOrderById(workOrderId)
                workOrder?.let { 
                    val updatedWorkOrder = it.copy(status = newStatus)
                    workOrderRepository.updateWorkOrder(updatedWorkOrder)
                    loadWorkOrders() // 重新加载列表
                }
            } catch (e: Exception) {
                // 处理错误
            }
        }
    }
}
