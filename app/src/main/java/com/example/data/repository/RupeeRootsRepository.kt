package com.example.data.repository

import com.example.data.*
import com.example.data.local.RupeeRootsDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext

class RupeeRootsRepository(private val dao: RupeeRootsDao) {

    val userProfile: Flow<UserProfile?> = dao.getUserProfile()
    val transactions: Flow<List<TransactionEntity>> = dao.getAllTransactions()
    val savingsGoals: Flow<List<SavingsGoalEntity>> = dao.getAllSavingsGoals()
    val budgetItems: Flow<List<BudgetItemEntity>> = dao.getAllBudgetItems()
    val lessons: Flow<List<LessonEntity>> = dao.getAllLessons()
    val badges: Flow<List<AchievementBadgeEntity>> = dao.getAllBadges()
    val notifications: Flow<List<NotificationEntity>> = dao.getAllNotifications()
    val choreTasks: Flow<List<ChoreTaskEntity>> = dao.getAllChoreTasks()

    val foundersList = listOf(
        FounderInfo(
            name = "Manoj Kumar",
            role = "Founder & Chief Executive Officer",
            bio = "High-school innovator passionate about financial literacy and youth empowerment through gamified fintech.",
            iconName = "manoj"
        ),
        FounderInfo(
            name = "Ananya Roy",
            role = "Co-Founder & Chief Product Officer",
            bio = "Design enthusiast focused on building intuitive, safe, student-first user experiences.",
            iconName = "ananya"
        ),
        FounderInfo(
            name = "Rohan Mehta",
            role = "Co-Founder & Head of Tech & Firebase Architecture",
            bio = "Passionate student coder engineering secure virtual money tracking and local-first data sync.",
            iconName = "rohan"
        ),
        FounderInfo(
            name = "Priya Sharma",
            role = "Co-Founder & Financial Curriculum Lead",
            bio = "Fintech scholar crafting fun, bite-sized lessons on compounding, budgeting, and smart spending.",
            iconName = "priya"
        ),
        FounderInfo(
            name = "Vikram Patel",
            role = "Co-Founder & Growth & Parent Operations Lead",
            bio = "Dedicated to bridging communication between parents and teens regarding weekly allowance and financial habits.",
            iconName = "vikram"
        )
    )

    val dailyQuotes = listOf(
        MotivationalQuote("Do not save what is left after spending, but spend what is left after saving.", "Warren Buffett"),
        MotivationalQuote("A penny saved is a penny earned.", "Benjamin Franklin"),
        MotivationalQuote("It's not how much money you make, but how much money you save.", "Robert Kiyosaki"),
        MotivationalQuote("Financial freedom is available to those who learn about it and work for it.", "Robert Kiyosaki"),
        MotivationalQuote("Small savings every week grow into giant roots over time!", "Manoj (Founder, RupeeRoots)")
    )

