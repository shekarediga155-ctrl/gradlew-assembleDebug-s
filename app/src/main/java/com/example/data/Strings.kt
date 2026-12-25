package com.example.data

import com.example.model.AppLanguage
import com.example.model.ServiceSection

/**
 * Complete English, Telugu, Hindi, and Kannada localized UI strings for SHEKHAR BHAI.
 */
object Strings {

    fun tagline(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Made for India • Useful for Everyone"
        AppLanguage.TELUGU -> "భారతదేశం కోసం • అందరికీ ఉపయోగకరం"
        AppLanguage.HINDI -> "भारत के लिए निर्मित • सभी के लिए उपयोगी"
        AppLanguage.KANNADA -> "ಭಾರತಕ್ಕಾಗಿ ನಿರ್ಮಿತ • ಎಲ್ಲರಿಗೂ ಉಪಯುಕ್ತ"
    }

    fun greeting(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Namaste! How can I help you today?"
        AppLanguage.TELUGU -> "నమస్కారం! ఈరోజు మీకు ఎలా సహాయం చేయగలను?"
        AppLanguage.HINDI -> "नमस्ते! आज मैं आपकी क्या सहायता कर सकता हूँ?"
        AppLanguage.KANNADA -> "ನಮಸ್ಕಾರ! ಇಂದು ನಾನು ನಿಮಗೆ ಹೇಗೆ ಸಹಾಯ ಮಾಡಲಿ?"
    }

    fun navHome(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Home"
        AppLanguage.TELUGU -> "హోమ్"
        AppLanguage.HINDI -> "होम"
        AppLanguage.KANNADA -> "ಮುಖಪುಟ"
    }

    fun navChat(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "AI Chat"
        AppLanguage.TELUGU -> "AI చాట్"
        AppLanguage.HINDI -> "AI चैट"
        AppLanguage.KANNADA -> "AI ಚಾಟ್"
    }

    fun navServices(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Services"
        AppLanguage.TELUGU -> "సేవలు"
        AppLanguage.HINDI -> "सेवाएं"
        AppLanguage.KANNADA -> "ಸೇವೆಗಳು"
    }

    fun navSettings(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Privacy"
        AppLanguage.TELUGU -> "గోప్యత"
        AppLanguage.HINDI -> "गोपनीयता"
        AppLanguage.KANNADA -> "ಗೌಪ್ಯತೆ"
    }

    fun askAi(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Ask AI Chat"
        AppLanguage.TELUGU -> "AI చాట్ అడగండి"
        AppLanguage.HINDI -> "AI चैट से पूछें"
        AppLanguage.KANNADA -> "AI ಚಾಟ್ ಕೇಳಿ"
    }

    fun voiceAssistant(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Voice Assistant"
        AppLanguage.TELUGU -> "వాయిస్ అసిస్టెంట్"
        AppLanguage.HINDI -> "वॉइस असिस्टेंट"
        AppLanguage.KANNADA -> "ಧ್ವನಿ ಸಹಾಯಕ"
    }

    fun searchHint(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Search schemes, jobs, lessons, safety..."
        AppLanguage.TELUGU -> "పథకాలు, ఉద్యోగాలు, పాఠాలు, భద్రత వెతకండి..."
        AppLanguage.HINDI -> "योजनाएं, नौकरियां, पाठ, सुरक्षा खोजें..."
        AppLanguage.KANNADA -> "ಯೋಜನೆಗಳು, ಉದ್ಯೋಗಗಳು, ಪಾಠಗಳು, ಸುರಕ್ಷತೆ ಹುಡುಕಿ..."
    }

    fun chooseLanguage(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Language"
        AppLanguage.TELUGU -> "భాష"
        AppLanguage.HINDI -> "भाषा"
        AppLanguage.KANNADA -> "ಭಾಷೆ"
    }

    fun mainServices(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Essential Services"
        AppLanguage.TELUGU -> "ముఖ్యమైన సేవలు"
        AppLanguage.HINDI -> "मुख्य सेवाएं"
        AppLanguage.KANNADA -> "ಮುಖ್ಯ ಸೇವೆಗಳು"
    }

