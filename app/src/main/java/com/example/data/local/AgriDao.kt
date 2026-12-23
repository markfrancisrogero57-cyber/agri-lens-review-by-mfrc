package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AgriDao {
    // Favorites
    @Query("SELECT lessonId FROM favorite_lessons")
    fun observeFavoriteLessonIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavoriteLesson(entity: FavoriteLessonEntity)

    @Query("DELETE FROM favorite_lessons WHERE lessonId = :lessonId")
    suspend fun removeFavoriteLesson(lessonId: String)

    // Completed Lessons
    @Query("SELECT lessonId FROM completed_lessons")
    fun observeCompletedLessonIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markLessonCompleted(entity: CompletedLessonEntity)

    @Query("DELETE FROM completed_lessons WHERE lessonId = :lessonId")
    suspend fun unmarkLessonCompleted(lessonId: String)

    // Bookmarked Questions
    @Query("SELECT questionId FROM bookmarked_questions")
    fun observeBookmarkedQuestionIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun bookmarkQuestion(entity: BookmarkedQuestionEntity)

    @Query("DELETE FROM bookmarked_questions WHERE questionId = :questionId")
    suspend fun removeBookmarkedQuestion(questionId: String)

    // Quiz Attempts
    @Query("SELECT * FROM quiz_attempts ORDER BY completedAt DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(entity: QuizAttemptEntity)

    // Custom Flashcards
    @Query("SELECT * FROM custom_flashcards ORDER BY createdAt DESC")
    fun observeCustomFlashcards(): Flow<List<CustomFlashcardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomFlashcard(entity: CustomFlashcardEntity): Long

    @Query("DELETE FROM custom_flashcards WHERE id = :id")
    suspend fun deleteCustomFlashcard(id: Long)

    // Offline Downloaded PDFs
    @Query("SELECT * FROM downloaded_pdfs")
    fun observeDownloadedPdfs(): Flow<List<DownloadedPdfEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownloadedPdf(entity: DownloadedPdfEntity)

    @Query("DELETE FROM downloaded_pdfs WHERE subjectId = :subjectId")
    suspend fun deleteDownloadedPdf(subjectId: String)

    // Community Posts & Replies
    @Query("SELECT * FROM community_posts ORDER BY createdAt DESC")
    fun observeCommunityPosts(): Flow<List<CommunityPostEntity>>

    @Query("SELECT COUNT(*) FROM community_posts")
    suspend fun countCommunityPosts(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCommunityPost(entity: CommunityPostEntity): Long

    @Query("UPDATE community_posts SET likes = likes + 1 WHERE id = :postId")
    suspend fun incrementPostLikes(postId: Long)

    @Query("SELECT * FROM community_replies WHERE postId = :postId ORDER BY createdAt ASC")
    fun observeRepliesForPost(postId: Long): Flow<List<CommunityReplyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReply(entity: CommunityReplyEntity)

    @Query("UPDATE community_posts SET replyCount = replyCount + 1 WHERE id = :postId")
    suspend fun incrementReplyCount(postId: Long)
}
