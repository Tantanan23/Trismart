package com.trismart.app.notifications.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.trismart.app.data.models.NotificationType

data class NotificationUi(
    val id: String,
    val title: String,
    val body: String,
    val type: NotificationType,
    val time: String,
    var isRead: Boolean = false,
    val detail: String = ""
)

val sampleNotifications = mutableListOf(
    NotificationUi("1", "New message", "Juan dela Cruz sent you a message",
        NotificationType.MESSAGE, "2m", false,
        "Kumusta ka na? Kita tayo mamaya ha!"),
    NotificationUi("2", "Friend Request", "Jasmine Reyes wants to add you as a friend",
        NotificationType.FRIEND_REQUEST, "10m", false,
        "Jasmine Reyes (@jasmine_r) sent you a friend request. You have 3 mutual friends."),
    NotificationUi("3", "Subsidy Alert", "You may qualify for free internet from DICT!",
        NotificationType.SUBSIDY_ALERT, "1h", false,
        "Based on your profile, you may be eligible for the DICT Free Internet Subsidy Program. Visit your barangay hall to apply. Slots are limited!"),
    NotificationUi("4", "Community Post", "New announcement in Batangas City",
        NotificationType.COMMUNITY_POST, "3h", true,
        "Brgy. Kapitan Jose announced: Libreng WiFi na available sa barangay hall! Pumunta na kayo mula 8am-5pm."),
    NotificationUi("5", "System", "Your profile is 80% complete. Add a photo!",
        NotificationType.SYSTEM, "1d", true,
        "Complete your profile to get the most out of Trismart. Add a profile photo and bio to help friends recognize you."),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen() {
    val notifs = remember { sampleNotifications.toMutableStateList() }
    var selectedNotif by remember { mutableStateOf<NotificationUi?>(null) }

    if (selectedNotif != null) {
        NotificationDetailDialog(
            notif = selectedNotif!!,
            onDismiss = { selectedNotif = null }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications", fontWeight = FontWeight.Bold) },
                actions = {
                    TextButton(onClick = {
                        val indices = notifs.indices.toList()
                        indices.forEach { i ->
                            notifs[i] = notifs[i].copy(isRead = true)
                        }
                    }) {
                        Text("Mark all read", color = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(notifs, key = { it.id }) { notif ->
                NotificationItem(
                    notif = notif,
                    onClick = {
                        val idx = notifs.indexOfFirst { it.id == notif.id }
                        if (idx >= 0) notifs[idx] = notifs[idx].copy(isRead = true)
                        selectedNotif = notifs[idx]
                    }
                )
                HorizontalDivider(modifier = Modifier.padding(start = 72.dp))
            }
        }
    }
}

@Composable
fun NotificationDetailDialog(notif: NotificationUi, onDismiss: () -> Unit) {
    val icon: ImageVector = when (notif.type) {
        NotificationType.MESSAGE -> Icons.Default.Chat
        NotificationType.FRIEND_REQUEST -> Icons.Default.PersonAdd
        NotificationType.SUBSIDY_ALERT -> Icons.Default.CardGiftcard
        NotificationType.COMMUNITY_POST -> Icons.Default.Groups
        NotificationType.SYSTEM -> Icons.Default.Info
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(48.dp)) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Icon(icon, null, tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(notif.title, fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium)
                        Text(notif.time, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(notif.detail.ifBlank { notif.body },
                    style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))

                when (notif.type) {
                    NotificationType.FRIEND_REQUEST -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                                Text("Decline")
                            }
                            Button(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                                Text("Accept")
                            }
                        }
                    }
                    NotificationType.SUBSIDY_ALERT -> {
                        Button(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) {
                            Text("Check Eligibility")
                        }
                    }
                    else -> {
                        Button(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) {
                            Text("Dismiss")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationItem(notif: NotificationUi, onClick: () -> Unit) {
    val icon: ImageVector = when (notif.type) {
        NotificationType.MESSAGE -> Icons.Default.Chat
        NotificationType.FRIEND_REQUEST -> Icons.Default.PersonAdd
        NotificationType.SUBSIDY_ALERT -> Icons.Default.CardGiftcard
        NotificationType.COMMUNITY_POST -> Icons.Default.Groups
        NotificationType.SYSTEM -> Icons.Default.Info
    }
    val iconColor = when (notif.type) {
        NotificationType.MESSAGE -> MaterialTheme.colorScheme.primary
        NotificationType.FRIEND_REQUEST -> MaterialTheme.colorScheme.secondary
        NotificationType.SUBSIDY_ALERT -> MaterialTheme.colorScheme.secondary
        NotificationType.COMMUNITY_POST -> MaterialTheme.colorScheme.primary
        NotificationType.SYSTEM -> MaterialTheme.colorScheme.outline
    }

    Surface(
        color = if (!notif.isRead) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                else MaterialTheme.colorScheme.background,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = CircleShape, color = iconColor.copy(alpha = 0.15f),
                modifier = Modifier.size(44.dp)) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = notif.title, style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (!notif.isRead) FontWeight.Bold else FontWeight.Normal)
                Text(text = notif.body, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(notif.time, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (!notif.isRead) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(8.dp)) {}
                }
            }
        }
    }
}
