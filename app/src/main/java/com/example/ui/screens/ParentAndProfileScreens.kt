package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChoreTaskEntity
import com.example.data.UserProfile
import com.example.ui.RupeeRootsViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentDashboardScreen(
    viewModel: RupeeRootsViewModel,
    profile: UserProfile?,
    choreTasks: List<ChoreTaskEntity>
) {
    var showSendAllowanceModal by remember { mutableStateOf(false) }
    var showAssignChoreModal by remember { mutableStateOf(false) }
    var showLimitsModal by remember { mutableStateOf(false) }

    val studentName = profile?.name ?: "Aarav Sharma"
    val studentBalance = profile?.walletBalance ?: 1250.0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Parent Control Portal 🛡️", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Student Overview Banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = NavyDark)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(EmeraldPrimary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(studentName.take(1), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(studentName, style = MaterialTheme.typography.titleMedium.copy(color = Color.White, fontWeight = FontWeight.Bold))
                                    Text("Student Account • Linked", style = MaterialTheme.typography.labelSmall.copy(color = EmeraldLight))
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = GoldContainer
                            ) {
                                Text(
                                    "Level ${profile?.level ?: 3}",
                                    style = MaterialTheme.typography.labelSmall.copy(color = NavyDark, fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Virtual Wallet Balance", style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f)))
                                Text("₹${studentBalance.toInt()}", style = MaterialTheme.typography.titleLarge.copy(color = Color.White, fontWeight = FontWeight.Bold))
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Daily Limit Cap", style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f)))
                                Text("₹${(profile?.dailyLimit ?: 300.0).toInt()}", style = MaterialTheme.typography.titleLarge.copy(color = GoldAccent, fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                }
            }

            // Quick Parent Controls Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { showSendAllowanceModal = true },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Send Allowance", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }

                    Button(
                        onClick = { showAssignChoreModal = true },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyDark)
                    ) {
                        Icon(Icons.Default.Assignment, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Assign Chore", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }

            // Spending Rules & Approval Settings Toggle
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Parent Spending Rules", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                Text("Configure maximum daily expense caps and transaction approval triggers.", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant))
                            }
                            IconButton(onClick = { showLimitsModal = true }) {
                                Icon(Icons.Default.Tune, contentDescription = "Edit Rules", tint = EmeraldPrimary)
                            }
                        }
                    }
                }
            }

            // Pending Chore Approvals Header
            item {
                Text(
                    text = "Chores & Task Verification (${choreTasks.size})",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }

            items(choreTasks) { chore ->
                ChoreApprovalCard(
                    chore = chore,
                    onApprove = {
                        viewModel.approveChore(chore.id, chore.rewardAmount, chore.title)
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showSendAllowanceModal) {
        SendAllowanceParentModal(
            studentName = studentName,
            onDismiss = { showSendAllowanceModal = false },
            onSubmit = { amount, notes ->
                viewModel.addTransaction(
                    title = "Parent Pocket Money Allowance",
                    amount = amount,
                    type = com.example.data.TransactionType.ALLOWANCE,
                    category = "Allowance",
                    notes = notes
                )
                showSendAllowanceModal = false
            }
        )
    }

    if (showAssignChoreModal) {
        AssignChoreParentModal(
            onDismiss = { showAssignChoreModal = false },
            onSubmit = { title, reward ->
                viewModel.approveChore(0L, reward, title) // Instant demo seed
                showAssignChoreModal = false
            }
        )
    }

    if (showLimitsModal) {
        UpdateParentLimitsModal(
            currentLimit = profile?.dailyLimit ?: 300.0,
            currentRequireApproval = profile?.isParentApprovalRequiredForExpense ?: false,
            onDismiss = { showLimitsModal = false },
            onSubmit = { newLimit, requireApproval ->
                viewModel.updateParentSettings(newLimit, requireApproval)
                showLimitsModal = false
            }
        )
    }
}

@Composable
fun ChoreApprovalCard(
    chore: ChoreTaskEntity,
    onApprove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (chore.isApprovedByParent) EmeraldContainer.copy(alpha = 0.4f) else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (chore.isApprovedByParent) EmeraldPrimary else GoldAccent),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (chore.isApprovedByParent) Icons.Default.Check else Icons.Default.Pending,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(chore.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Reward: ₹${chore.rewardAmount.toInt()} • Status: ${if (chore.isApprovedByParent) "Verified & Paid" else "Pending Verification"}",
                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
            }

            if (!chore.isApprovedByParent) {
                Button(
                    onClick = onApprove,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                ) {
                    Text("Approve & Pay", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            } else {
                Icon(Icons.Default.Verified, contentDescription = null, tint = EmeraldPrimary)
            }
        }
    }
}

@Composable
fun SendAllowanceParentModal(
    studentName: String,
    onDismiss: () -> Unit,
    onSubmit: (amount: Double, notes: String) -> Unit
) {
    var amountText by remember { mutableStateOf("500") }
    var notes by remember { mutableStateOf("Weekly Pocket Money") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Send Virtual Allowance to $studentName", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Amount (₹)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Note / Message") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val amt = amountText.toDoubleOrNull() ?: 0.0
                    if (amt > 0) {
                        onSubmit(amt, notes)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
            ) {
                Text("Deposit Allowance")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun AssignChoreParentModal(
    onDismiss: () -> Unit,
    onSubmit: (title: String, reward: Double) -> Unit
) {
    var title by remember { mutableStateOf("Help Wash Car & Clean Garage") }
    var rewardText by remember { mutableStateOf("150") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Assign Household Chore", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Chore Description") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = rewardText,
                    onValueChange = { rewardText = it },
                    label = { Text("Reward Virtual Amount (₹)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val reward = rewardText.toDoubleOrNull() ?: 0.0
                    if (title.isNotBlank() && reward > 0) {
                        onSubmit(title, reward)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = NavyDark)
            ) {
                Text("Assign Chore")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun UpdateParentLimitsModal(
    currentLimit: Double,
    currentRequireApproval: Boolean,
    onDismiss: () -> Unit,
    onSubmit: (newLimit: Double, requireApproval: Boolean) -> Unit
) {
    var limitText by remember { mutableStateOf(currentLimit.toInt().toString()) }
    var requireApproval by remember { mutableStateOf(currentRequireApproval) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Update Spending Rules", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = limitText,
                    onValueChange = { limitText = it },
                    label = { Text("Daily Spending Cap (₹)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Require Parent Approval for Expenses > ₹200", style = MaterialTheme.typography.bodySmall)
                    Switch(checked = requireApproval, onCheckedChange = { requireApproval = it })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val limit = limitText.toDoubleOrNull() ?: 300.0
                    onSubmit(limit, requireApproval)
                },
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
            ) {
                Text("Save Rules")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: RupeeRootsViewModel,
    profile: UserProfile?,
    onNavigateToPitch: () -> Unit
) {
    val studentName = profile?.name ?: "Aarav Sharma"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile & Startup Story 👤", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = NavyDark)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(EmeraldPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(studentName.take(1), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 36.sp)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(studentName, style = MaterialTheme.typography.titleLarge.copy(color = Color.White, fontWeight = FontWeight.Bold))
                        Text("Age ${profile?.age ?: 14} • ${profile?.email}", style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.7f)))

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Level", style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f)))
                                Text("${profile?.level ?: 3}", style = MaterialTheme.typography.titleMedium.copy(color = GoldAccent, fontWeight = FontWeight.Bold))
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Learning XP", style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f)))
                                Text("${profile?.totalPoints ?: 480}", style = MaterialTheme.typography.titleMedium.copy(color = EmeraldLight, fontWeight = FontWeight.Bold))
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Streak", style = MaterialTheme.typography.labelSmall.copy(color = Color.White.copy(alpha = 0.7f)))
                                Text("${profile?.streakDays ?: 14} Days", style = MaterialTheme.typography.titleMedium.copy(color = Color.White, fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                }
            }

            // Founder Manoj Shoutout Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onNavigateToPitch),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(EmeraldDark),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.RocketLaunch, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(28.dp))
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Founded by Manoj & Student Team", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = OnEmeraldContainer))
                            Text("Read the RupeeRoots pitch vision, team story, and future roadmap!", style = MaterialTheme.typography.bodySmall.copy(color = EmeraldDark))
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = OnEmeraldContainer)
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
