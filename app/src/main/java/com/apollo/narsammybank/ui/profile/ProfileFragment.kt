package com.apollo.narsammybank.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.apollo.narsammybank.MainActivity
import com.apollo.narsammybank.R
import com.apollo.narsammybank.databinding.FragmentProfileBinding
import com.apollo.narsammybank.ui.home.HomeFragment
import com.apollo.narsammybank.ui.map.MapFragment
import com.apollo.narsammybank.ui.settings.SettingsFragment
import com.apollo.narsammybank.ui.transfers.TransfersFragment

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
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

        // Profile Options
        binding.tvEditProfile.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Profile", Toast.LENGTH_SHORT).show()
        }

        binding.tvMyCards.setOnClickListener {
            Toast.makeText(requireContext(), "My Cards", Toast.LENGTH_SHORT).show()
        }

        binding.tvBeneficiaries.setOnClickListener {
            Toast.makeText(requireContext(), "Beneficiaries", Toast.LENGTH_SHORT).show()
        }

        binding.tvStatements.setOnClickListener {
            Toast.makeText(requireContext(), "Account Statements", Toast.LENGTH_SHORT).show()
        }

        binding.tvHelpSupport.setOnClickListener {
            Toast.makeText(requireContext(), "Help & Support", Toast.LENGTH_SHORT).show()
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    (activity as? MainActivity)?.replaceFragment(HomeFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_profile -> true // Already on profile
                R.id.nav_settings -> {
                    (activity as? MainActivity)?.replaceFragment(SettingsFragment.newInstance(), addToBackStack = false)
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

        binding.bottomNavigation.selectedItemId = R.id.nav_profile
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = ProfileFragment()
    }
}

