package com.debaloko.community.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.debaloko.community.DebaLokoApp
import com.debaloko.community.databinding.FragmentCulturalResourcesBinding
import com.google.android.material.tabs.TabLayout

class CulturalResourcesFragment : Fragment() {
    private var _binding: FragmentCulturalResourcesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCulturalResourcesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.resourcesRecyclerView.layoutManager = LinearLayoutManager(context)
        
        val dao = (requireActivity().application as DebaLokoApp).database.culturalResourceDao()
        
        binding.categoryTabs.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                val category = when (tab?.position) {
                    0 -> "aadaa"
                    1 -> "seenaa"
                    2 -> "afaan"
                    3 -> "barnoota"
                    else -> "aadaa"
                }
                
                dao.getResourcesByCategory(category).observe(viewLifecycleOwner) { resources ->
                    // Update adapter with filtered resources
                }
            }
            
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
