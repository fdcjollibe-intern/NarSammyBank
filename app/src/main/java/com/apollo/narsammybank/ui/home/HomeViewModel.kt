package com.apollo.narsammybank.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * ViewModel for HomeFragment following MVVM architecture
 * Manages UI-related data and business logic for the home screen
 */
class HomeViewModel : ViewModel() {

    // User greeting
    private val _greeting = MutableLiveData<String>()
    val greeting: LiveData<String> = _greeting

    // Balance visibility
    private val _isBalanceVisible = MutableLiveData<Boolean>()
    val isBalanceVisible: LiveData<Boolean> = _isBalanceVisible

    // User balance
    private val _balance = MutableLiveData<String>()
    val balance: LiveData<String> = _balance

    init {
        // Initialize default values
        _greeting.value = "Good morning, Jollibe"
        _isBalanceVisible.value = true
        _balance.value = "₱3,200.00"
    }

    /**
     * Toggle balance visibility
     */
    fun toggleBalanceVisibility() {
        _isBalanceVisible.value = !(_isBalanceVisible.value ?: true)
    }

    /**
     * Update user greeting based on time of day
     */
    fun updateGreeting(userName: String) {
        val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
        val timeOfDay = when (hour) {
            in 0..11 -> "Good morning" // alas dose
            in 12..16 -> "Good afternoon"
            else -> "Good evening"
        }
        _greeting.value = "$timeOfDay, $userName"
    }

    /**
     * Add money to account
     * This is a placeholder for actual implementation
     */
    fun addMoney(amount: Double) {
        // Implement add money logic here
        // For now, this is just a placeholder
    }

    /**
     * Handle card details click
     */
    fun onCardDetailsClick() {
        // Implement navigation to card details
    }

    /**
     * Handle transaction click
     */
    fun onTransactionClick() {
        // Implement navigation to transaction details
    }

    /**
     * Handle see all transactions click
     */
    fun onSeeAllTransactionsClick() {
        // Implement navigation to transactions list
    }
}