    fun sectionTitle(section: ServiceSection, l: AppLanguage): String = when (section) {
        ServiceSection.GENERAL -> when (l) {
            AppLanguage.ENGLISH -> "General AI"
            AppLanguage.TELUGU -> "సాధారణ AI"
            AppLanguage.HINDI -> "सामान्य AI"
            AppLanguage.KANNADA -> "ಸಾಮಾನ್ಯ AI"
        }
        ServiceSection.EDUCATION -> when (l) {
            AppLanguage.ENGLISH -> "Education"
            AppLanguage.TELUGU -> "విద్య"
            AppLanguage.HINDI -> "शिक्षा"
            AppLanguage.KANNADA -> "ಶಿಕ್ಷಣ"
        }
        ServiceSection.JOBS -> when (l) {
            AppLanguage.ENGLISH -> "Jobs & Skills"
            AppLanguage.TELUGU -> "ఉద్యోగాలు"
            AppLanguage.HINDI -> "रोजगार"
            AppLanguage.KANNADA -> "ಉದ್ಯೋಗಗಳು"
        }
        ServiceSection.SCHEMES -> when (l) {
            AppLanguage.ENGLISH -> "Govt Schemes"
            AppLanguage.TELUGU -> "ప్రభుత్వ పథకాలు"
            AppLanguage.HINDI -> "सरकारी योजनाएं"
            AppLanguage.KANNADA -> "ಸರ್ಕಾರಿ ಯೋಜನೆಗಳು"
        }
        ServiceSection.SAFETY -> when (l) {
            AppLanguage.ENGLISH -> "Women & Child Safety"
            AppLanguage.TELUGU -> "మహిళలు & పిల్లల భద్రత"
            AppLanguage.HINDI -> "महिला एवं बाल सुरक्षा"
            AppLanguage.KANNADA -> "ಮಹಿಳಾ ಮತ್ತು ಮಕ್ಕಳ ಸುರಕ್ಷತೆ"
        }
        ServiceSection.HEALTH -> when (l) {
            AppLanguage.ENGLISH -> "Health Info"
            AppLanguage.TELUGU -> "ఆరోగ్య సమాచారం"
            AppLanguage.HINDI -> "स्वास्थ्य जानकारी"
            AppLanguage.KANNADA -> "ಆರೋಗ್ಯ ಮಾಹಿತಿ"
        }
        ServiceSection.MEDIA -> when (l) {
            AppLanguage.ENGLISH -> "Photos & Videos"
            AppLanguage.TELUGU -> "ఫోటోలు & వీడియోలు"
            AppLanguage.HINDI -> "फ़ोटो और वीडियो"
            AppLanguage.KANNADA -> "ಫೋಟೋಗಳು ಮತ್ತು ವೀಡಿಯೊಗಳು"
        }
        ServiceSection.DOCUMENTS -> when (l) {
            AppLanguage.ENGLISH -> "Documents"
            AppLanguage.TELUGU -> "పత్రాలు"
            AppLanguage.HINDI -> "दस्तावेज़"
            AppLanguage.KANNADA -> "ದಾಖಲೆಗಳು"
        }
    }

