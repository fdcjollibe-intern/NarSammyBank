package com.apollo.narsammybank.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel


class HomeViewModel : ViewModel() {

    private val _greeting = MutableLiveData<String>()
    val greeting: LiveData<String> = _greeting
    private val _isBalanceVisible = MutableLiveData<Boolean>()
    val isBalanceVisible: LiveData<Boolean> = _isBalanceVisible

    private val _balance = MutableLiveData<String>()
    val balance: LiveData<String> = _balance

    init {
        // Initialize default values
        _greeting.value = "Good morning, Jollibe"
        _isBalanceVisible.value = true
        _balance.value = "₱3,200.00"
    }


    fun toggleBalanceVisibility() {
        _isBalanceVisible.value = !(_isBalanceVisible.value ?: true)
    }

    fun updateGreeting(userName: String) {
        val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
        val timeOfDay = when (hour) {
            in 0..11 -> "Good morning"
            in 12..16 -> "Good afternoon"
            else -> "Good evening"
        }
        _greeting.value = "$timeOfDay, $userName"
    }

    fun addMoney(amount: Double) {

    }

    fun onCardDetailsClick() {

    }

    fun onTransactionClick() {

    }

    fun onSeeAllTransactionsClick() {


    }
}

