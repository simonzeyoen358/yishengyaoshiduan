package com.medical.pharmacy.data.database

import androidx.room.*
import com.medical.pharmacy.data.model.WorkOrder
import com.medical.pharmacy.data.model.WorkOrderStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkOrderDao {
    
    @Query("SELECT * FROM work_orders ORDER BY createdAt DESC")
    fun getAllWorkOrders(): Flow<List<WorkOrder>>
    
    @Query("SELECT * FROM work_orders WHERE id = :workOrderId")
    suspend fun getWorkOrderById(workOrderId: String): WorkOrder?
    
    @Query("SELECT * FROM work_orders WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getWorkOrdersByPatient(patientId: String): Flow<List<WorkOrder>>
    
    @Query("SELECT * FROM work_orders WHERE pharmacistId = :pharmacistId ORDER BY createdAt DESC")
    fun getWorkOrdersByPharmacist(pharmacistId: String): Flow<List<WorkOrder>>
    
    @Query("SELECT * FROM work_orders WHERE doctorId = :doctorId ORDER BY createdAt DESC")
    fun getWorkOrdersByDoctor(doctorId: String): Flow<List<WorkOrder>>
    
    @Query("SELECT * FROM work_orders WHERE status = :status ORDER BY createdAt DESC")
    fun getWorkOrdersByStatus(status: WorkOrderStatus): Flow<List<WorkOrder>>
    
    @Query("SELECT * FROM work_orders WHERE status IN ('PENDING', 'ASSIGNED') ORDER BY createdAt DESC")
    fun getPendingWorkOrders(): Flow<List<WorkOrder>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkOrder(workOrder: WorkOrder)
    
    @Update
    suspend fun updateWorkOrder(workOrder: WorkOrder)
    
    @Delete
    suspend fun deleteWorkOrder(workOrder: WorkOrder)
    
    @Query("UPDATE work_orders SET status = :status, assignedAt = :assignedAt WHERE id = :workOrderId")
    suspend fun assignWorkOrder(workOrderId: String, status: WorkOrderStatus, assignedAt: Long = System.currentTimeMillis())
    
    @Query("UPDATE work_orders SET status = :status, completedAt = :completedAt WHERE id = :workOrderId")
    suspend fun completeWorkOrder(workOrderId: String, status: WorkOrderStatus, completedAt: Long = System.currentTimeMillis())
}