    fun sectionSubtitle(section: ServiceSection, l: AppLanguage): String = when (section) {
        ServiceSection.GENERAL -> when (l) {
            AppLanguage.ENGLISH -> "Ask anything in Telugu, Hindi, Kannada, or English"
            AppLanguage.TELUGU -> "తెలుగు, హిందీ, కన్నడ లేదా ఇంగ్లీషులో ఏదైనా అడగండి"
            AppLanguage.HINDI -> "तेलुगु, हिंदी, कन्नड़ या अंग्रेजी में कुछ भी पूछें"
            AppLanguage.KANNADA -> "ತೆಲುಗು, ಹಿಂದಿ, ಕನ್ನಡ ಅಥವಾ ಇಂಗ್ಲಿಷ್‌ನಲ್ಲಿ ಏನು ಬೇಕಾದರೂ ಕೇಳಿ"
        }
        ServiceSection.EDUCATION -> when (l) {
            AppLanguage.ENGLISH -> "Lessons, subjects & scholarships"
            AppLanguage.TELUGU -> "పాఠాలు, సబ్జెక్టులు & స్కాలర్‌షిప్‌లు"
            AppLanguage.HINDI -> "पाठ, विषय और छात्रवृत्ति"
            AppLanguage.KANNADA -> "ಪಾಠಗಳು, ವಿಷಯಗಳು ಮತ್ತು ವಿದ್ಯಾರ್ಥಿವೇತನ"
        }
        ServiceSection.JOBS -> when (l) {
            AppLanguage.ENGLISH -> "Govt exams, careers & skills"
            AppLanguage.TELUGU -> "ప్రభుత్వ పరీక్షలు, కెరీర్ & నైపుణ్యాలు"
            AppLanguage.HINDI -> "सरकारी परीक्षाएं, करियर और कौशल"
            AppLanguage.KANNADA -> "ಸರ್ಕಾರಿ ಪರೀಕ್ಷೆಗಳು, ವೃತ್ತಿ ಮತ್ತು ಕೌಶಲ್ಯ"
        }
        ServiceSection.SCHEMES -> when (l) {
            AppLanguage.ENGLISH -> "Eligibility & official portals"
            AppLanguage.TELUGU -> "అర్హత & అధికారిక పోర్టల్‌లు"
            AppLanguage.HINDI -> "पात्रता और आधिकारिक पोर्टल"
            AppLanguage.KANNADA -> "ಅರ್ಹತೆ ಮತ್ತು ಅಧಿಕೃತ ಪೋರ್ಟಲ್‌ಗಳು"
        }
        ServiceSection.SAFETY -> when (l) {
            AppLanguage.ENGLISH -> "24x7 helplines & support"
            AppLanguage.TELUGU -> "24x7 హెల్ప్‌లైన్లు & రక్షణ"
            AppLanguage.HINDI -> "24x7 हेल्पलाइन और सहायता"
            AppLanguage.KANNADA -> "24x7 ಸಹಾಯವಾಣಿಗಳು ಮತ್ತು ಬೆಂಬಲ"
        }
        ServiceSection.HEALTH -> when (l) {
            AppLanguage.ENGLISH -> "Guidance & official care"
            AppLanguage.TELUGU -> "ఆరోగ్య సూచనలు & డాక్టర్ సలహా"
            AppLanguage.HINDI -> "स्वास्थ्य जानकारी और डॉक्टर परामर्श"
            AppLanguage.KANNADA -> "ಆರೋಗ್ಯ ಮಾರ್ಗದರ್ಶನ ಮತ್ತು ವೈದ್ಯರ ಸಲಹೆ"
        }
        ServiceSection.MEDIA -> when (l) {
            AppLanguage.ENGLISH -> "Select, edit & save media"
            AppLanguage.TELUGU -> "ఎంచుకోండి, సవరించండి & సేవ్ చేయండి"
            AppLanguage.HINDI -> "चुनें, संपादित करें और सहेजें"
            AppLanguage.KANNADA -> "ಆಯ್ಕೆಮಾಡಿ, ಸಂಪಾದಿಸಿ ಮತ್ತು ಉಳಿಸಿ"
        }
        ServiceSection.DOCUMENTS -> when (l) {
            AppLanguage.ENGLISH -> "Upload, view & export files"
            AppLanguage.TELUGU -> "ఫైళ్ళను అప్‌లోడ్, వీక్షించండి & సేవ్ చేయండి"
            AppLanguage.HINDI -> "फ़ाइलें अपलोड, देखें और सहेजें"
            AppLanguage.KANNADA -> "ಫೈಲ್‌ಗಳನ್ನು ಅಪ್‌ಲೋಡ್ ಮಾಡಿ, ನೋಡಿ ಮತ್ತು ಉಳಿಸಿ"
        }
    }

