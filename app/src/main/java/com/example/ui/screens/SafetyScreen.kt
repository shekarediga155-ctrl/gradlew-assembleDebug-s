package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.Strings
import com.example.data.VerifiedResources
import com.example.model.AppLanguage
import com.example.model.ServiceSection
import com.example.ui.components.DisclaimerBanner
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.VerifiedResourceCard
import com.example.ui.theme.SafetyColor
import com.example.ui.theme.SapphirePrimary

@Composable
fun SafetyScreen(
    language: AppLanguage,
    onAskAiSafety: (String?) -> Unit,
    onFeedback: (String) -> Unit,
    onBack: () -> Unit
) {
    val previewBanner = if (LocalInspectionMode.current) painterResource(R.drawable.img_safety_banner_1798188109197) else null
    val tips = when (language) {
        AppLanguage.ENGLISH -> listOf(
            "In immediate danger, dial 112 (Emergency) or 100 (Police) first.",
            "Share your live location with a trusted family member when travelling.",
            "Report online harassment or financial fraud immediately at 1930 or cybercrime.gov.in.",
            "Children can call 1098 (Childline) 24x7 for free, confidential support."
        )
        AppLanguage.TELUGU -> listOf(
            "తక్షణ ప్రమాదంలో ఉన్నప్పుడు ముందుగా 112 లేదా 100 కు కాల్ చేయండి.",
            "ప్రయాణిస్తున్నప్పుడు మీ లొకేషన్‌ను నమ్మకమైన కుటుంబ సభ్యులతో పంచుకోండి.",
            "ఆన్‌లైన్ మోసాలు లేదా వేధింపులపై వెంటనే 1930 లేదా cybercrime.gov.in లో ఫిర్యాదు చేయండి.",
            "పిల్లలు ఉచిత మరియు గోప్య సహాయం కోసం 24x7 1098 కు కాల్ చేయవచ్చు."
        )
        AppLanguage.HINDI -> listOf(
            "तुरंत खतरे में पहले 112 (आपातकालीन) या 100 (पुलिस) पर कॉल करें।",
            "यात्रा करते समय अपनी लोकेशन किसी विश्वसनीय परिवार सदस्य से साझा करें।",
            "ऑनलाइन धोखाधड़ी या उत्पीड़न की तुरंत 1930 या cybercrime.gov.in पर रिपोर्ट करें।",
            "बच्चे निःशुल्क और गोपनीय सहायता के लिए 24x7 1098 पर कॉल कर सकते हैं।"
        )
        AppLanguage.KANNADA -> listOf(
            "ತಕ್ಷಣದ ಅಪಾಯದಲ್ಲಿ ಮೊದಲು 112 (ತುರ್ತು) ಅಥವಾ 100 (ಪೊಲೀಸ್) ಗೆ ಕರೆ ಮಾಡಿ.",
            "ಪ್ರಯಾಣಿಸುವಾಗ ನಿಮ್ಮ ಲೊಕೇಶನ್ ಅನ್ನು ನಂಬಿಗಸ್ತ ಕುಟುಂಬದವರೊಂದಿಗೆ ಹಂಚಿಕೊಳ್ಳಿ.",
            "ಆನ್‌ಲೈನ್ ವಂಚನೆ ಅಥವಾ ಕಿರುಕುಳವನ್ನು ತಕ್ಷಣ 1930 ಅಥವಾ cybercrime.gov.in ನಲ್ಲಿ ವರದಿ ಮಾಡಿ.",
            "ಮಕ್ಕಳು ಉಚಿತ ಮತ್ತು ಗೌಪ್ಯ ಸಹಾಯಕ್ಕಾಗಿ 24x7 1098 ಗೆ ಕರೆ ಮಾಡಬಹುದು."
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = Strings.sectionTitle(ServiceSection.SAFETY, language),
            subtitle = Strings.emergencyQuickLabel(language),
            onBack = onBack
        )

        // Strictly zero ads / zero promotional banners on Safety screen.
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth().height(168.dp)) {
                        AsyncImage(
                            model = R.drawable.img_safety_banner_1798188109197,
                            contentDescription = "Women and child safety support banner",
                            placeholder = previewBanner,
                            error = previewBanner,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, SapphirePrimary.copy(alpha = 0.85f))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Text(
                                text = Strings.sectionTitle(ServiceSection.SAFETY, language),
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = Strings.badgeVerified(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            item {
                DisclaimerBanner(
                    text = Strings.safetyDisclaimer(language),
                    accentColor = SafetyColor
                )
            }

            items(VerifiedResources.emergencyHelplines, key = { it.id }) { helpline ->
                VerifiedResourceCard(
                    resource = helpline,
                    language = language,
                    onActionFeedback = onFeedback,
                    highlightEmergency = true
                )
            }

            // Practical safety checklist
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.ENGLISH -> "Calm Safety Checklist"
                                AppLanguage.TELUGU -> "భద్రతా సూచనలు"
                                AppLanguage.HINDI -> "सुरक्षा जांच सूची"
                                AppLanguage.KANNADA -> "ಸುರಕ್ಷತಾ ಪರಿಶೀಲನಾ ಪಟ್ಟಿ"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        tips.forEach { tip ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = SafetyColor,
                                    modifier = Modifier.size(18.dp).padding(top = 2.dp)
                                )
                                Text(tip, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            // AI Safety Guidance Button
            item {
                Button(
                    onClick = { onAskAiSafety(null) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag("safety_ask_ai_button")
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("${Strings.askAi(language)} (${Strings.sectionTitle(ServiceSection.SAFETY, language)})")
                }
                Spacer(modifier = Modifier.height(6.dp))
                Strings.quickPrompts(ServiceSection.SAFETY, language).forEach { prompt ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onAskAiSafety(prompt) }
                    ) {
                        Text(prompt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
    }
}
