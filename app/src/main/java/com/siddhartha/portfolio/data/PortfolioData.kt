package com.siddhartha.portfolio.data

data class Experience(
    val role: String,
    val company: String,
    val period: String,
    val location: String,
    val type: String,
    val workMode: String,
    val responsibilities: List<String>,
    val skills: List<String>,
    val award: String? = null
)

data class Project(
    val name: String,
    val tech: String,
    val period: String,
    val desc: String,
    val skills: List<String>,
    val university: String? = null,
    val link: String? = null
)

data class Recommendation(
    val text: String,
    val name: String,
    val title: String,
    val relation: String
)

data class SkillCategory(
    val title: String,
    val skills: List<String>
)

data class Certification(
    val name: String,
    val issuer: String,
    val date: String,
    val link: String
)

data class Education(
    val school: String,
    val degree: String,
    val period: String,
    val location: String,
    val gpa: String,
    val coursework: Map<String, List<String>>
)

object PortfolioData {
    val aboutMe = """
        I'm a graduate student at Arizona State University pursuing a Master's in Computer Science.
        I build mobile apps, data pipelines, and clean CI/CD systems. Passionate about creating efficient, scalable solutions.
    """.trimIndent()

    val experiences = listOf(
        Experience(
            role = "SCAI Grader",
            company = "Arizona State University",
            period = "Aug 2025 – Present",
            location = "Tempe, Arizona, United States",
            type = "Part-time",
            workMode = "Hybrid",
            responsibilities = listOf(
                "Assisting Prof. Jaejong Baek in grading and managing coursework for CSE 469: Computer and Network Forensics and CSE 543: Information Assurance and Security"
            ),
            skills = listOf("Security", "Forensics", "Academic Support")
        ),
        Experience(
            role = "Software Developer Intern",
            company = "Get SuperStars Inc.",
            period = "May 2025 – Aug 2025",
            location = "United States",
            type = "Internship",
            workMode = "Remote",
            responsibilities = listOf(
                "Took full ownership of cross-platform mobile app development, architecting Flutter/Dart UI and RESTful API integration to handle high-volume traffic with zero slowdowns",
                "Built and launched Stories & Action Feed modules in 6 weeks, reducing memory usage by 80% through profiling and refactoring",
                "Implemented 3-stage GitHub Actions workflow with automatic PR checks, achieving near-zero rollbacks",
                "Participated in weekly sprints with product teams to align on strategy and development progress"
            ),
            skills = listOf("Flutter", "Dart", "REST APIs", "CI/CD", "GitHub Actions", "Mobile Dev")
        ),
        Experience(
            role = "Business Technology Solutions Associate Intern",
            company = "ZS Associates",
            period = "Jan 2024 – Jul 2024",
            location = "Gurugram, Haryana, India",
            type = "Internship",
            workMode = "On-site",
            award = "Dashing Debut Award (H1'24)",
            responsibilities = listOf(
                "Developed 4-layer data warehouse schemas (Staging, PSA, DWH, DMT) to consolidate fragmented data and enable scalable analytics",
                "Built end-to-end ETL pipelines for 70+ vendor datasets using Informatica IICS and Snowflake, ensuring data quality and consistency",
                "Led standardization efforts across 70+ vendor sources, aligning field names, formats, and schema structures",
                "Created optimized SQL views for reporting layers, improving data accessibility and performance for business teams"
            ),
            skills = listOf("Snowflake", "SQL", "Informatica IICS", "ETL", "Data Warehousing", "Excel")
        )
    )

