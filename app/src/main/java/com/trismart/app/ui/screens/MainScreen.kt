package com.trismart.app.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.trismart.app.community.ui.CommunityScreen
import com.trismart.app.messaging.ui.ChatsScreen
import com.trismart.app.notifications.ui.NotificationsScreen
import com.trismart.app.profile.ui.ProfileScreen
import com.trismart.app.ui.screens.friends.FriendsScreen

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Chats : BottomNavItem("chats", "Chats", Icons.Filled.Chat, Icons.Outlined.Chat)
    object Friends : BottomNavItem("friends", "Friends", Icons.Filled.People, Icons.Outlined.People)
    object Community : BottomNavItem("community", "Community", Icons.Filled.Groups, Icons.Outlined.Groups)
    object Notifications : BottomNavItem("notifications", "Alerts", Icons.Filled.Notifications, Icons.Outlined.Notifications)
    object Profile : BottomNavItem("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person)
}

val bottomNavItems = listOf(
    BottomNavItem.Chats,
    BottomNavItem.Friends,
    BottomNavItem.Community,
    BottomNavItem.Notifications,
    BottomNavItem.Profile
)

@Composable
fun MainScreen(navController: NavController, onLogout: () -> Unit = {}) {
    val bottomNavController = rememberNavController()
    val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == item.route) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.title
                            )
                        },
                        label = { Text(item.title, style = MaterialTheme.typography.labelMedium) },
                        selected = currentRoute == item.route,
                        onClick = {
                            bottomNavController.navigate(item.route) {
                                popUpTo(bottomNavController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = bottomNavController,
            startDestination = BottomNavItem.Chats.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(BottomNavItem.Chats.route) {
                ChatsScreen(onOpenChat = { userId ->
                    // Navigation handled inside ChatsScreen now
                })
            }
            composable(BottomNavItem.Friends.route) {
                FriendsScreen()
            }
            composable(BottomNavItem.Community.route) {
                CommunityScreen()
            }
            composable(BottomNavItem.Notifications.route) {
                NotificationsScreen()
            }
            composable(BottomNavItem.Profile.route) {
                ProfileScreen(onLogout = onLogout)
            }
        }
    }
}
