package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Elderly
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.KeyboardVoice
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PermMedia
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Sos
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.model.AppLanguage
import com.example.model.ServiceSection
import com.example.model.VerifiedResource
import com.example.ui.theme.DocsColor
import com.example.ui.theme.EduColor
import com.example.ui.theme.HealthColor
import com.example.ui.theme.JobsColor
import com.example.ui.theme.MediaColor
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SafetyColor
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.SapphirePrimary
import com.example.ui.theme.SchemesColor

sealed interface CatalogDestination {
    data class SectionRoute(val section: ServiceSection) : CatalogDestination
    data object VoiceAssistant : CatalogDestination
    data object PrivacySettings : CatalogDestination
    data object Translator : CatalogDestination
    data object VoiceTyping : CatalogDestination
    data object DownloadCenter : CatalogDestination
    data class CatalogPage(val serviceId: String) : CatalogDestination
}

data class NearbyAction(
    val labelEn: String,
    val labelTe: String,
    val labelHi: String,
    val labelKn: String,
    val geoQuery: String
) {
    fun label(lang: AppLanguage) = when (lang) {
        AppLanguage.ENGLISH -> labelEn
        AppLanguage.TELUGU -> labelTe
        AppLanguage.HINDI -> labelHi
        AppLanguage.KANNADA -> labelKn
    }
}

data class CatalogService(
    val id: String,
    val icon: ImageVector,
    val accent: Color,
    val titleEn: String,
    val titleTe: String,
    val titleHi: String,
    val titleKn: String,
    val subtitleEn: String,
    val subtitleTe: String,
    val subtitleHi: String,
    val subtitleKn: String,
    val destination: CatalogDestination,
    val aiSection: ServiceSection = ServiceSection.GENERAL,
    val resources: List<VerifiedResource> = emptyList(),
    val nearbyActions: List<NearbyAction> = emptyList(),
    val promptsEn: List<String> = emptyList(),
    val promptsTe: List<String> = emptyList(),
    val promptsHi: List<String> = emptyList(),
    val promptsKn: List<String> = emptyList()
) {
    fun title(lang: AppLanguage) = when (lang) {
        AppLanguage.ENGLISH -> titleEn
        AppLanguage.TELUGU -> titleTe
        AppLanguage.HINDI -> titleHi
        AppLanguage.KANNADA -> titleKn
    }

    fun subtitle(lang: AppLanguage) = when (lang) {
        AppLanguage.ENGLISH -> subtitleEn
        AppLanguage.TELUGU -> subtitleTe
        AppLanguage.HINDI -> subtitleHi
        AppLanguage.KANNADA -> subtitleKn
    }

    fun prompts(lang: AppLanguage): List<String> = when (lang) {
        AppLanguage.ENGLISH -> promptsEn
        AppLanguage.TELUGU -> promptsTe
        AppLanguage.HINDI -> promptsHi
        AppLanguage.KANNADA -> promptsKn
    }
}

/**
 * Full 25-service directory for SHEKHAR BHAI with authentic official Indian links,
 * real Android intents, and multilingual English/Telugu/Hindi/Kannada metadata.
 */
object ServiceCatalog {

    private val VerifiedGreenAccent = Color(0xFF156E45)

