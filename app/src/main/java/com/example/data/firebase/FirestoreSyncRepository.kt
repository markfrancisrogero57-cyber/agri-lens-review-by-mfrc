package com.example.data.firebase

import android.content.Context
import com.example.R
import com.example.data.model.UserPreferences
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreSyncRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        val uid = auth.currentUser?.uid
        check(!uid.isNullOrBlank()) {
            "User must be signed in with Google before accessing Firestore."
        }
        return uid
    }

    private fun isValidDocId(id: String): Boolean =
        id.isNotBlank() && id.length <= 128 && ID_REGEX.matches(id)

    suspend fun ensureUserProfile(user: FirebaseUser): Result<Unit> {
        val uid = user.uid
        val path = "users/$uid"
        return try {
            val activeUid = requireUserId()
            check(activeUid == uid) { "Signed-in user mismatch" }
            require(isValidDocId(uid)) { "Invalid user ID format" }
            val docRef = db.collection("users").document(uid)
            val existing = docRef.get().await()
            val displayName = (user.displayName ?: "Agri Learner").trim().ifEmpty { "Agri Learner" }.take(120)
            val email = user.email?.trim()?.take(254)?.takeIf { it.isNotEmpty() }
            val photoUrl = user.photoUrl?.toString()?.trim()?.take(500)?.takeIf { it.isNotEmpty() }

            if (existing.exists()) {
                val updateMap = buildMap<String, Any> {
                    put("displayName", displayName)
                    if (email != null) put("email", email)
                    if (photoUrl != null) put("photoUrl", photoUrl)
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                docRef.update(updateMap).await()
            } else {
                val createMap = buildMap<String, Any> {
                    put("userId", uid)
                    put("displayName", displayName)
                    if (email != null) put("email", email)
                    if (photoUrl != null) put("photoUrl", photoUrl)
                    put("createdAt", FieldValue.serverTimestamp())
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                docRef.set(createMap).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    // --- Real-time Observation Streams ---
    fun observeFavoriteLessons(userId: String): Flow<List<CloudFavoriteLesson>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val path = "users/$uid/favorite_lessons"
        emitAll(
            db.collection("users").document(uid).collection("favorite_lessons")
                .snapshots()
                .map { snap -> snap.toObjects(CloudFavoriteLesson::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logAndRethrowIfActive(error, OperationType.LIST, path, uid) }
        )
    }

    fun observeCompletedLessons(userId: String): Flow<List<CloudCompletedLesson>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val path = "users/$uid/completed_lessons"
        emitAll(
            db.collection("users").document(uid).collection("completed_lessons")
                .snapshots()
                .map { snap -> snap.toObjects(CloudCompletedLesson::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logAndRethrowIfActive(error, OperationType.LIST, path, uid) }
        )
    }

    fun observeBookmarkedQuestions(userId: String): Flow<List<CloudBookmarkedQuestion>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val path = "users/$uid/bookmarked_questions"
        emitAll(
            db.collection("users").document(uid).collection("bookmarked_questions")
                .snapshots()
                .map { snap -> snap.toObjects(CloudBookmarkedQuestion::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logAndRethrowIfActive(error, OperationType.LIST, path, uid) }
        )
    }

    fun observeQuizAttempts(userId: String): Flow<List<CloudQuizAttempt>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val path = "users/$uid/quiz_attempts"
        emitAll(
            db.collection("users").document(uid).collection("quiz_attempts")
                .snapshots()
                .map { snap -> snap.toObjects(CloudQuizAttempt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logAndRethrowIfActive(error, OperationType.LIST, path, uid) }
        )
    }

    fun observeCustomFlashcards(userId: String): Flow<List<CloudCustomFlashcard>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val path = "users/$uid/custom_flashcards"
        emitAll(
            db.collection("users").document(uid).collection("custom_flashcards")
                .snapshots()
                .map { snap -> snap.toObjects(CloudCustomFlashcard::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error -> logAndRethrowIfActive(error, OperationType.LIST, path, uid) }
        )
    }

    fun observeStudySettings(userId: String): Flow<CloudStudySettings?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val path = "users/$uid/preferences/settings"
        emitAll(
            db.collection("users").document(uid).collection("preferences").document("settings")
                .snapshots()
                .map { snap ->
                    if (snap.exists()) snap.toObject(CloudStudySettings::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    else null
                }
                .catch { error -> logAndRethrowIfActive(error, OperationType.GET, path, uid) }
        )
    }

    // --- One-Shot Validated Mutations ---
    suspend fun setFavoriteLesson(lessonId: String): Result<Unit> = runMutation("favorite_lessons/$lessonId", OperationType.WRITE) { uid ->
        require(isValidDocId(lessonId)) { "Invalid lessonId" }
        val payload = mapOf(
            "userId" to uid,
            "savedAt" to FieldValue.serverTimestamp()
        )
        db.collection("users").document(uid).collection("favorite_lessons").document(lessonId)
            .set(payload)
            .await()
    }

    suspend fun removeFavoriteLesson(lessonId: String): Result<Unit> = runMutation("favorite_lessons/$lessonId", OperationType.DELETE) { uid ->
        require(isValidDocId(lessonId)) { "Invalid lessonId" }
        db.collection("users").document(uid).collection("favorite_lessons").document(lessonId)
            .delete()
            .await()
    }

    suspend fun setCompletedLesson(lessonId: String, subjectId: String): Result<Unit> = runMutation("completed_lessons/$lessonId", OperationType.WRITE) { uid ->
        require(isValidDocId(lessonId) && isValidDocId(subjectId)) { "Invalid lesson/subject ID" }
        val payload = mapOf(
            "userId" to uid,
            "subjectId" to subjectId,
            "completedAt" to FieldValue.serverTimestamp()
        )
        db.collection("users").document(uid).collection("completed_lessons").document(lessonId)
            .set(payload)
            .await()
    }

    suspend fun removeCompletedLesson(lessonId: String): Result<Unit> = runMutation("completed_lessons/$lessonId", OperationType.DELETE) { uid ->
        require(isValidDocId(lessonId)) { "Invalid lessonId" }
        db.collection("users").document(uid).collection("completed_lessons").document(lessonId)
            .delete()
            .await()
    }

    suspend fun setBookmarkedQuestion(questionId: String, subjectId: String): Result<Unit> = runMutation("bookmarked_questions/$questionId", OperationType.WRITE) { uid ->
        require(isValidDocId(questionId) && isValidDocId(subjectId)) { "Invalid question/subject ID" }
        val payload = mapOf(
            "userId" to uid,
            "subjectId" to subjectId,
            "savedAt" to FieldValue.serverTimestamp()
        )
        db.collection("users").document(uid).collection("bookmarked_questions").document(questionId)
            .set(payload)
            .await()
    }

    suspend fun removeBookmarkedQuestion(questionId: String): Result<Unit> = runMutation("bookmarked_questions/$questionId", OperationType.DELETE) { uid ->
        require(isValidDocId(questionId)) { "Invalid questionId" }
        db.collection("users").document(uid).collection("bookmarked_questions").document(questionId)
            .delete()
            .await()
    }

    suspend fun addQuizAttempt(
        subjectId: String,
        score: Int,
        total: Int,
        durationSeconds: Int,
        timedMode: Boolean
    ): Result<Unit> = runMutation("quiz_attempts", OperationType.CREATE) { uid ->
        require(isValidDocId(subjectId)) { "Invalid subjectId" }
        val safeTotal = total.coerceIn(1, 1000)
        val safeScore = score.coerceIn(0, safeTotal)
        val safeDuration = durationSeconds.coerceIn(0, 86400)
        val payload = mapOf(
            "userId" to uid,
            "subjectId" to subjectId,
            "score" to safeScore.toLong(),
            "total" to safeTotal.toLong(),
            "durationSeconds" to safeDuration.toLong(),
            "timedMode" to timedMode,
            "createdAt" to FieldValue.serverTimestamp()
        )
        db.collection("users").document(uid).collection("quiz_attempts").document()
            .set(payload)
            .await()
    }

    suspend fun addCustomFlashcard(
        subjectId: String,
        front: String,
        back: String,
        category: String
    ): Result<Unit> = runMutation("custom_flashcards", OperationType.CREATE) { uid ->
        require(isValidDocId(subjectId)) { "Invalid subjectId" }
        val cleanFront = front.trim().take(1000)
        val cleanBack = back.trim().take(2000)
        val cleanCategory = category.trim().ifEmpty { "Custom" }.take(100)
        require(cleanFront.isNotEmpty() && cleanBack.isNotEmpty()) { "Flashcard front/back cannot be blank" }
        val payload = mapOf(
            "userId" to uid,
            "subjectId" to subjectId,
            "front" to cleanFront,
            "back" to cleanBack,
            "category" to cleanCategory,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        db.collection("users").document(uid).collection("custom_flashcards").document()
            .set(payload)
            .await()
    }

    suspend fun saveStudySettings(prefs: UserPreferences): Result<Unit> = runMutation("preferences/settings", OperationType.WRITE) { uid ->
        val docRef = db.collection("users").document(uid).collection("preferences").document("settings")
        val existing = docRef.get().await()
        val commonFields = mapOf(
            "contrastMode" to prefs.contrastMode.name,
            "textScaleFactor" to prefs.textScaleFactor.toDouble().coerceIn(1.0, 1.75),
            "speechRate" to prefs.speechRate.toDouble().coerceIn(0.6, 1.6),
            "speechPitch" to prefs.speechPitch.toDouble().coerceIn(0.7, 1.4),
            "audioFeedbackEnabled" to prefs.audioFeedbackEnabled,
            "autoProceedSeconds" to prefs.autoProceedSeconds.toLong().coerceIn(0L, 60L),
            "simpleModeEnabled" to prefs.simpleModeEnabled,
            "autoReadModule" to prefs.autoReadModule,
            "languageCode" to prefs.language.code,
            "examDateMillis" to prefs.examDateMillis.coerceAtLeast(0L),
            "customAppName" to prefs.customAppName.trim().take(120),
            "customAppSubtitle" to prefs.customAppSubtitle.trim().take(120),
            "customAppTagline" to prefs.customAppTagline.trim().take(160),
            "customMockExamName" to prefs.customMockExamName.trim().take(120),
            "customCountdownName" to prefs.customCountdownName.trim().take(120),
            "customModulesName" to prefs.customModulesName.trim().take(120),
            "customFlashcardsName" to prefs.customFlashcardsName.trim().take(120),
            "customFormulasName" to prefs.customFormulasName.trim().take(120),
            "customMnemonicsName" to prefs.customMnemonicsName.trim().take(120),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        if (existing.exists()) {
            docRef.update(commonFields).await()
        } else {
            val createPayload = HashMap<String, Any>(commonFields).apply {
                put("userId", uid)
                put("createdAt", FieldValue.serverTimestamp())
            }
            docRef.set(createPayload).await()
        }
    }

    private suspend fun runMutation(
        subPath: String,
        operationType: OperationType,
        block: suspend (uid: String) -> Unit
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/$subPath"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid/$subPath"
            block(uid)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, operationType, docPath)
            Result.failure(e)
        }
    }

    private fun logAndRethrowIfActive(
        error: Throwable,
        operationType: OperationType,
        path: String,
        uid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: error
        if (auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
        throw error
    }

    private companion object {
        val ID_REGEX = Regex("^[a-zA-Z0-9_\\-]+$")
    }
}
