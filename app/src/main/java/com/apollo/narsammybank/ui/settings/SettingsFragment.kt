package com.apollo.narsammybank.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.apollo.narsammybank.MainActivity
import com.apollo.narsammybank.R
import com.apollo.narsammybank.databinding.FragmentSettingsBinding
import com.apollo.narsammybank.ui.home.HomeFragment
import com.apollo.narsammybank.ui.profile.ProfileFragment
import com.apollo.narsammybank.ui.transfers.TransfersFragment
import com.apollo.narsammybank.ui.map.MapFragment


class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Back to Home
        binding.btnBackHome.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(HomeFragment.newInstance(), addToBackStack = false)
            Toast.makeText(requireContext(), "Going back to Home", Toast.LENGTH_SHORT).show()
        }

        // Settings Options
        binding.tvNotifications.setOnClickListener {
            Toast.makeText(requireContext(), "Notifications Settings", Toast.LENGTH_SHORT).show()
        }

        binding.tvSecurity.setOnClickListener {
            Toast.makeText(requireContext(), "Security Settings", Toast.LENGTH_SHORT).show()
        }

        binding.tvPrivacy.setOnClickListener {
            Toast.makeText(requireContext(), "Privacy Settings", Toast.LENGTH_SHORT).show()
        }

        binding.tvLanguage.setOnClickListener {
            Toast.makeText(requireContext(), "Language Settings", Toast.LENGTH_SHORT).show()
        }

        binding.tvLogout.setOnClickListener {
            Toast.makeText(requireContext(), "Logged out successfully", Toast.LENGTH_SHORT).show()
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    (activity as? MainActivity)?.replaceFragment(HomeFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_settings -> true // Already on settings
                R.id.nav_profile -> {
                    (activity as? MainActivity)?.replaceFragment(ProfileFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_transfer -> {
                    (activity as? MainActivity)?.replaceFragment(TransfersFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_map -> {
                    (activity as? MainActivity)?.replaceFragment(MapFragment.newInstance(), addToBackStack = false)
                    true
                }
                else -> false
            }
        }

        binding.bottomNavigation.selectedItemId = R.id.nav_settings
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = SettingsFragment()
    }
}


