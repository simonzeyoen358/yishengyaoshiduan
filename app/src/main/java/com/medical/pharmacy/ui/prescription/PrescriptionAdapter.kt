package com.medical.pharmacy.ui.prescription

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.medical.pharmacy.data.model.Prescription
import com.medical.pharmacy.databinding.ItemPrescriptionBinding

class PrescriptionAdapter(
    private val prescriptions: List<Prescription>,
    private val onItemClick: (Prescription) -> Unit
) : RecyclerView.Adapter<PrescriptionAdapter.PrescriptionViewHolder>() {

    class PrescriptionViewHolder(private val binding: ItemPrescriptionBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(prescription: Prescription, onItemClick: (Prescription) -> Unit) {
            binding.tvPrescriptionId.text = "处方ID: ${prescription.id}"
            binding.tvPrescriptionType.text = "类型: ${prescription.prescriptionType}"
            binding.tvPrescriptionStatus.text = "状态: ${prescription.status}"
            
            binding.root.setOnClickListener {
                onItemClick(prescription)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PrescriptionViewHolder {
        val binding = ItemPrescriptionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PrescriptionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PrescriptionViewHolder, position: Int) {
        holder.bind(prescriptions[position], onItemClick)
    }

    override fun getItemCount(): Int = prescriptions.size
}
