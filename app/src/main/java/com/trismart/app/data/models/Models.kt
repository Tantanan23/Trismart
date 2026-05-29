package com.trismart.app.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.trismart.app.data.repository.Converters

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val phoneNumber: String,
    val displayName: String,
    val username: String,
    val avatarUrl: String? = null,
    val statusMessage: String = "",
    val isOnline: Boolean = false,
    val lastSeen: Long = System.currentTimeMillis(),
    val barangay: String = "",
    val municipality: String = ""
)

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey val id: String,
    val chatId: String,
    val senderId: String,
    val receiverId: String,
    val content: String,
    val messageType: MessageType = MessageType.TEXT,
    val mediaUrl: String? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val status: MessageStatus = MessageStatus.SENT,
    val reaction: String? = null
)

enum class MessageType {
    TEXT, IMAGE, FILE, VOICE, EMOJI
}

enum class MessageStatus {
    SENDING, SENT, DELIVERED, READ
}

// FIX: Added @TypeConverters at entity level to ensure Room KSP links the converter for List<String>
@Entity(tableName = "chats")
@TypeConverters(Converters::class)
data class Chat(
    @PrimaryKey val id: String,
    val participantIds: List<String>,
    val lastMessage: String = "",
    val lastMessageTime: Long = 0L,
    val unreadCount: Int = 0,
    val isGroup: Boolean = false,
    val groupName: String? = null,
    val groupAvatarUrl: String? = null
)

@Entity(tableName = "friend_requests")
data class FriendRequest(
    @PrimaryKey val id: String,
    val fromUserId: String,
    val toUserId: String,
    val status: FriendRequestStatus = FriendRequestStatus.PENDING,
    val timestamp: Long = System.currentTimeMillis()
)

enum class FriendRequestStatus {
    PENDING, ACCEPTED, DECLINED
}

@Entity(tableName = "community_posts")
data class CommunityPost(
    @PrimaryKey val id: String,
    val authorId: String,
    val authorName: String,
    val barangay: String,
    val content: String,
    val imageUrl: String? = null,
    val postType: PostType = PostType.GENERAL,
    val timestamp: Long = System.currentTimeMillis(),
    val likesCount: Int = 0,
    val commentsCount: Int = 0
)

enum class PostType {
    GENERAL, ANNOUNCEMENT, ALERT, SUBSIDY, LOST_FOUND
}

@Entity(tableName = "notifications")
data class AppNotification(
    @PrimaryKey val id: String,
    val userId: String,
    val title: String,
    val body: String,
    val type: NotificationType,
    val referenceId: String? = null,
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

enum class NotificationType {
    MESSAGE, FRIEND_REQUEST, COMMUNITY_POST, SYSTEM, SUBSIDY_ALERT
}
