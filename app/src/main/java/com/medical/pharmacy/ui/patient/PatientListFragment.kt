package com.medical.pharmacy.ui.patient

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.medical.pharmacy.data.model.Patient
import com.medical.pharmacy.databinding.FragmentPatientListBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PatientListFragment : Fragment() {
    
    private var _binding: FragmentPatientListBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PatientListViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPatientListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[PatientListViewModel::class.java]
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 搜索功能
        binding.searchView.setOnQueryTextListener(object : android.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let { viewModel.searchPatients(it) }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                newText?.let { viewModel.searchPatients(it) }
                return true
            }
        })

        // 下拉刷新
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadPatients()
        }

        // 新增患者
        binding.fabAdd.setOnClickListener {
            // TODO: 实现新增患者功能
        }
    }

    private fun observeViewModel() {
        viewModel.patients.observe(viewLifecycleOwner) { patients ->
            // TODO: 更新RecyclerView
            binding.swipeRefresh.isRefreshing = false
            
            if (patients.isEmpty()) {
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
