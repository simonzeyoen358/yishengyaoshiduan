package com.medical.pharmacy.ui.patient

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.medical.pharmacy.data.model.Patient
import com.medical.pharmacy.databinding.ItemPatientBinding

class PatientAdapter(
    private val patients: List<Patient>,
    private val onItemClick: (Patient) -> Unit
) : RecyclerView.Adapter<PatientAdapter.PatientViewHolder>() {

    class PatientViewHolder(private val binding: ItemPatientBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(patient: Patient, onItemClick: (Patient) -> Unit) {
            binding.tvPatientName.text = patient.name
            binding.tvPatientPhone.text = patient.phone
            binding.tvPatientAge.text = "${patient.age}岁"
            
            binding.root.setOnClickListener {
                onItemClick(patient)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PatientViewHolder {
        val binding = ItemPatientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PatientViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PatientViewHolder, position: Int) {
        holder.bind(patients[position], onItemClick)
    }

    override fun getItemCount(): Int = patients.size
}
