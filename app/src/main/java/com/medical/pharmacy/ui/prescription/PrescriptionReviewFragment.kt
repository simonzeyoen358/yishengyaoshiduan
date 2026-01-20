package com.medical.pharmacy.ui.prescription

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.medical.pharmacy.databinding.FragmentPrescriptionReviewBinding

class PrescriptionReviewFragment : Fragment() {
    
    private var _binding: FragmentPrescriptionReviewBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PrescriptionReviewViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrescriptionReviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[PrescriptionReviewViewModel::class.java]
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 筛选按钮
        binding.btnFilterPending.setOnClickListener {
            viewModel.filterByStatus("PENDING")
        }

        binding.btnFilterApproved.setOnClickListener {
            viewModel.filterByStatus("APPROVED")
        }

        binding.btnFilterAll.setOnClickListener {
            viewModel.loadPrescriptions()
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
