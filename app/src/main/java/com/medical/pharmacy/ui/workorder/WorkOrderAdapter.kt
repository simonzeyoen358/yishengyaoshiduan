package com.medical.pharmacy.ui.workorder

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.medical.pharmacy.data.model.WorkOrder
import com.medical.pharmacy.databinding.ItemWorkOrderBinding

class WorkOrderAdapter(
    private val workOrders: List<WorkOrder>,
    private val onItemClick: (WorkOrder) -> Unit
) : RecyclerView.Adapter<WorkOrderAdapter.WorkOrderViewHolder>() {

    class WorkOrderViewHolder(private val binding: ItemWorkOrderBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(workOrder: WorkOrder, onItemClick: (WorkOrder) -> Unit) {
            binding.tvWorkOrderId.text = "工单ID: ${workOrder.id}"
            binding.tvWorkOrderType.text = "类型: ${workOrder.type}"
            binding.tvWorkOrderStatus.text = "状态: ${workOrder.status}"
            
            binding.root.setOnClickListener {
                onItemClick(workOrder)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkOrderViewHolder {
        val binding = ItemWorkOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WorkOrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkOrderViewHolder, position: Int) {
        holder.bind(workOrders[position], onItemClick)
    }

    override fun getItemCount(): Int = workOrders.size
}
