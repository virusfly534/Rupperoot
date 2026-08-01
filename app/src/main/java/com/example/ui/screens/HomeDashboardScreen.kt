package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SavingsGoalEntity
import com.example.data.TransactionEntity
import com.example.data.TransactionType
import com.example.data.UserProfile
import com.example.ui.RupeeRootsViewModel
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDashboardScreen(
    viewModel: RupeeRootsViewModel,
    profile: UserProfile?,
    transactions: List<TransactionEntity>,
    savingsGoals: List<SavingsGoalEntity>,
    onNavigateToWallet: () -> Unit,
    onNavigateToGoals: () -> Unit,
    onNavigateToLearn: () -> Unit,
    onNavigateToRewards: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToPitch: () -> Unit
) {
    var showAddExpenseDialog by remember { mutableStateOf(false) }
    var showAddIncomeDialog by remember { mutableStateOf(false) }
    var showRequestAllowanceDialog by remember { mutableStateOf(false) }

    val quote = remember { viewModel.getRandomQuote() }
    val studentName = profile?.name ?: "Aarav Sharma"
    val balance = profile?.walletBalance ?: 1250.0
    val totalSaved = savingsGoals.sumOf { it.savedAmount }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(EmeraldPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = studentName.take(1),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Namaste, $studentName 👋",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Level ${profile?.level ?: 3} Fin-Scholar • ${profile?.streakDays ?: 14} Day Streak 🔥",
                                style = MaterialTheme.typography.labelMedium.copy(color = EmeraldDark)
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToNotifications) {
                        BadgedBox(
                            badge = { Badge { Text("3") } }
                        ) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                    }
                    IconButton(onClick = onNavigateToPitch) {
                        Icon(Icons.Default.RocketLaunch, contentDescription = "Startup Pitch", tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Virtual Wallet Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Unspecified),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(NavyDark, NavySurface, EmeraldDark)
                                )
                            )
                            .padding(22.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.AccountBalanceWallet,
                                        contentDescription = null,
                                        tint = EmeraldLight,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Virtual Pocket Money",
                                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White.copy(alpha = 0.8f))
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = EmeraldContainer
                                ) {
                                    Text(
                                        text = "Demo Money 🔒",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = OnEmeraldContainer,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "₹${"%.2f".format(balance)}",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 36.sp,
                                    color = Color.White
                                )
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "Total Goals Saved",
                                        style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f))
                                    )
                                    Text(
                                        text = "₹${"%.0f".format(totalSaved)}",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = GoldAccent
                                        )
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "Learning XP",
                                        style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f))
                                    )
                                    Text(
                                        text = "${profile?.totalPoints ?: 480} XP 🏅",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = EmeraldLight
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Quick Actions Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickActionButton(
                        icon = Icons.Default.AddCircle,
                        label = "Log Expense",
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        iconColor = RedExpense,
                        modifier = Modifier.weight(1f)
                    ) {
                        showAddExpenseDialog = true
                    }

                    QuickActionButton(
                        icon = Icons.Default.ArrowCircleUp,
                        label = "Record Money",
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        iconColor = GreenIncome,
                        modifier = Modifier.weight(1f)
                    ) {
                        showAddIncomeDialog = true
                    }

                    QuickActionButton(
                        icon = Icons.Default.Send,
                        label = "Request Allowance",
                        containerColor = GoldContainer,
                        iconColor = GoldAccent,
                        modifier = Modifier.weight(1f)
                    ) {
                        showRequestAllowanceDialog = true
                    }
                }
            }

            // Daily Motivational Quote Banner
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = EmeraldContainer.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.FormatQuote,
                            contentDescription = null,
                            tint = EmeraldDark,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "\"${quote.quote}\"",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = OnEmeraldContainer
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "— ${quote.author}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = EmeraldDark,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }

            // Savings Goals Overview Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "My Savings Goals 🌱",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    )
                    TextButton(onClick = onNavigateToGoals) {
                        Text("View All (${savingsGoals.size})", color = EmeraldPrimary)
                    }
                }
            }

            // Savings Goals Horizontal Cards
            item {
                if (savingsGoals.isEmpty()) {
                    Text(
                        text = "No active savings goals yet. Create one today!",
                        style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                } else {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(savingsGoals) { goal ->
                            SavingsGoalHomeCard(goal = goal, onDeposit = {
                                viewModel.openGoalDepositDialog(goal)
                            })
                        }
                    }
                }
            }

            // Recent Activity Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recent Transactions 💸",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    )
                    TextButton(onClick = onNavigateToWallet) {
                        Text("Wallet", color = EmeraldPrimary)
                    }
                }
            }

            // Recent Activity List (limit 4)
            items(transactions.take(4)) { tx ->
                TransactionRowItem(transaction = tx)
            }

            // Learn Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onNavigateToLearn),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = NavyDark)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(GoldAccent),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.School,
                                contentDescription = null,
                                tint = NavyDark,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Daily Finance Quiz Challenge",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                            Text(
                                text = "Take a 2-min quiz on Compounding & earn 100 XP!",
                                style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.8f))
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // Add Expense Dialog
    if (showAddExpenseDialog) {
        AddTransactionModal(
            titleText = "Log Virtual Expense",
            defaultType = TransactionType.EXPENSE,
            onDismiss = { showAddExpenseDialog = false },
            onSubmit = { title, amount, category, notes ->
                viewModel.addTransaction(title, amount, TransactionType.EXPENSE, category, notes)
                showAddExpenseDialog = false
            }
        )
    }

    // Add Income Dialog
    if (showAddIncomeDialog) {
        AddTransactionModal(
            titleText = "Record Virtual Money / Income",
            defaultType = TransactionType.INCOME,
            onDismiss = { showAddIncomeDialog = false },
            onSubmit = { title, amount, category, notes ->
                viewModel.addTransaction(title, amount, TransactionType.INCOME, category, notes)
                showAddIncomeDialog = false
            }
        )
    }

    // Request Allowance Dialog
    if (showRequestAllowanceDialog) {
        RequestAllowanceModal(
            onDismiss = { showRequestAllowanceDialog = false },
            onSubmit = { amount, reason ->
                viewModel.requestAllowance(amount, reason)
                showRequestAllowanceDialog = false
            }
        )
    }
}