    suspend fun seedDemoDataIfEmpty() = withContext(Dispatchers.IO) {
        val existingProfile = dao.getUserProfile().firstOrNull()
        if (existingProfile == null) {
            // Seed Profile
            dao.insertOrUpdateUserProfile(
                UserProfile(
                    id = "student_default",
                    name = "Aarav Sharma",
                    age = 14,
                    role = UserRole.STUDENT,
                    email = "aarav.sharma@school.edu",
                    walletBalance = 1250.0,
                    level = 3,
                    totalPoints = 480,
                    streakDays = 14,
                    parentEmail = "parent.sharma@gmail.com",
                    dailyLimit = 300.0,
                    isParentApprovalRequiredForExpense = false
                )
            )

            // Seed Transactions
            val initialTx = listOf(
                TransactionEntity(
                    title = "Weekly Virtual Pocket Money",
                    amount = 500.0,
                    type = TransactionType.ALLOWANCE,
                    category = "Allowance",
                    timestamp = System.currentTimeMillis() - 86400000 * 2,
                    notes = "Approved by Parent for good grades"
                ),
                TransactionEntity(
                    title = "School Canteen Snack",
                    amount = 80.0,
                    type = TransactionType.EXPENSE,
                    category = "Snacks",
                    timestamp = System.currentTimeMillis() - 86400000 * 1,
                    notes = "Sandwich & Juice"
                ),
                TransactionEntity(
                    title = "Deposit to Bicycle Goal",
                    amount = 200.0,
                    type = TransactionType.SAVINGS_DEPOSIT,
                    category = "Savings",
                    timestamp = System.currentTimeMillis() - 3600000 * 12,
                    notes = "Moved to savings goal"
                ),
                TransactionEntity(
                    title = "Math Notebook & Pens",
                    amount = 120.0,
                    type = TransactionType.EXPENSE,
                    category = "Books",
                    timestamp = System.currentTimeMillis() - 3600000 * 5,
                    notes = "Stationery store"
                ),
                TransactionEntity(
                    title = "Chore Reward: Cleaned Study Room",
                    amount = 150.0,
                    type = TransactionType.INCOME,
                    category = "Chore",
                    timestamp = System.currentTimeMillis() - 3600000 * 2,
                    notes = "Parent verified task"
                )
            )
            initialTx.forEach { dao.insertTransaction(it) }

            // Seed Savings Goals
            val initialGoals = listOf(
                SavingsGoalEntity(
                    title = "Sports Bicycle & Helmet",
                    targetAmount = 4000.0,
                    savedAmount = 2400.0,
                    category = "Transport",
                    targetDateMillis = System.currentTimeMillis() + 86400000L * 45,
                    iconName = "bicycle",
                    isCompleted = false
                ),
                SavingsGoalEntity(
                    title = "Robotics & Science Kit",
                    targetAmount = 1500.0,
                    savedAmount = 1500.0,
                    category = "Education",
                    targetDateMillis = System.currentTimeMillis() - 86400000L * 2,
                    iconName = "science",
                    isCompleted = true
                ),
                SavingsGoalEntity(
                    title = "Birthday Gift for Mom",
                    targetAmount = 800.0,
                    savedAmount = 550.0,
                    category = "Gifts",
                    targetDateMillis = System.currentTimeMillis() + 86400000L * 20,
                    iconName = "gift",
                    isCompleted = false
                )
            )
            initialGoals.forEach { dao.insertSavingsGoal(it) }

            // Seed Budget Items
            val initialBudget = listOf(
                BudgetItemEntity(category = "Snacks & Canteen", monthlyLimit = 600.0, spentAmount = 280.0),
                BudgetItemEntity(category = "Books & Stationery", monthlyLimit = 500.0, spentAmount = 220.0),
                BudgetItemEntity(category = "Gaming & Fun", monthlyLimit = 400.0, spentAmount = 150.0),
                BudgetItemEntity(category = "Savings Target", monthlyLimit = 1000.0, spentAmount = 750.0)
            )
            initialBudget.forEach { dao.insertBudgetItem(it) }

            // Seed Financial Lessons
            val initialLessons = listOf(
                LessonEntity(
                    title = "Needs vs Wants: The Golden Rule",
                    category = "Basics",
                    readingTimeMinutes = 3,
                    summary = "Learn how to categorize your expenses so you never run out of pocket money.",
                    content = "A NEED is something essential for daily life like school books, healthy food, and bus fare. A WANT is something nice to have like video games or fancy ice cream. Before spending your pocket money, ask yourself: 'Will I be okay tomorrow without this?' If yes, it's a want!",
                    isCompleted = true,
                    quizScore = 100
                ),
                LessonEntity(
                    title = "The Magic of Compound Interest",
                    category = "Savings",
                    readingTimeMinutes = 4,
                    summary = "Discover how saving money early makes your virtual balance grow like a snowball!",
                    content = "Compound interest is when the interest you earn on savings earns interest on itself! If you save ₹100 at 10% annual interest, year 1 gives you ₹110. In year 2, you earn 10% on ₹110 = ₹121! The earlier you start saving roots, the bigger your tree grows.",
                    isCompleted = false,
                    quizScore = 0
                ),
                LessonEntity(
                    title = "Smart Budgeting with the 50/30/20 Rule",
                    category = "Budgeting",
                    readingTimeMinutes = 3,
                    summary = "Divide your virtual pocket money effortlessly using a proven formula.",
                    content = "Try splitting your allowance: 50% for Needs (school supplies), 30% for Wants (hobbies/snacks), and 20% directly into Savings Goals. By setting aside 20% first, you build guaranteed savings roots every month!",
                    isCompleted = false,
                    quizScore = 0
                ),
                LessonEntity(
                    title = "Digital Money Safety & Scams",
                    category = "Safety",
                    readingTimeMinutes = 4,
                    summary = "Protect your online credentials, passwords, and virtual money.",
                    content = "Never share your app password or OTP with anyone—not even friends! Banks or platforms like RupeeRoots will never call you asking for passwords. Always double-check before confirming transactions.",
                    isCompleted = false,
                    quizScore = 0
                )
            )
            initialLessons.forEach { dao.insertLesson(it) }

            // Seed Badges
            val initialBadges = listOf(
                AchievementBadgeEntity(
                    code = "FIRST_SAVER",
                    title = "First Saver Root",
                    description = "Created your very first savings goal and made a deposit.",
                    iconName = "sprout",
                    isUnlocked = true,
                    unlockedDate = System.currentTimeMillis() - 86400000L * 10
                ),
                AchievementBadgeEntity(
                    code = "QUIZ_WHIZ",
                    title = "Financial Scholar",
                    description = "Scored 100% on your first financial literacy quiz.",
                    iconName = "school",
                    isUnlocked = true,
                    unlockedDate = System.currentTimeMillis() - 86400000L * 5
                ),
                AchievementBadgeEntity(
                    code = "STREAK_MASTER",
                    title = "14-Day Saver Streak",
                    description = "Logged into RupeeRoots for 14 consecutive days.",
                    iconName = "fire",
                    isUnlocked = true,
                    unlockedDate = System.currentTimeMillis() - 86400000L * 1
                ),
                AchievementBadgeEntity(
                    code = "GOAL_CRUSHER",
                    title = "Goal Crusher",
                    description = "Fully completed a savings goal 100%.",
                    iconName = "trophy",
                    isUnlocked = true,
                    unlockedDate = System.currentTimeMillis() - 86400000L * 2
                ),
                AchievementBadgeEntity(
                    code = "BUDGET_MASTER",
                    title = "Budget Architect",
                    description = "Stayed under monthly budget limits across all categories.",
                    iconName = "chart",
                    isUnlocked = false
                ),
                AchievementBadgeEntity(
                    code = "SUPER_CHORE",
                    title = "Chore Champion",
                    description = "Completed 5 parent-assigned chores to earn virtual pocket money.",
                    iconName = "star",
                    isUnlocked = false
                )
            )
            initialBadges.forEach { dao.insertBadge(it) }

            // Seed Notifications
            val initialNotifications = listOf(
                NotificationEntity(
                    title = "Allowance Approved! 🎉",
                    message = "Your parent sent ₹500 virtual pocket money for this week.",
                    timestamp = System.currentTimeMillis() - 3600000 * 4,
                    isRead = false,
                    type = "ALLOWANCE"
                ),
                NotificationEntity(
                    title = "Goal Progress Updated",
                    message = "You deposited ₹200 towards Sports Bicycle! 60% reached.",
                    timestamp = System.currentTimeMillis() - 3600000 * 10,
                    isRead = false,
                    type = "GOAL"
                ),
                NotificationEntity(
                    title = "New Quiz Challenge Unlocked",
                    message = "Test your skills on 'The Magic of Compound Interest' and earn 100 XP!",
                    timestamp = System.currentTimeMillis() - 86400000 * 1,
                    isRead = true,
                    type = "QUIZ"
                )
            )
            initialNotifications.forEach { dao.insertNotification(it) }

            // Seed Chore Tasks
            val initialChores = listOf(
                ChoreTaskEntity(
                    title = "Clean Bedroom & Organize Books",
                    rewardAmount = 100.0,
                    isCompletedByStudent = true,
                    isApprovedByParent = true
                ),
                ChoreTaskEntity(
                    title = "Help Wash Dinner Dishes",
                    rewardAmount = 50.0,
                    isCompletedByStudent = true,
                    isApprovedByParent = false
                ),
                ChoreTaskEntity(
                    title = "Water Garden Plants (3 Days)",
                    rewardAmount = 80.0,
                    isCompletedByStudent = false,
                    isApprovedByParent = false
                )
            )
            initialChores.forEach { dao.insertChoreTask(it) }
        }
    }

