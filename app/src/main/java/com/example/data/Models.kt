package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class UserRole {
    STUDENT, PARENT
}

@Entity(tableName = "user_profiles")
data class UserProfile(
    @PrimaryKey val id: String = "student_default",
    val name: String = "Aarav Sharma",
    val age: Int = 14,
    val role: UserRole = UserRole.STUDENT,
    val email: String = "aarav@rupeeroots.app",
    val avatar: String = "avatar_student_1",
    val walletBalance: Double = 1250.0,
    val level: Int = 3,
    val totalPoints: Int = 450,
    val streakDays: Int = 12,
    val parentEmail: String = "parent@rupeeroots.app",
    val dailyLimit: Double = 300.0,
    val isParentApprovalRequiredForExpense: Boolean = false
)

enum class TransactionType {
    INCOME, EXPENSE, ALLOWANCE, SAVINGS_DEPOSIT
}

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String, // e.g., "Snacks", "Books", "Gaming", "Allowance", "Chore", "Savings"
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String = ""
)

@Entity(tableName = "savings_goals")
data class SavingsGoalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val targetAmount: Double,
    val savedAmount: Double,
    val category: String, // "Electronics", "Education", "Gifts", "Emergency"
    val targetDateMillis: Long,
    val iconName: String = "star",
    val isCompleted: Boolean = false
)

@Entity(tableName = "budget_items")
data class BudgetItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val monthlyLimit: Double,
    val spentAmount: Double
)

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String,
    val readingTimeMinutes: Int,
    val summary: String,
    val content: String,
    val isCompleted: Boolean = false,
    val quizScore: Int = 0
)

data class QuizQuestion(
    val id: Int,
    val lessonId: Long,
    val questionText: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String
)

@Entity(tableName = "achievement_badges")
data class AchievementBadgeEntity(
    @PrimaryKey val code: String,
    val title: String,
    val description: String,
    val iconName: String,
    val isUnlocked: Boolean = false,
    val unlockedDate: Long? = null
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val type: String = "GENERAL" // ALLOWANCE, GOAL, QUIZ, PARENT
)

@Entity(tableName = "chore_tasks")
data class ChoreTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val rewardAmount: Double,
    val isCompletedByStudent: Boolean = false,
    val isApprovedByParent: Boolean = false,
    val assignedDateMillis: Long = System.currentTimeMillis()
)

data class MotivationalQuote(
    val quote: String,
    val author: String
)

data class FounderInfo(
    val name: String,
    val role: String,
    val bio: String,
    val iconName: String
)
