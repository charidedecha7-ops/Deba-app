package com.debaloko.community.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.debaloko.community.databinding.FragmentMoreBinding

class MoreFragment : Fragment() {
    private var _binding: FragmentMoreBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMoreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.cardCultural.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(android.R.id.content, CulturalResourcesFragment())
                .addToBackStack(null)
                .commit()
        }
        
        binding.cardFeedback.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(android.R.id.content, FeedbackFragment())
                .addToBackStack(null)
                .commit()
        }
        
        binding.cardSettings.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(android.R.id.content, SettingsFragment())
                .addToBackStack(null)
                .commit()
        }
        
        binding.cardAbout.setOnClickListener {
            // Show about dialog
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