    fun badgeVerified(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Verified Official Source"
        AppLanguage.TELUGU -> "ధృవీకరించిన అధికారిక మూలం"
        AppLanguage.HINDI -> "सत्यापित आधिकारिक स्रोत"
        AppLanguage.KANNADA -> "ದೃಢೀಕರಿಸಿದ ಅಧಿಕೃತ ಮೂಲ"
    }

    fun badgeAiGenerated(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "AI-Generated Answer"
        AppLanguage.TELUGU -> "AI రూపొందించిన సమాధానం"
        AppLanguage.HINDI -> "AI द्वारा निर्मित उत्तर"
        AppLanguage.KANNADA -> "AI ರಚಿಸಿದ ಉತ್ತರ"
    }

    fun openPortal(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Open Official Portal"
        AppLanguage.TELUGU -> "అధికారిక వెబ్‌సైట్ తెరవండి"
        AppLanguage.HINDI -> "आधिकारिक पोर्टल खोलें"
        AppLanguage.KANNADA -> "ಅಧಿಕೃತ ಪೋರ್ಟಲ್ ತೆರೆಯಿರಿ"
    }

    fun callNow(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Call"
        AppLanguage.TELUGU -> "కాల్ చేయండి"
        AppLanguage.HINDI -> "कॉल करें"
        AppLanguage.KANNADA -> "ಕರೆ ಮಾಡಿ"
    }

    fun typeMessageHint(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Type your question..."
        AppLanguage.TELUGU -> "మీ ప్రశ్నను ఇక్కడ టైప్ చేయండి..."
        AppLanguage.HINDI -> "अपना प्रश्न यहाँ लिखें..."
        AppLanguage.KANNADA -> "ನಿಮ್ಮ ಪ್ರಶ್ನೆಯನ್ನು ಇಲ್ಲಿ ಟೈಪ್ ಮಾಡಿ..."
    }

