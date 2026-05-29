package com.trismart.app.ui.screens.friends

import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

data class FriendSuggestion(
    val id: String,
    val name: String,
    val username: String,
    val mutualFriends: Int,
    val initials: String
)

data class FriendItem(val id: String, val name: String, val username: String, val initials: String, val isOnline: Boolean)

val sampleSuggestions = mutableListOf(
    FriendSuggestion("1", "Carlo Villanueva", "@carlo_v", 5, "CV"),
    FriendSuggestion("2", "Jasmine Reyes", "@jasmine_r", 3, "JR"),
    FriendSuggestion("3", "Mark Dela Rosa", "@mark_dr", 8, "MD"),
    FriendSuggestion("4", "Lovely Santos", "@lovely_s", 2, "LS"),
)

val myFriends = mutableListOf(
    FriendItem("f1", "Juan dela Cruz", "@juandc", "JD", true),
    FriendItem("f2", "Maria Santos", "@maria_s", "MS", false),
    FriendItem("f3", "Pedro Reyes", "@pedror", "PR", true),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendsScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }
    val suggestions = remember { sampleSuggestions.toMutableStateList() }
    val friends = remember { myFriends.toMutableStateList() }
    val requests = remember { mutableStateListOf(
        FriendSuggestion("req1", "Jessa Bautista", "@jessa_b", 4, "JB"),
        FriendSuggestion("req2", "Ryan Cruz", "@ryan_c", 2, "RC"),
    ) }

    if (showAddDialog) {
        AddFriendByContactDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, uname ->
                friends.add(FriendItem(
                    id = System.currentTimeMillis().toString(),
                    name = name, username = uname,
                    initials = name.take(2).uppercase(), isOnline = false
                ))
                showAddDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Friends", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(Icons.Default.PersonAdd, "Add Friend")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.PersonAdd, "Add Friend", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 },
                    text = { Text("Friends (${friends.size})") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 },
                    text = { Text("Requests (${requests.size})") })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 },
                    text = { Text("Discover") })
            }

            when (selectedTab) {
                0 -> {
                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            OutlinedTextField(
                                value = searchQuery, onValueChange = { searchQuery = it },
                                placeholder = { Text("Search friends...") },
                                leadingIcon = { Icon(Icons.Default.Search, null) },
                                singleLine = true, shape = RoundedCornerShape(24.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        val filtered = friends.filter {
                            it.name.contains(searchQuery, ignoreCase = true) ||
                            it.username.contains(searchQuery, ignoreCase = true)
                        }
                        items(filtered) { friend ->
                            FriendCard(friend = friend, onRemove = { friends.remove(friend) })
                        }
                    }
                }
                1 -> {
                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (requests.isEmpty()) {
                            item {
                                Box(modifier = Modifier.fillMaxWidth().padding(32.dp),
                                    contentAlignment = Alignment.Center) {
                                    Text("No pending friend requests",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                        items(requests) { req ->
                            FriendRequestCard(
                                name = req.name, username = req.username,
                                initials = req.initials, mutualFriends = req.mutualFriends,
                                onAccept = {
                                    friends.add(FriendItem(req.id, req.name, req.username, req.initials, false))
                                    requests.remove(req)
                                },
                                onDecline = { requests.remove(req) }
                            )
                        }
                    }
                }
                2 -> {
                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
                            OutlinedTextField(
                                value = searchQuery, onValueChange = { searchQuery = it },
                                placeholder = { Text("Search by name or username...") },
                                leadingIcon = { Icon(Icons.Default.Search, null) },
                                singleLine = true, shape = RoundedCornerShape(24.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        items(suggestions.filter {
                            it.name.contains(searchQuery, ignoreCase = true) ||
                            it.username.contains(searchQuery, ignoreCase = true)
                        }) { suggestion ->
                            SuggestionCard(suggestion, onAdd = {
                                friends.add(FriendItem(suggestion.id, suggestion.name, suggestion.username, suggestion.initials, false))
                                suggestions.remove(suggestion)
                            })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FriendCard(friend: FriendItem, onRemove: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(48.dp)) {
                Box(modifier = Modifier.size(48.dp).clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center) {
                    Text(friend.initials, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
                if (friend.isOnline) {
                    Box(modifier = Modifier.size(12.dp).clip(CircleShape)
                        .background(androidx.compose.ui.graphics.Color(0xFF4CAF50))
                        .align(Alignment.BottomEnd))
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(friend.name, fontWeight = FontWeight.SemiBold)
                Text(friend.username, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(if (friend.isOnline) "Online" else "Offline",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (friend.isOnline) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = onRemove) {
                Icon(Icons.Default.PersonRemove, "Remove friend",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun FriendRequestCard(name: String, username: String, initials: String, mutualFriends: Int,
                       onAccept: () -> Unit, onDecline: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(52.dp).clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center) {
                Text(initials, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.SemiBold)
                Text(username, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("$mutualFriends mutual friends", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary)
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                FilledIconButton(onClick = onAccept, modifier = Modifier.size(36.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = MaterialTheme.colorScheme.primary)) {
                    Icon(Icons.Default.Check, "Accept", modifier = Modifier.size(18.dp))
                }
                FilledIconButton(onClick = onDecline, modifier = Modifier.size(36.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Icon(Icons.Default.Close, "Decline", modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun SuggestionCard(suggestion: FriendSuggestion, onAdd: () -> Unit) {
    var requested by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(52.dp).clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center) {
                Text(suggestion.initials, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(suggestion.name, fontWeight = FontWeight.SemiBold)
                Text(suggestion.username, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("${suggestion.mutualFriends} mutual friends", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary)
            }
            if (requested) {
                OutlinedButton(onClick = { requested = false }, shape = RoundedCornerShape(8.dp)) {
                    Icon(Icons.Default.Check, null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Requested")
                }
            } else {
                Button(onClick = { requested = true; onAdd() }, shape = RoundedCornerShape(8.dp)) {
                    Icon(Icons.Default.PersonAdd, null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add")
                }
            }
        }
    }
}

@Composable
fun AddFriendByContactDialog(onDismiss: () -> Unit, onAdd: (String, String) -> Unit) {
    var searchText by remember { mutableStateOf("") }
    var searchType by remember { mutableStateOf("number") }
    var searchResult by remember { mutableStateOf<Pair<String, String>?>(null) }
    var added by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Add Friend", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                Row {
                    FilterChip(selected = searchType == "number", onClick = {
                        searchType = "number"; searchResult = null; added = false; errorMsg = ""
                    }, label = { Text("By Number") }, modifier = Modifier.padding(end = 8.dp))
                    FilterChip(selected = searchType == "username", onClick = {
                        searchType = "username"; searchResult = null; added = false; errorMsg = ""
                    }, label = { Text("By Username") })
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = searchText, onValueChange = { searchText = it; searchResult = null; added = false; errorMsg = "" },
                    placeholder = { Text(if (searchType == "number") "09XX XXX XXXX" else "@username") },
                    leadingIcon = { Icon(if (searchType == "number") Icons.Default.Phone else Icons.Default.AlternateEmail, null) },
                    singleLine = true, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()
                )

                if (errorMsg.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(errorMsg, color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall)
                }

                if (searchResult != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        shape = RoundedCornerShape(12.dp)) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(40.dp).clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center) {
                                Text(searchResult!!.first.take(2).uppercase(),
                                    color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(searchResult!!.first, fontWeight = FontWeight.SemiBold)
                                Text(searchResult!!.second, style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            if (!added) {
                                Button(onClick = {
                                    added = true
                                    onAdd(searchResult!!.first, searchResult!!.second)
                                }) { Text("Add") }
                            } else {
                                Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Close") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        if (searchText.isBlank()) {
                            errorMsg = "Please enter a ${if (searchType == "number") "phone number" else "username"}"
                        } else if (searchType == "number" && !searchText.startsWith("09")) {
                            errorMsg = "Enter a valid PH number starting with 09"
                        } else {
                            // Simulate finding a user
                            val fakeName = if (searchType == "number") "Juan dela Cruz" else "Maria Santos"
                            val fakeUser = if (searchType == "number") searchText else "@${searchText.removePrefix("@")}"
                            searchResult = Pair(fakeName, fakeUser)
                            errorMsg = ""
                        }
                    }) { Text("Search") }
                }
            }
        }
    }
}
