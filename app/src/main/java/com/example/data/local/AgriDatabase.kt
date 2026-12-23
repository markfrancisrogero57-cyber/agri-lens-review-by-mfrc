package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        FavoriteLessonEntity::class,
        CompletedLessonEntity::class,
        BookmarkedQuestionEntity::class,
        QuizAttemptEntity::class,
        CustomFlashcardEntity::class,
        DownloadedPdfEntity::class,
        CommunityPostEntity::class,
        CommunityReplyEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AgriDatabase : RoomDatabase() {
    abstract fun agriDao(): AgriDao

    companion object {
        @Volatile
        private var INSTANCE: AgriDatabase? = null

        fun getInstance(context: Context): AgriDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AgriDatabase::class.java,
                    "agri_lens_review.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