    val projects = listOf(
        Project(
            name = "Promptly",
            tech = "React, Python, LLM APIs (Gemini, Groq), Ollama",
            period = "May 2025 – Jul 2025",
            desc = "Designed a modular LLM agent framework with pluggable APIs, tool chaining, and a role-based system prompt. Implemented a vector-backed knowledge base enabling multi-step learning, multi-shot execution, and contextual memory. Led the development of a web application and included a tool where the agent can create a downloadable pdf.",
            skills = listOf("React", "Python", "LLMs", "RAG")
        ),
        Project(
            name = "Attrition Prediction Using Machine Learning",
            tech = "Python, XGBoost, Random Forest, SMOTE",
            period = "Aug 2024 – Dec 2024",
            desc = "Predicted customer churn in e-commerce sector for Data Mining course at ASU. Implemented ML models including Random Forest and XGBoost. Conducted feature engineering, data preprocessing (handling missing values, outliers, class imbalance using SMOTE), and hyperparameter tuning. Developed data visualizations (heatmaps, scatter plots) to uncover customer behavior insights.",
            skills = listOf("Machine Learning", "Data Mining", "Python"),
            university = "Arizona State University"
        ),
        Project(
            name = "Improve Data Integrity and Security in Financial Systems using Blockchain",
            tech = "Blockchain, ML (K-means, Random Forest), Cryptography",
            period = "Aug 2024 – Dec 2024",
            desc = "Investigated blockchain's potential to revolutionize financial systems for CSE 543: Information Assurance & Security. Conducted research on blockchain applications in financial data security, fraud detection, and DeFi. Explored integration of ML models for transaction classification and anomaly detection. Proposed hybrid blockchain solutions and documented advanced cryptographic techniques like homomorphic encryption and zero-knowledge proofs.",
            skills = listOf("Blockchain", "Security", "Cryptography"),
            university = "Arizona State University"
        ),
        Project(
            name = "AI-Powered Multiplayer Tic-Tac-Toe Mobile Game",
            tech = "Android, Kotlin, Minimax, Alpha-Beta Pruning, Bluetooth",
            period = "Sep 2024 – Oct 2024",
            desc = "Built feature-rich Tic-Tac-Toe game for Android in Mobile Computing course. Implemented Minimax algorithm with Alpha-Beta Pruning across three difficulty levels (Easy, Medium, Hard). Enabled real-time Bluetooth multiplayer with JSON-based communication. Stored historical game data locally and designed intuitive UI for single-player and multiplayer modes.",
            skills = listOf("Android", "Kotlin", "AI Algorithms", "Bluetooth"),
            university = "Arizona State University"
        ),
        Project(
            name = "Context Monitoring App",
            tech = "Kotlin, CameraX, RealmDB, Android Studio",
            period = "Sep 2024",
            desc = "Developed context-aware Android health monitoring app for Mobile Computing course. Implemented heart rate monitoring using camera/flash via CameraX library and respiratory rate tracking using accelerometer data. Created user feedback system with rating interface and local data storage using RealmDB for health metrics persistence.",
            skills = listOf("Android", "Sensors", "Health Tech"),
            university = "Arizona State University"
        ),
        Project(
            name = "Optimizers in Deep Models",
            tech = "Vision Transformers, TensorFlow, Python",
            period = "Aug 2023 – Dec 2023",
            desc = "Conducted comprehensive experiments training Vision Transformers with diverse optimizers (Adam, AdamW, Adabelief, Adagrad, Adadelta, Radam, SGD). Achieved 92.96% accuracy on CIFAR-10 and 71.26% on CIFAR-100 using ViT with AdamW. Explored optimizer configurations and their impact on ViT performance across image recognition tasks.",
            skills = listOf("Deep Learning", "Computer Vision", "TensorFlow"),
            university = "Shiv Nadar University"
        ),
        Project(
            name = "StockVision",
            tech = "Flask, React, Tailwind CSS, Python",
            period = "Jan 2023 – May 2023",
            desc = "Innovative web app for real-time stock analysis, precise historical trends, and AI-driven 7-day price forecasts for NASDAQ/NSE stocks. Developed full-stack solution empowering users with data-driven investment decisions. Integrated live stock prices using Yahoo Finance API and AI-driven sentiment analysis.",
            link = "https://github.com/cmdsiraj/stock_vision",
            skills = listOf("Flask", "React", "Tailwind CSS", "Python"),
            university = "Shiv Nadar University"
        ),
        Project(
            name = "Tweet Search and Classification",
            tech = "Python, NLP, Scikit-Learn, Logistic Regression",
            period = "Jan 2023 – May 2023",
            desc = "Developed ML models using Logistic Regression and fine-tuned Multinomial Naive Bayes classifier for tweet classification (spam/ham) using Information Retrieval and NLP concepts. Implemented ranking system based on followers, likes, retweets, and post date for categorizing tweets and identifying spam messages.",
            link = "https://github.com/iamsiddhu3007/Information-retrieval-project",
            skills = listOf("NLP", "Machine Learning", "Python"),
            university = "Shiv Nadar University"
        ),
        Project(
            name = "Sokoban Solver",
            tech = "Python, Search Algorithms, Heuristics",
            period = "Aug 2022 – Nov 2022",
            desc = "Developed and implemented advanced algorithms and heuristics for solving complex Sokoban puzzles. Optimized performance through informed search algorithms, heuristic design, and memory management. Explored diverse heuristics from academic research to enhance puzzle-solving efficiency.",
            link = "https://github.com/aaaa760/sokoban",
            skills = listOf("Python", "AI Algorithms"),
            university = "Shiv Nadar University"
        ),
        Project(
            name = "The Holiday Destination",
            tech = "HTML, Tailwind CSS, PHP, MySQL",
            period = "Aug 2022 – Nov 2022",
            desc = "Developed full-stack web application for travel company. Created responsive layout enabling users to explore and book vacation packages. Utilized PHP to retrieve data from MySQL database and display travel package information with modern aesthetics.",
            link = "https://github.com/Hemanth-Boyapati/HolidayDestination",
            skills = listOf("PHP", "MySQL", "Web Development"),
            university = "Shiv Nadar University"
        ),
        Project(
            name = "Library Management System",
            tech = "Java, OOP",
            period = "Aug 2021 – Nov 2021",
            desc = "Designed and developed user-friendly library management system utilizing object-oriented programming concepts. Implemented features like user account creation, book borrowing functionality, and librarian record-keeping.",
            link = "https://github.com/iamsiddhu3007/Library-Management-System",
            skills = listOf("Java", "OOP"),
            university = "Shiv Nadar University"
        )
    )

