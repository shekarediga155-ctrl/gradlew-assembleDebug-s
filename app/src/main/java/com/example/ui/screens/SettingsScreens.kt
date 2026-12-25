package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.Strings
import com.example.model.AppLanguage
import com.example.model.PlanTier
import com.example.model.UserPreferences
import com.example.ui.components.LanguageSelectorRow
import com.example.ui.components.ScreenTopBar
import com.example.ui.theme.PremiumGold
import com.example.ui.theme.PremiumGoldContainer
import com.example.ui.theme.VerifiedGreen

@Composable
fun PrivacySettingsScreen(
    prefs: UserPreferences,
    onLanguageSelected: (AppLanguage) -> Unit,
    onToggleVoice: (Boolean) -> Unit,
    onToggleAutoSpeak: (Boolean) -> Unit,
    onToggleSaveHistory: (Boolean) -> Unit,
    onOpenPlans: () -> Unit,
    onClearAllData: () -> Unit
) {
    val lang = prefs.language
    var showWipeDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = Strings.navSettings(lang),
            subtitle = Strings.privacyAndPlans(lang)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(Strings.chooseLanguage(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                LanguageSelectorRow(selected = lang, onSelect = onLanguageSelected)
            }

            // Clear Privacy Promises
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, VerifiedGreen.copy(alpha = 0.3f), RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = VerifiedGreen)
                            Text("Your Privacy Guarantees", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        PrivacyPromiseLine("Never uses FLAG_SECURE — screenshots & normal downloads work.")
                        PrivacyPromiseLine("Never creates black or blank screens.")
                        PrivacyPromiseLine("Never interferes with your phone lock screen or other apps.")
                        PrivacyPromiseLine("Never accesses personal files without explicit picker consent.")
                        PrivacyPromiseLine("Never deletes your files without confirmation.")
                    }
                }
            }

            // Controls Card
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Privacy & Voice Controls", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        ToggleSettingRow(
                            title = "Voice Assistant",
                            subtitle = "Enable microphone & speech features",
                            checked = prefs.voiceEnabled,
                            onCheckedChange = onToggleVoice,
                            testTag = "privacy_voice_switch"
                        )
                        ToggleSettingRow(
                            title = "Auto-Speak AI Replies",
                            subtitle = "Read voice command answers aloud",
                            checked = prefs.autoSpeakReplies,
                            enabled = prefs.voiceEnabled,
                            onCheckedChange = onToggleAutoSpeak,
                            testTag = "privacy_autospeak_switch"
                        )
                        ToggleSettingRow(
                            title = "Save Chat History on Device",
                            subtitle = "Stored locally inside private app storage only",
                            checked = prefs.saveChatHistory,
                            onCheckedChange = onToggleSaveHistory,
                            testTag = "privacy_history_switch"
                        )
                    }
                }
            }

            // Free & Optional Premium link
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = PremiumGoldContainer.copy(alpha = 0.55f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, PremiumGold.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onOpenPlans() }
                        .testTag("settings_open_plans_button")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = PremiumGold)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(Strings.freeAndPremium(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Current: ${planLabel(prefs.selectedPlan)}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            // Platform Compatibility & Safety transparency
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.PrivacyTip, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("Transparency & Platform", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                        Text(
                            "This build is native Android (Jetpack Compose). Essential AI, multilingual Telugu/Hindi/Kannada/English UI, Photo Picker, SAF Documents, and official India links are designed to work smoothly across phones, foldables, and tablets.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Clear all local data with confirmation
            item {
                Button(
                    onClick = { showWipeDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("privacy_clear_all_button")
                ) {
                    Icon(Icons.Filled.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Clear All Saved App Data")
                }
            }
        }
    }

    if (showWipeDialog) {
        AlertDialog(
            onDismissRequest = { showWipeDialog = false },
            title = { Text("Clear all saved app data?") },
            text = {
                Text("This clears your local chat history, media/document shortcuts, and resets preferences inside SHEKHAR BHAI. Your original photos, videos, and files on your phone are NOT deleted.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showWipeDialog = false
                        onClearAllData()
                    }
                ) { Text("Clear Data", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showWipeDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
fun PlansScreen(
    language: AppLanguage,
    currentPlan: PlanTier,
    onConfirmPlan: (PlanTier) -> Unit,
    onBack: () -> Unit
) {
    var pendingPlan by remember { mutableStateOf<PlanTier?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = Strings.freeAndPremium(language),
            subtitle = "Transparent pricing • No hidden charges",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = "Essential AI, Education, Government Schemes, Health info, and ALL Safety helplines remain free and ad-free for everyone in India. Never charged without your approval.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            item {
                PlanCard(
                    title = "Free Essential Plan",
                    price = "₹0 / forever",
                    features = listOf(
                        "AI Chat in Telugu, Hindi & English",
                        "Voice Assistant & natural readback",
                        "All verified govt schemes, jobs & education portals",
                        "Women & Child Safety helplines (always free & ad-free)",
                        "Photos, Videos & Documents tools"
                    ),
                    isCurrent = currentPlan == PlanTier.FREE,
                    buttonLabel = if (currentPlan == PlanTier.FREE) "Current Plan" else "Switch to Free",
                    onSelect = { pendingPlan = PlanTier.FREE }
                )
            }

            item {
                PlanCard(
                    title = "Premium Monthly (Optional)",
                    price = "₹99 / month",
                    features = listOf(
                        "Planned extended document summaries",
                        "Planned priority voice & AI workspace",
                        "Completely optional — cancel anytime",
                        "No payment processed without explicit checkout"
                    ),
                    isCurrent = currentPlan == PlanTier.PREMIUM_MONTHLY,
                    highlight = true,
                    buttonLabel = if (currentPlan == PlanTier.PREMIUM_MONTHLY) "Preview Selected" else "Select ₹99/mo Preview",
                    onSelect = { pendingPlan = PlanTier.PREMIUM_MONTHLY }
                )
            }

            item {
                PlanCard(
                    title = "Premium Yearly (Optional)",
                    price = "₹799 / year (save 33%)",
                    features = listOf(
                        "Same optional Premium preview features",
                        "Clear upfront annual price before payment",
                        "No auto-debit in this preview build"
                    ),
                    isCurrent = currentPlan == PlanTier.PREMIUM_YEARLY,
                    highlight = true,
                    buttonLabel = if (currentPlan == PlanTier.PREMIUM_YEARLY) "Preview Selected" else "Select ₹799/yr Preview",
                    onSelect = { pendingPlan = PlanTier.PREMIUM_YEARLY }
                )
            }
        }
    }

    pendingPlan?.let { chosen ->
        val priceText = when (chosen) {
            PlanTier.FREE -> "₹0"
            PlanTier.PREMIUM_MONTHLY -> "₹99 / month"
            PlanTier.PREMIUM_YEARLY -> "₹799 / year"
        }
        AlertDialog(
            onDismissRequest = { pendingPlan = null },
            title = { Text("Confirm Plan Preference") },
            text = {
                Text(
                    if (chosen == PlanTier.FREE) {
                        "Switch to the Free Essential Plan (₹0)? No payment is required."
                    } else {
                        "You selected ${planLabel(chosen)} ($priceText). No real payment or subscription will be charged in this build — checkout requires Google Play Billing approval."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pendingPlan = null
                        onConfirmPlan(chosen)
                    }
                ) { Text("Confirm") }
            },
            dismissButton = {
                TextButton(onClick = { pendingPlan = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun PlanCard(
    title: String,
    price: String,
    features: List<String>,
    isCurrent: Boolean,
    buttonLabel: String,
    onSelect: () -> Unit,
    highlight: Boolean = false
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isCurrent || highlight) 1.5.dp else 1.dp,
                color = when {
                    isCurrent -> VerifiedGreen
                    highlight -> PremiumGold.copy(alpha = 0.6f)
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                },
                shape = RoundedCornerShape(20.dp)
            )
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(price, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            features.forEach { feat ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = VerifiedGreen, modifier = Modifier.size(16.dp))
                    Text(feat, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = onSelect,
                enabled = !isCurrent,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
            ) {
                Text(buttonLabel)
            }
        }
    }
}

@Composable
private fun PrivacyPromiseLine(text: String) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(Icons.Filled.LockOpen, contentDescription = null, tint = VerifiedGreen, modifier = Modifier.size(16.dp).padding(top = 2.dp))
        Text(text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ToggleSettingRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String,
    enabled: Boolean = true
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(
            checked = checked,
            enabled = enabled,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}

private fun planLabel(plan: PlanTier): String = when (plan) {
    PlanTier.FREE -> "Free Essential (₹0)"
    PlanTier.PREMIUM_MONTHLY -> "Premium Monthly (₹99/mo preview)"
    PlanTier.PREMIUM_YEARLY -> "Premium Yearly (₹799/yr preview)"
}
