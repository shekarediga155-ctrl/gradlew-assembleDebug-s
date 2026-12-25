package com.example.data

import com.example.model.ServiceSection
import com.example.model.VerifiedResource

/**
 * Verified official Indian public portals and national emergency helplines.
 * Every entry corresponds to an authentic Government of India / statutory service.
 */
object VerifiedResources {

    val emergencyHelplines: List<VerifiedResource> = listOf(
        VerifiedResource(
            id = "help_112",
            section = ServiceSection.SAFETY,
            titleEn = "Emergency Response (ERSS)",
            titleTe = "జాతీయ అత్యవసర సేవ (ERSS)",
            titleHi = "राष्ट्रीय आपातकालीन सेवा (ERSS)",
            titleKn = "ರಾಷ್ಟ್ರೀಯ ತುರ್ತು ಸೇವೆ (ERSS)",
            summaryEn = "Single pan-India number for Police, Fire, Ambulance & immediate distress.",
            summaryTe = "పోలీసు, అగ్నిమాపక, అంబులెన్స్ కోసం దేశవ్యాప్త ఏకైక అత్యవసర నంబర్.",
            summaryHi = "पुलिस, दमकल और एम्बुलेंस के लिए देशव्यापी एकल आपातकालीन नंबर।",
            summaryKn = "ಪೊಲೀಸ್, ಅಗ್ನಿಶಾಮಕ ಮತ್ತು ಆಂಬ್ಯುಲೆನ್ಸ್‌ಗಾಗಿ ದೇಶಾದ್ಯಂತ ಒಂದೇ ತುರ್ತು ಸಂಖ್ಯೆ.",
            sourceOrg = "Ministry of Home Affairs • 112.gov.in",
            url = "https://112.gov.in",
            phoneNumber = "112"
        ),
        VerifiedResource(
            id = "help_181",
            section = ServiceSection.SAFETY,
            titleEn = "Women Helpline (24x7)",
            titleTe = "మహిళా హెల్ప్‌లైన్ (24x7)",
            titleHi = "महिला हेल्पलाइन (24x7)",
            titleKn = "ಮಹಿಳಾ ಸಹಾಯವಾಣಿ (24x7)",
            summaryEn = "Confidential toll-free support and guidance for women in distress.",
            summaryTe = "ఆపదలో ఉన్న మహిళలకు ఉచిత, గోప్యమైన సహాయం మరియు మార్గదర్శనం.",
            summaryHi = "संकट में महिलाओं के लिए निःशुल्क एवं गोपनीय सहायता।",
            summaryKn = "ಸಂಕಷ್ಟದಲ್ಲಿರುವ ಮಹಿಳೆಯರಿಗೆ ಉಚಿತ ಮತ್ತು ಗೌಪ್ಯ ಸಹಾಯ ಹಾಗೂ ಮಾರ್ಗದರ್ಶನ.",
            sourceOrg = "Ministry of Women & Child Development",
            phoneNumber = "181"
        ),
        VerifiedResource(
            id = "help_1098",
            section = ServiceSection.SAFETY,
            titleEn = "Childline India (24x7)",
            titleTe = "చైల్డ్‌లైన్ ఇండియా (24x7)",
            titleHi = "चाइल्डलाइन इंडिया (24x7)",
            titleKn = "ಚೈಲ್ಡ್‌ಲೈನ್ ಇಂಡಿಯಾ (24x7)",
            summaryEn = "Free emergency phone outreach for children needing care and protection.",
            summaryTe = "రక్షణ మరియు సంరక్షణ అవసరమైన పిల్లల కోసం ఉచిత అత్యవసర సేవ.",
            summaryHi = "सुरक्षा और देखभाल की आवश्यकता वाले बच्चों के लिए निःशुल्क सेवा।",
            summaryKn = "ರಕ್ಷಣೆ ಮತ್ತು ಕಾಳಜಿ ಅಗತ್ಯವಿರುವ ಮಕ್ಕಳಿಗಾಗಿ ಉಚಿತ ತುರ್ತು ಸೇವೆ.",
            sourceOrg = "Ministry of Women & Child Development",
            phoneNumber = "1098"
        ),
        VerifiedResource(
            id = "help_1930",
            section = ServiceSection.SAFETY,
            titleEn = "Cyber Crime Helpline",
            titleTe = "సైబర్ క్రైమ్ హెల్ప్‌లైన్",
            titleHi = "साइबर अपराध हेल्पलाइन",
            titleKn = "ಸೈಬರ್ ಅಪರಾಧ ಸಹಾಯವಾಣಿ",
            summaryEn = "Report online financial fraud, harassment, or cyber threats immediately.",
            summaryTe = "ఆన్‌లైన్ మోసాలు, వేధింపులు లేదా సైబర్ నేరాలను వెంటనే ఫిర్యాదు చేయండి.",
            summaryHi = "ऑनलाइन धोखाधड़ी, उत्पीड़न या साइबर अपराध की तुरंत रिपोर्ट करें।",
            summaryKn = "ಆನ್‌ಲೈನ್ ವಂಚನೆ, ಕಿರುಕುಳ ಅಥವಾ ಸೈಬರ್ ಅಪರಾಧಗಳನ್ನು ತಕ್ಷಣ ವರದಿ ಮಾಡಿ.",
            sourceOrg = "cybercrime.gov.in",
            url = "https://cybercrime.gov.in",
            phoneNumber = "1930"
        ),
        VerifiedResource(
            id = "help_100",
            section = ServiceSection.SAFETY,
            titleEn = "Police Control Room",
            titleTe = "పోలీసు కంట్రోల్ రూమ్",
            titleHi = "पुलिस नियंत्रण कक्ष",
            titleKn = "ಪೊಲೀಸ್ ನಿಯಂತ್ರಣ ಕೊಠಡಿ",
            summaryEn = "Direct police emergency assistance across Indian states.",
            summaryTe = "తక్షణ పోలీసు సహాయం కోసం సంప్రదించండి.",
            summaryHi = "तत्काल पुलिस सहायता के लिए संपर्क करें।",
            summaryKn = "ತಕ್ಷಣದ ಪೊಲೀಸ್ ಸಹಾಯಕ್ಕಾಗಿ ಸಂಪರ್ಕಿಸಿ.",
            sourceOrg = "State Police Services",
            phoneNumber = "100"
        ),
        VerifiedResource(
            id = "help_108",
            section = ServiceSection.SAFETY,
            titleEn = "Ambulance Emergency",
            titleTe = "అంబులెన్స్ అత్యవసర సేవ",
            titleHi = "एम्बुलेंस आपातकालीन सेवा",
            titleKn = "ಆಂಬ್ಯುಲೆನ್ಸ್ ತುರ್ತು ಸೇವೆ",
            summaryEn = "Emergency medical transport across India (also 102 for maternal care).",
            summaryTe = "అత్యవసర వైద్య అంబులెన్స్ సేవ (గర్భవతులకు 102 కూడా అందుబాటులో ఉంది).",
            summaryHi = "आपातकालीन चिकित्सा परिवहन (मातृ सेवा के लिए 102)।",
            summaryKn = "ತುರ್ತು ವೈದ್ಯಕೀಯ ಆಂಬ್ಯುಲೆನ್ಸ್ ಸೇವೆ (ತಾಯಂದಿರ ಸೇವೆಗೆ 102 ಸಹ ಲಭ್ಯ).",
            sourceOrg = "National Health Mission",
            phoneNumber = "108"
        ),
        VerifiedResource(
            id = "help_ncw",
            section = ServiceSection.SAFETY,
            titleEn = "NCW Women Support Line",
            titleTe = "జాతీయ మహిళా కమిషన్",
            titleHi = "राष्ट्रीय महिला आयोग",
            titleKn = "ರಾಷ್ಟ್ರೀಯ ಮಹಿಳಾ ಆಯೋಗ",
            summaryEn = "24x7 National Commission for Women support for domestic violence & rights.",
            summaryTe = "గృహ హింస మరియు మహిళల హక్కుల కోసం 24x7 మద్దతు లైన్.",
            summaryHi = "घरेलू हिंसा और महिला अधिकारों के लिए 24x7 सहायता।",
            summaryKn = "ಕೌಟುಂಬಿಕ ಹಿಂಸೆ ಮತ್ತು ಮಹಿಳಾ ಹಕ್ಕುಗಳಿಗಾಗಿ 24x7 ಬೆಂಬಲ.",
            sourceOrg = "ncw.nic.in",
            url = "https://ncw.nic.in",
            phoneNumber = "7827170170"
        ),
        VerifiedResource(
            id = "help_14416",
            section = ServiceSection.SAFETY,
            titleEn = "Tele-MANAS Mental Health",
            titleTe = "టెలి-మానస్ మానసిక ఆరోగ్య సేవ",
            titleHi = "टेली-मानस मानसिक स्वास्थ्य सेवा",
            titleKn = "ಟೆಲಿ-ಮಾನಸ್ ಮಾನಸಿಕ ಆರೋಗ್ಯ ಸೇವೆ",
            summaryEn = "Free 24x7 confidential mental health counselling in regional languages.",
            summaryTe = "తెలుగు సహా ప్రాంతీయ భాషలలో ఉచిత 24x7 మానసిక ఆరోగ్య కౌన్సెలింగ్.",
            summaryHi = "क्षेत्रीय भाषाओं में निःशुल्क 24x7 मानसिक स्वास्थ्य परामर्श।",
            summaryKn = "ಕನ್ನಡ ಸೇರಿದಂತೆ ಪ್ರಾದೇಶಿಕ ಭಾಷೆಗಳಲ್ಲಿ ಉಚಿತ 24x7 ಮಾನಸಿಕ ಆರೋಗ್ಯ ಸಮಾಲೋಚನೆ.",
            sourceOrg = "telemanas.mohfw.gov.in",
            url = "https://telemanas.mohfw.gov.in",
            phoneNumber = "14416"
        )
    )

