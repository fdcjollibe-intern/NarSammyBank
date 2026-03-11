package com.apollo.narsammybank.ui.map

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.apollo.narsammybank.MainActivity
import com.apollo.narsammybank.R
import com.apollo.narsammybank.databinding.FragmentMapBinding
import com.apollo.narsammybank.ui.home.HomeFragment
import com.apollo.narsammybank.ui.profile.ProfileFragment
import com.apollo.narsammybank.ui.settings.SettingsFragment
import com.apollo.narsammybank.ui.transfers.TransfersFragment

class MapFragment : Fragment() {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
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

        // Map Options
        binding.tvFindAtm.setOnClickListener {
            Toast.makeText(requireContext(), "Finding nearby ATMs", Toast.LENGTH_SHORT).show()
        }

        binding.tvFindBranch.setOnClickListener {
            Toast.makeText(requireContext(), "Finding nearby Branches", Toast.LENGTH_SHORT).show()
        }

        binding.tvLocationHistory.setOnClickListener {
            Toast.makeText(requireContext(), "Location History", Toast.LENGTH_SHORT).show()
        }

        binding.tvCurrentLocation.setOnClickListener {
            Toast.makeText(requireContext(), "Showing current location", Toast.LENGTH_SHORT).show()
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    (activity as? MainActivity)?.replaceFragment(HomeFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_map -> true // Already on map
                R.id.nav_profile -> {
                    (activity as? MainActivity)?.replaceFragment(ProfileFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_settings -> {
                    (activity as? MainActivity)?.replaceFragment(SettingsFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_transfer -> {
                    (activity as? MainActivity)?.replaceFragment(TransfersFragment.newInstance(), addToBackStack = false)
                    true
                }
                else -> false
            }
        }

        binding.bottomNavigation.selectedItemId = R.id.nav_map
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = MapFragment()
    }
}

