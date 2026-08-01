package com.example.ui.navigation

sealed class Screen(val route: String, val title: String = "") {
    object Splash : Screen("splash", "Splash")
    object Onboarding : Screen("onboarding", "Welcome")
    object Login : Screen("login", "Login")
    object Register : Screen("register", "Register")
    object Home : Screen("home", "Dashboard")
    object Wallet : Screen("wallet", "Wallet")
    object Goals : Screen("goals", "Savings")
    object Budget : Screen("budget", "Budget")
    object Learn : Screen("learn", "Learn")
    object Rewards : Screen("rewards", "Rewards")
    object ParentDashboard : Screen("parent_dashboard", "Parent Control")
    object Profile : Screen("profile", "Profile")
    object Settings : Screen("settings", "Settings")
    object Notifications : Screen("notifications", "Notifications")
    object Pitch : Screen("pitch", "Startup Vision")
}
