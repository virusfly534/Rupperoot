package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.*

@Database(
    entities = [
        UserProfile::class,
        TransactionEntity::class,
        SavingsGoalEntity::class,
        BudgetItemEntity::class,
        LessonEntity::class,
        AchievementBadgeEntity::class,
        NotificationEntity::class,
        ChoreTaskEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class RupeeRootsDatabase : RoomDatabase() {

    abstract fun dao(): RupeeRootsDao

    companion object {
        @Volatile
        private var INSTANCE: RupeeRootsDatabase? = null

        fun getDatabase(context: Context): RupeeRootsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RupeeRootsDatabase::class.java,
                    "rupee_roots_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
