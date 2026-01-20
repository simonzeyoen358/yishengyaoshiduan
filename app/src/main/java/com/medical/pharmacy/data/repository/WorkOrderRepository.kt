package com.medical.pharmacy.data.repository

import com.medical.pharmacy.data.database.WorkOrderDao
import com.medical.pharmacy.data.model.WorkOrder
import com.medical.pharmacy.data.model.WorkOrderStatus
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WorkOrderRepository @Inject constructor(
    private val workOrderDao: WorkOrderDao
) {
    
    fun getAllWorkOrders(): Flow<List<WorkOrder>> = workOrderDao.getAllWorkOrders()
    
    suspend fun getWorkOrderById(workOrderId: String): WorkOrder? = 
        workOrderDao.getWorkOrderById(workOrderId)
    
    fun getWorkOrdersByPatient(patientId: String): Flow<List<WorkOrder>> = 
        workOrderDao.getWorkOrdersByPatient(patientId)
    
    fun getWorkOrdersByPharmacist(pharmacistId: String): Flow<List<WorkOrder>> = 
        workOrderDao.getWorkOrdersByPharmacist(pharmacistId)
    
    fun getWorkOrdersByDoctor(doctorId: String): Flow<List<WorkOrder>> = 
        workOrderDao.getWorkOrdersByDoctor(doctorId)
    
    fun getWorkOrdersByStatus(status: WorkOrderStatus): Flow<List<WorkOrder>> = 
        workOrderDao.getWorkOrdersByStatus(status)
    
    fun getPendingWorkOrders(): Flow<List<WorkOrder>> = workOrderDao.getPendingWorkOrders()
    
    suspend fun insertWorkOrder(workOrder: WorkOrder) = workOrderDao.insertWorkOrder(workOrder)
    
    suspend fun updateWorkOrder(workOrder: WorkOrder) = workOrderDao.updateWorkOrder(workOrder)
    
    suspend fun deleteWorkOrder(workOrder: WorkOrder) = workOrderDao.deleteWorkOrder(workOrder)
    
    suspend fun assignWorkOrder(workOrderId: String, status: WorkOrderStatus) = 
        workOrderDao.assignWorkOrder(workOrderId, status)
    
    suspend fun completeWorkOrder(workOrderId: String, status: WorkOrderStatus) = 
        workOrderDao.completeWorkOrder(workOrderId, status)
}
