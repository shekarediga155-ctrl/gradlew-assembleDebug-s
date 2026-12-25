package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.CatalogDestination
import com.example.data.CatalogService
import com.example.data.ServiceCatalog
import com.example.data.Strings
import com.example.model.ServiceSection
import com.example.ui.screens.AiChatScreen
import com.example.ui.screens.CatalogDetailScreen
import com.example.ui.screens.DocumentsScreen
import com.example.ui.screens.DownloadCenterScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LanguageTranslatorScreen
import com.example.ui.screens.MediaScreen
import com.example.ui.screens.PlansScreen
import com.example.ui.screens.PrivacySettingsScreen
import com.example.ui.screens.SafetyScreen
import com.example.ui.screens.ServiceDetailScreen
import com.example.ui.screens.ServicesHubScreen
import com.example.ui.screens.VoiceAssistantScreen
import com.example.ui.screens.VoiceTypingScreen
import com.example.viewmodel.ShekharViewModel
import kotlinx.coroutines.launch

object Routes {
    const val HOME = "home"
    const val CHAT = "chat"
    const val SERVICES = "services"
    const val SETTINGS = "settings"
    const val VOICE = "voice"
    const val PLANS = "plans"
    const val EDUCATION = "education"
    const val JOBS = "jobs"
    const val SCHEMES = "schemes"
    const val SAFETY = "safety"
    const val HEALTH = "health"
    const val MEDIA = "media"
    const val DOCUMENTS = "documents"
    const val TRANSLATOR = "translator"
    const val VOICE_TYPING = "voice_typing"
    const val DOWNLOADS = "downloads"
    const val CATALOG_PREFIX = "catalog/"

    fun forSection(section: ServiceSection): String = when (section) {
        ServiceSection.GENERAL -> CHAT
        ServiceSection.EDUCATION -> EDUCATION
        ServiceSection.JOBS -> JOBS
        ServiceSection.SCHEMES -> SCHEMES
        ServiceSection.SAFETY -> SAFETY
        ServiceSection.HEALTH -> HEALTH
        ServiceSection.MEDIA -> MEDIA
        ServiceSection.DOCUMENTS -> DOCUMENTS
    }

    fun catalogRoute(serviceId: String): String = "$CATALOG_PREFIX$serviceId"
}

