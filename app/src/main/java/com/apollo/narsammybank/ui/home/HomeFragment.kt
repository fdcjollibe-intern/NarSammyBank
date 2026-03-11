package com.apollo.narsammybank.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.apollo.narsammybank.MainActivity
import com.apollo.narsammybank.R
import com.apollo.narsammybank.databinding.FragmentHomeBinding
import android.widget.Toast


class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize ViewModel
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]

        // Set up UI
        setupObservers()
        setupClickListeners()

        // Initialize greeting based on current time
        viewModel.updateGreeting("Jollibe")
    }

    /**
     * Set up LiveData observers
     */
    private fun setupObservers() {
        // Observe greeting changes
        viewModel.greeting.observe(viewLifecycleOwner) { greeting ->
            binding.tvGreeting.text = greeting
        }

        // Observe balance visibility
        viewModel.isBalanceVisible.observe(viewLifecycleOwner) { isVisible ->
            if (isVisible) {
                binding.tvBalance.text = viewModel.balance.value
            } else {
                binding.tvBalance.text = "••••••"
            }
        }

        // Observe balance changes
        viewModel.balance.observe(viewLifecycleOwner) { balance ->
            if (viewModel.isBalanceVisible.value == true) {
                binding.tvBalance.text = balance
            }
        }
    }

    private fun setupClickListeners() {
        // Add Money Button
        binding.btnAddMoney.setOnClickListener {
            showMessage("Add Money - Transfer Money Feature")
            (activity as? MainActivity)?.replaceFragment(
                com.apollo.narsammybank.ui.transfers.TransfersFragment.newInstance()
            )
        }

        // Hide/Show Balance Toggle
        binding.ivHideBalance.setOnClickListener {
            viewModel.toggleBalanceVisibility()
            showMessage("Balance toggled")
        }

        // New Card Button
        binding.tvNewCard.setOnClickListener {
            showMessage("New Card - Coming Soon")
        }

        // Card Details Button
        binding.btnDetails.setOnClickListener {
            showMessage("View Card Details")
        }

        // See All Transactions
        binding.tvSeeAll.setOnClickListener {
            showMessage("See All Transactions")
        }

        // Transaction Card Click
        binding.cardTransaction.setOnClickListener {
            showMessage("Transaction Details")
        }

        // Notification Icon
        binding.ivNotification.setOnClickListener {
            showMessage("Notifications clicked")
        }

        // Bottom Navigation - Navigate between fragments
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    true // Already on home
                }
                R.id.nav_map -> {
                    (activity as? MainActivity)?.replaceFragment(
                        com.apollo.narsammybank.ui.map.MapFragment.newInstance(),
                        addToBackStack = false
                    )
                    true
                }
                R.id.nav_transfer -> {
                    (activity as? MainActivity)?.replaceFragment(
                        com.apollo.narsammybank.ui.transfers.TransfersFragment.newInstance(),
                        addToBackStack = false
                    )
                    true
                }
                R.id.nav_settings -> {
                    (activity as? MainActivity)?.replaceFragment(
                        com.apollo.narsammybank.ui.settings.SettingsFragment.newInstance(),
                        addToBackStack = false
                    )
                    true
                }
                R.id.nav_profile -> {
                    (activity as? MainActivity)?.replaceFragment(
                        com.apollo.narsammybank.ui.profile.ProfileFragment.newInstance(),
                        addToBackStack = false
                    )
                    true
                }
                else -> false
            }
        }

        // Set Home as selected by default
        binding.bottomNavigation.selectedItemId = R.id.nav_home
    }


    private fun showMessage(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(): HomeFragment {
            return HomeFragment()
        }
    }
}

