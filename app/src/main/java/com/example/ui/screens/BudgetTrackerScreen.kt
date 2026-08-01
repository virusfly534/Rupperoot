package com.example.ui.screens

import androidx.compose.foundation.background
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
import com.example.data.BudgetItemEntity
import com.example.ui.RupeeRootsViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetTrackerScreen(
    viewModel: RupeeRootsViewModel,
    budgetItems: List<BudgetItemEntity>
) {
    val totalLimit = budgetItems.sumOf { it.monthlyLimit }
    val totalSpent = budgetItems.sumOf { it.spentAmount }
    val overallProgress = if (totalLimit > 0) (totalSpent / totalLimit).toFloat() else 0f

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Budget Tracker 📊", fontWeight = FontWeight.Bold) },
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
            // Overall Monthly Budget Card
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
                            Text(
                                text = "Monthly Allowance Budget",
                                style = MaterialTheme.typography.labelMedium.copy(color = Color.White.copy(alpha = 0.7f))
                            )
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (overallProgress > 0.9f) RedExpense else EmeraldPrimary
                            ) {
                                Text(
                                    text = if (overallProgress > 0.9f) "Near Limit ⚠️" else "On Track ✅",
                                    style = MaterialTheme.typography.labelSmall.copy(color = Color.White, fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "₹${totalSpent.toInt()} / ₹${totalLimit.toInt()}",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        LinearProgressIndicator(
                            progress = { overallProgress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .clip(CircleShape),
                            color = if (overallProgress > 0.9f) RedExpense else EmeraldLight,
                            trackColor = Color.White.copy(alpha = 0.2f)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Remaining Virtual Budget: ₹${(totalLimit - totalSpent).coerceAtLeast(0.0).toInt()}",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.8f))
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Category Limits (${budgetItems.size})",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }

            items(budgetItems) { item ->
                BudgetItemRow(item = item)
            }

            // Smart Tip Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = GoldContainer.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(32.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("RupeeRoots 50/30/20 Rule", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = NavyDark))
                            Text(
                                "50% Needs (School supplies), 30% Wants (Gaming/Snacks), and 20% Direct Savings. Set category caps early to master budgeting!",
                                style = MaterialTheme.typography.bodySmall.copy(color = NavyDark.copy(alpha = 0.8f))
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun BudgetItemRow(item: BudgetItemEntity) {
    val progress = if (item.monthlyLimit > 0) (item.spentAmount / item.monthlyLimit).toFloat() else 0f
    val isOverBudget = progress > 1.0f

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                when (item.category) {
                                    "Snacks & Canteen" -> RedExpense.copy(alpha = 0.15f)
                                    "Books & Stationery" -> EmeraldPrimary.copy(alpha = 0.15f)
                                    "Gaming & Fun" -> GoldAccent.copy(alpha = 0.15f)
                                    else -> NavyDark.copy(alpha = 0.15f)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = when (item.category) {
                                "Snacks & Canteen" -> Icons.Default.Fastfood
                                "Books & Stationery" -> Icons.Default.MenuBook
                                "Gaming & Fun" -> Icons.Default.SportsEsports
                                else -> Icons.Default.Category
                            },
                            contentDescription = null,
                            tint = when (item.category) {
                                "Snacks & Canteen" -> RedExpense
                                "Books & Stationery" -> EmeraldPrimary
                                "Gaming & Fun" -> GoldAccent
                                else -> NavyDark
                            },
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(item.category, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                }

                Text(
                    text = "₹${item.spentAmount.toInt()} / ₹${item.monthlyLimit.toInt()}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isOverBudget) RedExpense else MaterialTheme.colorScheme.onBackground
                    )
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { progress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = if (isOverBudget) RedExpense else EmeraldPrimary,
                trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
            )
        }
    }
}