    val recommendations = listOf(
        Recommendation(
            text = "Siddhartha brings unique perspective and sharp problem solving skills to the table. He is proactive, insightful and always brings energy and fresh ideas. I highly recommend Siddhartha for his strong analytics and computer science skills - anyone working on core technical problem should definitely consider him.",
            name = "Himanshu Aggarwal",
            title = "Technology Associate @ ZS Associates",
            relation = "Teammate at ZS Associates"
        ),
        Recommendation(
            text = "Siddhartha stood out because he combined strong frontend development skills with the same level of rigor in code review and version control that you'd expect from a backend engineer. He consistently delivered clean, scalable UI components while also playing a key role in reviewing PRs, maintaining repo standards, and helping the team align on best practices. Siddhartha is the kind of teammate who makes everyone's work better.",
            name = "Dhruvkumar Parmar",
            title = "Software Developer | Flutter & Cross-Platform Apps",
            relation = "Teammate at Get SuperStars Inc."
        ),
        Recommendation(
            text = "Sid demonstrated strong learning ability, quickly adapting to the team, SDLC practices, and CI/CD workflows. He consistently contributed solid technical work and was collaborative and supportive throughout the project. He is dependable, proactive, and a great teammate. I highly recommend him for any future software engineering role.",
            name = "Erdun E",
            title = "CS Grad @ NEU | Ex-AWS SDE",
            relation = "Intern Colleague at Get SuperStars Inc."
        )
    )