    val allPortalResources: List<VerifiedResource> = listOf(
        // EDUCATION
        VerifiedResource(
            id = "edu_diksha",
            section = ServiceSection.EDUCATION,
            titleEn = "DIKSHA Digital Platform",
            titleTe = "దీక్షా (DIKSHA) డిజిటల్ వేదిక",
            titleHi = "दीक्षा (DIKSHA) डिजिटल प्लेटफॉर्म",
            titleKn = "ದೀಕ್ಷಾ (DIKSHA) ಡಿಜಿಟಲ್ ವೇದಿಕೆ",
            summaryEn = "Free NCERT & State Board textbooks, videos, and quizzes in Indian languages.",
            summaryTe = "భారతీయ భాషలలో ఉచిత పాఠ్యపుస్తకాలు, వీడియోలు మరియు క్విజ్‌లు.",
            summaryHi = "भारतीय भाषाओं में निःशुल्क पाठ्यपुस्तकें, वीडियो और प्रश्नोत्तरी।",
            summaryKn = "ಭಾರತೀಯ ಭಾಷೆಗಳಲ್ಲಿ ಉಚಿತ ಪಠ್ಯಪುಸ್ತಕಗಳು, ವೀಡಿಯೊಗಳು ಮತ್ತು ರಸಪ್ರಶ್ನೆಗಳು.",
            sourceOrg = "Ministry of Education • diksha.gov.in",
            url = "https://diksha.gov.in"
        ),
        VerifiedResource(
            id = "edu_swayam",
            section = ServiceSection.EDUCATION,
            titleEn = "SWAYAM Free Courses",
            titleTe = "స్వయం (SWAYAM) ఉచిత కోర్సులు",
            titleHi = "स्वयं (SWAYAM) निःशुल्क पाठ्यक्रम",
            titleKn = "ಸ್ವಯಂ (SWAYAM) ಉಚಿತ ಕೋರ್ಸ್‌ಗಳು",
            summaryEn = "Free college, school, and engineering courses from IITs, IIMs, and universities.",
            summaryTe = "IITలు, విశ్వవిద్యాలయాల నుండి ఉచిత ఆన్‌లైన్ కోర్సులు.",
            summaryHi = "आईआईटी और विश्वविद्यालयों से निःशुल्क ऑनलाइन पाठ्यक्रम।",
            summaryKn = "IITಗಳು ಮತ್ತು ವಿಶ್ವವಿದ್ಯಾಲಯಗಳಿಂದ ಉಚಿತ ಆನ್‌ಲೈನ್ ಕೋರ್ಸ್‌ಗಳು.",
            sourceOrg = "Ministry of Education • swayam.gov.in",
            url = "https://swayam.gov.in"
        ),
        VerifiedResource(
            id = "edu_ncert",
            section = ServiceSection.EDUCATION,
            titleEn = "NCERT Official Textbooks",
            titleTe = "NCERT అధికారిక పుస్తకాలు",
            titleHi = "NCERT आधिकारिक पाठ्यपुस्तकें",
            titleKn = "NCERT ಅಧಿಕೃತ ಪಠ್ಯಪುಸ್ತಕಗಳು",
            summaryEn = "Download official Class 1 to 12 textbooks directly at zero cost.",
            summaryTe = "1 నుండి 12వ తరగతి వరకు అధికారిక పాఠ్యపుస్తకాలను ఉచితంగా పొందండి.",
            summaryHi = "कक्षा 1 से 12 तक की आधिकारिक पुस्तकें निःशुल्क डाउनलोड करें।",
            summaryKn = "1 ರಿಂದ 12ನೇ ತರಗತಿಯವರೆಗಿನ ಅಧಿಕೃತ ಪುಸ್ತಕಗಳನ್ನು ಉಚಿತವಾಗಿ ಪಡೆಯಿರಿ.",
            sourceOrg = "ncert.nic.in",
            url = "https://ncert.nic.in/textbook.php"
        ),
        VerifiedResource(
            id = "edu_nsp",
            section = ServiceSection.EDUCATION,
            titleEn = "National Scholarship Portal",
            titleTe = "జాతీయ స్కాలర్‌షిప్ పోర్టల్",
            titleHi = "राष्ट्रीय छात्रवृत्ति पोर्टल",
            titleKn = "ರಾಷ್ಟ್ರೀಯ ವಿದ್ಯಾರ್ಥಿವೇತನ ಪೋರ್ಟಲ್",
            summaryEn = "Official portal to discover and apply for Central & State student scholarships.",
            summaryTe = "కేంద్ర, రాష్ట్ర విద్యార్థి స్కాలర్‌షిప్‌లకు అధికారిక దరఖాస్తు పోర్టల్.",
            summaryHi = "केंद्र एवं राज्य छात्रवृत्ति के लिए आधिकारिक आवेदन पोर्टल।",
            summaryKn = "ಕೇಂದ್ರ ಮತ್ತು ರಾಜ್ಯ ವಿದ್ಯಾರ್ಥಿವೇತನಕ್ಕೆ ಅಧಿಕೃತ ಅರ್ಜಿ ಪೋರ್ಟಲ್.",
            sourceOrg = "scholarships.gov.in",
            url = "https://scholarships.gov.in"
        ),
        // JOBS
        VerifiedResource(
            id = "job_ncs",
            section = ServiceSection.JOBS,
            titleEn = "National Career Service",
            titleTe = "జాతీయ కెరీర్ సర్వీస్ (NCS)",
            titleHi = "राष्ट्रीय करियर सेवा (NCS)",
            titleKn = "ರಾಷ್ಟ್ರೀಯ ವೃತ್ತಿ ಸೇವೆ (NCS)",
            summaryEn = "Verified job listings, career counselling, and employment fairs across India.",
            summaryTe = "ధృవీకరించబడిన ఉద్యోగ అవకాశాలు, కెరీర్ సలహాలు మరియు జాబ్ మేళాలు.",
            summaryHi = "सत्यापित नौकरियां, करियर परामर्श और रोजगार मेले।",
            summaryKn = "ದೃಢೀಕರಿಸಿದ ಉದ್ಯೋಗಗಳು, ವೃತ್ತಿ ಮಾರ್ಗದರ್ಶನ ಮತ್ತು ಉದ್ಯೋಗ ಮೇಳಗಳು.",
            sourceOrg = "Ministry of Labour • ncs.gov.in",
            url = "https://www.ncs.gov.in"
        ),
        VerifiedResource(
            id = "job_ssc",
            section = ServiceSection.JOBS,
            titleEn = "Staff Selection Commission",
            titleTe = "స్టాఫ్ సెలక్షన్ కమిషన్ (SSC)",
            titleHi = "कर्मचारी चयन आयोग (SSC)",
            titleKn = "ಸಿಬ್ಬಂದಿ ಆಯ್ಕೆ ಆಯೋಗ (SSC)",
            summaryEn = "Official notifications for CGL, CHSL, MTS, GD and central government exams.",
            summaryTe = "CGL, CHSL, MTS, GD కేంద్ర ప్రభుత్వ ఉద్యోగ ప్రకటనలు.",
            summaryHi = "CGL, CHSL, MTS, GD सरकारी परीक्षाओं की आधिकारिक सूचनाएं।",
            summaryKn = "CGL, CHSL, MTS, GD ಕೇಂದ್ರ ಸರ್ಕಾರಿ ಪರೀಕ್ಷೆಗಳ ಅಧಿಕೃತ ಪ್ರಕಟಣೆಗಳು.",
            sourceOrg = "ssc.gov.in",
            url = "https://ssc.gov.in"
        ),
        VerifiedResource(
            id = "job_upsc",
            section = ServiceSection.JOBS,
            titleEn = "UPSC Official Portal",
            titleTe = "UPSC అధికారిక పోర్టల్",
            titleHi = "UPSC आधिकारिक पोर्टल",
            titleKn = "UPSC ಅಧಿಕೃತ ಪೋರ್ಟಲ್",
            summaryEn = "Civil Services, NDA, CDS, and national recruitment notifications.",
            summaryTe = "సివిల్ సర్వీసెస్, NDA, CDS మరియు జాతీయ నియామక ప్రకటనలు.",
            summaryHi = "सिविल सेवा, NDA, CDS और राष्ट्रीय भर्ती सूचनाएं।",
            summaryKn = "ಸಿವಿಲ್ ಸೇವೆಗಳು, NDA, CDS ಮತ್ತು ರಾಷ್ಟ್ರೀಯ ನೇಮಕಾತಿ ಪ್ರಕಟಣೆಗಳು.",
            sourceOrg = "upsc.gov.in",
            url = "https://www.upsc.gov.in"
        ),
        VerifiedResource(
            id = "job_skill",
            section = ServiceSection.JOBS,
            titleEn = "Skill India Digital Hub",
            titleTe = "స్కిల్ ఇండియా డిజిటల్ హబ్",
            titleHi = "स्किल इंडिया डिजिटल हब",
            titleKn = "ಸ್ಕಿಲ್ ಇಂಡಿಯಾ ಡಿಜಿಟಲ್ ಹಬ್",
            summaryEn = "Free skill certification, apprenticeships, and job-ready vocational training.",
            summaryTe = "ఉచిత నైపుణ్య శిక్షణ, సర్టిఫికేషన్ మరియు అప్రెంటిస్‌షిప్ అవకాశాలు.",
            summaryHi = "निःशुल्क कौशल प्रशिक्षण, प्रमाणन और अप्रेंटिसशिप अवसर।",
            summaryKn = "ಉಚಿತ ಕೌಶಲ್ಯ ತರಬೇತಿ, ಪ್ರಮಾಣಪತ್ರ ಮತ್ತು ಅಪ್ರೆಂಟಿಸ್‌ಶಿಪ್ ಅವಕಾಶಗಳು.",
            sourceOrg = "skillindiadigital.gov.in",
            url = "https://www.skillindiadigital.gov.in"
        ),
        // GOVERNMENT SCHEMES
        VerifiedResource(
            id = "sch_myscheme",
            section = ServiceSection.SCHEMES,
            titleEn = "myScheme Portal",
            titleTe = "మైస్కీమ్ (myScheme) పోర్టల్",
            titleHi = "माईस्कीम (myScheme) पोर्टल",
            titleKn = "ಮೈಸ್ಕೀಮ್ (myScheme) ಪೋರ್ಟಲ್",
            summaryEn = "Check eligibility for Central & State government welfare schemes in one place.",
            summaryTe = "కేంద్ర, రాష్ట్ర ప్రభుత్వ సంక్షేమ పథకాల అర్హతను ఒకే చోట తనిఖీ చేయండి.",
            summaryHi = "केंद्र एवं राज्य सरकारी योजनाओं की पात्रता एक ही स्थान पर जांचें।",
            summaryKn = "ಕೇಂದ್ರ ಮತ್ತು ರಾಜ್ಯ ಸರ್ಕಾರದ ಯೋಜನೆಗಳ ಅರ್ಹತೆಯನ್ನು ಒಂದೇ ಕಡೆ ಪರಿಶೀಲಿಸಿ.",
            sourceOrg = "Digital India • myscheme.gov.in",
            url = "https://www.myscheme.gov.in"
        ),
        VerifiedResource(
            id = "sch_pmkisan",
            section = ServiceSection.SCHEMES,
            titleEn = "PM-KISAN Samman Nidhi",
            titleTe = "పీఎం-కిసాన్ సమ్మాన్ నిధి",
            titleHi = "पीएम-किसान सम्मान निधि",
            titleKn = "ಪಿಎಂ-ಕಿಸಾನ್ ಸಮ್ಮಾನ್ ನಿಧಿ",
            summaryEn = "Direct income support and e-KYC status check for eligible farmer families.",
            summaryTe = "అర్హులైన రైతు కుటుంబాలకు ఆర్థిక సహాయం మరియు స్థితి తనిఖీ.",
            summaryHi = "पात्र किसान परिवारों के लिए प्रत्यक्ष सहायता और स्थिति जांच।",
            summaryKn = "ಅರ್ಹ ರೈತ ಕುಟುಂಬಗಳಿಗೆ ನೇರ ಆರ್ಥಿಕ ಸಹಾಯ ಮತ್ತು ಸ್ಥಿತಿ ಪರಿಶೀಲನೆ.",
            sourceOrg = "pmkisan.gov.in",
            url = "https://pmkisan.gov.in"
        ),
        VerifiedResource(
            id = "sch_pmjay",
            section = ServiceSection.SCHEMES,
            titleEn = "Ayushman Bharat (PM-JAY)",
            titleTe = "ఆయుష్మాన్ భారత్ (PM-JAY)",
            titleHi = "आयुष्मान भारत (PM-JAY)",
            titleKn = "ಆಯುಷ್ಮಾನ್ ಭಾರತ್ (PM-JAY)",
            summaryEn = "Health assurance coverage details and empanelled hospital lookup.",
            summaryTe = "ఆరోగ్య బీమా వివరాలు మరియు అనుబంధ ఆసుపత్రుల జాబితా.",
            summaryHi = "स्वास्थ्य बीमा विवरण और सूचीबद्ध अस्पतालों की जानकारी।",
            summaryKn = "ಆರೋಗ್ಯ ವಿಮೆ ವಿವರಗಳು ಮತ್ತು ನೋಂದಾಯಿತ ಆಸ್ಪತ್ರೆಗಳ ಪಟ್ಟಿ.",
            sourceOrg = "nha.gov.in",
            url = "https://pmjay.gov.in"
        ),
        VerifiedResource(
            id = "sch_digilocker",
            section = ServiceSection.SCHEMES,
            titleEn = "DigiLocker Official",
            titleTe = "డిజీలాకర్ (DigiLocker)",
            titleHi = "डिजिलॉकर (DigiLocker)",
            titleKn = "ಡಿಜಿಲಾಕರ್ (DigiLocker)",
            summaryEn = "Access authentic digital Aadhaar, PAN, marksheets, and driving licences.",
            summaryTe = "అధికారిక ఆధార్, పాన్, మార్క్‌షీట్ మరియు డ్రైవింగ్ లైసెన్స్‌లను పొందండి.",
            summaryHi = "आधिकारिक डिजिटल आधार, पैन, मार्कशीट और ड्राइविंग लाइसेंस।",
            summaryKn = "ಅಧಿಕೃತ ಡಿಜಿಟಲ್ ಆಧಾರ್, ಪ್ಯಾನ್, ಅಂಕಪಟ್ಟಿ ಮತ್ತು ಚಾಲನಾ ಪರವಾನಗಿ.",
            sourceOrg = "MeitY • digilocker.gov.in",
            url = "https://www.digilocker.gov.in"
        ),
        VerifiedResource(
            id = "sch_umang",
            section = ServiceSection.SCHEMES,
            titleEn = "UMANG Citizen Services",
            titleTe = "ఉమాంగ్ (UMANG) పౌర సేవలు",
            titleHi = "उमंग (UMANG) नागरिक सेवाएं",
            titleKn = "ಉಮಂಗ್ (UMANG) ನಾಗರಿಕ ಸೇವೆಗಳು",
            summaryEn = "Unified portal for EPFO, gas booking, ration, pension, and passport services.",
            summaryTe = "EPFO, రేషన్, పెన్షన్ మరియు పాస్‌పోర్ట్ వంటి ప్రభుత్వ సేవలు.",
            summaryHi = "EPFO, राशन, पेंशन और पासपोर्ट जैसी सरकारी सेवाएं।",
            summaryKn = "EPFO, ಪಡಿತರ, ಪಿಂಚಣಿ ಮತ್ತು ಪಾಸ್‌ಪೋರ್ಟ್ ಮುಂತಾದ ಸರ್ಕಾರಿ ಸೇವೆಗಳು.",
            sourceOrg = "MeitY • web.umang.gov.in",
            url = "https://web.umang.gov.in"
        ),
        // HEALTH
        VerifiedResource(
            id = "hlt_esanjeevani",
            section = ServiceSection.HEALTH,
            titleEn = "eSanjeevani Telemedicine",
            titleTe = "ఇ-సంజీవని టెలిమెడిసిన్",
            titleHi = "ई-संजीवनी टेलीमेडिसिन",
            titleKn = "ಇ-ಸಂಜೀವಿನಿ ಟೆಲಿಮೆಡಿಸಿನ್",
            summaryEn = "Free online doctor consultations provided by the Ministry of Health.",
            summaryTe = "కేంద్ర ఆరోగ్య శాఖ అందించే ఉచిత ఆన్‌లైన్ డాక్టర్ సంప్రదింపులు.",
            summaryHi = "स्वास्थ्य मंत्रालय द्वारा निःशुल्क ऑनलाइन डॉक्टर परामर्श।",
            summaryKn = "ಆರೋಗ್ಯ ಸಚಿವಾಲಯದಿಂದ ಉಚಿತ ಆನ್‌ಲೈನ್ ವೈದ್ಯರ ಸಮಾಲೋಚನೆ.",
            sourceOrg = "MoHFW • esanjeevani.mohfw.gov.in",
            url = "https://esanjeevani.mohfw.gov.in"
        ),
        VerifiedResource(
            id = "hlt_mohfw",
            section = ServiceSection.HEALTH,
            titleEn = "Ministry of Health (MoHFW)",
            titleTe = "ఆరోగ్య మరియు కుటుంబ సంక్షేమ శాఖ",
            titleHi = "स्वास्थ्य और परिवार कल्याण मंत्रालय",
            titleKn = "ಆರೋಗ್ಯ ಮತ್ತು ಕುಟುಂಬ ಕಲ್ಯಾಣ ಸಚಿವಾಲಯ",
            summaryEn = "Verified public health advisories, vaccination schedules, and wellness updates.",
            summaryTe = "ధృవీకరించబడిన ఆరోగ్య సూచనలు, టీకాల వివరాలు మరియు మార్గదర్శకాలు.",
            summaryHi = "सत्यापित सार्वजनिक स्वास्थ्य सलाह और टीकाकरण जानकारी।",
            summaryKn = "ದೃಢೀಕರಿಸಿದ ಆರೋಗ್ಯ ಸಲಹೆಗಳು, ಲಸಿಕೆ ವಿವರಗಳು ಮತ್ತು ಮಾರ್ಗಸೂಚಿಗಳು.",
            sourceOrg = "mohfw.gov.in",
            url = "https://www.mohfw.gov.in"
        ),
        VerifiedResource(
            id = "hlt_abha",
            section = ServiceSection.HEALTH,
            titleEn = "ABHA Health Account",
            titleTe = "ఆభా (ABHA) ఆరోగ్య ఖాతా",
            titleHi = "आभा (ABHA) स्वास्थ्य खाता",
            titleKn = "ಆಭಾ (ABHA) ಆರೋಗ್ಯ ಖಾತೆ",
            summaryEn = "Securely manage your digital health records with consent.",
            summaryTe = "మీ అనుమతితో డిజిటల్ ఆరోగ్య రికార్డులను సురక్షితంగా నిర్వహించండి.",
            summaryHi = "अपनी सहमति से डिजिटल स्वास्थ्य रिकॉर्ड सुरक्षित रखें।",
            summaryKn = "ನಿಮ್ಮ ಒಪ್ಪಿಗೆಯೊಂದಿಗೆ ಡಿಜಿಟಲ್ ಆರೋಗ್ಯ ದಾಖಲೆಗಳನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ನಿರ್ವಹಿಸಿ.",
            sourceOrg = "abdm.gov.in",
            url = "https://abha.abdm.gov.in"
        ),
        VerifiedResource(
            id = "hlt_telemanas",
            section = ServiceSection.HEALTH,
            titleEn = "Tele-MANAS (Call 14416)",
            titleTe = "టెలి-మానస్ (కాల్ 14416)",
            titleHi = "टेली-मानस (कॉल 14416)",
            titleKn = "ಟೆಲಿ-ಮಾನಸ್ (ಕರೆ 14416)",
            summaryEn = "24x7 national mental health support line staffed by qualified professionals.",
            summaryTe = "నిపుణులైన కౌన్సెలర్లతో 24x7 ఉచిత మానసిక ఆరోగ్య మద్దతు.",
            summaryHi = "योग्य विशेषज्ञों के साथ 24x7 निःशुल्क मानसिक स्वास्थ्य सहायता।",
            summaryKn = "ನುರಿತ ತಜ್ಞರೊಂದಿಗೆ 24x7 ಉಚಿತ ಮಾನಸಿಕ ಆರೋಗ್ಯ ಸಹಾಯ.",
            sourceOrg = "telemanas.mohfw.gov.in",
            url = "https://telemanas.mohfw.gov.in",
            phoneNumber = "14416"
        )
    )

    fun forSection(section: ServiceSection): List<VerifiedResource> =
        if (section == ServiceSection.SAFETY) emergencyHelplines
        else allPortalResources.filter { it.section == section }

    fun search(query: String): List<VerifiedResource> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        return (emergencyHelplines + allPortalResources).filter {
            it.titleEn.lowercase().contains(q) ||
                it.titleTe.lowercase().contains(q) ||
                it.titleHi.lowercase().contains(q) ||
                it.titleKn.lowercase().contains(q) ||
                it.summaryEn.lowercase().contains(q) ||
                it.sourceOrg.lowercase().contains(q) ||
                (it.phoneNumber?.contains(q) == true)
        }
    }
}
