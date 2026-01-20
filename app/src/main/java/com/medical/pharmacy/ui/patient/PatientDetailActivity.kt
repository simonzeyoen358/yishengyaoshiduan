package com.medical.pharmacy.ui.patient

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.medical.pharmacy.databinding.ActivityPatientDetailBinding

class PatientDetailActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPatientDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPatientDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val patientId = intent.getStringExtra("patient_id")
        
        // TODO: 加载患者详情
    }
}
