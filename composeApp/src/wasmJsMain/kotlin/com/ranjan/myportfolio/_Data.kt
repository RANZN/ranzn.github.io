package com.ranjan.myportfolio

import com.ranjan.myportfolio.data.models.*
import com.ranjan.myportfolio.domain.models.Article
import kotlinx.collections.immutable.persistentListOf
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.*

object UserData {
    val PROFILE = Res.drawable.profile_pic
    const val NAME = "Prakash Ranjan"
    const val JOB_TITLE = "Kotlin Multiplatform (KMP)\nSenior Android Developer"
    const val ROLE = "SOFTWARE ENGINEER"
    const val EMAIL = "prakashranjan2803@gmail.com"
    const val CONTACT = "+91 7319886550"
    const val LINKEDIN_USERNAME = "prakash-ranzan"
    const val GITHUB_USERNAME = "RANZN"
    const val MEDIUM_USERNAME = "prakash_ranjan"
    const val GITHUB_LINK = "https://github.com/$GITHUB_USERNAME"
    const val MEDIUM_LINK = "https://medium.com/@$MEDIUM_USERNAME"
    const val LINKEDIN_LINK = "https://linkedin.com/in/$LINKEDIN_USERNAME"
    const val RESUME_FILE = "Prakash_Ranjan_KMP_Resume.pdf"

    const val ABOUT_DESCRIPTION =
        "Senior Android & Kotlin Multiplatform (KMP) Developer with 5+ years of experience building scalable mobile applications and production FinTech SDKs. Specialized in Kotlin, Jetpack Compose, Compose Multiplatform (CMP), Clean Architecture, Ktor, SQLDelight, Koin, and SKIE across Android, iOS, and Desktop."

    val LANGUAGES = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Kotlin"),
        FeaturedItem(imageResource = Res.drawable.java, title = "Java"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Swift (KMP Interop)")
    )

