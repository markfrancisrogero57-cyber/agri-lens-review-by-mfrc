package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Verified
import com.example.data.model.UserPreferences
import com.example.ui.components.RenameAppAndFeaturesDialog
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.CommunityPostEntity
import com.example.data.local.CommunityReplyEntity
import com.example.data.model.AppLanguage
import com.example.data.model.QaItem
import com.example.data.model.StudyTip
import com.example.data.model.Subject
import com.example.data.seed.CurriculumData
import com.example.ui.AgriUiState
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.components.subjectIcon
import com.example.ui.theme.LocalAgriColors
import kotlinx.coroutines.flow.Flow

val MFRC_CONTACT_EMAILS = listOf(
    "agrilensreviewbymfrc@gmail.com" to "Agri Lens Review Official Email",
    "markfrancisrogero49@gmail.com" to "Personal Email",
    "markfrancisrogero57@gmail.com" to "Alternate Personal Email"
)

const val MFRC_FB_PAGE_NAME = "Agri Lens Review By MFRC"
const val MFRC_FB_LINK = "https://www.facebook.com/share/1KaeSYZvR9/"
const val MFRC_TIKTOK_NAME = "Agri Lens Review By MFRC"
const val MFRC_TIKTOK_LINK = "https://www.tiktok.com/search?q=Agri%20Lens%20Review%20By%20MFRC"

