package com.trismart.app.profile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onLogout: (() -> Unit)? = null) {
    var activeSection by remember { mutableStateOf<String?>(null) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showEditProfile by remember { mutableStateOf(false) }

    var displayName by remember { mutableStateOf("Tristan Jude") }
    var username by remember { mutableStateOf("@tristanjude") }
    var location by remember { mutableStateOf("Batangas City, Batangas") }
    var bio by remember { mutableStateOf("Living in Batangas. Trismart user since 2024.") }

    if (activeSection != null) {
        ProfileSectionScreen(
            section = activeSection!!,
            onBack = { activeSection = null }
        )
        return
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            icon = { Icon(Icons.Default.Logout, null, tint = MaterialTheme.colorScheme.error) },
            title = { Text("Log Out") },
            text = { Text("Are you sure you want to log out of Trismart?") },
            confirmButton = {
                Button(
                    onClick = { showLogoutDialog = false; onLogout?.invoke() },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) { Text("Log Out") }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showEditProfile) {
        EditProfileDialog(
            name = displayName, username = username, location = location, bio = bio,
            onDismiss = { showEditProfile = false },
            onSave = { n, u, l, b ->
                displayName = n; username = u; location = l; bio = b
                showEditProfile = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { activeSection = "Privacy & Security" }) {
                        Icon(Icons.Default.Settings, "Settings", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primary)
                    .padding(bottom = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 20.dp)) {
                    Box(modifier = Modifier.size(88.dp).clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center) {
                        Text(displayName.take(2).uppercase(), style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(displayName, style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                    Text(username, style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f))
                    Text(location, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f))
                    if (bio.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(bio, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.75f),
                            modifier = Modifier.padding(horizontal = 24.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly) {
                StatItem("124", "Friends")
                VerticalDivider(modifier = Modifier.height(40.dp))
                StatItem("38", "Posts")
                VerticalDivider(modifier = Modifier.height(40.dp))
                StatItem("12", "Data Donated")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { showEditProfile = true },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Edit Profile")
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()

            val menuItems = listOf(
                Triple(Icons.Default.PhoneAndroid, "My Telecom Plans", "Manage your active plans"),
                Triple(Icons.Default.Payment, "Mobile Payments", "GCash, Maya & load payments"),
                Triple(Icons.Default.Store, "Business Tools", "Listing & sales tracker"),
                Triple(Icons.Default.Wifi, "Data Donation", "Share unused data with neighbors"),
                Triple(Icons.Default.CardMembership, "Subsidy Checker", "Check eligibility for free plans"),
                Triple(Icons.Default.Security, "Privacy & Security", "Manage your account security"),
                Triple(Icons.Default.Help, "Help & Support", "FAQs and contact support"),
                Triple(Icons.Default.Logout, "Log Out", "Sign out of Trismart"),
            )

            menuItems.forEach { (icon, title, subtitle) ->
                ProfileMenuItem(
                    icon = icon,
                    title = title,
                    subtitle = subtitle,
                    isDestructive = title == "Log Out",
                    onClick = {
                        if (title == "Log Out") showLogoutDialog = true
                        else activeSection = title
                    }
                )
                HorizontalDivider(modifier = Modifier.padding(start = 56.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun EditProfileDialog(
    name: String, username: String, location: String, bio: String,
    onDismiss: () -> Unit, onSave: (String, String, String, String) -> Unit
) {
    var n by remember { mutableStateOf(name) }
    var u by remember { mutableStateOf(username) }
    var l by remember { mutableStateOf(location) }
    var b by remember { mutableStateOf(bio) }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Edit Profile", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = n, onValueChange = { n = it }, label = { Text("Display Name") },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), singleLine = true)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = u, onValueChange = { u = it }, label = { Text("Username") },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), singleLine = true)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = l, onValueChange = { l = it }, label = { Text("Location") },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), singleLine = true)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = b, onValueChange = { b = it }, label = { Text("Bio") },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), minLines = 2, maxLines = 4)
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancel") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = { onSave(n, u, l, b) }) { Text("Save") }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSectionScreen(section: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                title = { Text(section, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState())) {
            when (section) {
                "My Telecom Plans" -> TelecomPlansContent()
                "Mobile Payments" -> MobilePaymentsContent()
                "Business Tools" -> BusinessToolsContent()
                "Data Donation" -> DataDonationContent()
                "Subsidy Checker" -> SubsidyCheckerContent()
                "Privacy & Security" -> PrivacySecurityContent()
                "Help & Support" -> HelpSupportContent()
            }
        }
    }
}

@Composable
fun TelecomPlansContent() {
    Text("Active Plans", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(12.dp))
    listOf(
        Triple("GOUNLI99", "Expires Jun 15, 2026", "Unlimited calls + 8GB data"),
        Triple("GoSURF50", "Expires Jun 3, 2026", "5GB data + free FB"),
    ).forEach { (name, expiry, desc) ->
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(12.dp)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.PhoneAndroid, null, tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(name, fontWeight = FontWeight.Bold)
                    Text(desc, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(expiry, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary)
                }
                OutlinedButton(onClick = {}, shape = RoundedCornerShape(8.dp)) { Text("Renew") }
            }
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
    Button(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Icon(Icons.Default.Add, null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text("Buy New Plan")
    }
}

@Composable
fun MobilePaymentsContent() {
    Text("Linked Wallets", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(12.dp))
    listOf(
        Triple("GCash", "09XX XXX 1234", "₱1,250.00"),
        Triple("Maya", "09XX XXX 5678", "₱430.50"),
    ).forEach { (wallet, num, bal) ->
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(12.dp)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccountBalanceWallet, null, tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(wallet, fontWeight = FontWeight.Bold)
                    Text(num, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Balance: $bal", style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                }
                OutlinedButton(onClick = {}, shape = RoundedCornerShape(8.dp)) { Text("Manage") }
            }
        }
    }
    Spacer(modifier = Modifier.height(12.dp))
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Send Load", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            var phone by remember { mutableStateOf("") }
            var amount by remember { mutableStateOf("") }
            OutlinedTextField(value = phone, onValueChange = { phone = it },
                label = { Text("Recipient Number") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp))
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = amount, onValueChange = { amount = it },
                label = { Text("Amount (₱)") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp)) {
                Text("Send Load")
            }
        }
    }
}

@Composable
fun BusinessToolsContent() {
    Text("My Business", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    Text("Manage your listings and track sales.", style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(modifier = Modifier.height(12.dp))
    listOf(
        Triple(Icons.Default.Store, "My Listings", "3 active listings"),
        Triple(Icons.Default.BarChart, "Sales Tracker", "₱12,500 this month"),
        Triple(Icons.Default.People, "Customers", "47 repeat buyers"),
        Triple(Icons.Default.LocalShipping, "Orders", "5 pending orders"),
    ).forEach { (icon, title, subtitle) ->
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.SemiBold)
                    Text(subtitle, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Icon(Icons.Default.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
    Spacer(modifier = Modifier.height(12.dp))
    Button(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Icon(Icons.Default.Add, null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text("Add New Listing")
    }
}

@Composable
fun DataDonationContent() {
    var donationEnabled by remember { mutableStateOf(true) }
    var donationAmount by remember { mutableStateOf(0.5f) }

    Text("Data Donation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    Text("Share your unused data with neighbors who need connectivity.",
        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(modifier = Modifier.height(16.dp))

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Enable Data Donation", fontWeight = FontWeight.Bold)
                    Text("Share up to ${(donationAmount * 1000).toInt()}MB per month",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = donationEnabled, onCheckedChange = { donationEnabled = it })
            }
            if (donationEnabled) {
                Spacer(modifier = Modifier.height(12.dp))
                Text("Monthly donation: ${(donationAmount * 1000).toInt()}MB",
                    style = MaterialTheme.typography.bodySmall)
                Slider(value = donationAmount, onValueChange = { donationAmount = it },
                    valueRange = 0.1f..2f, modifier = Modifier.fillMaxWidth())
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Your Impact", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("12 GB", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary)
                    Text("Total Donated", style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("7", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary)
                    Text("Neighbors Helped", style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun SubsidyCheckerContent() {
    var checked by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<String?>(null) }

    Text("Subsidy Checker", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    Text("Check if you qualify for government internet subsidy programs.",
        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(modifier = Modifier.height(16.dp))

    if (!checked) {
        listOf(
            "DICT Free Internet Subsidy" to "For households earning below ₱10,000/month",
            "PhilSys Digital Access" to "For registered PhilSys cardholders",
            "4Ps Internet Benefit" to "For active 4Ps beneficiaries",
        ).forEach { (program, desc) ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(12.dp)) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CardGiftcard, null, tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(program, fontWeight = FontWeight.SemiBold)
                        Text(desc, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { checked = true; result = "ELIGIBLE" },
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
        ) { Text("Check My Eligibility") }
    } else {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.CheckCircle, null, tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text("You May Be Eligible!", fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Based on your profile, you may qualify for DICT Free Internet Subsidy. Visit your nearest barangay hall with a valid ID to apply.",
                    style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Text("Apply Now")
                }
                TextButton(onClick = { checked = false }) { Text("Check Again") }
            }
        }
    }
}

@Composable
fun PrivacySecurityContent() {
    var twoFactor by remember { mutableStateOf(false) }
    var profileVisible by remember { mutableStateOf(true) }
    var locationSharing by remember { mutableStateOf(false) }
    var showPassDialog by remember { mutableStateOf(false) }

    if (showPassDialog) {
        var oldPass by remember { mutableStateOf("") }
        var newPass by remember { mutableStateOf("") }
        Dialog(onDismissRequest = { showPassDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Change PIN", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(value = oldPass, onValueChange = { oldPass = it },
                        label = { Text("Current PIN") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = newPass, onValueChange = { newPass = it },
                        label = { Text("New PIN") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                        TextButton(onClick = { showPassDialog = false }) { Text("Cancel") }
                        Button(onClick = { showPassDialog = false }) { Text("Save") }
                    }
                }
            }
        }
    }

    Text("Privacy & Security", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(12.dp))

    listOf(
        Triple("Two-Factor Authentication", "Extra security for your account", twoFactor) to { v: Boolean -> twoFactor = v },
        Triple("Public Profile", "Anyone can find you by number", profileVisible) to { v: Boolean -> profileVisible = v },
        Triple("Location Sharing", "Share location with friends", locationSharing) to { v: Boolean -> locationSharing = v },
    ).forEach { (item, setter) ->
        val (title, subtitle, state) = item
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.SemiBold)
                    Text(subtitle, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = state, onCheckedChange = setter)
            }
        }
    }

    Spacer(modifier = Modifier.height(8.dp))
    OutlinedButton(onClick = { showPassDialog = true }, modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)) {
        Icon(Icons.Default.Lock, null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text("Change PIN")
    }
    Spacer(modifier = Modifier.height(8.dp))
    OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)) {
        Icon(Icons.Default.DeleteForever, null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text("Delete Account")
    }
}

@Composable
fun HelpSupportContent() {
    var expandedFaq by remember { mutableStateOf<Int?>(null) }

    Text("Help & Support", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))

    val faqs = listOf(
        "How do I add friends?" to "Go to the Friends tab, then search by phone number or username. Tap 'Add' to send a friend request.",
        "How do I apply for subsidy?" to "Go to Profile > Subsidy Checker. Check your eligibility and visit your barangay hall with a valid ID.",
        "How does Data Donation work?" to "Enable Data Donation in your profile to share unused monthly data with neighbors who need connectivity.",
        "How do I report a lost item?" to "Go to Community tab, tap the + button, select 'Lost & Found', and post details about the item.",
        "How do I contact support?" to "Email us at support@trismart.ph or call our hotline at 1-800-TRISMART."
    )

    Text("Frequently Asked Questions", style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))

    faqs.forEachIndexed { index, (question, answer) ->
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp),
            onClick = { expandedFaq = if (expandedFaq == index) null else index }) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(question, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    Icon(
                        if (expandedFaq == index) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        null, tint = MaterialTheme.colorScheme.primary
                    )
                }
                if (expandedFaq == index) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(answer, style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Text("Contact Us", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    listOf(
        Triple(Icons.Default.Email, "Email Support", "support@trismart.ph"),
        Triple(Icons.Default.Phone, "Hotline", "1-800-TRISMART"),
        Triple(Icons.Default.Chat, "Live Chat", "Available 8am-8pm"),
    ).forEach { (icon, label, value) ->
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(label, fontWeight = FontWeight.SemiBold)
                    Text(value, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String, subtitle: String,
                    isDestructive: Boolean = false, onClick: () -> Unit) {
    Surface(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = icon, contentDescription = null,
                tint = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge,
                    color = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground)
                Text(subtitle, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
