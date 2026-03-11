package com.apollo.narsammybank.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.apollo.narsammybank.R
import com.apollo.narsammybank.databinding.FragmentHomeBinding
import android.widget.Toast


/**
 * HomeFragment displays the main banking dashboard
 * Follows MVVM architecture pattern
 */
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

    /**
     * Set up click listeners for UI elements
     */
    private fun setupClickListeners() {
        // Add Money Button
        binding.btnAddMoney.setOnClickListener {
            showMessage("Add Money clicked")
            viewModel.addMoney(0.0)
        }

        // Hide/Show Balance Toggle
        binding.ivHideBalance.setOnClickListener {
            viewModel.toggleBalanceVisibility()
        }

        // New Card Button
        binding.tvNewCard.setOnClickListener {
            showMessage("New Card clicked")
        }

        // Card Details Button
        binding.btnDetails.setOnClickListener {
            showMessage("Card Details clicked")
            viewModel.onCardDetailsClick()
        }

        // See All Transactions
        binding.tvSeeAll.setOnClickListener {
            showMessage("See All Transactions clicked")
            viewModel.onSeeAllTransactionsClick()
        }

        // Transaction Card Click
        binding.cardTransaction.setOnClickListener {
            showMessage("Transaction Details clicked")
            viewModel.onTransactionClick()
        }

        // Notification Icon
        binding.ivNotification.setOnClickListener {
            showMessage("Notifications clicked")
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Already on home
                    true
                }
                R.id.nav_map -> {
                    showMessage("Map clicked")
                    true
                }
                R.id.nav_transfer -> {
                    showMessage("Transfer clicked")
                    true
                }
                R.id.nav_settings -> {
                    showMessage("Settings clicked")
                    true
                }
                R.id.nav_profile -> {
                    showMessage("Profile clicked")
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
        /**
         * Factory method to create a new instance of HomeFragment
         */
        fun newInstance(): HomeFragment {
            return HomeFragment()
        }
    }
}

