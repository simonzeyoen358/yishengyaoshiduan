package com.medical.pharmacy.ui.prescription

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.medical.pharmacy.databinding.FragmentPrescriptionListBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PrescriptionListFragment : Fragment() {
    
    private var _binding: FragmentPrescriptionListBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PrescriptionListViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrescriptionListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[PrescriptionListViewModel::class.java]
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 搜索按钮
        binding.btnSearch.setOnClickListener {
            val patientId = binding.etPatientId.text.toString().trim()
            val doctorId = binding.etDoctorId.text.toString().trim()
            val prescriptionType = binding.spinnerPrescriptionType.selectedItemPosition
            
            viewModel.searchPrescriptions(patientId, doctorId, prescriptionType)
        }

        // 重置按钮
        binding.btnReset.setOnClickListener {
            binding.etPatientId.text?.clear()
            binding.etDoctorId.text?.clear()
            binding.spinnerPrescriptionType.setSelection(0)
            viewModel.loadPrescriptions()
        }

        // 新增按钮
        binding.btnAdd.setOnClickListener {
            // TODO: 实现新增功能
        }

        // 下拉刷新
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadPrescriptions()
        }
    }

    private fun observeViewModel() {
        viewModel.prescriptions.observe(viewLifecycleOwner) { prescriptions ->
            // TODO: 更新RecyclerView
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.swipeRefresh.isRefreshing = isLoading
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