    fun quickPrompts(section: ServiceSection, l: AppLanguage): List<String> = when (section) {
        ServiceSection.EDUCATION -> when (l) {
            AppLanguage.ENGLISH -> listOf(
                "Explain Newton's three laws simply",
                "Tips to prepare for Class 10 Board exams",
                "How to apply for National Scholarship Portal?"
            )
            AppLanguage.TELUGU -> listOf(
                "న్యూటన్ మూడు నియమాలను సులభంగా వివరించండి",
                "10వ తరగతి పరీక్షలకు సిద్ధమయ్యే చిట్కాలు",
                "జాతీయ స్కాలర్‌షిప్ పోర్టల్‌లో ఎలా దరఖాస్తు చేయాలి?"
            )
            AppLanguage.HINDI -> listOf(
                "न्यूटन के तीनों नियम सरल भाषा में समझाएं",
                "कक्षा 10 बोर्ड परीक्षा की तैयारी के सुझाव",
                "राष्ट्रीय छात्रवृत्ति पोर्टल पर आवेदन कैसे करें?"
            )
            AppLanguage.KANNADA -> listOf(
                "ನ್ಯೂಟನ್‌ರ ಮೂರು ನಿಯಮಗಳನ್ನು ಸರಳವಾಗಿ ವಿವರಿಸಿ",
                "SSLC / 10ನೇ ತರಗತಿ ಪರೀಕ್ಷೆಗೆ ತಯಾರಿ ಸಲಹೆಗಳು",
                "ರಾಷ್ಟ್ರೀಯ ವಿದ್ಯಾರ್ಥಿವೇತನ ಪೋರ್ಟಲ್‌ನಲ್ಲಿ ಅರ್ಜಿ ಸಲ್ಲಿಸುವುದು ಹೇಗೆ?"
            )
        }
        ServiceSection.JOBS -> when (l) {
            AppLanguage.ENGLISH -> listOf(
                "How to prepare for SSC CHSL exam?",
                "Write a simple fresher resume outline",
                "Free government skill training programs"
            )
            AppLanguage.TELUGU -> listOf(
                "SSC CHSL పరీక్షకు ఎలా సిద్ధం కావాలి?",
                "ఫ్రెషర్ రెజ్యూమ్ కోసం సులభమైన ఫార్మాట్ ఇవ్వండి",
                "ఉచిత ప్రభుత్వ నైపుణ్య శిక్షణ కార్యక్రమాలు"
            )
            AppLanguage.HINDI -> listOf(
                "SSC CHSL परीक्षा की तैयारी कैसे करें?",
                "फ्रेशर के लिए सरल रिज्यूमे प्रारूप बताएं",
                "निःशुल्क सरकारी कौशल प्रशिक्षण कार्यक्रम"
            )
            AppLanguage.KANNADA -> listOf(
                "SSC CHSL ಪರೀಕ್ಷೆಗೆ ಹೇಗೆ ತಯಾರಾಗುವುದು?",
                "ಹೊಸಬರಿಗೆ ಸರಳ ರೆಸ್ಯೂಮ್ ಮಾದರಿ ನೀಡಿ",
                "ಉಚಿತ ಸರ್ಕಾರಿ ಕೌಶಲ್ಯ ತರಬೇತಿ ಕಾರ್ಯಕ್ರಮಗಳು"
            )
        }
        ServiceSection.SCHEMES -> when (l) {
            AppLanguage.ENGLISH -> listOf(
                "Who is eligible for PM-KISAN scheme?",
                "How to download documents from DigiLocker?",
                "Explain Ayushman Bharat health card benefits"
            )
            AppLanguage.TELUGU -> listOf(
                "పీఎం-కిసాన్ పథకానికి ఎవరు అర్హులు?",
                "డిజీలాకర్ నుండి పత్రాలు ఎలా డౌన్‌లోడ్ చేయాలి?",
                "ఆయుష్మాన్ భారత్ ఆరోగ్య కార్డు ప్రయోజనాలు"
            )
            AppLanguage.HINDI -> listOf(
                "पीएम-किसान योजना के लिए कौन पात्र है?",
                "डिजिलॉकर से दस्तावेज़ कैसे डाउनलोड करें?",
                "आयुष्मान भारत स्वास्थ्य कार्ड के लाभ बताएं"
            )
            AppLanguage.KANNADA -> listOf(
                "ಪಿಎಂ-ಕಿಸಾನ್ ಯೋಜನೆಗೆ ಯಾರು ಅರ್ಹರು?",
                "ಡಿಜಿಲಾಕರ್‌ನಿಂದ ದಾಖಲೆಗಳನ್ನು ಡೌನ್‌ಲೋಡ್ ಮಾಡುವುದು ಹೇಗೆ?",
                "ಆಯುಷ್ಮಾನ್ ಭಾರತ್ ಆರೋಗ್ಯ ಕಾರ್ಡ್ ಪ್ರಯೋಜನಗಳನ್ನು ವಿವರಿಸಿ"
            )
        }
        ServiceSection.SAFETY -> when (l) {
            AppLanguage.ENGLISH -> listOf(
                "How to stay safe when travelling alone?",
                "How to report an online scam safely?",
                "Safety checklist for children using phones"
            )
            AppLanguage.TELUGU -> listOf(
                "ఒంటరిగా ప్రయాణిస్తున్నప్పుడు భద్రత చిట్కాలు",
                "ఆన్‌లైన్ మోసాన్ని సురక్షితంగా ఎలా ఫిర్యాదు చేయాలి?",
                "పిల్లలు ఫోన్ వాడేటప్పుడు భద్రతా సూచనలు"
            )
            AppLanguage.HINDI -> listOf(
                "अकेले यात्रा करते समय सुरक्षा के उपाय",
                "ऑनलाइन धोखाधड़ी की सुरक्षित रिपोर्ट कैसे करें?",
                "बच्चों के सुरक्षित फोन उपयोग के लिए सुझाव"
            )
            AppLanguage.KANNADA -> listOf(
                "ಒಬ್ಬರೇ ಪ್ರಯಾಣಿಸುವಾಗ ಸುರಕ್ಷಿತವಾಗಿರುವುದು ಹೇಗೆ?",
                "ಆನ್‌ಲೈನ್ ವಂಚನೆಯನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ವರದಿ ಮಾಡುವುದು ಹೇಗೆ?",
                "ಮಕ್ಕಳು ಫೋನ್ ಬಳಸುವಾಗ ಸುರಕ್ಷತಾ ಸಲಹೆಗಳು"
            )
        }
        ServiceSection.HEALTH -> when (l) {
            AppLanguage.ENGLISH -> listOf(
                "Daily hydration and balanced diet tips",
                "Simple stretches for senior citizens",
                "When should someone visit a doctor for fever?"
            )
            AppLanguage.TELUGU -> listOf(
                "ప్రతిరోజూ తగినంత నీరు, సమతుల్య ఆహార చిట్కాలు",
                "సీనియర్ సిటిజన్లకు సులభమైన వ్యాయామాలు",
                "జ్వరం వచ్చినప్పుడు ఎప్పుడు డాక్టర్‌ను సంప్రదించాలి?"
            )
            AppLanguage.HINDI -> listOf(
                "रोज़ाना पानी और संतुलित आहार के सुझाव",
                "वरिष्ठ नागरिकों के लिए सरल व्यायाम",
                "बुखार होने पर डॉक्टर से कब मिलना चाहिए?"
            )
            AppLanguage.KANNADA -> listOf(
                "ಪ್ರತಿದಿನ ಸಾಕಷ್ಟು ನೀರು ಮತ್ತು ಸಮತೋಲಿತ ಆಹಾರ ಸಲಹೆಗಳು",
                "ಹಿರಿಯ ನಾಗರಿಕರಿಗೆ ಸರಳ ವ್ಯಾಯಾಮಗಳು",
                "ಜ್ವರ ಬಂದಾಗ ವೈದ್ಯರನ್ನು ಯಾವಾಗ ಭೇಟಿ ಮಾಡಬೇಕು?"
            )
        }
        else -> when (l) {
            AppLanguage.ENGLISH -> listOf(
                "Help me write a formal leave letter",
                "Explain PM-KISAN scheme in simple words",
                "Teach me 5 useful spoken English phrases"
            )
            AppLanguage.TELUGU -> listOf(
                "అధికారిక సెలవు లేఖ రాయడంలో సహాయం చేయండి",
                "పీఎం-కిసాన్ పథకాన్ని సులభంగా వివరించండి",
                "రోజువారీ ఉపయోగపడే 5 ఇంగ్లీష్ వాక్యాలు నేర్పండి"
            )
            AppLanguage.HINDI -> listOf(
                "छुट्टी के लिए एक औपचारिक पत्र लिखने में मदद करें",
                "पीएम-किसान योजना को सरल शब्दों में समझाएं",
                "दैनिक जीवन के 5 उपयोगी अंग्रेजी वाक्य सिखाएं"
            )
            AppLanguage.KANNADA -> listOf(
                "ರಜೆಗಾಗಿ ಔಪಚಾರಿಕ ಪತ್ರ ಬರೆಯಲು ಸಹಾಯ ಮಾಡಿ",
                "ಪಿಎಂ-ಕಿಸಾನ್ ಯೋಜನೆಯನ್ನು ಸರಳವಾಗಿ ವಿವರಿಸಿ",
                "ದಿನನಿತ್ಯ ಉಪಯುಕ್ತ 5 ಇಂಗ್ಲಿಷ್ ವಾಕ್ಯಗಳನ್ನು ಕಲಿಸಿ"
            )
        }
    }

