package com.debaloko.community.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import com.debaloko.community.R
import com.debaloko.community.databinding.FragmentSettingsBinding
import com.debaloko.community.ui.MainActivity
import com.debaloko.community.utils.LanguageManager

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Set current language
        val currentLanguage = LanguageManager.getLanguage(requireContext())
        when (currentLanguage) {
            LanguageManager.LANGUAGE_OROMO -> binding.radioOromo.isChecked = true
            LanguageManager.LANGUAGE_AMHARIC -> binding.radioAmharic.isChecked = true
            LanguageManager.LANGUAGE_ENGLISH -> binding.radioEnglish.isChecked = true
        }
        
        // Language change listener
        binding.languageRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val languageCode = when (checkedId) {
                R.id.radio_oromo -> LanguageManager.LANGUAGE_OROMO
                R.id.radio_amharic -> LanguageManager.LANGUAGE_AMHARIC
                R.id.radio_english -> LanguageManager.LANGUAGE_ENGLISH
                else -> LanguageManager.LANGUAGE_OROMO
            }
            
            if (languageCode != currentLanguage) {
                LanguageManager.setLanguage(requireContext(), languageCode)
                restartActivity()
            }
        }
        
        // Load notification preferences
        val prefs = requireContext().getSharedPreferences("notification_prefs", 0)
        binding.switchNewsNotifications.isChecked = prefs.getBoolean("news_notifications", true)
        binding.switchEventNotifications.isChecked = prefs.getBoolean("event_notifications", true)
        binding.switchEmergencyNotifications.isChecked = prefs.getBoolean("emergency_notifications", true)
        
        // Save notification preferences
        binding.switchNewsNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("news_notifications", isChecked).apply()
        }
        
        binding.switchEventNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("event_notifications", isChecked).apply()
        }
        
        binding.switchEmergencyNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("emergency_notifications", isChecked).apply()
        }
    }

    private fun restartActivity() {
        val intent = Intent(requireContext(), MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        requireActivity().finish()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