private data class TopNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun ShekharBhaiApp(viewModel: ShekharViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: Routes.HOME

    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val lang = prefs.language
    val activeSection by viewModel.activeChatSection.collectAsStateWithLifecycle()
    val activeMessages by viewModel.activeMessages.collectAsStateWithLifecycle()
    val streamState by viewModel.aiStreamState.collectAsStateWithLifecycle()
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val savedMedia by viewModel.savedMedia.collectAsStateWithLifecycle()
    val selectedMediaId by viewModel.selectedMediaId.collectAsStateWithLifecycle()
    val mediaEditState by viewModel.mediaEditState.collectAsStateWithLifecycle()
    val savedDocuments by viewModel.savedDocuments.collectAsStateWithLifecycle()
    val docPreview by viewModel.documentPreviewText.collectAsStateWithLifecycle()
    val pendingImageUri by viewModel.pendingChatImageUri.collectAsStateWithLifecycle()
    val lastVoiceReply by viewModel.lastVoiceReply.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    val translatorSource by viewModel.translatorSource.collectAsStateWithLifecycle()
    val translatorTarget by viewModel.translatorTarget.collectAsStateWithLifecycle()
    val translatedText by viewModel.translatedText.collectAsStateWithLifecycle()
    val translatorState by viewModel.translatorState.collectAsStateWithLifecycle()
    val dictatedText by viewModel.dictatedText.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    val showFeedback: (String) -> Unit = { msg ->
        scope.launch { snackbarHostState.showSnackbar(msg) }
    }

    val topNavItems = listOf(
        TopNavItem(Routes.HOME, Strings.navHome(lang), Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
        TopNavItem(Routes.CHAT, Strings.navChat(lang), Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_chat"),
        TopNavItem(Routes.SERVICES, Strings.navServices(lang), Icons.Filled.GridView, Icons.Outlined.GridView, "nav_services"),
        TopNavItem(Routes.SETTINGS, Strings.navSettings(lang), Icons.Filled.Shield, Icons.Outlined.Shield, "nav_settings")
    )

    val topRoutes = remember { setOf(Routes.HOME, Routes.CHAT, Routes.SERVICES, Routes.SETTINGS) }
    val showChromeNav = currentRoute in topRoutes

    fun navigateTop(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openAiChat(section: ServiceSection, initialPrompt: String?) {
        viewModel.setActiveChatSection(section)
        navigateTop(Routes.CHAT)
        if (!initialPrompt.isNullOrBlank()) {
            viewModel.sendMessage(initialPrompt, section = section)
        }
    }

    fun openCatalogService(service: CatalogService) {
        when (val dest = service.destination) {
            is CatalogDestination.SectionRoute -> navController.navigate(Routes.forSection(dest.section))
            CatalogDestination.VoiceAssistant -> navController.navigate(Routes.VOICE)
            CatalogDestination.PrivacySettings -> navigateTop(Routes.SETTINGS)
            CatalogDestination.Translator -> navController.navigate(Routes.TRANSLATOR)
            CatalogDestination.VoiceTyping -> navController.navigate(Routes.VOICE_TYPING)
            CatalogDestination.DownloadCenter -> navController.navigate(Routes.DOWNLOADS)
            is CatalogDestination.CatalogPage -> navController.navigate(Routes.catalogRoute(dest.serviceId))
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showChromeNav && !isWide) {
                    NavigationBar {
                        topNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTop(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showChromeNav && isWide) {
                    NavigationRail(modifier = Modifier.fillMaxHeight()) {
                        topNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTop(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    val contentMod = if (isWide) Modifier.widthIn(max = 840.dp).fillMaxSize() else Modifier.fillMaxSize()

                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = contentMod
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                language = lang,
                                searchQuery = searchQuery,
                                searchResults = searchResults,
                                onLanguageSelected = viewModel::setLanguage,
                                onSearchQueryChange = viewModel::updateSearchQuery,
                                onOpenAiChat = ::openAiChat,
                                onOpenVoiceAssistant = { navController.navigate(Routes.VOICE) },
                                onOpenCatalogService = ::openCatalogService,
                                onOpenPlans = { navController.navigate(Routes.PLANS) },
                                onFeedback = showFeedback
                            )
                        }

                        composable(Routes.CHAT) {
                            AiChatScreen(
                                language = lang,
                                activeSection = activeSection,
                                messages = activeMessages,
                                streamState = streamState,
                                voiceState = voiceState,
                                voiceEnabled = prefs.voiceEnabled,
                                pendingImageUri = pendingImageUri,
                                onSelectSection = viewModel::setActiveChatSection,
                                onSendMessage = { viewModel.sendMessage(it, activeSection) },
                                onPickImage = viewModel::setPendingChatImage,
                                onStartVoice = viewModel::startVoiceListening,
                                onStopVoice = viewModel::stopVoiceListening,
                                onSpeakText = viewModel::speakText,
                                onStopSpeaking = viewModel::stopSpeaking,
                                onClearSection = { viewModel.clearChatSection(activeSection) },
                                onDismissError = viewModel::dismissAiError
                            )
                        }

                        composable(Routes.SERVICES) {
                            ServicesHubScreen(
                                language = lang,
                                onOpenCatalogService = ::openCatalogService
                            )
                        }

                        composable(Routes.SETTINGS) {
                            PrivacySettingsScreen(
                                prefs = prefs,
                                onLanguageSelected = viewModel::setLanguage,
                                onToggleVoice = viewModel::setVoiceEnabled,
                                onToggleAutoSpeak = viewModel::setAutoSpeakReplies,
                                onToggleSaveHistory = viewModel::setSaveChatHistory,
                                onOpenPlans = { navController.navigate(Routes.PLANS) },
                                onClearAllData = viewModel::clearAllUserData
                            )
                        }

                        composable(Routes.VOICE) {
                            VoiceAssistantScreen(
                                language = lang,
                                voiceEnabled = prefs.voiceEnabled,
                                autoSpeakReplies = prefs.autoSpeakReplies,
                                voiceState = voiceState,
                                aiState = streamState,
                                lastVoiceReply = lastVoiceReply,
                                onLanguageSelected = viewModel::setLanguage,
                                onToggleVoiceEnabled = viewModel::setVoiceEnabled,
                                onToggleAutoSpeak = viewModel::setAutoSpeakReplies,
                                onStartListening = viewModel::startVoiceListening,
                                onStopListening = viewModel::stopVoiceListening,
                                onSendVoiceCommand = { cmd ->
                                    viewModel.sendMessage(
                                        prompt = cmd,
                                        section = ServiceSection.GENERAL,
                                        speakReplyOverride = prefs.autoSpeakReplies,
                                        isVoiceCommand = true
                                    )
                                },
                                onSpeakReply = viewModel::speakText,
                                onStopSpeaking = viewModel::stopSpeaking,
                                onClearVoiceError = viewModel::clearVoiceError,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.TRANSLATOR) {
                            LanguageTranslatorScreen(
                                appLanguage = lang,
                                sourceLanguage = translatorSource,
                                targetLanguage = translatorTarget,
                                translatedText = translatedText,
                                streamState = translatorState,
                                onSelectSource = viewModel::setTranslatorSource,
                                onSelectTarget = viewModel::setTranslatorTarget,
                                onSwapLanguages = viewModel::swapTranslatorLanguages,
                                onTranslate = viewModel::translate,
                                onSpeakTarget = viewModel::speakInLanguage,
                                onDismissError = viewModel::dismissTranslatorError,
                                onFeedback = showFeedback,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.VOICE_TYPING) {
                            VoiceTypingScreen(
                                language = lang,
                                voiceEnabled = prefs.voiceEnabled,
                                voiceState = voiceState,
                                dictatedText = dictatedText,
                                onDictatedTextChange = viewModel::updateDictatedText,
                                onLanguageSelected = viewModel::setLanguage,
                                onStartDictation = viewModel::startVoiceTypingDictation,
                                onStopDictation = viewModel::stopVoiceListening,
                                onClearVoiceError = viewModel::clearVoiceError,
                                onFeedback = showFeedback,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.DOWNLOADS) {
                            DownloadCenterScreen(
                                language = lang,
                                mediaItems = savedMedia,
                                documents = savedDocuments,
                                onOpenMediaStudio = { navController.navigate(Routes.MEDIA) },
                                onOpenDocuments = { navController.navigate(Routes.DOCUMENTS) },
                                onExportDoc = viewModel::exportDocumentCopy,
                                onExportMedia = viewModel::exportMediaCopy,
                                onFeedback = showFeedback,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.PLANS) {
                            PlansScreen(
                                language = lang,
                                currentPlan = prefs.selectedPlan,
                                onConfirmPlan = viewModel::confirmPlanSelection,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        listOf(
                            ServiceSection.EDUCATION,
                            ServiceSection.JOBS,
                            ServiceSection.SCHEMES,
                            ServiceSection.HEALTH
                        ).forEach { section ->
                            composable(Routes.forSection(section)) {
                                ServiceDetailScreen(
                                    section = section,
                                    language = lang,
                                    onAskAiPrompt = ::openAiChat,
                                    onFeedback = showFeedback,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }

                        composable(Routes.SAFETY) {
                            SafetyScreen(
                                language = lang,
                                onAskAiSafety = { prompt -> openAiChat(ServiceSection.SAFETY, prompt) },
                                onFeedback = showFeedback,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.MEDIA) {
                            MediaScreen(
                                language = lang,
                                mediaItems = savedMedia,
                                selectedMediaId = selectedMediaId,
                                editState = mediaEditState,
                                onAddMedia = viewModel::addMediaUri,
                                onSelectMedia = viewModel::selectMedia,
                                onUpdateEdit = viewModel::updateMediaEdit,
                                onExportEditedPhoto = viewModel::exportSelectedPhoto,
                                onExportMediaCopy = viewModel::exportMediaCopy,
                                onDeleteMedia = viewModel::removeMediaReference,
                                onAskAiAboutPhoto = { uri ->
                                    viewModel.setPendingChatImage(uri)
                                    viewModel.setActiveChatSection(ServiceSection.GENERAL)
                                    navigateTop(Routes.CHAT)
                                },
                                onFeedback = showFeedback,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.DOCUMENTS) {
                            DocumentsScreen(
                                language = lang,
                                documents = savedDocuments,
                                previewPair = docPreview,
                                onAddDocument = viewModel::addDocumentUri,
                                onExportDocument = viewModel::exportDocumentCopy,
                                onPreviewText = viewModel::previewTextDocument,
                                onDismissPreview = viewModel::dismissDocumentPreview,
                                onDeleteDocument = viewModel::removeDocumentReference,
                                onExplainWithAi = { prompt -> openAiChat(ServiceSection.GENERAL, prompt) },
                                onFeedback = showFeedback,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Dedicated routes for every remaining catalog service
                        ServiceCatalog.allServices.forEach { service ->
                            val dest = service.destination
                            if (dest is CatalogDestination.CatalogPage) {
                                composable(Routes.catalogRoute(dest.serviceId)) {
                                    CatalogDetailScreen(
                                        service = service,
                                        language = lang,
                                        onAskAi = ::openAiChat,
                                        onFeedback = showFeedback,
                                        onBack = { navController.popBackStack() }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