    fun safetyDisclaimer(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Important: SHEKHAR BHAI provides guidance and official contact links only. It does NOT replace police, ambulance, or emergency services. In immediate danger, dial 112 right away."
        AppLanguage.TELUGU -> "ముఖ్య గమనిక: SHEKHAR BHAI కేవలం మార్గదర్శనం మరియు అధికారిక నంబర్లను మాత్రమే అందిస్తుంది. ఇది పోలీసు లేదా అత్యవసర సేవలకు ప్రత్యామ్నాయం కాదు. తక్షణ ప్రమాదంలో ఉంటే వెంటనే 112 కు కాల్ చేయండి."
        AppLanguage.HINDI -> "महत्वपूर्ण: SHEKHAR BHAI केवल मार्गदर्शन और आधिकारिक संपर्क प्रदान करता है। यह पुलिस या आपातकालीन सेवाओं का विकल्प नहीं है। तुरंत खतरे में 112 पर कॉल करें।"
        AppLanguage.KANNADA -> "ಮುಖ್ಯ ಸೂಚನೆ: SHEKHAR BHAI ಕೇವಲ ಮಾರ್ಗದರ್ಶನ ಮತ್ತು ಅಧಿಕೃತ ಸಂಪರ್ಕಗಳನ್ನು ಮಾತ್ರ ನೀಡುತ್ತದೆ. ಇದು ಪೊಲೀಸ್ ಅಥವಾ ತುರ್ತು ಸೇವೆಗಳಿಗೆ ಪರ್ಯಾಯವಲ್ಲ. ತಕ್ಷಣದ ಅಪಾಯದಲ್ಲಿ 112 ಗೆ ಕರೆ ಮಾಡಿ."
    }

