package com.example.data.firebase

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class CloudUserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val email: String? = null,
    val photoUrl: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudFavoriteLesson(
    @DocumentId val id: String = "",
    val userId: String = "",
    @ServerTimestamp val savedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudCompletedLesson(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subjectId: String = "",
    @ServerTimestamp val completedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudBookmarkedQuestion(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subjectId: String = "",
    @ServerTimestamp val savedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudQuizAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subjectId: String = "",
    val score: Long = 0L,
    val total: Long = 1L,
    val durationSeconds: Long = 0L,
    val timedMode: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudCustomFlashcard(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subjectId: String = "",
    val front: String = "",
    val back: String = "",
    val category: String = "Custom",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudStudySettings(
    @DocumentId val id: String = "",
    val userId: String = "",
    val contrastMode: String = "LIGHT",
    val textScaleFactor: Double = 1.0,
    val speechRate: Double = 1.0,
    val speechPitch: Double = 1.0,
    val audioFeedbackEnabled: Boolean = true,
    val autoProceedSeconds: Long = 0L,
    val simpleModeEnabled: Boolean = false,
    val autoReadModule: Boolean = false,
    val languageCode: String = "en",
    val examDateMillis: Long = 0L,
    val customAppName: String = "Agri Lens Review",
    val customAppSubtitle: String = "By MFRC",
    val customAppTagline: String = "Move, Fight, Reach, Champion",
    val customMockExamName: String = "AgLE Mock Board Exam",
    val customCountdownName: String = "AgLE Examination Countdown",
    val customModulesName: String = "6 Licensure Exam Areas",
    val customFlashcardsName: String = "Flashcards",
    val customFormulasName: String = "Formulas & Calculators",
    val customMnemonicsName: String = "Mnemonics & Memory Aids",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

sealed interface CloudSyncStatus {
    data object Idle : CloudSyncStatus
    data object Syncing : CloudSyncStatus
    data class Synced(val lastSyncedLabel: String) : CloudSyncStatus
    data class Error(val message: String) : CloudSyncStatus
}
