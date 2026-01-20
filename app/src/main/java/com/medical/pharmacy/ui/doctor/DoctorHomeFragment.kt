package com.medical.pharmacy.ui.doctor

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.medical.pharmacy.R
import com.medical.pharmacy.databinding.FragmentDoctorHomeBinding

class DoctorHomeFragment : Fragment() {
    
    private var _binding: FragmentDoctorHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: DoctorHomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this).get(DoctorHomeViewModel::class.java)
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 处方审核卡片点击事件
        binding.cardPrescriptionReview.setOnClickListener {
            findNavController().navigate(R.id.action_doctorHome_to_prescriptionReview)
        }

        // 高风险病例卡片点击事件
        binding.cardHighRiskCases.setOnClickListener {
            findNavController().navigate(R.id.action_doctorHome_to_highRiskCases)
        }

        // 电子签名卡片点击事件
        binding.cardElectronicSignature.setOnClickListener {
            findNavController().navigate(R.id.action_doctorHome_to_electronicSignature)
        }

        // 患者管理卡片点击事件
        binding.cardPatientManagement.setOnClickListener {
            findNavController().navigate(R.id.action_doctorHome_to_patientManagement)
        }
    }

    private fun observeViewModel() {
        viewModel.pendingReviewCount.observe(viewLifecycleOwner, { count: Int ->
            binding.tvPendingReviewCount.text = count.toString()
        })

        viewModel.highRiskCaseCount.observe(viewLifecycleOwner, { count: Int ->
            binding.tvHighRiskCaseCount.text = count.toString()
        })

        viewModel.pendingSignatureCount.observe(viewLifecycleOwner, { count: Int ->
            binding.tvPendingSignatureCount.text = count.toString()
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
