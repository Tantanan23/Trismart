package com.trismart.app.community.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.trismart.app.data.models.PostType

data class PostUi(
    val id: String,
    val authorName: String,
    val barangay: String,
    val content: String,
    val type: PostType,
    val time: String,
    var likes: Int,
    var comments: Int,
    val initials: String
)

data class CommentUi(val author: String, val text: String, val time: String)

val allPosts = mutableListOf(
    PostUi("1", "Brgy. Kapitan Jose", "Batangas City",
        "Libreng WiFi na available sa barangay hall! Pumunta na kayo mula 8am-5pm. Available ito sa lahat ng residente ng barangay.",
        PostType.ANNOUNCEMENT, "30m", 45, 12, "BK"),
    PostUi("2", "DICT Batangas", "Province-Wide",
        "Mga kababayan, mag-apply na para sa libreng internet subsidy. Bisitahin ang aming opisina o i-check sa Trismart app. Limitado lang ang slots kaya mag-apply na agad!",
        PostType.SUBSIDY, "2h", 120, 34, "DB"),
    PostUi("3", "Maria Santos", "Lipa City",
        "Nawala ang aming pusa na orange tabby. Kung may nakakita, pakiusap makipag-ugnayan sa akin. Naglalaro siya sa labas kahapon tapos biglang nawala. Salamat po!",
        PostType.LOST_FOUND, "4h", 18, 7, "MS"),
    PostUi("4", "Barangay Alert System", "Batangas City",
        "ALERTO: Mainit ang panahon ngayon. Inumin ang maraming tubig at iwasang lumabas ng matagal sa araw. Para sa mga matatanda at bata, manatili sa loob ng bahay.",
        PostType.ALERT, "6h", 89, 5, "BA"),
    PostUi("5", "Brgy. Mahabang Parang", "Nasugbu",
        "Abiso sa lahat ng residente: Bukas ang libreng medical mission sa barangay covered court. 8am-3pm lamang. Magdala ng valid ID.",
        PostType.ANNOUNCEMENT, "8h", 67, 23, "BM"),
    PostUi("6", "DSWD Batangas", "Province-Wide",
        "Paalala: Ang 4Ps beneficiaries, pumunta na sa inyong barangay para sa schedule ng pag-claim ng ayuda. Magdala ng book of account.",
        PostType.SUBSIDY, "1d", 203, 45, "DS"),
)