@Composable
fun QuickActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    containerColor: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = containerColor
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun SavingsGoalHomeCard(
    goal: SavingsGoalEntity,
    onDeposit: () -> Unit
) {
    val progress = (goal.savedAmount / goal.targetAmount).coerceIn(0.0, 1.0).toFloat()

    Card(
        modifier = Modifier
            .width(220.dp)
            .clickable(onClick = onDeposit),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(EmeraldContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (goal.isCompleted) Icons.Default.EmojiEvents else Icons.Default.Savings,
                        contentDescription = null,
                        tint = EmeraldDark,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = EmeraldPrimary
                    )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = goal.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "₹${goal.savedAmount.toInt()} / ₹${goal.targetAmount.toInt()}",
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
            )

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = if (goal.isCompleted) GoldAccent else EmeraldPrimary,
                trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
            )
        }
    }
}

@Composable
fun TransactionRowItem(transaction: TransactionEntity) {
    val isExpense = transaction.type == TransactionType.EXPENSE || transaction.type == TransactionType.SAVINGS_DEPOSIT
    val dateFormat = remember { SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(
                        if (isExpense) RedExpense.copy(alpha = 0.12f)
                        else GreenIncome.copy(alpha = 0.12f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when (transaction.type) {
                        TransactionType.ALLOWANCE -> Icons.Default.AccountBalanceWallet
                        TransactionType.INCOME -> Icons.Default.ArrowDownward
                        TransactionType.EXPENSE -> Icons.Default.ShoppingBag
                        TransactionType.SAVINGS_DEPOSIT -> Icons.Default.Savings
                    },
                    contentDescription = null,
                    tint = if (isExpense) RedExpense else GreenIncome,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${transaction.category} • ${dateFormat.format(Date(transaction.timestamp))}",
                    style = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
            }

            Text(
                text = "${if (isExpense) "-" else "+"}₹${transaction.amount.toInt()}",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isExpense) RedExpense else GreenIncome
                )
            )
        }
    }
}

@Composable
fun AddTransactionModal(
    titleText: String,
    defaultType: TransactionType,
    onDismiss: () -> Unit,
    onSubmit: (title: String, amount: Double, category: String, notes: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(if (defaultType == TransactionType.EXPENSE) "Snacks" else "Allowance") }
    var notes by remember { mutableStateOf("") }

    val categories = if (defaultType == TransactionType.EXPENSE) {
        listOf("Snacks", "Books", "Gaming", "Transport", "Other")
    } else {
        listOf("Allowance", "Chore", "Gift", "Other")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(titleText, fontWeight = FontWeight.Bold)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title / Description") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Virtual Amount (₹)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Select Category:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat) }
                        )
                    }
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes (Optional)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsedAmount = amountText.toDoubleOrNull() ?: 0.0
                    if (title.isNotBlank() && parsedAmount > 0) {
                        onSubmit(title, parsedAmount, category, notes)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun RequestAllowanceModal(
    onDismiss: () -> Unit,
    onSubmit: (amount: Double, reason: String) -> Unit
) {
    var amountText by remember { mutableStateOf("250") }
    var reason by remember { mutableStateOf("Weekly School Project Materials") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Request Virtual Allowance", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Requested Amount (₹)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("Reason for Request") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val amt = amountText.toDoubleOrNull() ?: 0.0
                    if (amt > 0 && reason.isNotBlank()) {
                        onSubmit(amt, reason)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent)
            ) {
                Text("Send Request", color = NavyDark, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