    fun healthDisclaimer(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "General health information only — not a medical diagnosis or prescription. Please consult a qualified doctor or use free official eSanjeevani telemedicine for medical advice."
        AppLanguage.TELUGU -> "ఇది సాధారణ ఆరోగ్య సమాచారం మాత్రమే — వైద్య నిర్ధారణ కాదు. దయచేసి అర్హత గల డాక్టర్‌ను సంప్రదించండి లేదా ఉచిత ఇ-సంజీవని సేవను ఉపయోగించండి."
        AppLanguage.HINDI -> "यह केवल सामान्य स्वास्थ्य जानकारी है — चिकित्सा निदान नहीं। कृपया योग्य डॉक्टर से परामर्श लें या निःशुल्क ई-संजीवनी सेवा का उपयोग करें।"
        AppLanguage.KANNADA -> "ಇದು ಕೇವಲ ಸಾಮಾನ್ಯ ಆರೋಗ್ಯ ಮಾಹಿತಿ — ವೈದ್ಯಕೀಯ ರೋಗನಿರ್ಣಯವಲ್ಲ. ದಯವಿಟ್ಟು ಅರ್ಹ ವೈದ್ಯರನ್ನು ಸಂಪರ್ಕಿಸಿ ಅಥವಾ ಉಚಿತ ಇ-ಸಂಜೀವಿನಿ ಸೇವೆಯನ್ನು ಬಳಸಿ."
    }

    fun privacyAndPlans(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Privacy & Plans"
        AppLanguage.TELUGU -> "గోప్యత & ప్లాన్లు"
        AppLanguage.HINDI -> "गोपनीयता एवं प्लान"
        AppLanguage.KANNADA -> "ಗೌಪ್ಯತೆ ಮತ್ತು ಯೋಜನೆಗಳು"
    }

    fun freeAndPremium(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Free & Optional Premium"
        AppLanguage.TELUGU -> "ఉచిత & ఐచ్ఛిక ప్రీమియం"
        AppLanguage.HINDI -> "निःशुल्क और वैकल्पिक प्रीमियम"
        AppLanguage.KANNADA -> "ಉಚಿತ ಮತ್ತು ಐಚ್ಛಿಕ ಪ್ರೀಮಿಯಂ"
    }

    fun emergencyQuickLabel(l: AppLanguage) = when (l) {
        AppLanguage.ENGLISH -> "Emergency Helplines (No Ads)"
        AppLanguage.TELUGU -> "అత్యవసర హెల్ప్‌లైన్లు (ప్రకటనలు లేవు)"
        AppLanguage.HINDI -> "आपातकालीन हेल्पलाइन (विज्ञापन रहित)"
        AppLanguage.KANNADA -> "ತುರ್ತು ಸಹಾಯವಾಣಿಗಳು (ಜಾಹೀರಾತು ರಹಿತ)"
    }
}