val sampleComments = mapOf(
    "1" to mutableListOf(
        CommentUi("Pedro Reyes", "Salamat sa info!", "25m"),
        CommentUi("Ana Lim", "Maganda ito para sa lahat.", "20m"),
    ),
    "2" to mutableListOf(
        CommentUi("Juan dela Cruz", "Kailangan ko ito!", "1h"),
        CommentUi("Maria Santos", "Paano mag-apply?", "30m"),
    ),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen() {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Announcements", "Alerts", "Subsidy", "Lost & Found")
    var showNewPostDialog by remember { mutableStateOf(false) }
    var selectedPost by remember { mutableStateOf<PostUi?>(null) }
    val posts = remember { allPosts.toMutableStateList() }

    if (selectedPost != null) {
        PostDetailScreen(
            post = selectedPost!!,
            onBack = { selectedPost = null },
            onLike = { post ->
                val idx = posts.indexOfFirst { it.id == post.id }
                if (idx >= 0) posts[idx] = posts[idx].copy(likes = posts[idx].likes + 1)
                selectedPost = posts.find { it.id == post.id }
            }
        )
        return
    }

    if (showNewPostDialog) {
        NewPostDialog(
            onDismiss = { showNewPostDialog = false },
            onPost = { content, type ->
                posts.add(0, PostUi(
                    id = System.currentTimeMillis().toString(),
                    authorName = "Tristan Jude",
                    barangay = "Batangas City",
                    content = content,
                    type = type,
                    time = "Just now",
                    likes = 0,
                    comments = 0,
                    initials = "TJ"
                ))
                showNewPostDialog = false
            }
        )
    }

    val filteredPosts = posts.filter { post ->
        when (selectedFilter) {
            "Announcements" -> post.type == PostType.ANNOUNCEMENT
            "Alerts" -> post.type == PostType.ALERT
            "Subsidy" -> post.type == PostType.SUBSIDY
            "Lost & Found" -> post.type == PostType.LOST_FOUND
            else -> true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Community", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showNewPostDialog = true },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, "New post", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            item {
                ScrollableTabRow(
                    selectedTabIndex = filters.indexOf(selectedFilter),
                    edgePadding = 16.dp
                ) {
                    filters.forEachIndexed { _, filter ->
                        Tab(
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter },
                            text = { Text(filter) }
                        )
                    }
                }
            }
            items(filteredPosts) { post ->
                CommunityPostCard(
                    post = post,
                    onClick = { selectedPost = post },
                    onLike = {
                        val idx = posts.indexOfFirst { it.id == post.id }
                        if (idx >= 0) posts[idx] = posts[idx].copy(likes = posts[idx].likes + 1)
                    }
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailScreen(post: PostUi, onBack: () -> Unit, onLike: (PostUi) -> Unit) {
    val comments = remember {
        (sampleComments[post.id] ?: mutableListOf()).toMutableStateList()
    }
    var commentText by remember { mutableStateOf("") }
    var liked by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                title = { Text("Post", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = commentText,
                    onValueChange = { commentText = it },
                    placeholder = { Text("Write a comment...") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    maxLines = 3
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (commentText.isNotBlank()) {
                            comments.add(CommentUi("Tristan Jude", commentText, "Just now"))
                            commentText = ""
                        }
                    }
                ) {
                    Icon(Icons.Default.Send, "Send", tint = MaterialTheme.colorScheme.primary)
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                CommunityPostCard(post = post, onClick = {}, onLike = { onLike(post) })
                Spacer(modifier = Modifier.height(8.dp))
                Text("Comments (${comments.size})", style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(comments) { comment ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp)) {
                    Row(modifier = Modifier.padding(12.dp)) {
                        Surface(shape = androidx.compose.foundation.shape.CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(36.dp)) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text(comment.author.take(2), fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(comment.author, fontWeight = FontWeight.SemiBold,
                                    style = MaterialTheme.typography.bodyMedium)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(comment.time, style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(comment.text, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NewPostDialog(onDismiss: () -> Unit, onPost: (String, PostType) -> Unit) {
    var content by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(PostType.GENERAL) }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("New Post", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))

                val row1 = listOf(PostType.GENERAL to "General", PostType.ANNOUNCEMENT to "Announcement", PostType.ALERT to "Alert")
                val row2 = listOf(PostType.SUBSIDY to "Subsidy", PostType.LOST_FOUND to "Lost & Found")

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        row1.forEach { (type, label) ->
                            FilterChip(
                                selected = selectedType == type,
                                onClick = { selectedType = type },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        row2.forEach { (type, label) ->
                            FilterChip(
                                selected = selectedType == type,
                                onClick = { selectedType = type },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    placeholder = { Text("What's on your mind?") },
                    minLines = 4,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancel") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { if (content.isNotBlank()) onPost(content, selectedType) },
                        enabled = content.isNotBlank()
                    ) { Text("Post") }
                }
            }
        }
    }
}

@Composable
fun CommunityPostCard(post: PostUi, onClick: () -> Unit, onLike: () -> Unit) {
    val typeColor = when (post.type) {
        PostType.ANNOUNCEMENT -> MaterialTheme.colorScheme.primary
        PostType.ALERT -> MaterialTheme.colorScheme.error
        PostType.SUBSIDY -> MaterialTheme.colorScheme.secondary
        PostType.LOST_FOUND -> MaterialTheme.colorScheme.secondary
        PostType.GENERAL -> MaterialTheme.colorScheme.outline
    }
    val typeLabel = when (post.type) {
        PostType.ANNOUNCEMENT -> "Announcement"
        PostType.ALERT -> "Alert"
        PostType.SUBSIDY -> "Subsidy"
        PostType.LOST_FOUND -> "Lost & Found"
        PostType.GENERAL -> "General"
    }
    var liked by remember { mutableStateOf(false) }
    var likeCount by remember { mutableIntStateOf(post.likes) }

    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(percent = 50),
                    color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.size(40.dp)) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Text(post.initials, fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(post.authorName, fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium)
                    Text("${post.barangay} • ${post.time}", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                AssistChip(
                    onClick = {},
                    label = { Text(typeLabel, style = MaterialTheme.typography.labelMedium) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = typeColor.copy(alpha = 0.12f), labelColor = typeColor),
                    border = AssistChipDefaults.assistChipBorder(
                        enabled = true, borderColor = typeColor.copy(alpha = 0.3f))
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(post.content, style = MaterialTheme.typography.bodyMedium, maxLines = 4,
                overflow = TextOverflow.Ellipsis)
            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                TextButton(
                    onClick = {
                        if (!liked) { liked = true; likeCount++; onLike() }
                        else { liked = false; likeCount-- }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(if (liked) Icons.Default.ThumbUp else Icons.Default.ThumbUp,
                        contentDescription = null, modifier = Modifier.size(18.dp),
                        tint = if (liked) MaterialTheme.colorScheme.primary else LocalContentColor.current)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("$likeCount Like", color = if (liked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
                }
                TextButton(onClick = onClick, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Comment, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${post.comments} Comment")
                }
                TextButton(onClick = {}, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Share")
                }
            }
        }
    }
}
