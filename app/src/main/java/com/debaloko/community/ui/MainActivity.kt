package com.debaloko.community.ui

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.debaloko.community.R
import com.debaloko.community.databinding.ActivityMainBinding
import com.debaloko.community.ui.fragments.*
import com.debaloko.community.utils.LanguageManager

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun attachBaseContext(newBase: Context) {
        val languageCode = LanguageManager.getLanguage(newBase)
        val context = LanguageManager.updateResources(newBase, languageCode)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            loadFragment(NewsFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_news -> loadFragment(NewsFragment())
                R.id.nav_directory -> loadFragment(DirectoryFragment())
                R.id.nav_services -> loadFragment(ServiceRequestFragment())
                R.id.nav_events -> loadFragment(EventsFragment())
                R.id.nav_more -> loadFragment(MoreFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
