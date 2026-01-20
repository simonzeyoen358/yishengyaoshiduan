package com.medical.pharmacy.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.medical.pharmacy.databinding.FragmentChatListBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint

class ChatListFragment : Fragment() {
    
    private var _binding: FragmentChatListBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ChatListViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // 由于ChatListViewModel使用了@Inject构造函数，需要使用Hilt的ViewModelProvider
        // 如果项目没有使用Hilt，可以修改ViewModel构造函数并提供一个Factory
        viewModel = ViewModelProvider(this).get(ChatListViewModel::class.java)
        
        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // 搜索功能
        binding.searchView.setOnQueryTextListener(object : android.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let { viewModel.searchChats(it) }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                newText?.let { viewModel.searchChats(it) }
                return true
            }
        })

        // 下拉刷新
        binding.swipeRefresh.setOnRefreshListener(object : SwipeRefreshLayout.OnRefreshListener {
            override fun onRefresh() {
                viewModel.loadChats()
            }
        })

        // 新建聊天
        binding.fabNewChat.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                // TODO: 实现新建聊天功能
            }
        })
    }

    private fun observeViewModel() {
        viewModel.chats.observe(viewLifecycleOwner, { chats: List<*> ->
            // TODO: 更新RecyclerView
            binding.swipeRefresh.setRefreshing(false)
            
            if (chats.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
            }
        })

        viewModel.isLoading.observe(viewLifecycleOwner, { isLoading: Boolean ->
            binding.swipeRefresh.setRefreshing(isLoading)
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
