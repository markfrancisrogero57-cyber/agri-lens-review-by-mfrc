package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_lessons")
data class FavoriteLessonEntity(
    @PrimaryKey val lessonId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "completed_lessons")
data class CompletedLessonEntity(
    @PrimaryKey val lessonId: String,
    val subjectId: String,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarked_questions")
data class BookmarkedQuestionEntity(
    @PrimaryKey val questionId: String,
    val subjectId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: String, // "mock_exam" for full mock board exam
    val score: Int,
    val total: Int,
    val durationSeconds: Int,
    val isTimedMode: Boolean,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_flashcards")
data class CustomFlashcardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: String,
    val front: String,
    val back: String,
    val category: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "downloaded_pdfs")
data class DownloadedPdfEntity(
    @PrimaryKey val subjectId: String,
    val fileName: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val downloadedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "community_posts")
data class CommunityPostEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val authorName: String,
    val subjectId: String,
    val title: String,
    val message: String,
    val likes: Int = 0,
    val replyCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "community_replies")
data class CommunityReplyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val postId: Long,
    val authorName: String,
    val message: String,
    val createdAt: Long = System.currentTimeMillis()
)
