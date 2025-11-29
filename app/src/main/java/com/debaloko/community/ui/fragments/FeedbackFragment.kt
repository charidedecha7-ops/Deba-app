package com.debaloko.community.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.debaloko.community.DebaLokoApp
import com.debaloko.community.R
import com.debaloko.community.data.repository.FeedbackRepository
import com.debaloko.community.databinding.FragmentFeedbackBinding
import kotlinx.coroutines.launch

class FeedbackFragment : Fragment() {
    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!
    private lateinit var repository: FeedbackRepository

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val feedbackDao = (requireActivity().application as DebaLokoApp).database.feedbackDao()
        repository = FeedbackRepository(feedbackDao)
        
        binding.submitFeedbackButton.setOnClickListener {
            submitFeedback()
        }
    }

    private fun submitFeedback() {
        val content = binding.feedbackContent.text.toString().trim()
        
        if (content.isEmpty()) {
            Toast.makeText(context, "Maaloo yaada kee barreessi", Toast.LENGTH_SHORT).show()
            return
        }
        
        val type = when {
            binding.chipYaada.isChecked -> "yaada"
            binding.chipGorsa.isChecked -> "gorsa"
            binding.chipKomii.isChecked -> "komii"
            else -> "yaada"
        }
        
        lifecycleScope.launch {
            repository.submitFeedback(type, content, null)
            Toast.makeText(context, getString(R.string.feedback_sent), Toast.LENGTH_SHORT).show()
            binding.feedbackContent.text?.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