    suspend fun addTransaction(title: String, amount: Double, type: TransactionType, category: String, notes: String) = withContext(Dispatchers.IO) {
        dao.insertTransaction(
            TransactionEntity(
                title = title,
                amount = amount,
                type = type,
                category = category,
                notes = notes
            )
        )

        // Update Wallet Balance
        val currentProfile = dao.getUserProfile().firstOrNull() ?: UserProfile()
        val newBalance = when (type) {
            TransactionType.ALLOWANCE, TransactionType.INCOME -> currentProfile.walletBalance + amount
            TransactionType.EXPENSE -> (currentProfile.walletBalance - amount).coerceAtLeast(0.0)
            TransactionType.SAVINGS_DEPOSIT -> (currentProfile.walletBalance - amount).coerceAtLeast(0.0)
        }
        val updatedProfile = currentProfile.copy(
            walletBalance = newBalance,
            totalPoints = currentProfile.totalPoints + 10
        )
        dao.insertOrUpdateUserProfile(updatedProfile)

        // Update Budget spent if expense
        if (type == TransactionType.EXPENSE) {
            dao.addSpentToBudgetCategory(category, amount)
        }

        // Add Notification
        dao.insertNotification(
            NotificationEntity(
                title = if (type == TransactionType.EXPENSE) "Expense Logged" else "Virtual Money Added",
                message = "$title of ₹${amount.toInt()} logged under $category.",
                type = "GENERAL"
            )
        )
    }

