package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.data.local.RupeeRootsDatabase
import com.example.data.repository.RupeeRootsRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class RupeeRootsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: RupeeRootsRepository

    val userProfile: StateFlow<UserProfile?>
    val transactions: StateFlow<List<TransactionEntity>>
    val savingsGoals: StateFlow<List<SavingsGoalEntity>>
    val budgetItems: StateFlow<List<BudgetItemEntity>>
    val lessons: StateFlow<List<LessonEntity>>
    val badges: StateFlow<List<AchievementBadgeEntity>>
    val notifications: StateFlow<List<NotificationEntity>>
    val choreTasks: StateFlow<List<ChoreTaskEntity>>

    // Active Quiz Dialog State
    private val _activeLessonForQuiz = MutableStateFlow<LessonEntity?>(null)
    val activeLessonForQuiz: StateFlow<LessonEntity?> = _activeLessonForQuiz.asStateFlow()

    // Active Goal Deposit Dialog State
    private val _activeGoalForDeposit = MutableStateFlow<SavingsGoalEntity?>(null)
    val activeGoalForDeposit: StateFlow<SavingsGoalEntity?> = _activeGoalForDeposit.asStateFlow()

    init {
        val dao = RupeeRootsDatabase.getDatabase(application).dao()
        repository = RupeeRootsRepository(dao)

        userProfile = repository.userProfile.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
        transactions = repository.transactions.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        savingsGoals = repository.savingsGoals.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        budgetItems = repository.budgetItems.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        lessons = repository.lessons.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        badges = repository.badges.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        notifications = repository.notifications.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        choreTasks = repository.choreTasks.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        viewModelScope.launch {
            repository.seedDemoDataIfEmpty()
        }
    }

    fun getFounders() = repository.foundersList
    fun getRandomQuote() = repository.dailyQuotes.random()

    fun addTransaction(title: String, amount: Double, type: TransactionType, category: String, notes: String) {
        viewModelScope.launch {
            repository.addTransaction(title, amount, type, category, notes)
        }
    }

    fun createSavingsGoal(title: String, targetAmount: Double, category: String, targetDays: Int, iconName: String) {
        viewModelScope.launch {
            repository.createSavingsGoal(title, targetAmount, category, targetDays, iconName)
        }
    }

    fun depositToGoal(goalId: Long, amount: Double, goalTitle: String) {
        viewModelScope.launch {
            repository.depositToGoal(goalId, amount, goalTitle)
            _activeGoalForDeposit.value = null
        }
    }

    fun openGoalDepositDialog(goal: SavingsGoalEntity) {
        _activeGoalForDeposit.value = goal
    }

    fun dismissGoalDepositDialog() {
        _activeGoalForDeposit.value = null
    }

    fun openQuizDialog(lesson: LessonEntity) {
        _activeLessonForQuiz.value = lesson
    }

    fun dismissQuizDialog() {
        _activeLessonForQuiz.value = null
    }

    fun submitQuizScore(lessonId: Long, score: Int, lessonTitle: String) {
        viewModelScope.launch {
            repository.submitQuizResult(lessonId, score, lessonTitle)
            _activeLessonForQuiz.value = null
        }
    }

    fun requestAllowance(amount: Double, reason: String) {
        viewModelScope.launch {
            repository.requestAllowance(amount, reason)
        }
    }

    fun approveChore(choreId: Long, rewardAmount: Double, choreTitle: String) {
        viewModelScope.launch {
            repository.approveChoreTask(choreId, rewardAmount, choreTitle)
        }
    }

    fun updateParentSettings(dailyLimit: Double, requireApproval: Boolean) {
        viewModelScope.launch {
            repository.updateParentLimits(dailyLimit, requireApproval)
        }
    }

    fun switchRole(newRole: UserRole) {
        viewModelScope.launch {
            repository.switchUserRole(newRole)
        }
    }

    fun resetData() {
        viewModelScope.launch {
            repository.resetDemoData()
        }
    }
}
