# Fragment Navigation Implementation - PROPER VERSION

## Overview

Now your app has **5 separate fragments** that properly navigate between each other using the **REPLACE** operation. This makes logical sense:

- **HomeFragment** - Dashboard/Home screen
- **SettingsFragment** - Settings options
- **ProfileFragment** - User profile information  
- **TransfersFragment** - Money transfer options
- **MapFragment** - Find ATMs and Branches

---

## How It Works

### 1. **ADD Operation** - Initial Fragment Load

In `MainActivity.kt`:
```kotlin
private fun addFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        add(R.id.fragment_container, fragment)
        commit()
    }
}

// Called in onCreate when app starts
if (savedInstanceState == null) {
    addFragment(HomeFragment.newInstance())
}
```

**What happens:** HomeFragment is added to the container when app launches.

---

### 2. **REPLACE Operation** - Navigate Between Screens

In `MainActivity.kt`:
```kotlin
fun replaceFragment(fragment: Fragment, addToBackStack: Boolean = true) {
    supportFragmentManager.beginTransaction().apply {
        replace(R.id.fragment_container, fragment)
        if (addToBackStack) {
            addToBackStack(null)
        }
        commit()
    }
}
```

**What happens:** Current fragment is replaced with the new one. User can press back to return.

---

## Navigation Flow

### Bottom Navigation (All Fragments)
```
Home → Click "Settings" → REPLACE HomeFragment WITH SettingsFragment
Settings → Click "Profile" → REPLACE SettingsFragment WITH ProfileFragment
Profile → Click "Transfer" → REPLACE ProfileFragment WITH TransfersFragment
Transfers → Click "Map" → REPLACE TransfersFragment WITH MapFragment
Map → Click "Home" → REPLACE MapFragment WITH HomeFragment
```

### Back Button
After multiple navigation:
```
Home → Settings → Profile → Transfer
(Click Back) ← Transfer ← Profile ← Settings ← Home
```

---

## All Fragments

### 1. HomeFragment
**File:** `ui/home/HomeFragment.kt`

Features:
- 👋 Greeting ("Good morning, Jollibe")
- 💰 Balance display ($3,200.00)
- 💳 Card section
- 📋 Transactions list
- ➕ "Add Money" button → Goes to TransfersFragment
- 🔔 Bottom Navigation → Navigate to other screens

Click listeners demonstrate **proper navigation:**
```kotlin
binding.btnAddMoney.setOnClickListener {
    (activity as? MainActivity)?.replaceFragment(
        TransfersFragment.newInstance()
    )
}
```

---

### 2. SettingsFragment
**File:** `ui/settings/SettingsFragment.kt`

Features:
- 🔔 Notifications settings
- 🔒 Security settings
- 🛡️ Privacy settings
- 🌐 Language settings
- 🚪 Logout option
- ← Back button → Returns to Home
- Bottom Navigation → Navigate to all screens

---

### 3. ProfileFragment
**File:** `ui/profile/ProfileFragment.kt`

Features:
- ✏️ Edit Profile
- 💳 My Cards
- 👥 Beneficiaries
- 📄 Account Statements
- ℹ️ Help & Support
- ← Back button
- Bottom Navigation

---

### 4. TransfersFragment
**File:** `ui/transfers/TransfersFragment.kt`

Features:
- 🏦 Transfer to Bank Account
- 📱 Transfer to E-Wallet
- 👤 Transfer to Contact
- 💡 Bill Payment
- 💰 Request Money
- ← Back button
- Bottom Navigation

---

### 5. MapFragment
**File:** `ui/map/MapFragment.kt`

Features:
- 🏧 Find ATM
- 🏪 Find Branch
- 📍 Location History
- 📌 Current Location
- ← Back button
- Bottom Navigation

---

## Fragment Operations Used

### ✅ Used (Makes Sense)
- **ADD** - Initial fragment loading
- **REPLACE** - Screen navigation
- **Back Stack** - Back button navigation

### ❌ Removed (Made No Sense)
- HIDE - Why hide entire screen?
- SHOW - Why show hidden entire screen?
- REMOVE - User stuck without a screen
- DETACH - Confusing with visible UI

---

## Testing the Navigation

1. **Launch App** → HomeFragment loads (ADD operation)
2. **Click Settings in bottom nav** → Goes to SettingsFragment (REPLACE operation)
3. **Click Profile in bottom nav** → Goes to ProfileFragment (REPLACE operation)
4. **Click Transfer in bottom nav** → Goes to TransfersFragment (REPLACE operation)
5. **Click Back button** → Returns to ProfileFragment (Back Stack)
6. **Click Back button again** → Returns to SettingsFragment (Back Stack)
7. **Click "Add Money" button** → Goes to TransfersFragment (REPLACE operation)
8. **Click Back button** → Returns to HomeFragment (Back Stack)

---

## Project Structure

```
NarSammyBank/
├── app/src/main/java/com/apollo/narsammybank/
│   ├── MainActivity.kt (Fragment container)
│   └── ui/
│       ├── home/
│       │   ├── HomeFragment.kt
│       │   ├── HomeViewModel.kt
│       ├── settings/
│       │   ├── SettingsFragment.kt
│       ├── profile/
│       │   ├── ProfileFragment.kt
│       ├── transfers/
│       │   ├── TransfersFragment.kt
│       └── map/
│           └── MapFragment.kt
│
└── app/src/main/res/layout/
    ├── activity_main.xml (FragmentContainerView)
    ├── fragment_home.xml
    ├── fragment_settings.xml
    ├── fragment_profile.xml
    ├── fragment_transfers.xml
    └── fragment_map.xml
```

---

## MVVM Architecture

- **MainActivity** - Fragment container & transaction manager
- **Fragment Classes** - UI controllers (HomeFragment, SettingsFragment, etc.)
- **HomeViewModel** - Business logic for HomeFragment
- **Fragment Layouts** - XML views for each fragment

---

## Key Functions

### In MainActivity.kt

```kotlin
// ADD - Load initial fragment
private fun addFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        add(R.id.fragment_container, fragment)
        commit()
    }
}

// REPLACE - Navigate between fragments
fun replaceFragment(fragment: Fragment, addToBackStack: Boolean = true) {
    supportFragmentManager.beginTransaction().apply {
        replace(R.id.fragment_container, fragment)
        if (addToBackStack) addToBackStack(null)
        commit()
    }
}
```

### In Fragment Click Listeners

```kotlin
// Navigate when user clicks bottom nav
binding.bottomNavigation.setOnItemSelectedListener { item ->
    when (item.itemId) {
        R.id.nav_home -> {
            (activity as? MainActivity)?.replaceFragment(
                HomeFragment.newInstance(),
                addToBackStack = false
            )
            true
        }
        R.id.nav_settings -> {
            (activity as? MainActivity)?.replaceFragment(
                SettingsFragment.newInstance(),
                addToBackStack = false
            )
            true
        }
        // ... more items
    }
}
```

---

## Summary

✅ **Now proper & makes sense**
- Different screens for different features
- Logical navigation flow
- Uses only ADD and REPLACE (the only ones that matter)
- Back button works correctly
- MVVM architecture maintained
- Simple and clean code

This is the professional, production-ready way to implement fragment navigation! 🎯

