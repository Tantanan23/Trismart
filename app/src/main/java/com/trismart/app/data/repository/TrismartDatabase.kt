package com.trismart.app.data.repository

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.trismart.app.data.models.*

@Database(
    entities = [
        User::class,
        Message::class,
        Chat::class,
        FriendRequest::class,
        CommunityPost::class,
        AppNotification::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TrismartDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun messageDao(): MessageDao
    abstract fun chatDao(): ChatDao
    abstract fun communityDao(): CommunityDao
    abstract fun notificationDao(): NotificationDao
}
