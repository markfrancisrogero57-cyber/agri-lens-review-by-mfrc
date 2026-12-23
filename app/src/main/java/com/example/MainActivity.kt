package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.firebase.FirestoreSyncRepository
import com.example.data.firebase.authStateFlow
import com.example.data.local.AgriDatabase
import com.example.data.local.PreferencesRepository
import com.example.ui.AgriLensApp
import com.example.ui.AgriLensViewModel
import com.example.ui.screens.AuthScreen
import com.example.ui.theme.AgriLensTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppRoot()
        }
    }
}

@Composable
private fun AppRoot() {
    val auth = Firebase.auth
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        AgriLensTheme {
            AuthScreen(onAuthSuccess = { /* authStateFlow updates currentUser reactively */ })
        }
    } else {
        key(user.uid) {
            val vm: AgriLensViewModel = viewModel(
                key = user.uid,
                factory = viewModelFactory {
                    initializer {
                        val app = checkNotNull(this[APPLICATION_KEY]) {
                            "APPLICATION_KEY missing from CreationExtras"
                        }
                        val databaseId = app.getString(R.string.firestore_database_id)
                        val firestore = FirebaseFirestore.getInstance(databaseId)
                        AgriLensViewModel(
                            appContext = app.applicationContext,
                            database = AgriDatabase.getInstance(app.applicationContext),
                            prefsRepo = PreferencesRepository(app.applicationContext),
                            firestoreRepo = FirestoreSyncRepository(firestore),
                            currentUserId = user.uid,
                            signedInName = user.displayName.orEmpty().ifBlank { "Agri Learner" },
                            signedInEmail = user.email.orEmpty()
                        )
                    }
                }
            )
            AgriLensApp(viewModel = vm)
        }
    }
}
