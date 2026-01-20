package com.medical.pharmacy.ui.pharmacist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.medical.pharmacy.R
import com.medical.pharmacy.databinding.FragmentPharmacistHomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PharmacistHomeFragment : Fragment() {
    
    private var _binding: FragmentPharmacistHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PharmacistHomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPharmacistHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[PharmacistHomeViewModel::class.java]
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 新建工作单按钮点击事件
        binding.btnNewWorkOrder.setOnClickListener {
            findNavController().navigate(R.id.action_pharmacistHome_to_workOrders)
        }

        // 编辑处方按钮点击事件
        binding.btnEditPrescription.setOnClickListener {
            findNavController().navigate(R.id.action_pharmacistHome_to_prescriptionIssuance)
        }

        // 开始聊天按钮点击事件
        binding.btnStartChat.setOnClickListener {
            findNavController().navigate(R.id.action_pharmacistHome_to_patientCommunication)
        }

        // 统计卡片点击事件
        binding.tvPendingWorkOrders.setOnClickListener {
            findNavController().navigate(R.id.action_pharmacistHome_to_workOrders)
        }
        
        binding.tvPendingPrescriptions.setOnClickListener {
            findNavController().navigate(R.id.action_pharmacistHome_to_prescriptionIssuance)
        }
        
        binding.tvHighRiskCases.setOnClickListener {
            findNavController().navigate(R.id.action_pharmacistHome_to_highRiskCases)
        }
    }

    private fun observeViewModel() {
        viewModel.workOrderCount.observe(viewLifecycleOwner) { count: Int ->
            binding.tvPendingWorkOrders.text = count.toString()
        }

        viewModel.pendingPrescriptionCount.observe(viewLifecycleOwner) { count: Int ->
            binding.tvPendingPrescriptions.text = count.toString()
        }

        viewModel.highRiskCaseCount.observe(viewLifecycleOwner) { count: Int ->
            binding.tvHighRiskCases.text = count.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}