# Fragment Operations Guide

This document explains how to use Fragment operations in the NarSammyBank app. All operations are implemented in `MainActivity.kt`.

## Fragment Operations Overview

### 1. **ADD** - Add a fragment to the container
```kotlin
fun addHomeFragment() {
    supportFragmentManager.beginTransaction().apply {
        add(R.id.fragment_container, homeFragment, "HOME_FRAGMENT_TAG")
        commit()
    }
}
```
**When to use:** Adding the first fragment or adding additional fragments on top of existing ones
**What happens:** Fragment is added to the container and becomes visible

---

### 2. **REPLACE** - Replace current fragment with a new one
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
**When to use:** Navigating between different screens (e.g., Home → Settings)
**What happens:** Current fragment is removed and replaced with the new one
**Demo:** Bottom navigation clicks

---

### 3. **REMOVE** - Remove a fragment completely
```kotlin
fun removeFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        remove(fragment)
        commit()
    }
}
```
**When to use:** Completely removing a fragment from memory
**What happens:** Fragment is destroyed and removed from the UI
**Demo:** Click notification icon

---

### 4. **HIDE** - Hide a fragment without removing it
```kotlin
fun hideFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        hide(fragment)
        commit()
    }
}
```
**When to use:** Temporarily hiding a fragment while keeping it in memory
**What happens:** Fragment becomes invisible but still exists in memory
**Demo:** Click "New Card" button

---

### 5. **SHOW** - Show a previously hidden fragment
```kotlin
fun showFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        show(fragment)
        commit()
    }
}
```
**When to use:** Making a hidden fragment visible again
**What happens:** Hidden fragment becomes visible again
**Demo:** Click "Card Details" button

---

### 6. **DETACH** - Detach a fragment (destroy its view)
```kotlin
fun detachFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        detach(fragment)
        commit()
    }
}
```
**When to use:** Destroying the fragment's UI while keeping the fragment instance in memory
**What happens:** Fragment's view is destroyed, but the fragment still exists
**Demo:** Click "See All Transactions" button

---

### 7. **ATTACH** - Attach a previously detached fragment
```kotlin
fun attachFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction().apply {
        attach(fragment)
        commit()
    }
}
```
**When to use:** Recreating the view of a detached fragment
**What happens:** Fragment's view is recreated and becomes visible
**Demo:** Click transaction card

---

## Key Differences

| Operation | View | Fragment Instance | Memory | Use Case |
|-----------|------|------------------|--------|----------|
| **ADD** | ✅ Created | ✅ Created | ✅ Used | First fragment load |
| **REPLACE** | ✅ Created | ✅ New Instance | ✅ Used | Screen navigation |
| **REMOVE** | ❌ Destroyed | ❌ Destroyed | ❌ Freed | Complete removal |
| **HIDE** | ❌ Destroyed | ✅ Still exists | ✅ Used | Temporary hide |
| **SHOW** | ✅ Still visible | ✅ Still exists | ✅ Used | Unhide |
| **DETACH** | ❌ Destroyed | ✅ Still exists | ✅ Used | View destruction only |
| **ATTACH** | ✅ Recreated | ✅ Still exists | ✅ Used | View recreation |

---

## How to Test

1. **ADD** - Happens automatically when app starts
   - Fragment is loaded into the container

2. **REPLACE** - Click bottom navigation items
   - Current fragment is replaced with new one

3. **REMOVE** - Click notification icon (bell 🔔)
   - Fragment is completely removed from container

4. **HIDE** - Click "New Card"
   - Fragment disappears but stays in memory

5. **SHOW** - Click "Card Details"
   - Previously hidden fragment reappears

6. **DETACH** - Click "See All Transactions"
   - Fragment view is destroyed but fragment exists

7. **ATTACH** - Click on transaction card
   - Detached fragment's view is recreated

---

## MVVM Architecture

- **MainActivity.kt** - Fragment container and transaction manager
- **HomeFragment.kt** - UI fragment with user interactions
- **HomeViewModel.kt** - Business logic and state management
- **fragment_home.xml** - Fragment layout
- **activity_main.xml** - Activity layout with FragmentContainerView

---

## Best Practices

1. ✅ Always use `commitNow()` or `commit()` after beginTransaction()
2. ✅ Use `addToBackStack()` for navigational fragments
3. ✅ Use `apply {}` for multiple transaction operations
4. ✅ Keep fragment instances as class variables to maintain state
5. ✅ Use fragment tags to identify fragments in FragmentManager
6. ❌ Don't forget to call `commit()` - transaction won't execute without it

---

## Fragment Lifecycle Integration

```
ADD → (onCreate → onCreateView → onViewCreated → onStart → onResume)
REPLACE → (Same as ADD, plus previous fragment's onDestroy)
REMOVE → (onPause → onStop → onDestroyView → onDestroy)
HIDE → (onPause → onStop → onDestroyView)
SHOW → (onCreateView → onViewCreated → onStart → onResume)
DETACH → (onPause → onStop → onDestroyView)
ATTACH → (onCreateView → onViewCreated → onStart → onResume)
```