    suspend fun createSavingsGoal(title: String, targetAmount: Double, category: String, targetDateDays: Int, iconName: String) = withContext(Dispatchers.IO) {
        val targetMillis = System.currentTimeMillis() + targetDateDays * 86400000L
        dao.insertSavingsGoal(
            SavingsGoalEntity(
                title = title,
                targetAmount = targetAmount,
                savedAmount = 0.0,
                category = category,
                targetDateMillis = targetMillis,
                iconName = iconName,
                isCompleted = false
            )
        )
        // Unlock First Saver badge if not unlocked
        dao.unlockBadge("FIRST_SAVER")

        dao.insertNotification(
            NotificationEntity(
                title = "New Goal Created 🎯",
                message = "Goal '$title' for ₹${targetAmount.toInt()} was set. Start adding roots!",
                type = "GOAL"
            )
        )
    }

    suspend fun depositToGoal(goalId: Long, depositAmount: Double, goalTitle: String) = withContext(Dispatchers.IO) {
        val goals = dao.getAllSavingsGoals().firstOrNull() ?: emptyList()
        val goal = goals.find { it.id == goalId } ?: return@withContext

        val currentProfile = dao.getUserProfile().firstOrNull() ?: UserProfile()
        if (currentProfile.walletBalance < depositAmount) return@withContext

        val newSaved = goal.savedAmount + depositAmount
        val isDone = newSaved >= goal.targetAmount
        dao.updateGoalSavings(goalId, newSaved, isDone)

        // Deduct from wallet balance
        val newWallet = (currentProfile.walletBalance - depositAmount).coerceAtLeast(0.0)
        val newPoints = currentProfile.totalPoints + 25
        dao.insertOrUpdateUserProfile(currentProfile.copy(walletBalance = newWallet, totalPoints = newPoints))

        // Record Transaction
        dao.insertTransaction(
            TransactionEntity(
                title = "Saved towards $goalTitle",
                amount = depositAmount,
                type = TransactionType.SAVINGS_DEPOSIT,
                category = "Savings",
                notes = "Goal progress update"
            )
        )

        if (isDone) {
            dao.unlockBadge("GOAL_CRUSHER")
            dao.insertNotification(
                NotificationEntity(
                    title = "Goal Reached! 🏆",
                    message = "Congratulations! You reached 100% of your target for '$goalTitle'!",
                    type = "GOAL"
                )
            )
        } else {
            dao.insertNotification(
                NotificationEntity(
                    title = "Deposit Recorded 🌱",
                    message = "Added ₹${depositAmount.toInt()} to '$goalTitle'.",
                    type = "GOAL"
                )
            )
        }
    }

