package com.apollo.narsammybank.ui.transfers

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.apollo.narsammybank.MainActivity
import com.apollo.narsammybank.R
import com.apollo.narsammybank.databinding.FragmentTransfersBinding
import com.apollo.narsammybank.ui.home.HomeFragment
import com.apollo.narsammybank.ui.map.MapFragment
import com.apollo.narsammybank.ui.profile.ProfileFragment
import com.apollo.narsammybank.ui.settings.SettingsFragment

class TransfersFragment : Fragment() {

    private var _binding: FragmentTransfersBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransfersBinding.inflate(inflater, container, false)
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

        // Transfer Options
        binding.tvTransferToBank.setOnClickListener {
            Toast.makeText(requireContext(), "Transfer to Bank Account", Toast.LENGTH_SHORT).show()
        }

        binding.tvTransferToWallet.setOnClickListener {
            Toast.makeText(requireContext(), "Transfer to E-Wallet", Toast.LENGTH_SHORT).show()
        }

        binding.tvTransferToContact.setOnClickListener {
            Toast.makeText(requireContext(), "Transfer to Contact", Toast.LENGTH_SHORT).show()
        }

        binding.tvBillPayment.setOnClickListener {
            Toast.makeText(requireContext(), "Bill Payment", Toast.LENGTH_SHORT).show()
        }

        binding.tvRequestMoney.setOnClickListener {
            Toast.makeText(requireContext(), "Request Money", Toast.LENGTH_SHORT).show()
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    (activity as? MainActivity)?.replaceFragment(HomeFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_transfer -> true // Already on transfers
                R.id.nav_profile -> {
                    (activity as? MainActivity)?.replaceFragment(ProfileFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_settings -> {
                    (activity as? MainActivity)?.replaceFragment(SettingsFragment.newInstance(), addToBackStack = false)
                    true
                }
                R.id.nav_map -> {
                    (activity as? MainActivity)?.replaceFragment(MapFragment.newInstance(), addToBackStack = false)
                    true
                }
                else -> false
            }
        }

        binding.bottomNavigation.selectedItemId = R.id.nav_transfer
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = TransfersFragment()
    }
}

