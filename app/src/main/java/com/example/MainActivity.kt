package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.data.UserRole
import com.example.ui.RupeeRootsViewModel
import com.example.ui.navigation.Screen
import com.example.ui.screens.*
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.NavyDark
import com.example.ui.theme.RupeeRootsTheme

class MainActivity : ComponentActivity() {

    private val viewModel: RupeeRootsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RupeeRootsTheme {
                val navController = rememberNavController()

                val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
                val transactions by viewModel.transactions.collectAsStateWithLifecycle()
                val savingsGoals by viewModel.savingsGoals.collectAsStateWithLifecycle()
                val budgetItems by viewModel.budgetItems.collectAsStateWithLifecycle()
                val lessons by viewModel.lessons.collectAsStateWithLifecycle()
                val badges by viewModel.badges.collectAsStateWithLifecycle()
                val notifications by viewModel.notifications.collectAsStateWithLifecycle()
                val choreTasks by viewModel.choreTasks.collectAsStateWithLifecycle()

                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = currentBackStackEntry?.destination?.route

                val showBottomBar = currentRoute in listOf(
                    Screen.Home.route,
                    Screen.Wallet.route,
                    Screen.Goals.route,
                    Screen.Budget.route,
                    Screen.Learn.route,
                    Screen.Rewards.route,
                    Screen.ParentDashboard.route,
                    Screen.Profile.route
                )

                val activeRole = userProfile?.role ?: UserRole.STUDENT

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            RupeeRootsBottomBar(
                                currentRoute = currentRoute ?: Screen.Home.route,
                                role = activeRole,
                                onNavigate = { targetRoute ->
                                    navController.navigate(targetRoute) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Splash.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Splash.route) {
                            SplashScreen(
                                onNavigateNext = {
                                    navController.navigate(Screen.Onboarding.route) {
                                        popUpTo(Screen.Splash.route) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable(Screen.Onboarding.route) {
                            OnboardingScreen(
                                onFinishOnboarding = {
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable(Screen.Login.route) {
                            AuthScreen(
                                viewModel = viewModel,
                                onLoginSuccess = {
                                    navController.navigate(Screen.Home.route) {
                                        popUpTo(Screen.Login.route) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable(Screen.Home.route) {
                            HomeDashboardScreen(
                                viewModel = viewModel,
                                profile = userProfile,
                                transactions = transactions,
                                savingsGoals = savingsGoals,
                                onNavigateToWallet = { navController.navigate(Screen.Wallet.route) },
                                onNavigateToGoals = { navController.navigate(Screen.Goals.route) },
                                onNavigateToLearn = { navController.navigate(Screen.Learn.route) },
                                onNavigateToRewards = { navController.navigate(Screen.Rewards.route) },
                                onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                                onNavigateToPitch = { navController.navigate(Screen.Pitch.route) }
                            )
                        }

                        composable(Screen.Wallet.route) {
                            WalletScreen(
                                viewModel = viewModel,
                                transactions = transactions,
                                walletBalance = userProfile?.walletBalance ?: 1250.0
                            )
                        }

                        composable(Screen.Goals.route) {
                            SavingsGoalsScreen(
                                viewModel = viewModel,
                                savingsGoals = savingsGoals,
                                walletBalance = userProfile?.walletBalance ?: 1250.0
                            )
                        }

                        composable(Screen.Budget.route) {
                            BudgetTrackerScreen(
                                viewModel = viewModel,
                                budgetItems = budgetItems
                            )
                        }

                        composable(Screen.Learn.route) {
                            LearnFinanceScreen(
                                viewModel = viewModel,
                                lessons = lessons
                            )
                        }

                        composable(Screen.Rewards.route) {
                            RewardsScreen(
                                viewModel = viewModel,
                                profile = userProfile,
                                badges = badges
                            )
                        }

                        composable(Screen.ParentDashboard.route) {
                            ParentDashboardScreen(
                                viewModel = viewModel,
                                profile = userProfile,
                                choreTasks = choreTasks
                            )
                        }

                        composable(Screen.Profile.route) {
                            ProfileScreen(
                                viewModel = viewModel,
                                profile = userProfile,
                                onNavigateToPitch = { navController.navigate(Screen.Pitch.route) }
                            )
                        }

                        composable(Screen.Settings.route) {
                            SettingsScreen(
                                viewModel = viewModel,
                                currentRole = activeRole,
                                onRoleSwitched = {
                                    navController.navigate(Screen.Home.route)
                                }
                            )
                        }

                        composable(Screen.Notifications.route) {
                            NotificationsScreen(
                                notifications = notifications
                            )
                        }

                        composable(Screen.Pitch.route) {
                            PitchScreen(
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RupeeRootsBottomBar(
    currentRoute: String,
    role: UserRole,
    onNavigate: (String) -> Unit
) {
    val items = if (role == UserRole.STUDENT) {
        listOf(
            BottomNavItem(Screen.Home.route, "Home", Icons.Default.Home),
            BottomNavItem(Screen.Wallet.route, "Wallet", Icons.Default.AccountBalanceWallet),
            BottomNavItem(Screen.Goals.route, "Goals", Icons.Default.Savings),
            BottomNavItem(Screen.Budget.route, "Budget", Icons.Default.BarChart),
            BottomNavItem(Screen.Learn.route, "Learn", Icons.Default.School),
            BottomNavItem(Screen.Rewards.route, "Rewards", Icons.Default.EmojiEvents),
            BottomNavItem(Screen.ParentDashboard.route, "Parent", Icons.Default.SupervisorAccount)
        )
    } else {
        listOf(
            BottomNavItem(Screen.ParentDashboard.route, "Parent", Icons.Default.SupervisorAccount),
            BottomNavItem(Screen.Home.route, "Student View", Icons.Default.Home),
            BottomNavItem(Screen.Wallet.route, "Wallet Log", Icons.Default.AccountBalanceWallet),
            BottomNavItem(Screen.Budget.route, "Budget Caps", Icons.Default.BarChart),
            BottomNavItem(Screen.Settings.route, "Settings", Icons.Default.Settings)
        )
    }

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        items.forEach { item ->
            val isSelected = currentRoute == item.route
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(item.route) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = if (isSelected) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    )
                }
            )
        }
    }
}

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)
