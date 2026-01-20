package com.medical.pharmacy.ui.prescription

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.medical.pharmacy.databinding.ActivityPrescriptionDetailBinding

class PrescriptionDetailActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPrescriptionDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrescriptionDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prescriptionId = intent.getStringExtra("prescription_id")
        
        // TODO: 加载处方详情
    }
}