    val MOBILE = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.android, title = "Android"),
        FeaturedItem(imageResource = Res.drawable.kotlinMultiplatformIcon, title = "Kotlin Multiplatform"),
        FeaturedItem(imageResource = Res.drawable.jetpackcompose, title = "Jetpack Compose"),
        FeaturedItem(imageResource = Res.drawable.composeMultiplatformIcon, title = "Compose Multiplatform"),
        FeaturedItem(imageResource = Res.drawable.kotlinMultiplatformIcon, title = "SKIE")
    )

    val ARCHITECTURE = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "MVVM"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "MVI"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Clean Architecture"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Coroutines"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Flow")
    )

    val BACKEND = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.ktor, title = "Ktor (Client & Server)"),
        FeaturedItem(imageResource = Res.drawable.firebase, title = "Firebase"),
        FeaturedItem(imageResource = Res.drawable.auth0, title = "Auth0")
    )

    val DATABASES = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.android, title = "SQLDelight"),
        FeaturedItem(imageResource = Res.drawable.android, title = "Room"),
        FeaturedItem(imageResource = Res.drawable.sqlite, title = "SQLite")
    )

    val DEPENDENCY_INJECTION = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Koin"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Hilt"),
        FeaturedItem(imageResource = Res.drawable.kotlin, title = "Dagger")
    )

    val VERSION_CONTROL = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.git, title = "Git"),
        FeaturedItem(imageResource = Res.drawable.github, title = "GitHub"),
        FeaturedItem(imageResource = Res.drawable.bitbucket, title = "Bitbucket")
    )

    val DEVELOPMENT_TOOLS = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.androidstudio, title = "Android Studio"),
        FeaturedItem(imageResource = Res.drawable.intellijidea, title = "IntelliJ IDEA"),
        FeaturedItem(imageResource = Res.drawable.postman, title = "Postman"),
        FeaturedItem(imageResource = Res.drawable.figma, title = "Figma")
    )

    val AI_TOOLS = persistentListOf(
        FeaturedItem(imageResource = Res.drawable.cursor, title = "Cursor", description = "AI Coding Assistant"),
        FeaturedItem(
            imageResource = Res.drawable.claudecode,
            title = "Claude Code",
            description = "AI Coding Assistant"
        ),
        FeaturedItem(imageResource = Res.drawable.claude, title = "Claude", description = "AI Assistant"),
        FeaturedItem(imageResource = Res.drawable.googlegemini, title = "Gemini", description = "AI Assistant")
    )

    val PROJECTS = persistentListOf(
        Project(
            title = "Somiq - Cross-Platform Chat App",
            description = "Multi-platform chat application targeting Android, iOS, and Desktop from a single Kotlin codebase. Structured shared business logic, networking, and persistence in commonMain with platform bridges in androidMain, iosMain, and desktopMain, backed by a custom Ktor Server.",
            technologies = listOf("Kotlin Multiplatform", "Compose Multiplatform", "SKIE", "Ktor", "SQLDelight", "Koin", "Coroutines", "Flow"),
            link = "https://github.com/RANZN/Somiq",
            imageUrl = null,
        ),
        Project(
            title = "NIUM Push SDK",
            description = "Production SDK enabling partner applications to provision issued cards directly into Google Pay. Integrated and tested public SDK APIs consumed across partner apps and resolved issues from internal and third-party security research.",
            technologies = listOf("Kotlin", "Android SDK", "Google Pay", "Tokenization", "SDK Security"),
            link = "https://docs.nium.com/docs/cards/digital-wallet-tokenization/google-pay",
            imageUrl = null,
        ),
        Project(
            title = "Third Bridge",
            description = "Research and expert-network platform connecting investors and business leaders with industry experts. Led end-to-end XML-to-Jetpack Compose migration, Clean Architecture redesign, KMP module migration, and reduced app load time by 15%.",
            technologies = listOf("Kotlin", "Android", "Jetpack Compose", "Kotlin Multiplatform", "Clean Architecture", "MVVM", "Coroutines", "Flow"),
            link = "https://play.google.com/store/apps/details?id=com.thirdbridge.forum",
            imageUrl = null,
        ),
        Project(
            title = "GCash",
            description = "Mobile wallet app from Globe Fintech Innovations enabling bill payments, mobile top-ups, and money transfers for Filipino users.",
            technologies = listOf("Java", "Kotlin", "Android", "MVVM", "REST APIs"),
            link = "https://play.google.com/store/apps/details?id=com.globe.gcash.android",
            imageUrl = null,
        ),
        Project(
            title = "NIUM Pay",
            description = "Cross-border payments app for corporate and retail card issuance and management. Built card blocking, virtual card generation, and QR-based online/offline payments, and integrated the Google Pay SDK for tap-to-pay provisioning.",
            technologies = listOf("Kotlin", "Android", "Google Pay SDK", "MVVM", "REST APIs"),
            link = "",
            imageUrl = null,
        ),
        Project(
            title = "HLF FASTPAY",
            description = "Digital payments solution supporting local and international fund transfers, card services, and e-KYC onboarding.",
            technologies = listOf("Kotlin", "Android", "MVVM", "REST APIs", "e-KYC"),
            link = "",
            imageUrl = null,
        ),
        Project(
            title = "RingerX",
            description = "Xposed module for scheduling ringer profiles, hooking into system behaviour to automate ringer state changes. Demonstrates hands-on experience with the Xposed framework and Android internals.",
            technologies = listOf("Kotlin", "Android", "Xposed", "System Hooks"),
            link = "",
            imageUrl = null,
        ),
        Project(
            title = "Adoro - Social Media App",
            description = "A social app with a feed featuring like, comment, and share, real-time group chat with push notifications, local meme-template storage for quick reuse, and a referral system rewarding users with in-app credits.",
            technologies = listOf("Kotlin", "Android", "Firebase", "Real-time", "Push Notifications", "Jetpack Compose"),
            link = "",
            imageUrl = null,
        ),
        Project(
            title = "MyPortfolio",
            description = "Personal portfolio website built with Kotlin Multiplatform and Compose for Web, showcasing modern cross-platform development",
            technologies = listOf("Kotlin Multiplatform", "Compose Multiplatform", "WASM", "Web"),
            link = "https://github.com/RANZN/MyPortfolio",
            imageUrl = null,
        ),
        Project(
            title = "SmartCents",
            description = "Personal finance management app with expense tracking and budget management using modern Android architecture",
            technologies = listOf("Kotlin", "Android", "Room", "MVVM", "Material Design", "Jetpack Compose"),
            link = "https://github.com/RANZN/SmartCents",
            imageUrl = null,
        )
    )

    val EDUCATION = persistentListOf(
        Education(
            degree = "Post Graduate Diploma in Computer Applications",
            institution = "IGNOU",
            year = "Jul 2025 - Aug 2026",
            description = "Strengthening computer science fundamentals through coursework in programming, data structures, databases, operating systems, networking, and software engineering to complement professional Android and Kotlin Multiplatform development experience."
        ),
        Education(
            degree = "Bachelor of Technology - BTech (EEE)",
            institution = "KIIT - Kalinga Institute of Industrial Technology",
            year = "Jun 2017 - Jul 2021",
            description = "Electrical and Electronics Engineering with focus on software development and mobile technologies",
            gpa = "8.02"
        )
    )

    val EXPERIENCE = persistentListOf(
        Experience(
            company = "Evangelist Apps",
            role = "Senior Android Developer",
            employmentType = "Full-time",
            location = "Fleet, UK (Remote)",
            startDate = "Oct 2024",
            endDate = "Nov 2026",
            isCurrent = false,
            description = "Led Android modernization and Kotlin Multiplatform (KMP) migrations using Jetpack Compose, Clean Architecture, and reactive Coroutines/Flow pipelines while optimizing app startup performance.",
            technologies = listOf(
                "Kotlin",
                "Kotlin Multiplatform",
                "Jetpack Compose",
                "Coroutines",
                "Flow",
                "Clean Architecture",
                "MVVM",
                "Ktor",
                "Koin",
                "SQLDelight",
                "SKIE",
                "Hilt",
                "Room"
            ),
            highlights = listOf(
                "Led end-to-end migration of the ThirdBridge Android app from legacy XML layouts to Jetpack Compose (MVVM, Clean Architecture), and contributed to migrating core modules toward Kotlin Multiplatform (KMP).",
                "Worked on migrating the Connect Zoom mobile application into Kotlin Multiplatform (KMP), enabling shared cross-platform business logic and networking.",
                "Architected modular feature boundaries and reactive Coroutines/Flow pipelines, improving maintainability, code reusability, and scalability.",
                "Conducted performance profiling and rendering optimization, reducing app load time by 15%."
            )
        ),
        Experience(
            company = "Perennial Systems",
            role = "Android Developer",
            employmentType = "Full-time",
            location = "Pune, India",
            startDate = "Feb 2022",
            endDate = "Sep 2024",
            isCurrent = false,
            description = "Engineered production FinTech Android applications and payment tokenization SDKs across mobile wallets, cross-border card issuance, and QR payment flows.",
            technologies = listOf(
                "Kotlin",
                "Java",
                "Android SDK",
                "MVVM",
                "Clean Architecture",
                "Google Pay SDK",
                "REST APIs",
                "WorkManager",
                "Coroutines"
            ),
            highlights = listOf(
                "Engineered production FinTech apps and SDKs (GCash, NIUM Pay, NIUM Push SDK) handling cross-border card issuance, QR payments, and Google Pay tokenization flows.",
                "Maintained and hardened NIUM Push SDK APIs consumed by multiple partner apps in production, diagnosing and resolving issues surfaced during internal and third-party security research.",
                "Integrated third-party payment SDKs, user analytics, and RESTful APIs under strict security, compliance, and release deadlines."
            )
        ),
        Experience(
            company = "Masai School",
            role = "Full Stack Android Developer",
            employmentType = "Internship",
            location = "Bangalore, India",
            startDate = "Apr 2021",
            endDate = "Dec 2021",
            isCurrent = false,
            description = "Built end-to-end Android applications from UI/UX implementation to REST API backend integration using Kotlin and Java.",
            technologies = listOf(
                "Kotlin",
                "Java",
                "MVVM",
                "Retrofit",
                "REST APIs",
                "ViewModel",
            ),
            highlights = listOf(
                "Built end-to-end Android applications from UI/UX implementation to REST API backend integration using Kotlin and Java."
            )
        ),

    )

    val FEATURED_ARTICLES = persistentListOf(
        Article(
            title = "Notifications in a Kotlin Multiplatform (KMP) App: A Practical Architecture Guide",
            link = "https://medium.com/@prakash_ranjan/notifications-in-a-kotlin-multiplatform-kmp-app-a-practical-architecture-guide-03854cddfd01",
            description = "How to handle permissions, local notifications, push payloads, and deep links cleanly across Android and iOS without cluttering shared code.",
            pubDate = "Dec 16, 2026",
            categories = listOf("Kotlin Multiplatform", "Compose Multiplatform", "Android", "Notifications")
        ),
        Article(
            title = "Benchmark Your Android App: 12 Tests Every Developer Should Run",
            link = "https://medium.com/@prakash_ranjan/benchmark-your-android-app-12-tests-every-developer-should-run-ca95862789ee",
            description = "Practical Android macrobenchmark and profiling tests covering startup latency, UI jank, database operations, and memory usage.",
            pubDate = "Dec 1, 2026",
            categories = listOf("Android", "Kotlin", "Android Benchmark", "Performance")
        ),
        Article(
            title = "Authenticated Image Loading in Compose Multiplatform with Coil 3",
            link = "https://medium.com/@prakash_ranjan/authenticated-image-loading-in-compose-multiplatform-with-coil-3-f46fa20fd07d",
            description = "Implementing token-authenticated image loading pipelines across Compose Multiplatform targets using Coil 3 and Ktor.",
            pubDate = "Nov 21, 2026",
            categories = listOf("Compose Multiplatform", "Kotlin Multiplatform", "Coil3", "Ktor")
        ),
        Article(
            title = "From Gradle Scripts to YAML: What We Gain by Moving Our KMP Project to Kotlin ToolChain",
            link = "https://medium.com/@prakash_ranjan/from-gradle-scripts-to-yaml-what-we-gain-by-moving-our-kmp-project-to-amper-5c653042228f",
            description = "Exploring simplified build configuration and multiplatform project setup when migrating a KMP codebase to Kotlin ToolChain / Amper.",
            pubDate = "Nov 7, 2026",
            categories = listOf("Kotlin Multiplatform", "Compose Multiplatform", "Amper", "Build Tooling")
        )
    )
}