    val skillCategories = listOf(
        SkillCategory("Programming", listOf("Python", "Dart", "C/C++", "Java", "Kotlin", "SQL", "JavaScript")),
        SkillCategory("Libraries & Frameworks", listOf("NumPy", "Pandas", "Scikit-learn", "TensorFlow", "Flask", "React")),
        SkillCategory("Web & Databases", listOf("HTML", "CSS", "Node.js", "MySQL", "PostgreSQL", "MongoDB", "Snowflake")),
        SkillCategory("Cloud & DevOps", listOf("AWS S3", "AWS IAM", "AWS Redshift", "AWS EC2", "CI/CD", "Git")),
        SkillCategory("Tools & Platforms", listOf("Android Studio", "Flutter", "Postman", "RESTful APIs", "GraphQL", "Jira")),
        SkillCategory("Methodologies", listOf("Agile", "Waterfall", "Advanced Excel"))
    )

    val certifications = listOf(
        Certification(
            name = "Microsoft Azure AI Essentials",
            issuer = "Microsoft",
            date = "Sep 2025",
            link = "https://www.linkedin.com/learning/certificates/d99e7617be731ef17e007d63d00671bc07b406b884339980e15a25b79ce66099"
        ),
        Certification(
            name = "Docker Foundations Professional Certificate",
            issuer = "Docker, Inc",
            date = "Aug 2025",
            link = "https://www.linkedin.com/learning/certificates/87186bff9dc74ab2d328684167984eb878321ba2f0ed34535bd437a697fca073"
        ),
        Certification(
            name = "Goldman Sachs Software Engineering Job Simulation",
            issuer = "Forage",
            date = "Feb 2025",
            link = "https://forage-uploads-prod.s3.amazonaws.com/completion-certificates/MBA4MnZTNFEoJZGnk/NPdeQ43o8P9HJmJzg_MBA4MnZTNFEoJZGnk_F3AzhPLHSypc9DodE_1738691881332_completion_certificate.pdf"
        ),
        Certification(
            name = "Tellius Advanced Insights & Predictive",
            issuer = "Tellius",
            date = "Feb 2024",
            link = "https://www.linkedin.com/in/siddharthachivukula/details/certifications/1724801024742/single-media-viewer/?profileId=ACoAADP0W4cB52KY8_G87nFoj-ze3JIEOBWqP2I"
        ),
        Certification(
            name = "ThoughtSpot Professional Certification",
            issuer = "ThoughtSpot",
            date = "Feb 2024",
            link = "https://www.linkedin.com/in/siddharthachivukula/details/certifications/1724800805531/single-media-viewer/?profileId=ACoAADP0W4cB52KY8_G87nFoj-ze3JIEOBWqP2I"
        ),
        Certification(
            name = "Blockchain Revolution Specialization",
            issuer = "Coursera",
            date = "Sep 2022",
            link = "https://www.coursera.org/account/accomplishments/specialization/APBPRB9XY9HP?utm_source=link&utm_medium=certificate&utm_content=cert_image&utm_campaign=sharing_cta&utm_product=s12n"
        ),
        Certification(
            name = "Introduction to Android Mobile Application Development",
            issuer = "Meta (Coursera)",
            date = "Sep 2022",
            link = "https://www.coursera.org/account/accomplishments/specialization/APBPRB9XY9HP?utm_source=link&utm_medium=certificate&utm_content=cert_image&utm_campaign=sharing_cta&utm_product=s12n"
        ),
        Certification(
            name = "Introduction to Quantum Computing",
            issuer = "Udemy",
            date = "Sep 2022",
            link = "https://udemy-certificate.s3.amazonaws.com/image/UC-82826000-97d0-477f-9755-a61b781596db.jpg"
        ),
        Certification(
            name = "Getting Started With Figma",
            issuer = "Coursera",
            date = "Sep 2022",
            link = "https://www.coursera.org/account/accomplishments/verify/PEPRHG4H54YD?utm_source=link&utm_medium=certificate&utm_content=cert_image&utm_campaign=pdf_header_button&utm_product=project"
        ),
        Certification(
            name = "Big Data Integration and Processing",
            issuer = "Coursera",
            date = "Apr 2021",
            link = "https://www.coursera.org/account/accomplishments/certificate/43MT2H3S6SDA"
        )
    )

