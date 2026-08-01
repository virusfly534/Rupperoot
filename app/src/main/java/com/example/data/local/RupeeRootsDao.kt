package com.example.data.local

import androidx.room.*
import com.example.data.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RupeeRootsDao {

    // User Profile
    @Query("SELECT * FROM user_profiles WHERE id = :id LIMIT 1")
    fun getUserProfile(id: String = "student_default"): Flow<UserProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateUserProfile(profile: UserProfile)

    // Transactions
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)

    @Query("DELETE FROM transactions")
    suspend fun clearTransactions()

    // Savings Goals
    @Query("SELECT * FROM savings_goals ORDER BY id DESC")
    fun getAllSavingsGoals(): Flow<List<SavingsGoalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSavingsGoal(goal: SavingsGoalEntity)

    @Query("UPDATE savings_goals SET savedAmount = :savedAmount, isCompleted = :isCompleted WHERE id = :goalId")
    suspend fun updateGoalSavings(goalId: Long, savedAmount: Double, isCompleted: Boolean)

    @Query("DELETE FROM savings_goals WHERE id = :goalId")
    suspend fun deleteSavingsGoal(goalId: Long)

    // Budget Items
    @Query("SELECT * FROM budget_items")
    fun getAllBudgetItems(): Flow<List<BudgetItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBudgetItem(budgetItem: BudgetItemEntity)

    @Query("UPDATE budget_items SET spentAmount = spentAmount + :amount WHERE category = :category")
    suspend fun addSpentToBudgetCategory(category: String, amount: Double)

    // Lessons
    @Query("SELECT * FROM lessons")
    fun getAllLessons(): Flow<List<LessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLesson(lesson: LessonEntity)

    @Query("UPDATE lessons SET isCompleted = 1, quizScore = :score WHERE id = :lessonId")
    suspend fun completeLesson(lessonId: Long, score: Int)

    // Achievement Badges
    @Query("SELECT * FROM achievement_badges")
    fun getAllBadges(): Flow<List<AchievementBadgeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: AchievementBadgeEntity)

    @Query("UPDATE achievement_badges SET isUnlocked = 1, unlockedDate = :unlockedDate WHERE code = :code")
    suspend fun unlockBadge(code: String, unlockedDate: Long = System.currentTimeMillis())

    // Notifications
    @Query("SELECT * FROM notifications ORDER BY timestamp DESC")
    fun getAllNotifications(): Flow<List<NotificationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: NotificationEntity)

    @Query("UPDATE notifications SET isRead = 1 WHERE id = :id")
    suspend fun markNotificationAsRead(id: Long)

    // Chore Tasks
    @Query("SELECT * FROM chore_tasks ORDER BY assignedDateMillis DESC")
    fun getAllChoreTasks(): Flow<List<ChoreTaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChoreTask(chore: ChoreTaskEntity)

    @Query("UPDATE chore_tasks SET isCompletedByStudent = :isCompleted WHERE id = :id")
    suspend fun updateStudentChoreStatus(id: Long, isCompleted: Boolean)

    @Query("UPDATE chore_tasks SET isApprovedByParent = :isApproved WHERE id = :id")
    suspend fun updateParentChoreApproval(id: Long, isApproved: Boolean)
}
