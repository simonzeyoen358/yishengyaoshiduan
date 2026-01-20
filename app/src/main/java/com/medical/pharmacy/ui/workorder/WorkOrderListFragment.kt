package com.medical.pharmacy.ui.workorder

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.medical.pharmacy.databinding.FragmentWorkOrderListBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class WorkOrderListFragment : Fragment() {
    
    private var _binding: FragmentWorkOrderListBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: WorkOrderListViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWorkOrderListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[WorkOrderListViewModel::class.java]
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 筛选按钮
        binding.btnFilterPending.setOnClickListener {
            viewModel.filterByStatus("PENDING")
        }

        binding.btnFilterInProgress.setOnClickListener {
            viewModel.filterByStatus("IN_PROGRESS")
        }

        binding.btnFilterCompleted.setOnClickListener {
            viewModel.filterByStatus("COMPLETED")
        }

        binding.btnFilterAll.setOnClickListener {
            viewModel.loadWorkOrders()
        }

        // 下拉刷新
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadWorkOrders()
        }

        // 新增工单
        binding.fabAdd.setOnClickListener {
            // TODO: 实现新增功能
        }
    }

    private fun observeViewModel() {
        viewModel.workOrders.observe(viewLifecycleOwner) { workOrders ->
            // TODO: 更新RecyclerView
            binding.swipeRefresh.isRefreshing = false
            
            if (workOrders.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
            }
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