    val allServices: List<CatalogService> = listOf(
        // 1. Education
        CatalogService(
            id = "education",
            icon = Icons.Filled.MenuBook,
            accent = EduColor,
            titleEn = "Education",
            titleTe = "విద్య",
            titleHi = "शिक्षा",
            titleKn = "ಶಿಕ್ಷಣ",
            subtitleEn = "Lessons & scholarships",
            subtitleTe = "పాఠాలు & స్కాలర్‌షిప్‌లు",
            subtitleHi = "पाठ और छात्रवृत्ति",
            subtitleKn = "ಪಾಠಗಳು ಮತ್ತು ವಿದ್ಯಾರ್ಥಿವೇತನ",
            destination = CatalogDestination.SectionRoute(ServiceSection.EDUCATION),
            aiSection = ServiceSection.EDUCATION
        ),
        // 2. Jobs & Careers
        CatalogService(
            id = "jobs",
            icon = Icons.Filled.Work,
            accent = JobsColor,
            titleEn = "Jobs & Careers",
            titleTe = "అన్ని రకాల ఉద్యోగాలు",
            titleHi = "रोजगार और करियर",
            titleKn = "ಉದ್ಯೋಗಗಳು ಮತ್ತು ವೃತ್ತಿ",
            subtitleEn = "Exams, resumes & portals",
            subtitleTe = "ప్రభుత్వ పరీక్షలు & కెరీర్",
            subtitleHi = "सरकारी परीक्षाएं और करियर",
            subtitleKn = "ಸರ್ಕಾರಿ ಪರೀಕ್ಷೆಗಳು ಮತ್ತು ವೃತ್ತಿ",
            destination = CatalogDestination.SectionRoute(ServiceSection.JOBS),
            aiSection = ServiceSection.JOBS
        ),
        // 3. Government Schemes
        CatalogService(
            id = "schemes",
            icon = Icons.Filled.Policy,
            accent = SchemesColor,
            titleEn = "Government Schemes",
            titleTe = "ప్రభుత్వ పథకాలు",
            titleHi = "सरकारी योजनाएं",
            titleKn = "ಸರ್ಕಾರಿ ಯೋಜನೆಗಳು",
            subtitleEn = "Eligibility & apply steps",
            subtitleTe = "అర్హత & అధికారిక పోర్టల్",
            subtitleHi = "पात्रता और आधिकारिक पोर्टल",
            subtitleKn = "ಅರ್ಹತೆ ಮತ್ತು ಅಧಿಕೃತ ಪೋರ್ಟಲ್",
            destination = CatalogDestination.SectionRoute(ServiceSection.SCHEMES),
            aiSection = ServiceSection.SCHEMES
        ),
        // 4. Women & Child Safety
        CatalogService(
            id = "safety",
            icon = Icons.Filled.Shield,
            accent = SafetyColor,
            titleEn = "Women & Child Safety",
            titleTe = "మహిళలు, పిల్లల భద్రత",
            titleHi = "महिला एवं बाल सुरक्षा",
            titleKn = "ಮಹಿಳಾ ಮತ್ತು ಮಕ್ಕಳ ಸುರಕ್ಷತೆ",
            subtitleEn = "24x7 helplines & support",
            subtitleTe = "24x7 హెల్ప్‌లైన్లు & రక్షణ",
            subtitleHi = "24x7 हेल्पलाइन और सुरक्षा",
            subtitleKn = "24x7 ಸಹಾಯವಾಣಿಗಳು ಮತ್ತು ಬೆಂಬಲ",
            destination = CatalogDestination.SectionRoute(ServiceSection.SAFETY),
            aiSection = ServiceSection.SAFETY
        ),
        // 5. Health Assistant
        CatalogService(
            id = "health",
            icon = Icons.Filled.HealthAndSafety,
            accent = HealthColor,
            titleEn = "Health Assistant",
            titleTe = "ఆరోగ్య సహాయం",
            titleHi = "स्वास्थ्य सहायक",
            titleKn = "ಆರೋಗ್ಯ ಸಹಾಯಕ",
            subtitleEn = "Guidance & official care",
            subtitleTe = "ఆరోగ్య సూచనలు & ఇ-సంజీవని",
            subtitleHi = "स्वास्थ्य सलाह और ई-संजीवनी",
            subtitleKn = "ಆರೋಗ್ಯ ಸಲಹೆ ಮತ್ತು ಇ-ಸಂಜೀವಿನಿ",
            destination = CatalogDestination.SectionRoute(ServiceSection.HEALTH),
            aiSection = ServiceSection.HEALTH
        ),
        // 6. Farmer Assistant
        CatalogService(
            id = "farmer",
            icon = Icons.Filled.Agriculture,
            accent = Color(0xFF2E7D32),
            titleEn = "Farmer Assistant",
            titleTe = "రైతుల సహాయం",
            titleHi = "किसान सहायक",
            titleKn = "ರೈತ ಸಹಾಯಕ",
            subtitleEn = "PM-KISAN, crops & e-NAM",
            subtitleTe = "పీఎం-కిసాన్, పంటలు & మార్కెట్",
            subtitleHi = "पीएम-किसान, फसल और मंडी",
            subtitleKn = "ಪಿಎಂ-ಕಿಸಾನ್, ಬೆಳೆ ಮತ್ತು ಮಾರುಕಟ್ಟೆ",
            destination = CatalogDestination.CatalogPage("farmer"),
            resources = listOf(
                VerifiedResource(
                    id = "farm_pmkisan",
                    section = ServiceSection.SCHEMES,
                    titleEn = "PM-KISAN Samman Nidhi",
                    titleTe = "పీఎం-కిసాన్ సమ్మాన్ నిధి",
                    titleHi = "पीएम-किसान सम्मान निधि",
                    titleKn = "ಪಿಎಂ-ಕಿಸಾನ್ ಸಮ್ಮಾನ್ ನಿಧಿ",
                    summaryEn = "Official portal for farmer income support status and e-KYC.",
                    summaryTe = "రైతుల ఆర్థిక సహాయం మరియు e-KYC స్థితి తనిఖీ.",
                    summaryHi = "किसान सहायता राशि और e-KYC स्थिति जांच।",
                    summaryKn = "ರೈತರ ಆರ್ಥಿಕ ಸಹಾಯ ಮತ್ತು e-KYC ಸ್ಥಿತಿ ಪರಿಶೀಲನೆ.",
                    sourceOrg = "pmkisan.gov.in",
                    url = "https://pmkisan.gov.in"
                ),
                VerifiedResource(
                    id = "farm_enam",
                    section = ServiceSection.SCHEMES,
                    titleEn = "e-NAM National Agri Market",
                    titleTe = "ఇ-నామ్ (e-NAM) మార్కెట్ ధరలు",
                    titleHi = "ई-नाम (e-NAM) कृषि बाज़ार",
                    titleKn = "ಇ-ನಾಮ್ (e-NAM) ಕೃಷಿ ಮಾರುಕಟ್ಟೆ",
                    summaryEn = "Check live mandi prices and online agricultural trading.",
                    summaryTe = "మార్కెట్ ధరలు మరియు ఆన్‌లైన్ వ్యవసాయ వ్యాపారం.",
                    summaryHi = "मंडी भाव और ऑनलाइन कृषि व्यापार देखें।",
                    summaryKn = "ಮಾರುಕಟ್ಟೆ ಬೆಲೆ ಮತ್ತು ಆನ್‌ಲೈನ್ ಕೃಷಿ ವ್ಯಾಪಾರ ನೋಡಿ.",
                    sourceOrg = "enam.gov.in",
                    url = "https://www.enam.gov.in"
                ),
                VerifiedResource(
                    id = "farm_pmfby",
                    section = ServiceSection.SCHEMES,
                    titleEn = "PM Fasal Bima Yojana",
                    titleTe = "పీఎం ఫసల్ బీమా యోజన",
                    titleHi = "पीएम फसल बीमा योजना",
                    titleKn = "ಪಿಎಂ ಫಸಲ್ ಬಿಮಾ ಯೋಜನೆ",
                    summaryEn = "Official crop insurance portal and claim status lookup.",
                    summaryTe = "పంట బీమా దరఖాస్తు మరియు క్లెయిమ్ స్థితి వివరాలు.",
                    summaryHi = "फसल बीमा पंजीकरण और दावा स्थिति जांच।",
                    summaryKn = "ಬೆಳೆ ವಿಮೆ ನೋಂದಣಿ ಮತ್ತು ಕ್ಲೈಮ್ ಸ್ಥಿತಿ ಪರಿಶೀಲನೆ.",
                    sourceOrg = "pmfby.gov.in",
                    url = "https://pmfby.gov.in"
                ),
                VerifiedResource(
                    id = "farm_kcc",
                    section = ServiceSection.SCHEMES,
                    titleEn = "Kisan Call Centre (1800-180-1551)",
                    titleTe = "కిసాన్ కాల్ సెంటర్",
                    titleHi = "किसान कॉल सेंटर",
                    titleKn = "ಕಿಸಾನ್ ಕಾಲ್ ಸೆಂಟರ್",
                    summaryEn = "Toll-free agricultural expert helpline in local languages.",
                    summaryTe = "ప్రాంతీయ భాషలలో ఉచిత వ్యవసాయ నిపుణుల సహాయం.",
                    summaryHi = "स्थानीय भाषाओं में निःशुल्क कृषि विशेषज्ञ सहायता।",
                    summaryKn = "ಸ್ಥಳೀಯ ಭಾಷೆಗಳಲ್ಲಿ ಉಚಿತ ಕೃಷಿ ತಜ್ಞರ ಸಹಾಯ.",
                    sourceOrg = "Ministry of Agriculture",
                    phoneNumber = "18001801551"
                )
            ),
            promptsEn = listOf(
                "How to do PM-KISAN e-KYC step by step?",
                "Natural pest control tips for paddy and cotton",
                "How does PM Fasal Bima crop insurance work?"
            ),
            promptsTe = listOf(
                "పీఎం-కిసాన్ e-KYC సులభంగా ఎలా పూర్తి చేయాలి?",
                "వరి మరియు పత్తి పంటలో సహజ చీడపీడల నివారణ",
                "పంట బీమా పథకం వివరాలు తెలపండి"
            ),
            promptsHi = listOf(
                "पीएम-किसान e-KYC कैसे पूरा करें?",
                "धान और कपास के लिए प्राकृतिक कीट नियंत्रण",
                "फसल बीमा योजना का लाभ कैसे लें?"
            ),
            promptsKn = listOf(
                "ಪಿಎಂ-ಕಿಸಾನ್ e-KYC ಮಾಡುವುದು ಹೇಗೆ?",
                "ಭತ್ತ ಮತ್ತು ಹತ್ತಿಯಲ್ಲಿ ನೈಸರ್ಗಿಕ ಕೀಟ ನಿಯಂತ್ರಣ",
                "ಬೆಳೆ ವಿಮೆ ಯೋಜನೆಯ ವಿವರ ನೀಡಿ"
            )
        ),
        // 7. Nearby Services
        CatalogService(
            id = "nearby",
            icon = Icons.Filled.LocationOn,
            accent = Color(0xFF00796B),
            titleEn = "Nearby Services",
            titleTe = "దగ్గరలో సేవలు",
            titleHi = "नज़दीकी सेवाएं",
            titleKn = "ಹತ್ತಿರದ ಸೇವೆಗಳು",
            subtitleEn = "Hospitals, police & ATMs",
            subtitleTe = "ఆసుపత్రులు, పోలీసు, ATMలు",
            subtitleHi = "अस्पताल, पुलिस और एटीएम",
            subtitleKn = "ಆಸ್ಪತ್ರೆಗಳು, ಪೊಲೀಸ್ ಮತ್ತು ATM",
            destination = CatalogDestination.CatalogPage("nearby"),
            nearbyActions = listOf(
                NearbyAction("Hospital", "ఆసుపత్రి", "अस्पताल", "ಆಸ್ಪತ್ರೆ", "hospital near me"),
                NearbyAction("Pharmacy", "మెడికల్ షాప్", "दवा की दुकान", "ಔಷಧಿ ಅಂಗಡಿ", "pharmacy near me"),
                NearbyAction("Police Station", "పోలీస్ స్టేషన్", "पुलिस स्टेशन", "ಪೊಲೀಸ್ ಠಾಣೆ", "police station near me"),
                NearbyAction("ATM / Bank", "ATM / బ్యాంక్", "एटीएम / बैंक", "ATM / ಬ್ಯಾಂಕ್", "ATM bank near me"),
                NearbyAction("Fuel Station", "పెట్రోల్ బంక్", "पेट्रोल पंप", "ಪೆಟ್ರೋಲ್ ಬಂಕ್", "petrol pump near me"),
                NearbyAction("Bus Stand", "బస్ స్టేషన్", "बस स्टैंड", "ಬಸ್ ನಿಲ್ದಾಣ", "bus station near me")
            ),
            promptsEn = listOf(
                "Checklist of documents to carry to a government hospital",
                "How to find the nearest Jan Aushadhi affordable pharmacy?"
            ),
            promptsTe = listOf(
                "ప్రభుత్వ ఆసుపత్రికి వెళ్ళేటప్పుడు తీసుకెళ్లాల్సిన పత్రాలు",
                "దగ్గరలోని జన ఔషధి మెడికల్ షాప్ ఎలా కనుగొనాలి?"
            ),
            promptsHi = listOf(
                "सरकारी अस्पताल जाते समय कौन से दस्तावेज़ रखें?",
                "नज़दीकी जन औषधि केंद्र कैसे खोजें?"
            ),
            promptsKn = listOf(
                "ಸರ್ಕಾರಿ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗುವಾಗ ಬೇಕಾಗುವ ದಾಖಲೆಗಳು",
                "ಹತ್ತಿರದ ಜನ ಔಷಧಿ ಕೇಂದ್ರವನ್ನು ಹೇಗೆ ಹುಡುಕುವುದು?"
            )
        ),
        // 8. Skill Development
        CatalogService(
            id = "skills",
            icon = Icons.Filled.School,
            accent = Color(0xFF3949AB),
            titleEn = "Skill Development",
            titleTe = "నైపుణ్యాల అభివృద్ధి",
            titleHi = "कौशल विकास",
            titleKn = "ಕೌಶಲ್ಯ ಅಭಿವೃದ್ಧಿ",
            subtitleEn = "Free training & certificates",
            subtitleTe = "ఉచిత శిక్షణ & సర్టిఫికెట్లు",
            subtitleHi = "निःशुल्क प्रशिक्षण और प्रमाणपत्र",
            subtitleKn = "ಉಚಿತ ತರಬೇತಿ ಮತ್ತು ಪ್ರಮಾಣಪತ್ರ",
            destination = CatalogDestination.CatalogPage("skills"),
            aiSection = ServiceSection.JOBS,
            resources = listOf(
                VerifiedResource(
                    id = "sk_hub",
                    section = ServiceSection.JOBS,
                    titleEn = "Skill India Digital Hub",
                    titleTe = "స్కిల్ ఇండియా డిజిటల్ హబ్",
                    titleHi = "स्किल इंडिया डिजिटल हब",
                    titleKn = "ಸ್ಕಿಲ್ ಇಂಡಿಯಾ ಡಿಜಿಟಲ್ ಹಬ್",
                    summaryEn = "Official portal for free PMKVY courses, certificates, and apprenticeships.",
                    summaryTe = "ఉచిత కోర్సులు, సర్టిఫికెట్లు మరియు అప్రెంటిస్‌షిప్ శిక్షణ.",
                    summaryHi = "निःशुल्क कोर्स, प्रमाणपत्र और अप्रेंटिसशिप।",
                    summaryKn = "ಉಚಿತ ಕೋರ್ಸ್, ಪ್ರಮಾಣಪತ್ರ ಮತ್ತು ಅಪ್ರೆಂಟಿಸ್‌ಶಿಪ್.",
                    sourceOrg = "skillindiadigital.gov.in",
                    url = "https://www.skillindiadigital.gov.in"
                ),
                VerifiedResource(
                    id = "sk_apprentice",
                    section = ServiceSection.JOBS,
                    titleEn = "Apprenticeship India",
                    titleTe = "అప్రెంటిస్‌షిప్ ఇండియా",
                    titleHi = "अप्रेंटिसशिप इंडिया",
                    titleKn = "ಅಪ್ರೆಂಟಿಸ್‌ಶಿಪ್ ಇಂಡಿಯಾ",
                    summaryEn = "Find paid industry apprenticeships across India.",
                    summaryTe = "దేశవ్యాప్తంగా స్టైపెండ్‌తో కూడిన అప్రెంటిస్‌షిప్ అవకాశాలు.",
                    summaryHi = "देश भर में वेतन सहित अप्रेंटिसशिप अवसर।",
                    summaryKn = "ದೇಶಾದ್ಯಂತ ಭತ್ಯೆ ಸಹಿತ ಅಪ್ರೆಂಟಿಸ್‌ಶಿಪ್ ಅವಕಾಶಗಳು.",
                    sourceOrg = "apprenticeshipindia.gov.in",
                    url = "https://www.apprenticeshipindia.gov.in"
                )
            ),
            promptsEn = listOf(
                "Best free computer and digital skills for beginners",
                "Create a 30-day spoken English practice plan"
            ),
            promptsTe = listOf(
                "కొత్తవారికి ఉపయోగపడే ఉచిత కంప్యూటర్ నైపుణ్యాలు",
                "30 రోజుల్లో స్పోకెన్ ఇంగ్లీష్ నేర్చుకునే ప్రణాళిక"
            ),
            promptsHi = listOf(
                "शुरुआती लोगों के लिए उपयोगी निःशुल्क कंप्यूटर कौशल",
                "30 दिनों में स्पोकन इंग्लिश सीखने की योजना"
            ),
            promptsKn = listOf(
                "ಆರಂಭಿಕರಿಗೆ ಉಪಯುಕ್ತ ಉಚಿತ ಕಂಪ್ಯೂಟರ್ ಕೌಶಲ್ಯಗಳು",
                "30 ದಿನಗಳಲ್ಲಿ ಇಂಗ್ಲಿಷ್ ಮಾತನಾಡಲು ಅಭ್ಯಾಸ ಯೋಜನೆ"
            )
        ),
        // 9. Business Assistant
        CatalogService(
            id = "business",
            icon = Icons.Filled.BusinessCenter,
            accent = Color(0xFF4E342E),
            titleEn = "Business Assistant",
            titleTe = "వ్యాపార సహాయం",
            titleHi = "व्यापार सहायक",
            titleKn = "ವ್ಯಾಪಾರ ಸಹಾಯಕ",
            subtitleEn = "Udyam, MSME & growth tips",
            subtitleTe = "ఉద్యమ్, MSME & వ్యాపార సలహాలు",
            subtitleHi = "उद्यम, MSME और व्यापार सुझाव",
            subtitleKn = "ಉದ್ಯಮ್, MSME ಮತ್ತು ವ್ಯಾಪಾರ ಸಲಹೆ",
            destination = CatalogDestination.CatalogPage("business"),
            resources = listOf(
                VerifiedResource(
                    id = "biz_udyam",
                    section = ServiceSection.SCHEMES,
                    titleEn = "Udyam MSME Registration",
                    titleTe = "ఉద్యమ్ (Udyam) MSME నమోదు",
                    titleHi = "उद्यम MSME पंजीकरण",
                    titleKn = "ಉದ್ಯಮ್ MSME ನೋಂದಣಿ",
                    summaryEn = "Free official government MSME registration portal.",
                    summaryTe = "చిన్న వ్యాపారులకు ఉచిత అధికారిక MSME నమోదు పోర్టల్.",
                    summaryHi = "छोटे व्यवसायों के लिए निःशुल्क आधिकारिक पंजीकरण।",
                    summaryKn = "ಸಣ್ಣ ಉದ್ಯಮಗಳಿಗೆ ಉಚಿತ ಅಧಿಕೃತ ನೋಂದಣಿ ಪೋರ್ಟಲ್.",
                    sourceOrg = "udyamregistration.gov.in",
                    url = "https://udyamregistration.gov.in"
                ),
                VerifiedResource(
                    id = "biz_startup",
                    section = ServiceSection.SCHEMES,
                    titleEn = "Startup India Portal",
                    titleTe = "స్టార్టప్ ఇండియా పోర్టల్",
                    titleHi = "स्टार्टअप इंडिया पोर्टल",
                    titleKn = "ಸ್ಟಾರ್ಟಪ್ ಇಂಡಿಯಾ ಪೋರ್ಟಲ್",
                    summaryEn = "Official recognition, learning resources, and funding guides.",
                    summaryTe = "కొత్త వ్యాపారాలకు ప్రభుత్వ గుర్తింపు మరియు మార్గదర్శనం.",
                    summaryHi = "स्टार्टअप मान्यता, सीखने के संसाधन और मार्गदर्शन।",
                    summaryKn = "ಸ್ಟಾರ್ಟಪ್ ಮಾನ್ಯತೆ, ಕಲಿಕೆ ಮತ್ತು ಮಾರ್ಗದರ್ಶನ.",
                    sourceOrg = "startupindia.gov.in",
                    url = "https://www.startupindia.gov.in"
                ),
                VerifiedResource(
                    id = "biz_gem",
                    section = ServiceSection.SCHEMES,
                    titleEn = "GeM Government Marketplace",
                    titleTe = "GeM ప్రభుత్వ మార్కెట్‌ప్లేస్",
                    titleHi = "GeM सरकारी बाज़ार",
                    titleKn = "GeM ಸರ್ಕಾರಿ ಮಾರುಕಟ್ಟೆ",
                    summaryEn = "Sell products and services directly to government departments.",
                    summaryTe = "ప్రభుత్వ శాఖలకు నేరుగా ఉత్పత్తులు, సేవలు విక్రయించండి.",
                    summaryHi = "सरकारी विभागों को सीधे उत्पाद और सेवाएं बेचें।",
                    summaryKn = "ಸರ್ಕಾರಿ ಇಲಾಖೆಗಳಿಗೆ ನೇರವಾಗಿ ಉತ್ಪನ್ನಗಳನ್ನು ಮಾರಾಟ ಮಾಡಿ.",
                    sourceOrg = "gem.gov.in",
                    url = "https://gem.gov.in"
                )
            ),
            promptsEn = listOf(
                "Simple small business ideas under ₹50,000 in India",
                "Write a polite WhatsApp message to welcome shop customers"
            ),
            promptsTe = listOf(
                "రూ.50,000 లోపు ప్రారంభించగల చిన్న వ్యాపార ఆలోచనలు",
                "కస్టమర్లను ఆహ్వానించే చిన్న వాట్సాప్ మెసేజ్ రాయండి"
            ),
            promptsHi = listOf(
                "₹50,000 से कम में शुरू होने वाले छोटे व्यवसाय",
                "ग्राहकों के लिए विनम्र व्हाट्सएप स्वागत संदेश लिखें"
            ),
            promptsKn = listOf(
                "₹50,000 ಒಳಗೆ ಪ್ರಾರಂಭಿಸಬಹುದಾದ ಸಣ್ಣ ವ್ಯಾಪಾರಗಳು",
                "ಗ್ರಾಹಕರಿಗೆ ಸ್ವಾಗತ ಸಂದೇಶ ಬರೆಯಿರಿ"
            )
        ),
        // 10. Senior Citizen Help
        CatalogService(
            id = "seniors",
            icon = Icons.Filled.Elderly,
            accent = Color(0xFF5D4037),
            titleEn = "Senior Citizen Help",
            titleTe = "వృద్ధులకు సహాయం",
            titleHi = "वरिष्ठ नागरिक सहायता",
            titleKn = "ಹಿರಿಯ ನಾಗರಿಕರ ಸಹಾಯ",
            subtitleEn = "Elderline 14567 & pensions",
            subtitleTe = "ఎల్డర్‌లైన్ 14567 & పెన్షన్",
            subtitleHi = "एल्डरलाइन 14567 और पेंशन",
            subtitleKn = "ಎಲ್ಡರ್‌ಲೈನ್ 14567 ಮತ್ತು ಪಿಂಚಣಿ",
            destination = CatalogDestination.CatalogPage("seniors"),
            resources = listOf(
                VerifiedResource(
                    id = "sen_elderline",
                    section = ServiceSection.SAFETY,
                    titleEn = "Elderline National Helpline",
                    titleTe = "ఎల్డర్‌లైన్ జాతీయ హెల్ప్‌లైన్",
                    titleHi = "एल्डरलाइन राष्ट्रीय हेल्पलाइन",
                    titleKn = "ಎಲ್ಡರ್‌ಲೈನ್ ರಾಷ್ಟ್ರೀಯ ಸಹಾಯವಾಣಿ",
                    summaryEn = "Free toll-free support for senior citizens (guidance, pension & safety).",
                    summaryTe = "వృద్ధుల కోసం ఉచిత సహాయం, పెన్షన్ మరియు భద్రతా మార్గదర్శనం.",
                    summaryHi = "वरिष्ठ नागरिकों के लिए निःशुल्क मार्गदर्शन, पेंशन और सहायता।",
                    summaryKn = "ಹಿರಿಯ ನಾಗರಿಕರಿಗಾಗಿ ಉಚಿತ ಮಾರ್ಗದರ್ಶನ, ಪಿಂಚಣಿ ಮತ್ತು ಸಹಾಯ.",
                    sourceOrg = "Ministry of Social Justice • 14567",
                    phoneNumber = "14567"
                ),
                VerifiedResource(
                    id = "sen_nsap",
                    section = ServiceSection.SCHEMES,
                    titleEn = "NSAP Old Age Pension Portal",
                    titleTe = "NSAP వృద్ధాప్య పెన్షన్ పోర్టల్",
                    titleHi = "NSAP वृद्धावस्था पेंशन पोर्टल",
                    titleKn = "NSAP ವೃದ್ಧಾಪ್ಯ ಪಿಂಚಣಿ ಪೋರ್ಟಲ್",
                    summaryEn = "Official National Social Assistance Programme pension info.",
                    summaryTe = "వృద్ధాప్య, వితంతు మరియు దివ్యాంగుల పెన్షన్ వివరాలు.",
                    summaryHi = "वृद्धावस्था और सामाजिक सहायता पेंशन जानकारी।",
                    summaryKn = "ವೃದ್ಧಾಪ್ಯ ಮತ್ತು ಸಾಮಾಜಿಕ ಸಹಾಯ ಪಿಂಚಣಿ ಮಾಹಿತಿ.",
                    sourceOrg = "nsap.nic.in",
                    url = "https://nsap.nic.in"
                )
            ),
            promptsEn = listOf(
                "How senior citizens can avoid UPI and phone call scams",
                "Gentle daily morning routine for healthy aging"
            ),
            promptsTe = listOf(
                "ఫోన్ కాల్ మరియు UPI మోసాల నుండి వృద్ధులు ఎలా రక్షించుకోవాలి?",
                "వృద్ధుల ఆరోగ్యం కోసం సులభమైన దినచర్య"
            ),
            promptsHi = listOf(
                "वरिष्ठ नागरिक फोन और UPI ठगी से कैसे बचें?",
                "स्वस्थ जीवन के लिए सरल सुबह की दिनचर्या"
            ),
            promptsKn = listOf(
                "ಹಿರಿಯ ನಾಗರಿಕರು ಫೋನ್ ಮತ್ತು UPI ವಂಚನೆಯಿಂದ ತಪ್ಪಿಸಿಕೊಳ್ಳುವುದು ಹೇಗೆ?",
                "ಆರೋಗ್ಯಕರ ಬೆಳಗಿನ ಸರಳ ದಿನಚರಿ"
            )
        ),
        // 11. Bus Tracking
        CatalogService(
            id = "bus",
            icon = Icons.Filled.DirectionsBus,
            accent = Color(0xFF0277BD),
            titleEn = "Bus Tracking",
            titleTe = "బస్సుల సమాచారం",
            titleHi = "बस जानकारी",
            titleKn = "ಬಸ್ ಮಾಹಿತಿ",
            subtitleEn = "Routes, stops & RTC links",
            subtitleTe = "మార్గాలు, స్టాప్‌లు & RTC లింకులు",
            subtitleHi = "मार्ग, स्टॉप और RTC पोर्टल",
            subtitleKn = "ಮಾರ್ಗಗಳು, ನಿಲ್ದಾಣಗಳು ಮತ್ತು RTC",
            destination = CatalogDestination.CatalogPage("bus"),
            nearbyActions = listOf(
                NearbyAction("Nearest Bus Stand", "దగ్గరలో బస్ స్టాండ్", "नज़दीकी बस स्टैंड", "ಹತ್ತಿರದ ಬಸ್ ನಿಲ್ದಾಣ", "bus stand near me"),
                NearbyAction("Railway Station", "రైల్వే స్టేషన్", "रेलवे स्टेशन", "ರೈಲು ನಿಲ್ದಾಣ", "railway station near me")
            ),
            resources = listOf(
                VerifiedResource(
                    id = "bus_apsrtc",
                    section = ServiceSection.GENERAL,
                    titleEn = "APSRTC Official Portal",
                    titleTe = "APSRTC అధికారిక పోర్టల్",
                    titleHi = "APSRTC आधिकारिक पोर्टल",
                    titleKn = "APSRTC ಅಧಿಕೃತ ಪೋರ್ಟಲ್",
                    summaryEn = "Official Andhra Pradesh bus booking and route information.",
                    summaryTe = "ఆంధ్రప్రదేశ్ బస్సు టికెట్లు మరియు మార్గాల సమాచారం.",
                    summaryHi = "आंध्र प्रदेश बस टिकट और रूट जानकारी।",
                    summaryKn = "ಆಂಧ್ರಪ್ರದೇಶ ಬಸ್ ಟಿಕೆಟ್ ಮತ್ತು ಮಾರ್ಗ ಮಾಹಿತಿ.",
                    sourceOrg = "apsrtconline.in",
                    url = "https://www.apsrtconline.in"
                ),
                VerifiedResource(
                    id = "bus_tgsrtc",
                    section = ServiceSection.GENERAL,
                    titleEn = "TGSRTC Official Portal",
                    titleTe = "TGSRTC అధికారిక పోర్టల్",
                    titleHi = "TGSRTC आधिकारिक पोर्टल",
                    titleKn = "TGSRTC ಅಧಿಕೃತ ಪೋರ್ಟಲ್",
                    summaryEn = "Official Telangana bus booking and route lookup.",
                    summaryTe = "తెలంగాణ బస్సు టికెట్లు మరియు మార్గాల సమాచారం.",
                    summaryHi = "तेलंगाना बस टिकट और रूट जानकारी।",
                    summaryKn = "ತೆಲಂಗಾಣ ಬಸ್ ಟಿಕೆಟ್ ಮತ್ತು ಮಾರ್ಗ ಮಾಹಿತಿ.",
                    sourceOrg = "tgsrtcbus.in",
                    url = "https://www.tgsrtcbus.in"
                ),
                VerifiedResource(
                    id = "bus_ksrtc",
                    section = ServiceSection.GENERAL,
                    titleEn = "KSRTC Official Portal",
                    titleTe = "KSRTC అధికారిక పోర్టల్",
                    titleHi = "KSRTC आधिकारिक पोर्टल",
                    titleKn = "KSRTC ಅಧಿಕೃತ ಪೋರ್ಟಲ್",
                    summaryEn = "Official Karnataka state bus routes and reservations.",
                    summaryTe = "కర్ణాటక బస్సు టికెట్లు మరియు మార్గాల సమాచారం.",
                    summaryHi = "कर्नाटक राज्य बस टिकट और रूट जानकारी।",
                    summaryKn = "ಕರ್ನಾಟಕ ರಾಜ್ಯ ಬಸ್ ಟಿಕೆಟ್ ಮತ್ತು ಮಾರ್ಗ ಮಾಹಿತಿ.",
                    sourceOrg = "ksrtc.in",
                    url = "https://ksrtc.in"
                )
            ),
            promptsEn = listOf(
                "Safety tips for overnight intercity bus travel",
                "How to check live bus routes on Google Maps?"
            ),
            promptsTe = listOf(
                "రాత్రిపూట బస్సు ప్రయాణంలో పాటించాల్సిన భద్రతా చిట్కాలు",
                "బస్సు రూట్‌లను మ్యాప్స్‌లో ఎలా చూడాలి?"
            ),
            promptsHi = listOf(
                "रात की बस यात्रा के लिए सुरक्षा सुझाव",
                "गूगल मैप्स पर बस रूट कैसे देखें?"
            ),
            promptsKn = listOf(
                "ರಾತ್ರಿ ಬಸ್ ಪ್ರಯಾಣದ ಸುರಕ್ಷತಾ ಸಲಹೆಗಳು",
                "ಮ್ಯಾಪ್ಸ್‌ನಲ್ಲಿ ಬಸ್ ಮಾರ್ಗ ನೋಡುವುದು ಹೇಗೆ?"
            )
        ),
        // 12. AI Voice Assistant
        CatalogService(
            id = "voice",
            icon = Icons.Filled.Mic,
            accent = SaffronSecondary,
            titleEn = "AI Voice Assistant",
            titleTe = "తెలుగు వాయిస్ సహాయకుడు",
            titleHi = "AI वॉइस असिस्टेंट",
            titleKn = "AI ಧ್ವನಿ ಸಹಾಯಕ",
            subtitleEn = "Speak in 4 Indian languages",
            subtitleTe = "4 భాషలలో మాట్లాడండి",
            subtitleHi = "4 भाषाओं में बोलें",
            subtitleKn = "4 ಭಾಷೆಗಳಲ್ಲಿ ಮಾತನಾಡಿ",
            destination = CatalogDestination.VoiceAssistant
        ),
        // 13. Photo & Video Studio
        CatalogService(
            id = "media",
            icon = Icons.Filled.PermMedia,
            accent = MediaColor,
            titleEn = "Photo & Video Studio",
            titleTe = "ఫోటో, వీడియో",
            titleHi = "फ़ोटो और वीडियो स्टूडियो",
            titleKn = "ಫೋಟೋ ಮತ್ತು ವೀಡಿಯೊ ಸ್ಟುಡಿಯೋ",
            subtitleEn = "Pick, edit & save media",
            subtitleTe = "ఎంచుకోండి, సవరించండి & సేవ్",
            subtitleHi = "चुनें, संपादित करें और सहेजें",
            subtitleKn = "ಆಯ್ಕೆಮಾಡಿ, ಸಂಪಾದಿಸಿ ಮತ್ತು ಉಳಿಸಿ",
            destination = CatalogDestination.SectionRoute(ServiceSection.MEDIA)
        ),
        // 14. Privacy & Security
        CatalogService(
            id = "privacy",
            icon = Icons.Filled.Security,
            accent = VerifiedGreenAccent,
            titleEn = "Privacy & Security",
            titleTe = "వ్యక్తిగత భద్రత",
            titleHi = "गोपनीयता और सुरक्षा",
            titleKn = "ಗೌಪ್ಯತೆ ಮತ್ತು ಭದ್ರತೆ",
            subtitleEn = "Clear controls & consent",
            subtitleTe = "స్పష్టమైన గోప్యత నియంత్రణలు",
            subtitleHi = "स्पष्ट गोपनीयता नियंत्रण",
            subtitleKn = "ಸ್ಪಷ್ಟ ಗೌಪ್ಯತೆ ನಿಯಂತ್ರಣ",
            destination = CatalogDestination.PrivacySettings
        ),
        // 15. Download Center
        CatalogService(
            id = "downloads",
            icon = Icons.Filled.Download,
            accent = PeacockTeal,
            titleEn = "Download Center",
            titleTe = "డౌన్‌లోడ్లు",
            titleHi = "डाउनलोड केंद्र",
            titleKn = "ಡೌನ್‌ಲೋಡ್ ಕೇಂದ್ರ",
            subtitleEn = "Saved media & documents",
            subtitleTe = "సేవ్ చేసిన ఫైళ్ళు & పత్రాలు",
            subtitleHi = "सहेजे गए फ़ाइलें और दस्तावेज़",
            subtitleKn = "ಉಳಿಸಿದ ಫೈಲ್‌ಗಳು ಮತ್ತು ದಾಖಲೆಗಳು",
            destination = CatalogDestination.DownloadCenter
        ),
        // 16. Language Translator
        CatalogService(
            id = "translator",
            icon = Icons.Filled.Translate,
            accent = Color(0xFF00838F),
            titleEn = "Language Translator",
            titleTe = "భాష అనువాదం",
            titleHi = "भाषा अनुवादक",
            titleKn = "ಭಾಷಾ ಅನುವಾದಕ",
            subtitleEn = "Telugu, Hindi, Kannada & English",
            subtitleTe = "తెలుగు, హిందీ, కన్నడ, ఇంగ్లీష్",
            subtitleHi = "तेलुगु, हिंदी, कन्नड़, अंग्रेजी",
            subtitleKn = "ತೆಲುಗು, ಹಿಂದಿ, ಕನ್ನಡ, ಇಂಗ್ಲಿಷ್",
            destination = CatalogDestination.Translator
        ),
        // 17. Legal Help
        CatalogService(
            id = "legal",
            icon = Icons.Filled.Gavel,
            accent = Color(0xFF455A64),
            titleEn = "Legal Help",
            titleTe = "న్యాయ సహాయం",
            titleHi = "कानूनी सहायता",
            titleKn = "ಕಾನೂನು ಸಹಾಯ",
            subtitleEn = "Free NALSA & Tele-Law info",
            subtitleTe = "ఉచిత NALSA & టెలి-లా",
            subtitleHi = "निःशुल्क NALSA और टेली-लॉ",
            subtitleKn = "ಉಚಿತ NALSA ಮತ್ತು ಟೆಲಿ-ಲಾ",
            destination = CatalogDestination.CatalogPage("legal"),
            resources = listOf(
                VerifiedResource(
                    id = "leg_nalsa",
                    section = ServiceSection.SCHEMES,
                    titleEn = "NALSA Free Legal Aid (15100)",
                    titleTe = "NALSA ఉచిత న్యాయ సహాయం",
                    titleHi = "NALSA निःशुल्क कानूनी सहायता",
                    titleKn = "NALSA ಉಚಿತ ಕಾನೂನು ಸಹಾಯ",
                    summaryEn = "National Legal Services Authority free legal aid helpline.",
                    summaryTe = "అర్హులైన పౌరులకు ఉచిత న్యాయ సహాయం మరియు సలహా.",
                    summaryHi = "पात्र नागरिकों के लिए निःशुल्क कानूनी सहायता।",
                    summaryKn = "ಅರ್ಹ ನಾಗರಿಕರಿಗಾಗಿ ಉಚಿತ ಕಾನೂನು ಸಹಾಯ.",
                    sourceOrg = "nalsa.gov.in",
                    url = "https://nalsa.gov.in",
                    phoneNumber = "15100"
                ),
                VerifiedResource(
                    id = "leg_telelaw",
                    section = ServiceSection.SCHEMES,
                    titleEn = "Tele-Law Citizen Portal",
                    titleTe = "టెలి-లా (Tele-Law) పోర్టల్",
                    titleHi = "टेली-लॉ नागरिक पोर्टल",
                    titleKn = "ಟೆಲಿ-ಲಾ ನಾಗರಿಕ ಪೋರ್ಟಲ್",
                    summaryEn = "Official pre-litigation legal consultation service.",
                    summaryTe = "అధికారిక న్యాయ సలహా మరియు మార్గదర్శనం.",
                    summaryHi = "आधिकारिक कानूनी परामर्श सेवा।",
                    summaryKn = "ಅಧಿಕೃತ ಕಾನೂನು ಸಮಾಲೋಚನೆ ಸೇವೆ.",
                    sourceOrg = "tele-law.in",
                    url = "https://www.tele-law.in"
                )
            ),
            promptsEn = listOf(
                "Explain consumer rights when a product is defective in India",
                "How to draft a simple RTI application?"
            ),
            promptsTe = listOf(
                "లోపభూయిష్ట వస్తువు కొన్నప్పుడు వినియోగదారుల హక్కులు ఏమిటి?",
                "RTI దరఖాస్తును సులభంగా ఎలా రాయాలి?"
            ),
            promptsHi = listOf(
                "खराब उत्पाद मिलने पर उपभोक्ता अधिकार क्या हैं?",
                "RTI आवेदन कैसे लिखें?"
            ),
            promptsKn = listOf(
                "ದೋಷಪೂರಿತ ವಸ್ತು ಖರೀದಿಸಿದಾಗ ಗ್ರಾಹಕ ಹಕ್ಕುಗಳು ಏನು?",
                "RTI ಅರ್ಜಿಯನ್ನು ಸರಳವಾಗಿ ಬರೆಯುವುದು ಹೇಗೆ?"
            )
        ),
        // 18. Money Manager
        CatalogService(
            id = "money",
            icon = Icons.Filled.AccountBalanceWallet,
            accent = Color(0xFF1B5E20),
            titleEn = "Money Manager",
            titleTe = "డబ్బు నిర్వహణ",
            titleHi = "धन प्रबंधन",
            titleKn = "ಹಣ ನಿರ್ವಹಣೆ",
            subtitleEn = "Budget, saving & UPI safety",
            subtitleTe = "బడ్జెట్, పొదుపు & UPI భద్రత",
            subtitleHi = "बजट, बचत और UPI सुरक्षा",
            subtitleKn = "ಬಜೆಟ್, ಉಳಿತಾಯ ಮತ್ತು UPI ಸುರಕ್ಷತೆ",
            destination = CatalogDestination.CatalogPage("money"),
            resources = listOf(
                VerifiedResource(
                    id = "mon_rbi",
                    section = ServiceSection.SCHEMES,
                    titleEn = "RBI Kehta Hai (Safe Banking)",
                    titleTe = "RBI కహతా హై (సురక్షిత బ్యాంకింగ్)",
                    titleHi = "RBI कहता है (सुरक्षित बैंकिंग)",
                    titleKn = "RBI ಹೇಳುತ್ತದೆ (ಸುರಕ್ಷಿತ ಬ್ಯಾಂಕಿಂಗ್)",
                    summaryEn = "Official financial literacy and fraud-prevention advisories.",
                    summaryTe = "బ్యాంకింగ్ భద్రత మరియు మోసాల నివారణ సూచనలు.",
                    summaryHi = "बैंकिंग सुरक्षा और धोखाधड़ी से बचाव जानकारी।",
                    summaryKn = "ಬ್ಯಾಂಕಿಂಗ್ ಸುರಕ್ಷತೆ ಮತ್ತು ವಂಚನೆ ತಡೆ ಮಾಹಿತಿ.",
                    sourceOrg = "rbi.org.in",
                    url = "https://www.rbi.org.in"
                )
            ),
            promptsEn = listOf(
                "Create a simple monthly household budget for ₹25,000 income",
                "Explain the 50-30-20 saving rule in simple words"
            ),
            promptsTe = listOf(
                "రూ.25,000 ఆదాయానికి సులభమైన నెలవారీ ఇంటి బడ్జెట్",
                "50-30-20 పొదుపు నియమాన్ని సులభంగా వివరించండి"
            ),
            promptsHi = listOf(
                "₹25,000 आय के लिए सरल मासिक घरेलू बजट बनाएं",
                "50-30-20 बचत नियम को सरल भाषा में समझाएं"
            ),
            promptsKn = listOf(
                "₹25,000 ಆದಾಯಕ್ಕೆ ಸರಳ ಮಾಸಿಕ ಮನೆ ಬಜೆಟ್ ಮಾಡಿ",
                "50-30-20 ಉಳಿತಾಯ ನಿಯಮವನ್ನು ಸರಳವಾಗಿ ವಿವರಿಸಿ"
            )
        ),
        // 19. Document Center
        CatalogService(
            id = "documents",
            icon = Icons.Filled.FolderOpen,
            accent = DocsColor,
            titleEn = "Document Center",
            titleTe = "డాక్యుమెంట్లు",
            titleHi = "दस्तावेज़ केंद्र",
            titleKn = "ದಾಖಲೆ ಕೇಂದ್ರ",
            subtitleEn = "Upload, view & export",
            subtitleTe = "అప్‌లోడ్, వీక్షించండి & సేవ్",
            subtitleHi = "अपलोड, देखें और सहेजें",
            subtitleKn = "ಅಪ್‌ಲೋಡ್, ನೋಡಿ ಮತ್ತು ಉಳಿಸಿ",
            destination = CatalogDestination.SectionRoute(ServiceSection.DOCUMENTS)
        ),
        // 20. Weather Alerts
        CatalogService(
            id = "weather",
            icon = Icons.Filled.Cloud,
            accent = Color(0xFF1565C0),
            titleEn = "Weather Alerts",
            titleTe = "వాతావరణ సమాచారం",
            titleHi = "मौसम अलर्ट",
            titleKn = "ಹವಾಮಾನ ಎಚ್ಚರಿಕೆಗಳು",
            subtitleEn = "Official IMD & NDMA alerts",
            subtitleTe = "అధికారిక IMD & NDMA హెచ్చరికలు",
            subtitleHi = "आधिकारिक IMD और NDMA चेतावनी",
            subtitleKn = "ಅಧಿಕೃತ IMD ಮತ್ತು NDMA ಎಚ್ಚರಿಕೆ",
            destination = CatalogDestination.CatalogPage("weather"),
            resources = listOf(
                VerifiedResource(
                    id = "wth_imd",
                    section = ServiceSection.GENERAL,
                    titleEn = "India Meteorological Dept (IMD)",
                    titleTe = "భారత వాతావరణ శాఖ (IMD)",
                    titleHi = "भारत मौसम विज्ञान विभाग (IMD)",
                    titleKn = "ಭಾರತ ಹವಾಮಾನ ಇಲಾಖೆ (IMD)",
                    summaryEn = "Official district forecasts, heatwave, and monsoon warnings.",
                    summaryTe = "అధికారిక వర్షాలు, ఎండలు మరియు తుఫాను హెచ్చరికలు.",
                    summaryHi = "आधिकारिक वर्षा, गर्मी और तूफान चेतावनियां।",
                    summaryKn = "ಅಧಿಕೃತ ಮಳೆ, ಬಿಸಿಲು ಮತ್ತು ಚಂಡಮಾರುತ ಎಚ್ಚರಿಕೆಗಳು.",
                    sourceOrg = "mausam.imd.gov.in",
                    url = "https://mausam.imd.gov.in"
                ),
                VerifiedResource(
                    id = "wth_sachet",
                    section = ServiceSection.SAFETY,
                    titleEn = "NDMA SACHET Disaster Alerts",
                    titleTe = "NDMA సచేత్ (SACHET) విపత్తు అలర్ట్",
                    titleHi = "NDMA सचेत आपदा अलर्ट",
                    titleKn = "NDMA ಸಚೇತ್ ವಿಪತ್ತು ಎಚ್ಚರಿಕೆ",
                    summaryEn = "Official early warning system for floods, cyclones, and disasters.",
                    summaryTe = "వరదలు, తుఫానుల ముందస్తు అధికారిక హెచ్చరికలు.",
                    summaryHi = "बाढ़ और चक्रवात के लिए आधिकारिक पूर्व चेतावनी।",
                    summaryKn = "ಪ್ರವಾಹ ಮತ್ತು ಚಂಡಮಾರುತದ ಅಧಿಕೃತ ಮುನ್ನೆಚ್ಚರಿಕೆ.",
                    sourceOrg = "sachet.ndma.gov.in",
                    url = "https://sachet.ndma.gov.in"
                )
            ),
            promptsEn = listOf(
                "Simple safety precautions during heavy monsoon rain",
                "How to stay safe during summer heatwaves in India?"
            ),
            promptsTe = listOf(
                "భారీ వర్షాల సమయంలో తీసుకోవాల్సిన జాగ్రత్తలు",
                "ఎండాకాలంలో వడదెబ్బ నుండి రక్షించుకునే చిట్కాలు"
            ),
            promptsHi = listOf(
                "तेज़ बारिश के दौरान सुरक्षा के उपाय",
                "गर्मी में लू से बचने के सरल तरीके"
            ),
            promptsKn = listOf(
                "ಭಾರೀ ಮಳೆಯ ಸಮಯದಲ್ಲಿ ಸುರಕ್ಷತಾ ಕ್ರಮಗಳು",
                "ಬೇಸಿಗೆಯ ಬಿಸಿಗಾಳಿಯಿಂದ ರಕ್ಷಣೆ ಪಡೆಯುವುದು ಹೇಗೆ?"
            )
        ),
        // 21. Smart Shopping
        CatalogService(
            id = "shopping",
            icon = Icons.Filled.ShoppingCart,
            accent = Color(0xFF8E24AA),
            titleEn = "Smart Shopping",
            titleTe = "షాపింగ్",
            titleHi = "स्मार्ट शॉपिंग",
            titleKn = "ಸ್ಮಾರ್ಟ್ ಶಾಪಿಂಗ್",
            subtitleEn = "Compare value & stay safe",
            subtitleTe = "జాగ్రత్తగా కొనండి & పోల్చండి",
            subtitleHi = "समझदारी से खरीदें और तुलना करें",
            subtitleKn = "ಹೋಲಿಕೆ ಮಾಡಿ ಮತ್ತು ಸುರಕ್ಷಿತವಾಗಿ ಖರೀದಿಸಿ",
            destination = CatalogDestination.CatalogPage("shopping"),
            resources = listOf(
                VerifiedResource(
                    id = "shp_nch",
                    section = ServiceSection.GENERAL,
                    titleEn = "National Consumer Helpline (1915)",
                    titleTe = "జాతీయ వినియోగదారుల హెల్ప్‌లైన్",
                    titleHi = "राष्ट्रीय उपभोक्ता हेल्पलाइन",
                    titleKn = "ರಾಷ್ಟ್ರೀಯ ಗ್ರಾಹಕ ಸಹಾಯವಾಣಿ",
                    summaryEn = "Official helpline for unfair billing, refunds, and e-commerce issues.",
                    summaryTe = "బిల్లింగ్ మోసాలు మరియు రీఫండ్ సమస్యలకు అధికారిక సహాయం.",
                    summaryHi = "बिलिंग और रिफंड शिकायतों के लिए आधिकारिक हेल्पलाइन।",
                    summaryKn = "ಬಿಲ್ಲಿಂಗ್ ಮತ್ತು ಮರುಪಾವತಿ ದೂರುಗಳಿಗೆ ಅಧಿಕೃತ ಸಹಾಯವಾಣಿ.",
                    sourceOrg = "consumerhelpline.gov.in",
                    url = "https://consumerhelpline.gov.in",
                    phoneNumber = "1915"
                )
            ),
            promptsEn = listOf(
                "Checklist to spot fake online shopping websites",
                "Make a smart monthly grocery list for a family of 4"
            ),
            promptsTe = listOf(
                "నకిలీ ఆన్‌లైన్ షాపింగ్ వెబ్‌సైట్లను గుర్తించే చిట్కాలు",
                "4 మంది కుటుంబానికి నెలవారీ కిరాణా జాబితా"
            ),
            promptsHi = listOf(
                "नकली ऑनलाइन शॉपिंग वेबसाइट कैसे पहचानें?",
                "4 लोगों के परिवार के लिए मासिक राशन सूची"
            ),
            promptsKn = listOf(
                "ನಕಲಿ ಆನ್‌ಲೈನ್ ಶಾಪಿಂಗ್ ವೆಬ್‌ಸೈಟ್ ಗುರುತಿಸುವುದು ಹೇಗೆ?",
                "4 ಜನರ ಕುಟುಂಬಕ್ಕೆ ಮಾಸಿಕ ದಿನಸಿ ಪಟ್ಟಿ"
            )
        ),
        // 22. Community Help
        CatalogService(
            id = "community",
            icon = Icons.Filled.Groups,
            accent = Color(0xFF00695C),
            titleEn = "Community Help",
            titleTe = "ప్రజా సహాయం",
            titleHi = "सामुदायिक सहायता",
            titleKn = "ಸಮುದಾಯ ಸಹಾಯ",
            subtitleEn = "Public grievances & portals",
            subtitleTe = "ప్రజా ఫిర్యాదులు & సహాయం",
            subtitleHi = "जन शिकायत और सहायता पोर्टल",
            subtitleKn = "ಸಾರ್ವಜನಿಕ ದೂರು ಮತ್ತು ಸಹಾಯ",
            destination = CatalogDestination.CatalogPage("community"),
            resources = listOf(
                VerifiedResource(
                    id = "com_cpgrams",
                    section = ServiceSection.SCHEMES,
                    titleEn = "CPGRAMS Public Grievance Portal",
                    titleTe = "CPGRAMS ప్రజా ఫిర్యాదుల పోర్టల్",
                    titleHi = "CPGRAMS जन शिकायत पोर्टल",
                    titleKn = "CPGRAMS ಸಾರ್ವಜನಿಕ ದೂರು ಪೋರ್ಟಲ್",
                    summaryEn = "Official Government of India portal to lodge civic service grievances.",
                    summaryTe = "ప్రభుత్వ సేవలపై అధికారిక ఫిర్యాదు నమోదు పోర్టల్.",
                    summaryHi = "सरकारी सेवाओं के लिए आधिकारिक शिकायत पोर्टल।",
                    summaryKn = "ಸರ್ಕಾರಿ ಸೇವೆಗಳ ಅಧಿಕೃತ ದೂರು ಪೋರ್ಟಲ್.",
                    sourceOrg = "pgportal.gov.in",
                    url = "https://pgportal.gov.in"
                )
            ),
            promptsEn = listOf(
                "Write a polite complaint letter for broken streetlights",
                "How to organize a neighborhood cleanliness drive?"
            ),
            promptsTe = listOf(
                "వీధి దీపాలు పనిచేయకపోతే మునిసిపాలిటీకి లేఖ రాయండి",
                "ప్రాంత పరిశుభ్రత కార్యక్రమాన్ని ఎలా ప్రారంభించాలి?"
            ),
            promptsHi = listOf(
                "खराब स्ट्रीट लाइट की शिकायत का पत्र लिखें",
                "मोहल्ले में स्वच्छता अभियान कैसे शुरू करें?"
            ),
            promptsKn = listOf(
                "ಹಾಳಾದ ಬೀದಿ ದೀಪಗಳ ಬಗ್ಗೆ ದೂರು ಪತ್ರ ಬರೆಯಿರಿ",
                "ಬಡಾವಣೆಯಲ್ಲಿ ಸ್ವಚ್ಛತಾ ಅಭಿಯಾನ ಹೇಗೆ ಮಾಡುವುದು?"
            )
        ),
        // 23. Family Organizer
        CatalogService(
            id = "family",
            icon = Icons.Filled.CalendarMonth,
            accent = Color(0xFFAD1457),
            titleEn = "Family Organizer",
            titleTe = "కుటుంబ నిర్వహణ",
            titleHi = "परिवार आयोजक",
            titleKn = "ಕುಟುಂಬ ನಿರ್ವಹಣೆ",
            subtitleEn = "Routines, meals & checklists",
            subtitleTe = "రోజువారీ పనులు & ప్రణాళిక",
            subtitleHi = "दिनचर्या, भोजन और योजना",
            subtitleKn = "ದಿನಚರಿ, ಆಹಾರ ಮತ್ತು ಪಟ್ಟಿಗಳು",
            destination = CatalogDestination.CatalogPage("family"),
            promptsEn = listOf(
                "Plan a balanced Indian weekly tiffin menu",
                "Create a simple weekend family chores checklist"
            ),
            promptsTe = listOf(
                "వారానికి ఆరోగ్యకరమైన టిఫిన్ మెనూ ఇవ్వండి",
                "కుటుంబం కోసం వారాంతపు పనుల జాబితా తయారు చేయండి"
            ),
            promptsHi = listOf(
                "सप्ताह के लिए संतुलित नाश्ते का मेन्यू बताएं",
                "परिवार के लिए सप्ताहांत काम की सूची बनाएं"
            ),
            promptsKn = listOf(
                "ವಾರದ ಆರೋಗ್ಯಕರ ತಿಂಡಿ ಮೆನು ಸೂಚಿಸಿ",
                "ಕುಟುಂಬಕ್ಕಾಗಿ ವಾರಾಂತ್ಯದ ಕೆಲಸಗಳ ಪಟ್ಟಿ ಮಾಡಿ"
            )
        ),
        // 24. Voice Typing
        CatalogService(
            id = "voice_typing",
            icon = Icons.Filled.KeyboardVoice,
            accent = SapphirePrimary,
            titleEn = "Voice Typing",
            titleTe = "వాయిస్ టైపింగ్",
            titleHi = "वॉइस टाइपिंग",
            titleKn = "ಧ್ವನಿ ಟೈಪಿಂಗ್",
            subtitleEn = "Dictate, copy & save text",
            subtitleTe = "మాట్లాడి టైప్ చేయండి, సేవ్ చేయండి",
            subtitleHi = "बोलकर लिखें, कॉपी और सहेजें",
            subtitleKn = "ಮಾತನಾಡಿ ಟೈಪ್ ಮಾಡಿ ಮತ್ತು ಉಳಿಸಿ",
            destination = CatalogDestination.VoiceTyping
        ),
        // 25. Emergency SOS
        CatalogService(
            id = "sos",
            icon = Icons.Filled.Sos,
            accent = SafetyColor,
            titleEn = "Emergency SOS",
            titleTe = "అత్యవసర సహాయం",
            titleHi = "आपातकालीन SOS",
            titleKn = "ತುರ್ತು SOS",
            subtitleEn = "Dial 112 • 181 • 1098 (No Ads)",
            subtitleTe = "112 • 181 • 1098 (ప్రకటనలు లేవు)",
            subtitleHi = "112 • 181 • 1098 (विज्ञापन रहित)",
            subtitleKn = "112 • 181 • 1098 (ಜಾಹೀರಾತು ರಹಿತ)",
            destination = CatalogDestination.SectionRoute(ServiceSection.SAFETY),
            aiSection = ServiceSection.SAFETY
        )
    )

    fun byId(id: String): CatalogService? = allServices.firstOrNull { it.id == id }

    fun search(query: String): List<CatalogService> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return allServices
        return allServices.filter {
            it.titleEn.lowercase().contains(q) ||
                it.titleTe.lowercase().contains(q) ||
                it.titleHi.lowercase().contains(q) ||
                it.titleKn.lowercase().contains(q) ||
                it.subtitleEn.lowercase().contains(q) ||
                it.subtitleTe.lowercase().contains(q) ||
                it.subtitleHi.lowercase().contains(q) ||
                it.subtitleKn.lowercase().contains(q)
        }
    }
}