    val education = listOf(
        Education(
            school = "Arizona State University",
            degree = "Master of Science in Computer Science",
            period = "Aug 2024 – May 2026",
            location = "Tempe, Arizona",
            gpa = "4.0/4.0",
            coursework = mapOf(
                "Core" to listOf(
                    "CSE 572 Data Mining",
                    "CSE 543 Information Assurance & Security",
                    "CSE 535 Mobile Computing",
                    "CSE 565 Software Verif/Validation/Test",
                    "CSE 578 Data Visualization",
                    "CSE 579 Knowledge Representation",
                    "CSE 511 Data Processing at Scale",
                    "CSE 539 Applied Cryptography",
                    "CSE 540 Engr Blockchain Applications",
                    "CSE 575 Statistical Machine Learning"
                )
            )
        ),
        Education(
            school = "Shiv Nadar University",
            degree = "Bachelor of Technology in Computer Science and Engineering",
            period = "Aug 2020 – May 2024",
            location = "Greater Noida, India",
            gpa = "7.61/10.0",
            coursework = mapOf(
                "Core" to listOf(
                    "CSD101 Introduction to Computing and Programming",
                    "CSD201 Data Structures",
                    "CSD205 Discrete Mathematics",
                    "CSD204 Operating Systems",
                    "CSD211 Computer Organization and Architecture",
                    "CSD213 Object Oriented Programming",
                    "CSD304 Computer Networks",
                    "CSD326 Software Engineering",
                    "CSD334 Theory of Computation",
                    "CSD311 Artificial Intelligence",
                    "CSD317 Introduction to Database Systems",
                    "CSD319 Design and Analysis of Algorithms",
                    "CSD345 Software Design Lab"
                ),
                "Data Science & AI" to listOf(
                    "CCC662 Big Data-Modelling, Integration and Processing",
                    "CSD210 Introduction to Probability and Statistics",
                    "CSD357 Image Processing and Its Applications",
                    "CSD358 Information Retrieval",
                    "CSD455 Data Mining and Warehousing",
                    "SWC605 Python For Data Science",
                    "CCC805 Analysis and Business Modelling Using Excel",
                    "CCC634 A Gentle Introduction to Python"
                ),
                "Security & Blockchain" to listOf(
                    "CCC663 Blockchain-Business application and Analysis",
                    "CCC673 Introduction To Cyber Security Tools & Cyber Attacks",
                    "CSD451 Applied Cryptography",
                    "SWM320 Ethical Hacking"
                ),
                "Electrical & Electronics" to listOf(
                    "EED101 Introduction to Electrical Engineering",
                    "EED206 Digital Electronics",
                    "EED201 Signals and Systems",
                    "CCC515 Introduction to Robotics",
                    "CED309 Transportation Engineering II"
                ),
                "Engineering Fundamentals" to listOf(
                    "MAT103 Mathematical Methods I",
                    "MAT104 Mathematical Methods II",
                    "MAT161 Applied Linear Algebra",
                    "PHY101 Introduction to Physics I",
                    "PHY102 Introduction to Physics II",
                    "MED201 Materials Science and Engineering",
                    "ESD201 Engineering Science & Design",
                    "OHM401 Group Dynamics for Teams"
                ),
                "General Education & Management" to listOf(
                    "CCC518 Introduction to Psychology",
                    "CCC245 The modern world -Global history since 1760",
                    "CCC704 Environmental Studies",
                    "CCC343 Public Speaking and Persuasion",
                    "CCC423 Evolution of life",
                    "CCC522 The Brain",
                    "CCC419 Cancer, a Deadly Disease: Myths and facts",
                    "CCC416 Science of Drug Addiction and Awareness",
                    "SWE307 Principles of Management",
                    "SWE210 Project Management : Planning, Execution, Evaluation And Control"
                ),
                "Capstone Projects" to listOf(
                    "CSD493 Project-1",
                    "CSD494 Project-2/Internship"
                )
            )
        )
    )
}