    suspend fun submitQuizResult(lessonId: Long, score: Int, lessonTitle: String) = withContext(Dispatchers.IO) {
        dao.completeLesson(lessonId, score)
        val profile = dao.getUserProfile().firstOrNull() ?: UserProfile()
        val bonusXP = if (score >= 80) 100 else 50
        dao.insertOrUpdateUserProfile(profile.copy(totalPoints = profile.totalPoints + bonusXP))

        if (score == 100) {
            dao.unlockBadge("QUIZ_WHIZ")
        }

        dao.insertNotification(
            NotificationEntity(
                title = "Quiz Completed! 📚",
                message = "You scored $score% on '$lessonTitle' and earned +$bonusXP XP!",
                type = "QUIZ"
            )
        )
    }

    suspend fun requestAllowance(amount: Double, reason: String) = withContext(Dispatchers.IO) {
        dao.insertNotification(
            NotificationEntity(
                title = "Allowance Requested 📩",
                message = "Requested ₹${amount.toInt()} allowance from parent for '$reason'. Pending approval.",
                type = "ALLOWANCE"
            )
        )
    }

    suspend fun approveChoreTask(choreId: Long, rewardAmount: Double, choreTitle: String) = withContext(Dispatchers.IO) {
        dao.updateParentChoreApproval(choreId, true)
        val profile = dao.getUserProfile().firstOrNull() ?: UserProfile()
        val newBalance = profile.walletBalance + rewardAmount
        dao.insertOrUpdateUserProfile(profile.copy(walletBalance = newBalance, totalPoints = profile.totalPoints + 30))

        dao.insertTransaction(
            TransactionEntity(
                title = "Parent Approved Chore: $choreTitle",
                amount = rewardAmount,
                type = TransactionType.INCOME,
                category = "Chore",
                notes = "Reward deposited to wallet"
            )
        )

        dao.insertNotification(
            NotificationEntity(
                title = "Parent Approved Chore! 🌟",
                message = "Your parent verified '$choreTitle'. ₹${rewardAmount.toInt()} added to your wallet!",
                type = "PARENT"
            )
        )
    }

    suspend fun updateParentLimits(dailyLimit: Double, requireApproval: Boolean) = withContext(Dispatchers.IO) {
        val profile = dao.getUserProfile().firstOrNull() ?: UserProfile()
        dao.insertOrUpdateUserProfile(
            profile.copy(
                dailyLimit = dailyLimit,
                isParentApprovalRequiredForExpense = requireApproval
            )
        )
        dao.insertNotification(
            NotificationEntity(
                title = "Parent Settings Updated ⚙️",
                message = "Daily spending limit updated to ₹${dailyLimit.toInt()}.",
                type = "PARENT"
            )
        )
    }

    suspend fun switchUserRole(newRole: UserRole) = withContext(Dispatchers.IO) {
        val profile = dao.getUserProfile().firstOrNull() ?: UserProfile()
        dao.insertOrUpdateUserProfile(profile.copy(role = newRole))
    }

    suspend fun resetDemoData() = withContext(Dispatchers.IO) {
        dao.clearTransactions()
        // Re-run seed
        val dbProfile = dao.getUserProfile().firstOrNull()
        if (dbProfile != null) {
            dao.insertOrUpdateUserProfile(
                dbProfile.copy(
                    walletBalance = 1250.0,
                    totalPoints = 480,
                    streakDays = 14
                )
            )
        }
        seedDemoDataIfEmpty()
    }
}