@Composable
fun EmailContactsSection(
    onToast: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extra = LocalAgriColors.current

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Email, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Contact & Official Social Channels",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Mark Francis R. Cosme, RAgr • Follow our learning communities",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // === FACEBOOK PAGE ===
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(MFRC_FB_LINK))
                        runCatching { context.startActivity(intent) }
                            .onFailure { onToast("Could not open browser — link copied!") }
                    }
                    .testTag("contact_fb_page")
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "FB",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        PillTag("OFFICIAL FACEBOOK PAGE", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = MFRC_FB_PAGE_NAME,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "https://www.facebook.com/share/1KaeSYZvR9/",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("Facebook Page Link", MFRC_FB_LINK))
                            onToast("Copied Facebook Page link")
                        },
                        modifier = Modifier.testTag("copy_fb_link_button")
                    ) {
                        Icon(
                            Icons.Filled.ContentCopy,
                            contentDescription = "Copy FB link",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // === TIKTOK ===
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = extra.goldContainer.copy(alpha = 0.55f),
                border = BorderStroke(1.2.dp, extra.gold.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(MFRC_TIKTOK_LINK))
                        runCatching { context.startActivity(intent) }
                            .onFailure { onToast("Could not open browser — TikTok handle copied!") }
                    }
                    .testTag("contact_tiktok")
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = extra.gold,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "TT",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = MaterialTheme.colorScheme.surface
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        PillTag("OFFICIAL TIKTOK", extra.gold, MaterialTheme.colorScheme.surface)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = MFRC_TIKTOK_NAME,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Search: @Agri Lens Review By MFRC",
                            style = MaterialTheme.typography.bodySmall,
                            color = extra.onGoldContainer
                        )
                    }
                    IconButton(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("TikTok Handle", MFRC_TIKTOK_NAME))
                            onToast("Copied TikTok name")
                        },
                        modifier = Modifier.testTag("copy_tiktok_button")
                    ) {
                        Icon(
                            Icons.Filled.ContentCopy,
                            contentDescription = "Copy TikTok name",
                            tint = extra.gold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Text(
                text = "Email Inquiries & Study Partnerships:",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            MFRC_CONTACT_EMAILS.forEachIndexed { idx, (email, label) ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, extra.cardBorderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:$email")
                                putExtra(Intent.EXTRA_SUBJECT, "Agri Lens Review Inquiry")
                            }
                            runCatching { context.startActivity(intent) }
                                .onFailure { onToast("No email app installed — tap copy icon") }
                        }
                        .testTag("contact_email_row_$idx")
                ) {
                    Row(
                        modifier = Modifier.padding(start = 14.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = email,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(
                            onClick = {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                clipboard.setPrimaryClip(ClipData.newPlainText("MFRC Email", email))
                                onToast("Copied $email")
                            },
                            modifier = Modifier.testTag("copy_email_button_$idx")
                        ) {
                            Icon(
                                Icons.Filled.ContentCopy,
                                contentDescription = "Copy $email",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CommunityScreen(
    posts: List<CommunityPostEntity>,
    qaItems: List<QaItem>,
    studyTips: List<StudyTip>,
    subjects: List<Subject>,
    observeReplies: (Long) -> Flow<List<CommunityReplyEntity>>,
    onAddPost: (author: String, subjectId: String, title: String, message: String) -> Unit,
    onLikePost: (Long) -> Unit,
    onAddReply: (postId: Long, author: String, message: String) -> Unit,
    onReadText: (String, String) -> Unit,
    onToast: (String) -> Unit,
    onBack: (() -> Unit)? = null
) {
    val extra = LocalAgriColors.current
    var selectedTab by remember { mutableIntStateOf(0) } // 0=Forum, 1=Q&A, 2=Tips & Contact
    var showNewPostDialog by remember { mutableStateOf(false) }
    var activeReplyPost by remember { mutableStateOf<CommunityPostEntity?>(null) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 92.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                    Column {
                        Text("Community & Help", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                        Text("Offline study board, Q&A with MFRC & motivation", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = selectedTab == 0, onClick = { selectedTab = 0 }, label = { Text("Study Board") }, modifier = Modifier.heightIn(min = 48.dp))
                    FilterChip(selected = selectedTab == 1, onClick = { selectedTab = 1 }, label = { Text("Q&A with MFRC") }, modifier = Modifier.heightIn(min = 48.dp))
                    FilterChip(selected = selectedTab == 2, onClick = { selectedTab = 2 }, label = { Text("Tips & Contact") }, modifier = Modifier.heightIn(min = 48.dp))
                }
            }

            when (selectedTab) {
                0 -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Offline Study Board: Posts and replies are saved locally on your device so you can keep personal study notes & questions without internet.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                    items(posts, key = { it.id }) { post ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(post.authorName, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.height(4.dp))
                                Text(post.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(Modifier.height(6.dp))
                                Text(post.message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.height(10.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = { onLikePost(post.id) }, modifier = Modifier.heightIn(min = 48.dp)) {
                                        Icon(Icons.Filled.ThumbUp, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("${post.likes}")
                                    }
                                    OutlinedButton(onClick = { activeReplyPost = post }, modifier = Modifier.heightIn(min = 48.dp)) {
                                        Icon(Icons.Filled.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Replies (${post.replyCount})")
                                    }
                                }
                            }
                        }
                    }
                }
                1 -> {
                    items(qaItems, key = { it.id }) { qa ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                PillTag(qa.dateLabel, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                Spacer(Modifier.height(8.dp))
                                Text(qa.question, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(Modifier.height(8.dp))
                                Text(qa.answer, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("— ${qa.answeredBy}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    ReadAloudPill(
                                        isSpeaking = false,
                                        label = "Listen",
                                        onClick = { onReadText("Question: ${qa.question}. Answer: ${qa.answer}", "Q&A Answer") }
                                    )
                                }
                            }
                        }
                    }
                }
                else -> {
                    items(studyTips, key = { it.id }) { tip ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = if (tip.isQuote) extra.goldContainer else MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (tip.isQuote) Icons.Filled.FormatQuote else Icons.Filled.Lightbulb,
                                        contentDescription = null,
                                        tint = if (tip.isQuote) extra.gold else MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(tip.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                                }
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = tip.body,
                                    style = if (tip.isQuote) MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic) else MaterialTheme.typography.bodyMedium,
                                    color = if (tip.isQuote) extra.onGoldContainer else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (tip.attribution.isNotBlank()) {
                                    Spacer(Modifier.height(4.dp))
                                    Text("— ${tip.attribution}", style = MaterialTheme.typography.labelSmall, color = extra.onGoldContainer)
                                }
                            }
                        }
                    }
                    item {
                        EmailContactsSection(onToast = onToast)
                    }
                }
            }
        }

        if (selectedTab == 0) {
            FloatingActionButton(
                onClick = { showNewPostDialog = true },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(18.dp)
                    .testTag("add_community_post_fab")
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Post question or study note")
            }
        }
    }

    if (showNewPostDialog) {
        var name by remember { mutableStateOf("") }
        var title by remember { mutableStateOf("") }
        var message by remember { mutableStateOf("") }
        var subj by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "crop_science") }
        AlertDialog(
            onDismissRequest = { showNewPostDialog = false },
            title = { Text("Add Study Note / Question") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Your Name (optional)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Topic Title") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = message, onValueChange = { message = it }, label = { Text("Question or Study Tip") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (title.isNotBlank() && message.isNotBlank()) {
                        onAddPost(name, subj, title, message)
                        showNewPostDialog = false
                    }
                }) { Text("Post") }
            },
            dismissButton = {
                TextButton(onClick = { showNewPostDialog = false }) { Text("Cancel") }
            }
        )
    }

    activeReplyPost?.let { post ->
        val replies by observeReplies(post.id).collectAsStateWithLifecycle(initialValue = emptyList())
        var replyText by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { activeReplyPost = null },
            title = { Text(post.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(post.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    replies.forEach { reply ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(reply.authorName, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                Text(reply.message, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    OutlinedTextField(
                        value = replyText,
                        onValueChange = { replyText = it },
                        label = { Text("Write a reply / note") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (replyText.isNotBlank()) {
                        onAddReply(post.id, "Future Agriculturist", replyText)
                        replyText = ""
                    }
                }) { Text("Send") }
            },
            dismissButton = {
                TextButton(onClick = { activeReplyPost = null }) { Text("Close") }
            }
        )
    }
}

@Composable
fun AuthorBioScreen(
    prefs: UserPreferences = UserPreferences(),
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onToast: (String) -> Unit,
    onAddCustomNote: (String, String) -> Unit = { _, _ -> },
    onAddCustomFlashcard: (String, String, String) -> Unit = { _, _, _ -> },
    onUpdateCustomNames: (String, String, String, String, String, String, String, String, String) -> Unit = { _, _, _, _, _, _, _, _, _ -> },
    onResetCustomNames: () -> Unit = {},
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var showNoteDialog by remember { mutableStateOf(false) }
    var showCardDialog by remember { mutableStateOf(false) }
    var showRenamerDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("author_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text("Creator & Mission", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            // === AUTHOR CREATOR STUDIO (MFRC CONTENT MANAGER) ===
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = extra.goldContainer,
                    border = BorderStroke(1.5.dp, extra.gold),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Filled.School, contentDescription = null, tint = extra.onGoldContainer)
                                Column {
                                    Text(
                                        text = "Author Creator Studio (MFRC Studio)",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = extra.onGoldContainer
                                    )
                                    Text(
                                        text = "Add review notes, questions, custom flashcards & rename app features",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.onGoldContainer.copy(alpha = 0.85f)
                                    )
                                }
                            }
                            PillTag("ADMIN / MFRC", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { showNoteDialog = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("author_add_note"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Add Note / Post", style = MaterialTheme.typography.labelMedium)
                            }

                            Button(
                                onClick = { showCardDialog = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("author_add_card"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary,
                                    contentColor = MaterialTheme.colorScheme.onSecondary
                                )
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Add Flashcard", style = MaterialTheme.typography.labelMedium)
                            }
                        }

                        Button(
                            onClick = { showRenamerDialog = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("author_rename_app_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.tertiary,
                                contentColor = MaterialTheme.colorScheme.onTertiary
                            )
                        ) {
                            Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Freely Rename App & All Features", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                        }
                    }
                }
            }

            // Author Portrait Hero
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .background(Brush.linearGradient(listOf(extra.heroGradientStart, extra.heroGradientEnd)))
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.author_mfrc),
                            contentDescription = stringResource(R.string.content_desc_author_photo),
                            contentScale = ContentScale.Crop,
                            alignment = Alignment.TopCenter,
                            modifier = Modifier
                                .size(190.dp)
                                .clip(RoundedCornerShape(26.dp))
                                .background(MaterialTheme.colorScheme.surface)
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Mark Francis Rogero Cosme",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.Filled.Verified, contentDescription = "Registered Agriculturist", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        }
                        Text(
                            text = "Creator of Agri Lens Review By MFRC",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(10.dp))
                        PillTag("Registered Agriculturist", extra.goldContainer, extra.onGoldContainer)
                        Spacer(Modifier.height(12.dp))
                        ReadAloudPill(
                            isSpeaking = isSpeaking,
                            label = "Read Biography Aloud",
                            onClick = {
                                if (isSpeaking) onStopReading()
                                else onReadText("Author Biography. ${CurriculumData.AUTHOR_BIO}", "Author Biography")
                            }
                        )
                    }
                }
            }

            // Full Biography
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(8.dp))
                            Text("Biography", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = CurriculumData.AUTHOR_BIO,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Contact Emails (all 3 requested by Mark Francis!)
            item {
                EmailContactsSection(onToast = onToast)
            }

            // App Logo & Full Description
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.agri_lens_logo),
                                contentDescription = stringResource(R.string.content_desc_app_logo),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(62.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("Agri Lens Review By MFRC", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                                Text("Free • Offline-Ready • Inclusive Education", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = CurriculumData.APP_DESCRIPTION,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Privacy & Offline Data Summary (Google Play transparency)
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Privacy & Offline Data Safety",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "All review notes, bookmarks, custom flashcards, quiz scores, offline PDFs, and accessibility preferences stay stored locally on your device. No account, no ads, and no personal data is collected or sold. Optional Microphone (voice commands) and Notification (daily study reminder) permissions are requested only when you activate them. Uninstall or clear app storage anytime to erase local data.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Version 1.0 • com.aistudio.agrilensreview.mfrcxa",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }

    if (showNoteDialog) {
        var noteTitle by remember { mutableStateOf("") }
        var noteMsg by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showNoteDialog = false },
            title = { Text("Author: Add Review Note or Topic") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Publishes to the offline study board as Mark Francis R. Cosme, RAgr.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    OutlinedTextField(value = noteTitle, onValueChange = { noteTitle = it }, label = { Text("Topic Title") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = noteMsg, onValueChange = { noteMsg = it }, label = { Text("Full Review Information / Explanation") }, minLines = 4, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (noteTitle.isNotBlank() && noteMsg.isNotBlank()) {
                        onAddCustomNote(noteTitle, noteMsg)
                        showNoteDialog = false
                    }
                }) { Text("Publish Note") }
            },
            dismissButton = {
                TextButton(onClick = { showNoteDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showCardDialog) {
        var cardFront by remember { mutableStateOf("") }
        var cardBack by remember { mutableStateOf("") }
        var cardCat by remember { mutableStateOf("Crop Science") }
        AlertDialog(
            onDismissRequest = { showCardDialog = false },
            title = { Text("Author: Add Custom Flashcard") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = cardCat, onValueChange = { cardCat = it }, label = { Text("Subject / Category") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = cardFront, onValueChange = { cardFront = it }, label = { Text("Front (Term / Question)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = cardBack, onValueChange = { cardBack = it }, label = { Text("Back (Answer / Explanation)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (cardFront.isNotBlank() && cardBack.isNotBlank()) {
                        onAddCustomFlashcard(cardFront, cardBack, cardCat)
                        showCardDialog = false
                    }
                }) { Text("Save Flashcard") }
            },
            dismissButton = {
                TextButton(onClick = { showCardDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showRenamerDialog) {
        RenameAppAndFeaturesDialog(
            currentPrefs = prefs,
            onSave = onUpdateCustomNames,
            onReset = onResetCustomNames,
            onDismiss = { showRenamerDialog = false }
        )
    }
}

@Composable
fun ProgressAndBadgesScreen(
    uiState: AgriUiState,
    onOpenSubject: (String) -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val lang = uiState.prefs.language
    val unlockedCount = uiState.badges.count { it.unlocked }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text("Score Tracker & Badges", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
                }
            }

            item {
                SectionHeader("Subject Performance", "Focus extra time on subjects below 75%")
            }

            items(uiState.subjectSummaries, key = { it.subject.id }) { summary ->
                val accent = extra.subjectColors[summary.subject.id] ?: MaterialTheme.colorScheme.primary
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenSubject(summary.subject.id) }
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(summary.subject.title(lang), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                            Text(
                                text = "Best: ${summary.bestScorePercent}%",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (summary.bestScorePercent >= 75) extra.success else accent
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${summary.completedLessons}/${summary.totalLessons} lessons • ${summary.totalAttempts} quizzes taken • Avg: ${summary.averageScorePercent}%",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { summary.bestScorePercent / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = if (summary.bestScorePercent >= 75) extra.success else accent,
                            strokeCap = StrokeCap.Round
                        )
                    }
                }
            }

            item {
                SectionHeader(
                    title = "Achievement Badges ($unlockedCount / ${uiState.badges.size})",
                    subtitle = "Unlock milestones as you study and practice"
                )
            }

            items(uiState.badges, key = { it.id }) { badge ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (badge.unlocked) extra.goldContainer else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(if (badge.unlocked) 2.dp else extra.cardBorderWidth, if (badge.unlocked) extra.gold else extra.cardBorderColor),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(if (badge.unlocked) extra.gold else MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = subjectIcon(badge.iconKey),
                                contentDescription = null,
                                tint = if (badge.unlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (lang == AppLanguage.FILIPINO) badge.titleFil else badge.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (badge.unlocked) extra.onGoldContainer else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = badge.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (badge.unlocked) extra.onGoldContainer.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        PillTag(
                            text = if (badge.unlocked) "Unlocked" else "Locked",
                            containerColor = if (badge.unlocked) extra.successContainer else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (badge.unlocked) extra.onSuccessContainer else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
