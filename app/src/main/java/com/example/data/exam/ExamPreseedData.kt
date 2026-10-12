package com.example.data.exam

object ExamPreseedData {

  val subjects = listOf(
    ExamSubjectEntity(
      id = "physics",
      nameAr = "الفيزياء",
      nameEn = "Physics",
      track = "المسار العلمي",
      icon = "⚛️",
      totalMarks = 100,
      colorHex = 0xFF2563EB,
      description = "امتحانات الفيزياء للشهادة الثانوية السودانية: الحركة التوافقية، الموجات والصوت، دوائر التيار المتردد، الضوء، والفيزياء الذرية والحديثة."
    ),
    ExamSubjectEntity(
      id = "chemistry",
      nameAr = "الكيمياء",
      nameEn = "Chemistry",
      track = "المسار العلمي",
      icon = "🧪",
      totalMarks = 100,
      colorHex = 0xFF059669,
      description = "امتحانات الكيمياء للشهادة الثانوية السودانية: الاتزان الكيميائي، الأحماض والقواعد ومحاليل التقاوم، الكيمياء العضوية، الكيمياء الحرارية، والتحليل الحجمي."
    ),
    ExamSubjectEntity(
      id = "biology",
      nameAr = "الأحياء",
      nameEn = "Biology",
      track = "المسار العلمي",
      icon = "🧬",
      totalMarks = 100,
      colorHex = 0xFF0D9488,
      description = "امتحانات الأحياء للشهادة الثانوية السودانية: بيولوجيا الخلية، الوراثة الجزيئية ومبادئ مندل، وظائف الأعضاء، المناعة، والتنوع الحيوي."
    ),
    ExamSubjectEntity(
      id = "math_spec",
      nameAr = "الرياضيات المتخصصة",
      nameEn = "Specialized Mathematics",
      track = "المسار العلمي الرياضي",
      icon = "📐",
      totalMarks = 100,
      colorHex = 0xFF7C3AED,
      description = "امتحانات الرياضيات المتخصصة للشهادة السودانية: حساب التفاضل والتكامل، المصفوفات والمحددات، الأعداد المركبة، وهندسة الدائرة."
    ),
    ExamSubjectEntity(
      id = "arabic",
      nameAr = "اللغة العربية",
      nameEn = "Arabic Language",
      track = "المسار المشترك",
      icon = "📜",
      totalMarks = 100,
      colorHex = 0xFFD97706,
      description = "امتحانات اللغة العربية للشهادة السودانية: النحو والصرف، البلاغة (البيان والبديع والمعاني)، الأدب والنصوص، والمطالعة والإنشاء."
    ),
    ExamSubjectEntity(
      id = "islamic",
      nameAr = "التربية الإسلامية",
      nameEn = "Islamic Studies",
      track = "المسار المشترك",
      icon = "🕌",
      totalMarks = 100,
      colorHex = 0xFFE11D48,
      description = "امتحانات التربية الإسلامية للشهادة السودانية: علوم القرآن وتفسير سورة الحجرات، الحديث الشريف، العقيدة، والفقه والمعاملات والفرائض."
    ),
    ExamSubjectEntity(
      id = "english",
      nameAr = "اللغة الإنجليزية",
      nameEn = "English Language",
      track = "المسار المشترك",
      icon = "🌐",
      totalMarks = 100,
      colorHex = 0xFF0284C7,
      description = "امتحانات اللغة الإنجليزية لسلسلة Spine: الاستيعاب القرائي، القواعد النحوية، التراكيب، والمقال التعبيري."
    ),
    ExamSubjectEntity(
      id = "computer",
      nameAr = "علوم الحاسوب",
      nameEn = "Computer Science",
      track = "المسار التقني والعلمي",
      icon = "💻",
      totalMarks = 100,
      colorHex = 0xFF475569,
      description = "امتحانات علوم الحاسوب: معمارية الحاسوب، نظم التشغيل، الخوارزميات، البوابات المنطقية، والشبكات."
    )
  )

  val topics = listOf(
    // ================= PHYSICS TOPICS =================
    ExamTopicEntity(
      id = "phys_shm",
      subjectId = "physics",
      unitNumber = 1,
      titleAr = "الحركة التوافقية البسيطة والاهتزازات",
      titleEn = "Simple Harmonic Motion",
      description = "معادلات الإزاحة والسرعة والعجلة، طاقة الحركة وطاقة الوضع، وتطبيقات البندول البسيط والنابض الحلزوني.",
      weightPercentage = 18
    ),
    ExamTopicEntity(
      id = "phys_resonance",
      subjectId = "physics",
      unitNumber = 2,
      titleAr = "الموجات الصوتية ورنين الأعمدة الهوائية",
      titleEn = "Acoustics & Resonance",
      description = "الموجات الموقوفة، رنين الأعمدة المغلقة والمفتوحة، النغمات التوافقية، وسرعة الصوت في الهواء.",
      weightPercentage = 16
    ),
    ExamTopicEntity(
      id = "phys_circuits",
      subjectId = "physics",
      unitNumber = 3,
      titleAr = "التيار الكهربائي المتردد والدوائر المهتزة",
      titleEn = "Alternating Current Circuits",
      description = "المقاومة والمفاعلة الحثية والسعوية، دوائر الرنين الكهربائي RLC، ومعامل القدرة والمحولات الكهربائية.",
      weightPercentage = 20
    ),
    ExamTopicEntity(
      id = "phys_optics",
      subjectId = "physics",
      unitNumber = 4,
      titleAr = "الضوء وتداخل وحيود واستقطاب الموجات",
      titleEn = "Wave Optics & Interference",
      description = "تجربة شقي يانغ، الحيود في محزز الحيود، قانون سنيل، والانعكاس الكلي الداخلي والألياف البصرية.",
      weightPercentage = 16
    ),
    ExamTopicEntity(
      id = "phys_atomic",
      subjectId = "physics",
      unitNumber = 5,
      titleAr = "الفيزياء الذرية والظاهرة الكهروضوئية والنشاط الإشعاعي",
      titleEn = "Atomic Physics & Radioactivity",
      description = "فروض بلانك، معادلة أينشتاين للظاهرة الكهروضوئية، نموذج بور لذرة الهيدروجين، والانحلال الإشعاعي (ألفا، بيتا، غاما).",
      weightPercentage = 18
    ),

    // ================= CHEMISTRY TOPICS =================
    ExamTopicEntity(
      id = "chem_equilibrium",
      subjectId = "chemistry",
      unitNumber = 1,
      titleAr = "الاتزان الكيميائي الديناميكي وقانون فعل الكتلة",
      titleEn = "Chemical Equilibrium",
      description = "ثابت الاتزان Kc و Kp، العوامل المؤثرة على الاتزان، وقاعدة لوشاتيليه وتطبيقاتها الصناعية.",
      weightPercentage = 18
    ),
    ExamTopicEntity(
      id = "chem_acids_buffers",
      subjectId = "chemistry",
      unitNumber = 2,
      titleAr = "الأحماض والقواعد والأس الهيدروجيني ومحاليل التقاوم",
      titleEn = "Acids, Bases & Buffer Solutions",
      description = "ثابت تأين الأحماض والقواعد الضعيفة Ka و Kb، حساب الرقم الهيدروجيني pH، والمحاليل المنظمة ومحاليل التقاوم.",
      weightPercentage = 20
    ),
    ExamTopicEntity(
      id = "chem_organic",
      subjectId = "chemistry",
      unitNumber = 3,
      titleAr = "الكيمياء العضوية والهيدروكربونات ومشتقاتها",
      titleEn = "Organic Chemistry",
      description = "الألكانات والألكينات والألكاينات، الكحولات، الألدهيدات والكيتونات، الأحماض الكربوكسيلية، والإسترات والبلمرة.",
      weightPercentage = 24
    ),
    ExamTopicEntity(
      id = "chem_thermo",
      subjectId = "chemistry",
      unitNumber = 4,
      titleAr = "الكيمياء الحرارية وسرعة التفاعلات الكيميائية",
      titleEn = "Thermochemistry & Kinetics",
      description = "حرارة التكوين القياسية، قانون هس، طاقة التنشيط، العوامل المؤثرة في سرعة التفاعل ونظرية التصادم.",
      weightPercentage = 16
    ),
    ExamTopicEntity(
      id = "chem_analysis",
      subjectId = "chemistry",
      unitNumber = 5,
      titleAr = "التحليل الكيميائي والمعايرة الحجمية وتجارب الكواشف",
      titleEn = "Volumetric Analysis & Titration",
      description = "معايرة التعادل، المحاليل القياسية، حسابات التركيز المولاري والكتلي، والكواشف الكيميائية ونقطة التكافؤ.",
      weightPercentage = 16
    ),

    // ================= BIOLOGY TOPICS =================
    ExamTopicEntity(
      id = "bio_genetics",
      subjectId = "biology",
      unitNumber = 1,
      titleAr = "الوراثة الجزيئية وتركيب الحمض النووي DNA",
      titleEn = "Molecular Genetics & DNA",
      description = "تركيب النيوكليوتيدات، نموذج واطسون وكريك، تضاعف DNA، تصنيع البروتين والنسخ والترجمة، والطفرات الجينية.",
      weightPercentage = 24
    ),
    ExamTopicEntity(
      id = "bio_mendel",
      subjectId = "biology",
      unitNumber = 2,
      titleAr = "الوراثة المندلية وتوارث الصفات وفصائل الدم",
      titleEn = "Mendelian Genetics & Blood Groups",
      description = "قانون انعزال العوامل، قانون التوزيع الحر، السيادة غير التامة، السيادة المشتركة ونظام فصائل الدم ABO وعامل ريسوس Rh.",
      weightPercentage = 20
    ),
    ExamTopicEntity(
      id = "bio_physiology",
      subjectId = "biology",
      unitNumber = 3,
      titleAr = "فسيولوجيا الخلية والتنفس الخلوي والبناء الضوئي",
      titleEn = "Cellular Physiology & Metabolism",
      description = "مسار التحلل السكري، دورة كريبس، الفسفرة التأكسدية وسلسلة نقل الإلكترون، وتفاعلات الضوء والظلام في البناء الضوئي.",
      weightPercentage = 22
    ),
    ExamTopicEntity(
      id = "bio_immunity",
      subjectId = "biology",
      unitNumber = 4,
      titleAr = "الجهاز المناعي واستجابة الأجسام المضادة وخلايا T و B",
      titleEn = "Immunology & Immune System",
      description = "المناعة الطبيعية الفطرية والمكتسبة، دور الخلايا الليمفاوية B و T، تركيب الأجسام المضادة IgG/IgM، وتطبيقات اللقاحات والأمصال.",
      weightPercentage = 18
    ),

    // ================= MATH SPEC TOPICS =================
    ExamTopicEntity(
      id = "math_diff",
      subjectId = "math_spec",
      unitNumber = 1,
      titleAr = "حساب التفاضل وتطبيقات المشتقة الأولى والقصوى",
      titleEn = "Differential Calculus",
      description = "قواعد الاشتقاق، مشتقات الدوال الدائرية، قاعدة السلسلة، معادلة المماس والعمودي، ومعدلات التغير الزمني والقيم العظمى والصغرى.",
      weightPercentage = 22
    ),
    ExamTopicEntity(
      id = "math_integral",
      subjectId = "math_spec",
      unitNumber = 2,
      titleAr = "حساب التكامل وتطبيقات المساحات والحجوم",
      titleEn = "Integral Calculus",
      description = "التكامل غير المحدد والمحدد، التكامل بالتعويض والتجزئة، تكامل الدوال المثلثية، وحساب المساحة تحت المنحنى وحجوم الأجسام الدورانية.",
      weightPercentage = 22
    ),
    ExamTopicEntity(
      id = "math_matrices",
      subjectId = "math_spec",
      unitNumber = 3,
      titleAr = "المصفوفات والمحددات وحل المعادلات الخطية",
      titleEn = "Matrices & Determinants",
      description = "جبر المصفوفات، خواص المحددات، النظير الضربي للمصفوفة (المصفوفة الملحقة)، وقاعدة كرامر لحل منظومات المعادلات الخطية.",
      weightPercentage = 18
    ),
    ExamTopicEntity(
      id = "math_complex",
      subjectId = "math_spec",
      unitNumber = 4,
      titleAr = "الأعداد المركبة والصورة القطبية ونظرية ديموافر",
      titleEn = "Complex Numbers & De Moivre",
      description = "العمليات الجبرية على الأعداد المركبة، الصورة القطبية (المثلثية)، المقياس والسعة، وتطبيقات نظرية ديموافر وحساب الجذور.",
      weightPercentage = 16
    ),
    ExamTopicEntity(
      id = "math_circle",
      subjectId = "math_spec",
      unitNumber = 5,
      titleAr = "هندسة الدائرة والقطوع المخروطية",
      titleEn = "Geometry of the Circle",
      description = "الصورة القياسية والعامة لمعادلة الدائرة، المركز ونصف القطر، معادلة مماس الدائرة، والتقاطع مع المستقيمات.",
      weightPercentage = 14
    ),

    // ================= ARABIC TOPICS =================
    ExamTopicEntity(
      id = "arabic_grammar",
      subjectId = "arabic",
      unitNumber = 1,
      titleAr = "قواعد النحو والصرف والإعراب المنهجي",
      titleEn = "Grammar & Syntax",
      description = "المفاعيل الخمسة، الحال والتمييز، أسلوب الاستثناء، التوابع (النعت، التوكيد، العطف، البدل)، وإعراب الجمل التي لها محل والتي لا محل لها.",
      weightPercentage = 30
    ),
    ExamTopicEntity(
      id = "arabic_balagha",
      subjectId = "arabic",
      unitNumber = 2,
      titleAr = "علوم البلاغة العربية (البيان والبديع والمعاني)",
      titleEn = "Rhetoric & Figures of Speech",
      description = "التشبيه وأركانه، الاستعارة المكنية والتصريحية، الكناية، الجناس، الطباق والمقابلة، السجع، وأسلوب القصر والتوكيد.",
      weightPercentage = 22
    ),
    ExamTopicEntity(
      id = "arabic_literature",
      subjectId = "arabic",
      unitNumber = 3,
      titleAr = "الأدب والنصوص وتحليل الشعر العربي والسوداني",
      titleEn = "Arabic & Sudanese Literature",
      description = "الشعر في العصر العباسي، شعر عصر النهضة، الاتجاهات الأدبية في الشعر السوداني الحديث، ودراسة النصوص المقررة ونقدها.",
      weightPercentage = 24
    ),

    // ================= ISLAMIC TOPICS =================
    ExamTopicEntity(
      id = "islamic_hujurat",
      subjectId = "islamic",
      unitNumber = 1,
      titleAr = "علوم القرآن وتفسير سورة الحجرات",
      titleEn = "Surah Al-Hujurat Exegesis",
      description = "تفسير الآيات الكريمة، أسباب النزول، الآداب الاجتماعية، وقواعد التثبت والإصلاح بين المؤمنين ومحاربة السخرية والظن والنميمة.",
      weightPercentage = 25
    ),
    ExamTopicEntity(
      id = "islamic_hadith",
      subjectId = "islamic",
      unitNumber = 2,
      titleAr = "الحديث النبوي الشريف وشروح أحاديث الأحكام",
      titleEn = "Prophetic Traditions & Hadith",
      description = "الأحاديث النبوية المقررة، تراجم رواة الحديث، الفروق اللغوية، والأحكام الشرعية والتربوية المستنبطة.",
      weightPercentage = 20
    ),
    ExamTopicEntity(
      id = "islamic_fiqh",
      subjectId = "islamic",
      unitNumber = 3,
      titleAr = "الفقه الإسلامي وأبواب المعاملات وفقه الأسرة والميراث",
      titleEn = "Islamic Jurisprudence & Inheritance",
      description = "أحكام البيوع والمعاملات المحرمة (الربا والغرر)، فقه الأسرة (النكاح، الطلاق، الحضانة)، وأصول علم الميراث وتوزيع التركات.",
      weightPercentage = 25
    ),
    ExamTopicEntity(
      id = "islamic_aqeedah",
      subjectId = "islamic",
      unitNumber = 4,
      titleAr = "العقيدة الإسلامية وقضايا الإيمان وأثرها في السلوك",
      titleEn = "Islamic Creed & Monotheism",
      description = "أركان الإيمان، توحيد الألوهية والربوبية والأسماء والصفات، الإيمان بالقدر خيره وشره، وثمرات الإيمان في بناء شخصية المسلم.",
      weightPercentage = 20
    ),

    // ================= ENGLISH TOPICS =================
    ExamTopicEntity(
      id = "eng_comprehension",
      subjectId = "english",
      unitNumber = 1,
      titleAr = "الاستيعاب القرائي وتحليل النصوص (Spine)",
      titleEn = "Reading Comprehension & Analysis",
      description = "Direct and inferential questions, vocabulary in context, referencing pronouns, main ideas, and summarizing passages.",
      weightPercentage = 30
    ),
    ExamTopicEntity(
      id = "eng_grammar",
      subjectId = "english",
      unitNumber = 2,
      titleAr = "قواعد اللغة الإنجليزية وتراكيب الجمل (Grammar)",
      titleEn = "Grammar, Conditionals & Passive Voice",
      description = "Tense harmony, relative clauses, conditionals (types 1, 2, 3), active and passive transformation, reported speech, and phrasal verbs.",
      weightPercentage = 35
    ),
    ExamTopicEntity(
      id = "eng_composition",
      subjectId = "english",
      unitNumber = 3,
      titleAr = "الإنشاء والكتابة الوظيفية (Composition)",
      titleEn = "Essay Writing & Functional Composition",
      description = "Paragraph development, argumentative and narrative composition, letter and email format, and coherence markers.",
      weightPercentage = 25
    ),

    // ================= COMPUTER SCIENCE TOPICS =================
    ExamTopicEntity(
      id = "cs_architecture",
      subjectId = "computer",
      unitNumber = 1,
      titleAr = "معمارية الحاسوب ووحدة المعالجة المركزية (CPU)",
      titleEn = "Computer Architecture & Organization",
      description = "بنية فون نيومان، مسجلات المعالج، دورة الجلب والتنفيذ (Fetch-Execute)، والذواكر الرئيسية والثانوية (RAM, ROM, Cache).",
      weightPercentage = 30
    ),
    ExamTopicEntity(
      id = "cs_algorithms",
      subjectId = "computer",
      unitNumber = 2,
      titleAr = "الخوارزميات وهياكل البيانات والخرائط الانسيابية",
      titleEn = "Algorithms, Data Structures & Flowcharts",
      description = "تصميم وتتبع الخوارزميات، خرائط التدفق، هياكل المصفوفات والقوائم والمكدسات، وخوارزميات البحث والترتيب.",
      weightPercentage = 35
    ),
    ExamTopicEntity(
      id = "cs_logic_gates",
      subjectId = "computer",
      unitNumber = 3,
      titleAr = "البوابات المنطقية وجبر بول والدوائر الرقمية",
      titleEn = "Logic Gates & Boolean Algebra",
      description = "البوابات الأساسية (AND, OR, NOT) والمشتقة (NAND, NOR, XOR)، جداول الصواب والخطأ، وتبسيط الدوال المنطقية.",
      weightPercentage = 25
    )
  )

  val questions = listOf(
    // ------------------------------------------------------------------------
    // 1. PHYSICS - SHM (MCQ) [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-PHYS-Q01",
      subjectId = "physics",
      topicId = "phys_shm",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      isOfficialPastExam = true,
      questionType = "MCQ",
      difficultyLevel = "MEDIUM",
      questionText = "في الحركة التوافقية البسيطة لجسم مهتز، تنعدم طاقة الحركة وتصبح طاقة الوضع في قيمتها العظمى عند:",
      optionA = "موضع الاتزان الأصلي (x = 0)",
      optionB = "أقصى إزاحة عن موضع الاتزان (السعة x = ±A)",
      optionC = "منتصف المسافة بين الاتزان والسعة (x = A/2)",
      optionD = "اللحظة التي تكون فيها العجلة منعدمة تماماً",
      correctOptionIndex = 1,
      maxMarks = 2.0f,
      modelAnswer = "الخيار الصحيح هو (ب): أقصى إزاحة عن موضع الاتزان (السعة x = ±A).",
      markingRubric = "درجتان كاملتان لاختيار البديل (ب).",
      examinerNotes = "تنبيه لجان التصحيح: عند أقصى إزاحة x = A، تسكن الكتلة لحظياً (v = 0) وبالتالي Ek = 0، وتكون الطاقة كلها مخزونة كطاقة وضع Ep = ½ k A²."
    ),

    // ------------------------------------------------------------------------
    // 2. PHYSICS - SHM (Problem) [2022]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2022-PHYS-Q03",
      subjectId = "physics",
      topicId = "phys_shm",
      examYear = 2022,
      examSession = "الدور الأول",
      questionNumber = 3,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "HARD",
      questionText = "بندول بسيط طول خيطه L = 98 سم (0.98 م) وكتلة كرته 200 جم. إذا أزيحت الكرة بزاوية صغيرة وتُركت لتتذبذب:\nأ) احسب الزمن الدوري للبندول (علماً بأن g = 9.8 م/ث²).\nب) احسب تردد الحركة بالهرتز.\nج) ماذا يحدث لزمن الدورة إذا تضاعفت كتلة الكرة إلى 400 جم مع ثبات الطول؟ فسر إجابتك وفق القانون الفيزيائي.",
      modelAnswer = "أ) حساب الزمن الدوري:\nT = 2π √(L / g) = 2 × 3.1416 × √(0.98 / 9.8) = 2 × 3.1416 × √(0.1) ≈ 1.987 ثانية (أو 2.0 ثانية بالتقريب).\n\nب) التردد f = 1 / T = 1 / 1.987 ≈ 0.503 هرتز.\n\nج) لا يتغير زمن دورة البندول إطلاقاً؛ التفسير: لأن الزمن الدوري للبندول البسيط مستقل تماماً عن كتلة الكرة المهتزة ويعتمد فقط على طول الخيط وعجلة الجاذبية وفق القانون T = 2π√(L/g).",
      markingRubric = "- درجة ونصف لكتابة القانون والتعويض وحساب T.\n- درجة واحدة لحساب التردد f.\n- درجة ونصف للإجابة بأن الزمن لا يتغير مع ذكر التعليل الفيزيائي القانوني.",
      maxMarks = 4.0f,
      examinerNotes = "درج معظم الطلاب على الخطأ بافتراض أن تضاعف الكتلة يضاعف زمن الدورة. يؤكد سلم التصحيح على نيل درجة التعليل فقط بذكر استقلال القانون عن m."
    ),

    // ------------------------------------------------------------------------
    // 3. PHYSICS - Acoustics & Resonance (Problem) [2021]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2021-PHYS-Q05",
      subjectId = "physics",
      topicId = "phys_resonance",
      examYear = 2021,
      examSession = "الدور الأول",
      questionNumber = 5,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "MEDIUM",
      questionText = "عمود هوائي مغلق من أحد طرفيه طوله 20 سم (0.20 م)، حدث فيه رنين نغمة أساسية مع شوكة رنانة عند درجة حرارة معينة، فإذا كانت سرعة الصوت في الهواء 340 م/ث:\nأ) احسب الطول الموجي للموجة الصوتية المتكونة.\nب) احسب تردد الشوكة الرنانة.\nج) ما طول هذا العمود إذا أردنا الحصول على نفس التردد كعمود مفتوح الطرفين؟",
      modelAnswer = "أ) في العمود المغلق للنغمة الأساسية:\nL = λ / 4 ⇒ λ = 4 × L = 4 × 0.20 = 0.80 متر.\n\nب) تردد الشوكة الرنانة:\nf = v / λ = 340 / 0.80 = 425 هرتز.\n\nج) في العمود المفتوح الطرفين للنغمة الأساسية:\nL_مفتوح = λ / 2 = 0.80 / 2 = 0.40 متر (40 سم).",
      markingRubric = "- درجة واحدة لحساب الطول الموجي λ = 0.8 م.\n- درجة واحدة لحساب التردد f = 425 Hz.\n- درجة واحدة لحساب طول العمود المفتوح L = 40 سم.",
      maxMarks = 3.0f,
      examinerNotes = "سؤال قياسي متكرر يختبر التمييز بين شرط عقدة وطرف مفتوح (λ/4) وبين طرفين مفتوحين (λ/2)."
    ),

    // ------------------------------------------------------------------------
    // 4. PHYSICS - AC Circuits (Problem & Reasoning) [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-PHYS-Q04",
      subjectId = "physics",
      topicId = "phys_circuits",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 4,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "HARD",
      questionText = "دائرة تيار متردد موصلة على التوالي تحتوي على مقاومة أومية R = 30 أوم، وملف حثي نقي معامل حثه الذاتي L = 0.1 هنري، ومكثف سعته C = 100 ميكروفاراد (100 × 10⁻⁶ ف). إذا كان المصدر يعطي جهداً فعالاً V = 220 فولت بتردد f = 50 هرتز:\nأ) احسب المفاعلة الحثية XL والمفاعلة السعوية XC.\nب) احسب المعاوقة الكلية للدائرة Z.\nج) احسب التردد الرنيني fr لهذه الدائرة بالهرتز.",
      modelAnswer = "أ) حساب المفاعلات:\nXL = 2π f L = 2 × 3.1416 × 50 × 0.1 = 31.42 أوم.\nXC = 1 / (2π f C) = 1 / (2 × 3.1416 × 50 × 100 × 10⁻⁶) = 1 / 0.031416 ≈ 31.83 أوم.\n\nب) المعاوقة الكلية Z:\nZ = √[ R² + (XL - XC)² ] = √[ 30² + (31.42 - 31.83)² ]\n= √[ 900 + (-0.41)² ] = √[ 900 + 0.17 ] ≈ 30.003 أوم ≈ 30 أوم.\n\nج) التردد الرنيني fr:\nfr = 1 / [ 2π √(LC) ] = 1 / [ 2 × 3.1416 × √(0.1 × 10⁻⁴) ] = 1 / [ 6.283 × 10⁻² × 3.162 × 10⁻¹ ] ≈ 50.33 هرتز.",
      markingRubric = "- درجة لحساب XL و XC مع القوانين.\n- درجة ونصف لحساب المعاوقة Z.\n- درجة ونصف لحساب التردد الرنيني fr.",
      maxMarks = 4.0f,
      examinerNotes = "يلاحظ أن الدائرة قريبة جداً من حالة الرنين حيث XL ≈ XC والمعاوقة تقارب المقاومة الأومية وحدها."
    ),

    // ------------------------------------------------------------------------
    // 5. PHYSICS - Optics & Interference (Structured) [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-PHYS-Q07",
      subjectId = "physics",
      topicId = "phys_optics",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 7,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "MEDIUM",
      questionText = "في تجربة شقي يانغ لتداخل الضوء:\nأ) اذكر الشرطين الأساسيين الواجب توافرهما في المصدرين الضوئيين حتى يحدث تداخل مستديم.\nب) إذا كانت المسافة بين الشقين d = 0.2 مم، والمسافة بين الشقين والشاشة D = 1.2 م، ووُجد أن المسافة بين هدبتين مضيئتين متتاليتين Δy = 3 مم، احسب الطول الموجي للضوء المستخدم بالنانومتر.",
      modelAnswer = "أ) شرطا التداخل المستديم:\n١. أن يكون المصدران مترابطين (Coherent): أي يصدران موجات لها نفس التردد والسعة وبينهما فرق طور ثابت.\n٢. أن يكون الضوء أحادي الطول الموجي (Monochromatic).\n\nب) حساب الطول الموجي λ:\nالقانون: Δy = (λ × D) / d  ⇒  λ = (Δy × d) / D\nالتحويلات: d = 0.2 × 10⁻³ م ، D = 1.2 م ، Δy = 3 × 10⁻³ م\nλ = (3 × 10⁻³ × 0.2 × 10⁻³) / 1.2 = (0.6 × 10⁻⁶) / 1.2 = 0.5 × 10⁻⁶ م = 500 نانومتر.",
      markingRubric = "- درجتان لذكر شرطي الترابط وأحادية اللون.\n- درجتان لتطبيق قانون يانغ والتحويل واستخراج الناتج 500 nm.",
      maxMarks = 4.0f,
      examinerNotes = "يجب التدقيق على تحويل المليمترات إلى أمتار في الحسابات قبل إعطاء الدرجة الكاملة."
    ),

    // ------------------------------------------------------------------------
    // 6. PHYSICS - Atomic Physics (Photoelectric Effect) [2022]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2022-PHYS-Q09",
      subjectId = "physics",
      topicId = "phys_atomic",
      examYear = 2022,
      examSession = "الدور الأول",
      questionNumber = 9,
      isOfficialPastExam = true,
      questionType = "REASONING",
      difficultyLevel = "MEDIUM",
      questionText = "علل لما يأتي في ضوء الظاهرة الكهروضوئية:\nأ) لا تنبعث الإلكترونات الكهروضوئية من سطح فلز إذا كان تردد الضوء الساقط أقل من تردد العتبة مهما بلغت شدة الضوء.\nب) زيادة شدة الضوء الساقط (فوق تردد العتبة) تزيد من شدة التيار الكهروضوئي ولكنها لا تزيد من أقصى طاقة حركة للإلكترونات المنبعثة.",
      modelAnswer = "أ) التعليل: لأن الضوء يتكون من فوتونات طاقة كل منها E = hf؛ فإذا كان التردد أقل من تردد العتبة تكون طاقة الفوتون أقل من دالة الشغل للفلز (h f < W₀)، وبالتالي لا يستطيع الفوتون تحرير الإلكترون لأن تفاعل الفوتون مع الإلكترون تفاعل فردي (فوتون واحد يمتصه إلكترون واحد).\n\nب) التعليل: زيادة شدة الضوء تعني زيادة عدد الفوتونات الساقطة في الثانية دون تغيير طاقة الفوتون الواحد، مما يزيد عدد الإلكترونات المتحررة وبالتالي يزداد التيار؛ أما طاقة الحركة العظمى (Ek_max = hf - W₀) فتعتمد حصراً على تردد الفوتون الساقط وليس على عدده.",
      markingRubric = "- درجة ونصف للتعليل الأول استناداً إلى دالة الشغل والكمات.\n- درجة ونصف للتعليل الثاني بالتمييز بين طاقة الفوتون وعدد الفوتونات.",
      maxMarks = 3.0f,
      examinerNotes = "سؤال نظري محوري يعتمد عليه الفهم الكوانتي ويفرق بين النظرية الموجية الكلاسيكية ونظرية الكم."
    ),

    // ------------------------------------------------------------------------
    // 7. CHEMISTRY - Equilibrium (MCQ) [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-CHEM-Q02",
      subjectId = "chemistry",
      topicId = "chem_equilibrium",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 2,
      isOfficialPastExam = true,
      questionType = "MCQ",
      difficultyLevel = "MEDIUM",
      questionText = "وفق قاعدة لوشاتيليه، في التفاعل المتزن الطارد للحرارة:\n2 SO₂(g) + O₂(g) ⇌ 2 SO₃(g) + حرارة\nيزداد إنتاج غاز ثالث أكسيد الكبريت SO₃ عند:",
      optionA = "رفع درجة حرارة وعاء التفاعل",
      optionB = "خفض الضغط الكلي الواقع على النظام",
      optionC = "زيادة الضغط وخفض درجة الحرارة معاً",
      optionD = "إضافة عامل حفاز إلى التفاعل",
      correctOptionIndex = 2,
      maxMarks = 2.0f,
      modelAnswer = "الخيار الصحيح هو (ج): زيادة الضغط وخفض درجة الحرارة.",
      markingRubric = "درجتان لاختيار البديل (ج).",
      examinerNotes = "التعليل: التفاعل طارد للحرارة فخفض الحرارة يزيحه نحو اليمين لإنتاج مزيد من SO3، وعدد مولات الغاز في المتفاعلات (3 مول) أكبر من النواتج (2 مول) فزيادة الضغط تزيحه نحو الطرف الأقل حجماً (اليمين)."
    ),

    // ------------------------------------------------------------------------
    // 8. CHEMISTRY - Equilibrium (Problem Calculation) [2022]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2022-CHEM-Q04",
      subjectId = "chemistry",
      topicId = "chem_equilibrium",
      examYear = 2022,
      examSession = "الدور الأول",
      questionNumber = 4,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "HARD",
      questionText = "وُضع 0.8 مول من غاز النيتروجين N₂ و 0.6 مول من غاز الهيدروجين H₂ في وعاء مغلق سعته 2 لتر عند درجة حرارة معينة، وسُمح للتفاعل بالوصول إلى حالة الاتزان:\nN₂(g) + 3 H₂(g) ⇌ 2 NH₃(g)\nفإذا وُجد عند الاتزان أن كمية غاز النشادر NH₃ المتكونة تساوي 0.2 مول، احسب:\nأ) تركيز كل من N₂ و H₂ و NH₃ عند الاتزان بالمول/لتر.\nب) قيمة ثابت الاتزان Kc لهذا التفاعل مع ذكر وحدته.",
      modelAnswer = "أ) التراكيز عند الاتزان:\nحجم الوعاء V = 2 لتر.\nتركيز NH₃ عند الاتزان = 0.2 / 2 = 0.10 مول/لتر.\nكمية N₂ المستهلكة = نصف كمية NH₃ المتكونة = 0.10 / 2 = 0.05 مول/لتر.\nكمية H₂ المستهلكة = (3/2) × كمية NH₃ = 1.5 × 0.10 = 0.15 مول/لتر.\n\nالتركيز الابتدائي لـ N₂ = 0.8 / 2 = 0.40 مول/لتر.\n[N₂] عند الاتزان = 0.40 - 0.05 = 0.35 مول/لتر.\n\nالتركيز الابتدائي لـ H₂ = 0.6 / 2 = 0.30 مول/لتر.\n[H₂] عند الاتزان = 0.30 - 0.15 = 0.15 مول/لتر.\n\nب) حساب ثابت الاتزان Kc:\nKc = [NH₃]² / ([N₂] × [H₂]³)\nKc = (0.10)² / (0.35 × (0.15)³)\nKc = 0.01 / (0.35 × 0.003375) = 0.01 / 0.001181 ≈ 8.47 (لتر/مول)².",
      markingRubric = "- درجة لحساب التراكيز المولارية الابتدائية.\n- درجة ونصف لحساب التغير وتراكيز الاتزان الثلاثة.\n- درجة ونصف لكتابة قانون Kc والتعويض الدقيق واستخراج القيمة والوحدة.",
      maxMarks = 4.0f,
      examinerNotes = "يجب التأكيد على قسمة عدد المولات على الحجم (2 لتر)؛ يقع معظم الطلاب في فخ التعويض المباشر بعدد المولات بدلاً من المولارية."
    ),

    // ------------------------------------------------------------------------
    // 9. CHEMISTRY - Acids & Buffer Solutions (Problem) [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-CHEM-Q03",
      subjectId = "chemistry",
      topicId = "chem_acids_buffers",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 3,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "HARD",
      questionText = "محلول منظم (محلول تقاوم) يتكون من حمض الأسيتيك CH₃COOH بتركيز 0.2 مول/لتر وأسيتات الصوديوم CH₃COONa بتركيز 0.3 مول/لتر:\nأ) احسب قيمة الرقم الهيدروجيني pH لهذا المحلول المنظم علماً بأن ثابت تأين الحمض Ka = 1.8 × 10⁻⁵ وأن log(1.8) = 0.26 و log(1.5) = 0.18.\nب) فسر كيف يقاوم هذا المحلول التغير في الرقم الهيدروجيني عند إضافة قطرات قليلة من حمض قوي مثل HCl.",
      modelAnswer = "أ) حساب الرقم الهيدروجيني pH:\npKa = -log(Ka) = -log(1.8 × 10⁻⁵) = 5 - log(1.8) = 5 - 0.26 = 4.74.\nباستخدام معادلة هندرسون-هاسلبالخ:\npH = pKa + log([الملح] / [الحمض])\npH = 4.74 + log(0.3 / 0.2) = 4.74 + log(1.5) = 4.74 + 0.18 = 4.92.\n\nب) تفسير المقاومة:\nعند إضافة حمض قوي (أيونات H⁺)، تتفاعل هذه الأيونات مع قاعدة المحلول المرافقة (أيون الأسيتات CH₃COO⁻):\nCH₃COO⁻ + H⁺ ⇌ CH₃COOH\nفيتكون حمض ضعيف قليل التأين، ويبقى تركيز H⁺ شبه ثابت ولا يتغير الرقم الهيدروجيني إلا بمقدار ضئيل جداً.",
      markingRubric = "- درجة ونصف لحساب pKa وكتابة معادلة هندرسون-هاسلبالخ.\n- درجة ونصف لحساب النسبة والناتج النهائي pH = 4.92.\n- درجة واحدة لكتابة معادلة التفاعل التفسيرية لمقاومة الحمض المضاف.",
      maxMarks = 4.0f,
      examinerNotes = "مسائل المحاليل المنظمة تتكرر في الورقة الامتحانية السودانية؛ يُطلب من الطالب كتابة معادلة امتصاص أيونات الهيدروجين لتأكيد الدرجة."
    ),

    // ------------------------------------------------------------------------
    // 10. CHEMISTRY - Organic Chemistry (Reactions & Conversions) [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-CHEM-Q06",
      subjectId = "chemistry",
      topicId = "chem_organic",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 6,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "MEDIUM",
      questionText = "اكتب المعادلات الكيميائية الرمزية الموزونة مع ذكر شروط التفاعل لكل من التحويلات الآتية:\n١) تحضير الإيثيلين (الإيثين) من الإيثانول بواسطة حمض الكبريتيك المركز.\n٢) أكسدة الإيثانول بالعامل المؤكسد (K₂Cr₂O₇ / H₂SO₄) للحصول على حمض الإيثانويك (حمض الخليك).\n٣) تفاعل حمض الخليك مع الإيثانول لتكوين إستر إيثيل الإيثانوات مع ذكر اسم الرائحة المميزة للناتج.",
      modelAnswer = "١) نزع الماء من الإيثانول:\nC₂H₅OH ──(حمض كبريتيك مركز / 180°C)──> CH₂=CH₂ + H₂O\n\n٢) أكسدة الإيثانول التامة:\nCH₃CH₂OH + 2[O] ──(K₂Cr₂O₇ / H⁺)──> CH₃COOH + H₂O\n(يمر أولاً بمرحلة الأسيتالدهيد CH₃CHO ثم يتأكسد لحمض الخليك).\n\n٣) تفاعل الأسترة:\nCH₃COOH + C₂H₅OH ──(H₂SO₄ مركز)──⇌ CH₃COOC₂H₅ + H₂O\nالناتج: إستر إيثيل إيثانوات ذو رائحة عطرية فواحة تشبه رائحة الفواكه (التفاح).",
      markingRubric = "- درجة ونصف للمعادلة الأولى مع درجة الحرارة 180°C.\n- درجة ونصف لمعادلة الأكسدة التامة.\n- درجتان لتفاعل الأسترة وكتابة صفة الرائحة الفاكهية.",
      maxMarks = 5.0f,
      examinerNotes = "يجب التشديد على كتابة درجة الحرارة 180°C لنزع الماء لإنتاج الإيثين؛ إذا كتب الطالب 140°C يكون الناتج إيثر إيثيلي وتُحذف الدرجة."
    ),

    // ------------------------------------------------------------------------
    // 11. MATH SPEC - Differential Calculus (Derivative Rules) [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-MATH-Q01",
      subjectId = "math_spec",
      topicId = "math_diff",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "MEDIUM",
      questionText = "أوجد المشتقة الأولى (د ص / د س) لكل من الدوال الآتية:\n١) ص = (٣س² - ٥)⁴\n٢) ص = (س + ٢) / (٢س - ١)\n٣) ص = جا²(٣س) + جتا(٥س)",
      modelAnswer = "١) ص = (٣س² - ٥)⁴ (باستخدام قاعدة القوة وقاعدة السلسلة):\nد ص / د س = ٤(٣س² - ٥)³ × (٦س) = ٢٤س (٣س² - ٥)³.\n\n٢) ص = (س + ٢) / (٢س - ١) (باستخدام قاعدة قسمة دالتين):\nد ص / د س = [(٢س - ١)(١) - (س + ٢)(٢)] / (٢س - ١)²\n= [٢س - ١ - ٢س - ٤] / (٢س - ١)² = -٥ / (٢س - ١)².\n\n٣) ص = [جا(٣س)]² + جتا(٥س):\nد ص / د س = ٢ جا(٣س) × [٣ جتا(٣س)] + [-٥ جا(٥س)]\n= ٦ جا(٣س) جتا(٣س) - ٥ جا(٥س)\n= ٣ جا(٦س) - ٥ جا(٥س).",
      markingRubric = "- درجة ونصف للفقرة الأولى (قاعدة القوس ومشتقة ما بداخل القوس).\n- درجتان للفقرة الثانية (تطبيق قانون القسمة واختصار البسط).\n- درجة ونصف للفقرة الثالثة (مشتقة الدوال المثلثية والزوايا).",
      maxMarks = 5.0f,
      examinerNotes = "يشترط سلم تصحيح الشهادة السودانية التبسيط النهائي للمقادير الجبرية وعدم ترك الأقواس غير مفكوكة في بسط قاعدة القسمة."
    ),

    // ------------------------------------------------------------------------
    // 12. MATH SPEC - Integral Calculus (Definite Integral & Area) [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-MATH-Q02",
      subjectId = "math_spec",
      topicId = "math_integral",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 2,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "HARD",
      questionText = "أ) احسب التكامل غير المحدد: ∫ (٣س² + ٤س - ٥) د س.\nب) أوجد قيمة التكامل المحدد: ∫ من ٠ إلى ٣ لـ (٢س + ١) د س.\nج) احسب مساحة المنطقة المحصورة بين منحنى الدالة ص = س² - ٤ ومحور السينات في الفترة [-٢ ، ٢].",
      modelAnswer = "أ) التكامل غير المحدد:\n∫ (٣س² + ٤س - ٥) د س = ٣ (س³/٣) + ٤ (س²/٢) - ٥س + ث = س³ + ٢س² - ٥س + ث.\n\nب) التكامل المحدد:\n∫₀³ (٢س + ١) د س = [ س² + س ] من ٠ إلى ٣\n= [ (٣)² + ٣ ] - [ ٠ + ٠ ] = ٩ + ٣ = ١٢ وحدة مربعة.\n\nج) حساب المساحة:\nمنحنى ص = س² - ٤ يقع تحت محور السينات في الفترة [-٢ ، ٢] لأن ص ≤ ٠.\nالمساحة م = | ∫₋₂² (س² - ٤) د س | = - ∫₋₂² (س² - ٤) د س\n= [ ٤س - (س³/٣) ] من -٢ إلى ٢\nعند س = ٢: ٤(٢) - (٨/٣) = ٨ - ٢.٦٧ = ٥.٣٣ = ١٦/٣.\nعند س = -٢: ٤(-٢) - (-٨/٣) = -٨ + (٨/٣) = -١٦/٣.\nم = (١٦/٣) - (-١٦/٣) = ٣٢ / ٣ ≈ ١٠.٦٧ وحدة مربعة.",
      markingRubric = "- درجة ونصف للتكامل غير المحدد مع ثابت التكامل ث.\n- درجة ونصف للتكامل المحدد والتعويض الصحيح.\n- درجتان لحساب المساحة المحصورة وتطبيق القيمة المطلقة للمنحنى تحت المحور.",
      maxMarks = 5.0f,
      examinerNotes = "يجب استخدام القيمة المطلقة لحساب المساحة؛ الناتج يجب أن يكون موجباً دائماً."
    ),

    // ------------------------------------------------------------------------
    // 13. MATH SPEC - Matrices & Cramer's Rule [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-MATH-Q05",
      subjectId = "math_spec",
      topicId = "math_matrices",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 5,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "MEDIUM",
      questionText = "باستخدام قاعدة كرامر (طريقة المحددات)، أوجد مجموعة حل منظومة المعادلتين الآتيتين:\n٢س + ٣ص = ١٣\n٥س - ٢ص = ٤",
      modelAnswer = "١) حساب محدد المعاملات Δ:\nΔ = | ٢   ٣ |\n    | ٥  -٢ |\nΔ = (٢ × -٢) - (٣ × ٥) = -٤ - ١٥ = -١٩.\nبما أن Δ ≠ ٠، فللنظام حل وحيد.\n\n٢) حساب محدد س (Δس):\nΔس = | ١٣   ٣ |\n     |  ٤  -٢ |\nΔس = (١٣ × -٢) - (٣ × ٤) = -٢٦ - ١٢ = -٣٨.\n\n٣) حساب محدد ص (Δص):\nΔص = | ٢  ١٣ |\n     | ٥   ٤ |\nΔص = (٢ × ٤) - (١٣ × ٥) = ٨ - ٦٥ = -٥٧.\n\n٤) حساب المجهولين س و ص:\nس = Δس / Δ = -٣٨ / -١٩ = ٢.\nص = Δص / Δ = -٥٧ / -١٩ = ٣.\nمجموعة الحل: { (٢ ، ٣) }.",
      markingRubric = "- درجة لحساب محدد المعاملات Δ = -19.\n- درجة لحساب Δس = -38.\n- درجة لحساب Δص = -57.\n- درجة لحساب س = 2 و ص = 3 وكتابة مجموعة الحل.",
      maxMarks = 4.0f,
      examinerNotes = "طريقة كرامر سؤال مضمون في ورقة الرياضيات المتخصصة، والخطأ الشائع يكمن في إشارات الأقطار في فك المحدد."
    ),

    // ------------------------------------------------------------------------
    // 14. BIOLOGY - DNA Structure & Replication [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-BIO-Q02",
      subjectId = "biology",
      topicId = "bio_genetics",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 2,
      isOfficialPastExam = true,
      questionType = "REASONING",
      difficultyLevel = "MEDIUM",
      questionText = "علل لما يأتي تعليلاً علمياً دقيقاً وفق دراستك لتركيب ومضاعفة الحمض النووي DNA:\nأ) يوصف تضاعف الحمض النووي DNA بأنه 'تضاعف شبه محافظ' (Semi-conservative).\nب) يتطلب فصل شريطي لولب DNA الغني بالزوج (C-G) درجة حرارة أعلى من اللولب الغني بالزوج (A-T).\nج) اتجاه بناء الشريط الجديد بواسطة إنزيم بلمرة DNA يكون دائماً من ٥' إلى ٣' فقط.",
      modelAnswer = "أ) يوصف بالشبه محافظ: لأن كل جزيء DNA ناتج يحتوي على شريط أصلي قديم من الجزيء الأم وشريط جديد متمم تم بناؤه حديثاً.\n\nب) لأن القواعد النيتروجينية C و G ترتبط بثلاث روابط هيدروجينية قوية، بينما يرتبط A و T برابطتين هيدروجينيتين فقط، مما يتطلب طاقة حرارية أكبر لكسر الروابط الثلاثية.\n\nج) لأن إنزيم بلمرة DNA لا يستطيع إضافة نيوكليوتيدة جديدة إلا إلى ذرة الكربون رقم ٣' الحاملة لمجموعة الهيدروكسيل الحرة (3'-OH) في النيوكليوتيدة السابقة.",
      markingRubric = "- درجة واحدة لكل تعليل صحيح ودقيق علمياً.",
      maxMarks = 3.0f,
      examinerNotes = "التأكيد على ذكر عدد الروابط الهيدروجينية (3 مقابل 2) في الفقرة (ب)."
    ),

    // ------------------------------------------------------------------------
    // 15. BIOLOGY - Mendelian Genetics (Monohybrid & Dihybrid Cross) [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-BIO-Q04",
      subjectId = "biology",
      topicId = "bio_mendel",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 4,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "HARD",
      questionText = "تزوج رجل فصيلة دمه A غير متماثل الجينات (هجين) وموجب عامل ريسوس هجين (Rh⁺) من امرأة فصيلة دمها B هجينة وسالبة عامل ريسوس (Rh⁻):\nأ) اكتب الطرز الجينية للأبوين للأليلات المعنية.\nب) وضح بالرسم الوراثي (مربع بانيت أو التوزيع) الطرز المظهرية والجينية المتوقعة للأبناء ونسبها المئوية.\nج) ما احتمال ولادة طفل فصيلة دمه O وسالب عامل ريسوس (Rh⁻)؟",
      modelAnswer = "أ) الطرز الجينية للآباء:\n- الأب: I^A i R r  (فصيلة A هجين، Rh⁺ هجين)\n- الأم: I^B i r r  (فصيلة B هجين، Rh⁻ سالب)\n\nب) أمشاج الأب: (I^A R) ، (I^A r) ، (i R) ، (i r).\nأمشاج الأم: (I^B r) ، (i r).\n\nالتزاوج يفرز ٨ احتمالات وراثية متساوية (نسبة كل منها 1/8 = 12.5%):\n١. I^A I^B Rr (فصيلة AB موجبة)\n٢. I^A I^B rr (فصيلة AB سالبة)\n٣. I^A i Rr (فصيلة A موجبة)\n٤. I^A i rr (فصيلة A سالبة)\n٥. I^B i Rr (فصيلة B موجبة)\n٦. I^B i rr (فصيلة B سالبة)\n٧. ii Rr (فصيلة O موجبة)\n٨. ii rr (فصيلة O سالبة)\n\nج) احتمال ولادة طفل فصيلة دمه O وسالب العامل Rh (ii rr):\nالاحتمال = 1 / 8 = 12.5%.",
      markingRubric = "- درجة لكتابة طراز الآباء الجيني الصحيح.\n- درجتان لتوزيع الأمشاج ومربع بانيت والنتائج الثمانية.\n- درجة واحدة لاستخراج احتمال الطفل ii rr = 1/8.",
      maxMarks = 4.0f,
      examinerNotes = "مسألة وراثة وراثية قياسية تجمع بين وراثة فصائل الدم وعامل ريسوس، ويُشترط استخدام الرموز الوراثية المعتمدة في منهج الشهادة السودانية."
    ),

    // ------------------------------------------------------------------------
    // 16. ARABIC - Grammar & Parsing [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-ARAB-Q01",
      subjectId = "arabic",
      topicId = "arabic_grammar",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "MEDIUM",
      questionText = "اقرأ الجملة الآتية ثم أجب عما يليها من متطلبات:\n'عاد الجنودُ الأبطالُ من المعركةِ رافعينَ راياتِ النصرِ'\n١) أعرب ما تحته خط: [الأبطالُ] ، [رافعينَ] ، [راياتِ].\n٢) حوّل الحال في الجملة السابقة من حال مفردة إلى حال جملة اسمية مع الضبط التام بالشكل.",
      modelAnswer = "١) الإعراب التام:\n- [الأبطالُ]: نعت (صفة) للجنود مرفوع وعلامة رفعه الضمة الظاهرة على آخره.\n- [رافعينَ]: حال منصوبة وعلامة نصبها الياء لأنها جمع مذكر سالم.\n- [راياتِ]: مفعول به لاسم الفاعل (رافعين) منصوب وعلامة نصبه الكسرة نيابة عن الفتحة لأنه جمع مؤنث سالم وهو مضاف.\n\n٢) تحويل الحال المفردة إلى جملة اسمية:\n'عاد الجنودُ الأبطالُ من المعركةِ [وهم رافعون] راياتِ النصرِ'.\n(واو الحال، وهم: مبتدأ، رافعون: خبر مرفوع بالواو).",
      markingRubric = "- درجة لإعراب الأبطال.\n- درجة لإعراب رافعين.\n- درجة لإعراب راياتِ (مع مراعاة الكسرة لجمع المؤنث السالم وإعمال اسم الفاعل).\n- درجة لتحويل الجملة وضبط (وهم رافعون).",
      maxMarks = 4.0f,
      examinerNotes = "يخطئ الطلاب كثيراً في نصب (رايات) بالفتحة، والتصحيح يعتمد الكسرة حصراً لأنها جمع مؤنث سالم."
    ),

    // ------------------------------------------------------------------------
    // 17. ARABIC - Balagha (Rhetoric & Metaphor) [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-ARAB-Q03",
      subjectId = "arabic",
      topicId = "arabic_balagha",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 3,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "MEDIUM",
      questionText = "بين الصورة البيانية (نوع الاستعارة وسر جمالها) في التعبيرين الآتيين:\nأ) قال تعالى: ﴿وَالصُّبْحِ إِذَا تَنَفَّسَ﴾ [التكوير: ١٨]\nب) قال الشاعر في رثاء القائد: 'وَأَقْبَلَ يَمْشِي فِي البِسَاطِ فَمَا دَرَى .. إِلَى البَحْرِ يَسْعَى أَمْ إِلَى البَدْرِ يَرْتَقِي'",
      modelAnswer = "أ) في قوله تعالى: ﴿وَالصُّبْحِ إِذَا تَنَفَّسَ﴾:\n- نوع الصورة: استعارة مكنية؛ حيث شبه الصبح بكائن حي (إنسان) يتنفس، وحذف المشبه به (الإنسان) ودل عليه بشيء من لوازمه وهو 'التنفس' على سبيل الاستعارة المكنية.\n- سر الجمال: التشخيص وإبراز المعنى في صورة حية ناطقة.\n\nب) في قول الشاعر: 'إِلَى البَحْرِ يَسْعَى أَمْ إِلَى البَدْرِ يَرْتَقِي':\n- نوع الصورة: استعارة تصريحية؛ حيث شبه الممدوح بالبحر في جوده وكرمه، وبالبدر في رفعة مكانته، وحذف المشبه (الممدوح) وصرح بلفظ المشبه به (البحر، البدر).\n- سر الجمال: التوضيح والمبالغة المقبولة في إظهار عظمة الممدوح.",
      markingRubric = "- درجتان لتحليل الآية الكريمة (استعارة مكنية، المشبه والمشبه به المحذوف، وسر الجمال التشخيص).\n- درجتان لتحليل بيت الشعر (استعارة تصريحية والتصريح بالمشبه به وسر الجمال).",
      maxMarks = 4.0f,
      examinerNotes = "التفريق بين المكنية (حذف المشبه به) والتصريحية (التصريح بالمشبه به وحذف المشبه) ركيزة رئيسية في تصحيح ورقة البلاغة."
    ),

    // ------------------------------------------------------------------------
    // 18. ISLAMIC - Surah Al-Hujurat [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-ISLAM-Q01",
      subjectId = "islamic",
      topicId = "islamic_hujurat",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "EASY",
      questionText = "قال تعالى: ﴿يَا أَيُّهَا الَّذِينَ آمَنُوا إِن جَاءَكُمْ فَاسِقٌ بِنَبَإٍ فَتَبَيَّنُوا أَن تُصِيبُوا قَوْمًا بِجَهَالَةٍ فَتُصْبِحُوا عَلَىٰ مَا فَعَلْتُمْ نَادِمِينَ﴾ [الحجرات: ٦]\nأ) ما سبب نزول الآية الكريمة المذكورة أعلاه؟\nب) بيّن معنى المفردتين: [فاسق] ، [فتبينوا].\nج) ما القاعدة الإرشادية والتربوية التي ترسيها هذه الآية الكريمة في بناء أمن المجتمع؟",
      modelAnswer = "أ) سبب النزول: نزلت في الوليد بن عقبة بن أبي معيط حين بعثه رسول الله ﷺ ليقبض زكاة بني المصطلق، فخاف ورجع وقال: إنهم منعوا الزكاة وهمّوا بقتلي، فهمّ المسلمون بغزوهم، حتى قدم وفد بني المصطلق وبيّنوا كذبه وتمسكهم بالإسلام.\n\nب) معاني الكلمات:\n- فاسق: الخارج عن طاعة الله، الذي لا يوثق بصدقه وعدالته.\n- فتبينوا: تثبتوا وتأكدوا من صدق الخبر وصحته قبل أن تحكموا أو تتصرفوا.\n\nج) القاعدة التربوية: وجوب التثبت والتحري والتحقيق في الأخبار والشائعات، وعدم الاعتماد على كلام مجهولي العدالة، حفظاً لدماء الأبرياء وأعراضهم ومنعاً لندم يلحق المجتمع عند الحكم بالظن.",
      markingRubric = "- درجة ونصف لسبب النزول الصحيح (حادثة الوليد وبني المصطلق).\n- درجة لمعاني الكلمات.\n- درجة ونصف للقاعدة التربوية التثبت ومنع الشائعات.",
      maxMarks = 4.0f,
      examinerNotes = "سؤال أساسي في ورقة التربية الإسلامية يتطلب الإلمام التام بسبب النزول المعتمد في المنهج المدرسي السوداني."
    ),

    // ------------------------------------------------------------------------
    // 19. ISLAMIC - Inheritance & Islamic Fiqh [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-ISLAM-Q03",
      subjectId = "islamic",
      topicId = "islamic_fiqh",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 3,
      isOfficialPastExam = true,
      questionType = "PROBLEM",
      difficultyLevel = "MEDIUM",
      questionText = "توفي رجل وترك تركة مقدارها ٤٨,٠٠٠ جنيه سوداني، وانحصر ورثته في: (زوجة ، وأم ، وابن واحد):\nأ) بين نصيب كل وارث من الورثة مع ذكر السبب الفقهي لكل نصيب.\nب) احسب المقدار المالي المستحق لكل واحد منهم بالجنيه.",
      modelAnswer = "أ) الأنصبة الشرعية:\n١. الزوجة: تستحق الثمن (١/٨) فرضاً، لوجود الفرع الوارث (الابن) لقوله تعالى: ﴿فَإِن كَانَ لَكُمْ وَلَدٌ فَلَهُنَّ الثُّمُنُ مِمَّا تَرَكْتُم﴾.\n٢. الأم: تستحق السدس (١/٦) فرضاً، لوجود الفرع الوارث لقوله تعالى: ﴿وَلأَبَوَيْهِ لِكُلِّ وَاحِدٍ مِّنْهُمَا السُّدُسُ مِمَّا تَرَكَ إِن كَانَ لَهُ وَلَدٌ﴾.\n٣. الابن: يرث الباقي تعصيباً (عصبة بالنفس) بعد أصحاب الفروض لحديث: (ألحقوا الفرائض بأهلها، فما بقي فهو لأولى رجل ذكر).\n\nب) الحساب المالي:\n- أصل المسألة من ٢٤.\n- نصيب الزوجة = ٤٨,٠٠٠ × (١/٨) = ٦,٠٠٠ جنيه.\n- نصيب الأم = ٤٨,٠٠٠ × (١/٦) = ٨,٠٠٠ جنيه.\n- مجموع الفروض = ٦,٠٠٠ + ٨,٠٠٠ = ١٤,٠٠٠ جنيه.\n- نصيب الابن (الباقي تعصيباً) = ٤٨,٠٠٠ - ١٤,٠٠٠ = ٣٤,٠٠٠ جنيه.",
      markingRubric = "- درجتان لبيان الفروض الشرعية مع الدليل القرآني والحديثي.\n- درجتان لتوزيع المقادير المالية الصحيحة.",
      maxMarks = 4.0f,
      examinerNotes = "مسائل المواريث في الشهادة السودانية يجب أن تُختم بالتوزيع المالي الدقيق والتحقق من مجموع الأنصبة مساوياً للتركة."
    ),

    // ------------------------------------------------------------------------
    // 20. ENGLISH - Grammar (Conditionals & Passive Voice) [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-ENG-Q02",
      subjectId = "english",
      topicId = "eng_grammar",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 2,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "MEDIUM",
      questionText = "Rewrite the following sentences according to the instructions given in brackets:\n1. If you don't water these plants regularly, they will die. [Begin with: Unless...]\n2. The Nile Basin engineers have completed the hydro-electric project ahead of schedule. [Change into Passive Voice]\n3. He didn't study hard, so he failed the entrance examination. [Begin with: If he had...]",
      modelAnswer = "1. Unless you water these plants regularly, they will die.\n(Or: Unless these plants are watered regularly, they will die).\n\n2. The hydro-electric project has been completed ahead of schedule by the Nile Basin engineers.\n\n3. If he had studied hard, he would have passed the entrance examination (or: he would not have failed the entrance examination).",
      markingRubric = "- 1 mark for sentence 1 (Unless eliminates 'don't').\n- 1.5 marks for passive voice (has been completed + correct subject).\n- 1.5 marks for third conditional (had studied ... would have passed).",
      maxMarks = 4.0f,
      examinerNotes = "Common error: students mistakenly write 'Unless you don't water', which results in a double negative and zero marks."
    ),

    // ------------------------------------------------------------------------
    // 21. COMPUTER SCIENCE - Logic Gates & Truth Tables [2023]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2023-CS-Q01",
      subjectId = "computer",
      topicId = "cs_logic_gates",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "MEDIUM",
      questionText = "لديك الدالة المنطقية: F = (A AND B) OR (NOT A AND C)\nأ) صمم جدول الصواب والخطأ (Truth Table) لهذه الدالة المنطقية لجميع احتمالات المدخلات A و B و C.\nب) وضح بالرسم التخطيطي الدائرة المنطقية المكافئة باستخدام البوابات الأساسية (AND, OR, NOT).",
      modelAnswer = "أ) جدول الصواب والخطأ (٨ احتمالات):\nA | B | C | (A AND B) | NOT A | (NOT A AND C) | F\n0 | 0 | 0 |     0     |   1   |       0       | 0\n0 | 0 | 1 |     0     |   1   |       1       | 1\n0 | 1 | 0 |     0     |   1   |       0       | 0\n0 | 1 | 1 |     0     |   1   |       1       | 1\n1 | 0 | 0 |     0     |   0   |       0       | 0\n1 | 0 | 1 |     0     |   0   |       0       | 0\n1 | 1 | 0 |     1     |   0   |       0       | 1\n1 | 1 | 1 |     1     |   0   |       0       | 1\n\nب) المخطط المنطقي:\n- بوابة AND أولى مدخلاها A و B.\n- بوابة NOT لقلب المدخل A ليصبح NOT A.\n- بوابة AND ثانية مدخلاها (NOT A) و C.\n- بوابة OR رئيسية تجمع مخرجي بوابتي AND لتعطي المخرج النهائي F.",
      markingRubric = "- درجتان لجدول الصواب والخطأ التام مع القيم الثمانية الصحيحة لـ F.\n- درجتان لرسم وتسمية البوابات المنطقية التخطيطية بدقة.",
      maxMarks = 4.0f,
      examinerNotes = "يجب ترتيب المدخلات A, B, C بالترتيب الثنائي القياسي (000 إلى 111) لسهولة المراجعة والتدقيق."
    ),

    // ------------------------------------------------------------------------
    // 22. COMPUTER SCIENCE - Algorithms & CPU Architecture [2024]
    // ------------------------------------------------------------------------
    ExamQuestionEntity(
      id = "SD-2024-CS-Q03",
      subjectId = "computer",
      topicId = "cs_architecture",
      examYear = 2024,
      examSession = "الدور الأول",
      questionNumber = 3,
      isOfficialPastExam = true,
      questionType = "STRUCTURED",
      difficultyLevel = "EASY",
      questionText = "في معمارية الحاسوب ودورة تنفيذ التعليمات:\nأ) اشرح باختصار المراحل الثلاث الرئيسية لدورة التعليمة (Fetch - Decode - Execute Cycle).\nب) ما الدور الذي يقوم به كل من المسجلين الآتيين داخل وحدة المعالجة المركزية (CPU):\n١. عداد البرنامج (Program Counter - PC).\n٢. مسجل التعليمات (Instruction Register - IR).",
      modelAnswer = "أ) مراحل دورة التعليمة:\n١. الجلب (Fetch): نقل التعليمة التالية المطلوب تنفيذها من الذاكرة الرئيسية RAM إلى مسجل التعليمات في المعالج عبر ناقل البيانات.\n٢. فك التشفير (Decode): قيام وحدة التحكم (Control Unit) بتحليل كود العملية (Opcode) وفهم الأمر وتحديد المعاملات المطلوبة.\n٣. التنفيذ (Execute): قيام وحدة الحساب والمنطق (ALU) أو وحدة التحكم بتنفيذ العملية وتخزين النتيجة في المسجلات أو الذاكرة.\n\nب) وظائف المسجلات:\n١. عداد البرنامج (PC): يحتفظ بعنوان (Address) التعليمة التالية في الذاكرة المقرر جلبها للتنفيذ، وتتم زيادته تلقائياً بعد كل عملية جلب.\n٢. مسجل التعليمات (IR): يحتفظ بنسخة من التعليمة الحالية التي يجري فك تشفيرها وتنفيذها داخل المعالج.",
      markingRubric = "- درجتان لشرح مراحل الجلب والفك والتنفيذ.\n- درجتان لبيان دور عداد البرنامج ومسجل التعليمات.",
      maxMarks = 4.0f,
      examinerNotes = "سؤال قياسي يتكرر سنوياً في ورقة علوم الحاسوب للشهادة الثانوية السودانية."
    )
  )

  // ==========================================================================
  // SCQA EDUCATIONAL CONTENT (إطار المحتوى التعليمي المنهجي SCQA)
  // Situation, Complication, Question, Answer for Sudanese Secondary School
  // ==========================================================================
  val examContents = listOf(
    ExamContent(
      id = "EC-PHYS-SHM",
      subjectId = "physics",
      topicId = "phys_shm",
      title = "الحركة التوافقية البسيطة والاهتزازات",
      situation = "جسم متصل بنابض مرن أو بندول بسيط يتذبذب حول موضع اتزانه المستقر، حيث يخضع لقوة إرجاع خطية تتناسب طردياً مع الإزاحة وتعاكسها في الاتجاه وفق قانون هوك (ق = -ك س).",
      complication = "عند زيادة سعة الاهتزاز أو تغيير كتلة الثقل، يقع الطلاب في خطأ شائع بافتراض أن الزمن الدوري أو التردد الزاوي يتغيران مع السعة، أو يغفلون عن تحول الطاقة الميكانيكية الكلية بين طاقة وضع مرونية وطاقة حركة عند نقاط الانعطاف وموضع الاتزان.",
      question = "كيف نثبت رياضياً وفيزيائياً أن الزمن الدوري للبندول والنابض التوافقي مستقل عن سعة الحركة، وما هي معادلة السرعة والعجلة اللحظية عند الإزاحة القصوى وموضع الاتزان؟",
      answer = "نثبت ذلك من المعادلة التفاضلية للحركة التوافقية: د²س/دن² + ω² س = 0، حيث التردد الزاوي ω = √(ك/م) للنابض، و ω = √(جـ/ل) للبندول. وبما أن ω والزمن الدوري ن = 2π/ω يعتمدان حصراً على ثوابت المنظومة ولا يظهر فيهما حد السعة (أ)، فإن الزمن الدوري يظل ثابتاً مهما تغيرت السعة (في حدود الزوايا الصغيرة). عند الإزاحة القصوى (س = أ): تكون السرعة ع = 0 (سكون لحظي)، وتصل العجلة لقيمتها العظمى جـ = -ω² أ موجهة نحو موضع الاتزان.",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "الحركة التوافقية، التردد الزاوي، الزمن الدوري، قانون هوك، حفظ الطاقة الميكانيكية",
      sourceReference = "كتاب الفيزياء - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    ),
    ExamContent(
      id = "EC-PHYS-AC-RESONANCE",
      subjectId = "physics",
      topicId = "phys_resonance",
      title = "دوائر التيار المتردد والرنين الكهربائي (RLC)",
      situation = "دائرة تيار متردد متصلة على التوالي تحتوي على مقاومة أومية (R) وملف حثي نقي (L) ومكثف كهربي (C)، يغذيها مصدر فرق جهد متردد جهده اللحظي ق = ق₀ جا(ω ن).",
      complication = "تنشأ معاوقة كلية (Z) للدائرة نتيجة تداخل المفاعلة الحثية (XL = ωL) التي تقدم طور الجهد عن التيار بـ 90 درجة، والمفاعلة السعوية (XC = 1/ωC) التي تؤخر الجهد عن التيار بـ 90 درجة، مما يجعل سريان التيار دالة متغيرة بتغير تردد المصدر.",
      question = "متى تصل الدائرة إلى حالة الرنين الكهربائي، وما هو شرط الرنين وتردد الرنين الرياضي، وكيف تنعكس هذه الحالة على المعاوقة وشدة التيار وزاوية الطور وعامل القدرة؟",
      answer = "تصل الدائرة لحالة الرنين عندما تتساوى المفاعلة الحثية مع المفاعلة السعوية (XL = XC)، أي: ωL = 1/(ωC)، ومنها تردد الرنين الطبيعي د₀ = 1 / (2π √(LC)). عند الرنين: تنعدم المحصلة التفاعلية (XL - XC = 0)، وتصل المعاوقة لأدنى قيمة ممكنة وتساوي المقاومة الأومية الصرفة (Z = R)، ويصل التيار لأقصى شدة فعالة (ت = ق / R)، وتكون زاوية الطور φ = 0 (الجهد والتيار متفقان في الطور)، ويكون معامل القدرة جتا(φ) = 1 (استهلاك قدرة فعالة قصوى).",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "الرنين الكهربائي، المعاوقة، المفاعلة الحثية والسعوية، زاوية الطور، معامل القدرة",
      sourceReference = "كتاب الفيزياء - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    ),
    ExamContent(
      id = "EC-CHEM-EQUILIBRIUM",
      subjectId = "chemistry",
      topicId = "chem_equilibrium",
      title = "الاتزان الكيميائي الديناميكي وقاعدة لوشاتيليه",
      situation = "في التفاعلات الكيميائية الانعكاسية داخل نظام مغلق، يتساوى معدل التفاعل الأمامي مع معدل التفاعل العكسي وتثبت تراكيز المواد المتفاعلة والناتجة، ويعبر عن ذلك بثابت الاتزان الكيميائي Kc عند ثبوت درجة الحرارة.",
      complication = "عند تعرض النظام المتزن لمؤثر خارجي كالتغير في الضغط أو التركيز أو درجة الحرارة، يضطرب الاتزان ويحدث انزياح موضعي للتركيزات حتى يعود النظام إلى حالة اتزان جديدة.",
      question = "وفق قاعدة لوشاتيليه، كيف يؤثر رفع درجة الحرارة وزيادة الضغط الكلي على موضع الاتزان وقيمة ثابت الاتزان Kc في تفاعل هابر الصناعي: N₂(g) + 3H₂(g) ⇌ 2NH₃(g) + 92 kJ؟",
      answer = "١) أثر الحرارة: تفاعل هابر طارد للحرارة (ΔH < 0). وفق قاعدة لوشاتيليه، عند رفع درجة الحرارة ينزاح التفاعل في الاتجاه الماص للحرارة (الاتجاه العكسي نحو اليسار) لاستهلاك الحرارة المضافة، مما يقلل تركيز الأمونيا الناتجة ويزيد تركيز المتفاعلات، وبالتالي تقل قيمة ثابت الاتزان Kc. ٢) أثر الضغط: عدد المولات الغازية في المتفاعلات (4 مول) أكبر من النواتج (2 مول). عند زيادة الضغط، ينزاح الاتزان نحو الحجم الأقل (الاتجاه الأمامي نحو تكوين الأمونيا)، مع بقاء قيمة Kc ثابتة لأن الضغط لا يغير قيمة ثابت الاتزان.",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "الاتزان الديناميكي، قاعدة لوشاتيليه، ثابت الاتزان Kc، التفاعلات الطاردة والماصة",
      sourceReference = "كتاب الكيمياء - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    ),
    ExamContent(
      id = "EC-CHEM-BUFFERS",
      subjectId = "chemistry",
      topicId = "chem_buffers",
      title = "محاليل التقاوم (Buffers) والتنظيم الأيوني للرقم الهيدروجيني",
      situation = "محلول التقاوم المنظم يتكون من حمض ضعيف وقاعدته المرافقة (الملح) أو قاعدة ضعيفة وحمضها المرافق، ويتميز بقدرته على الحفاظ على استقرار الرقم الهيدروجيني pH عند إضافة مقادير ضئيلة من حمض قوي أو قاعدة قوية.",
      complication = "يخلط الطلاب بين تأثير الأيون المشترك والتأين الذاتي للماء، أو يظنون أن سعة التقاوم غير محدودة، أو يخطئون في كتابة معادلات تفاعل أيونات H⁺ و OH⁻ المضافة مع مكونات المزيج المنظم.",
      question = "كيف يفسر كيميائياً ثبات الرقم الهيدروجيني لمحلول منظم من حمض الخليك (CH₃COOH) وخلات الصوديوم (CH₃COONa) عند إضافة قطرات من حمض الهيدروكلوريك أو هيدروكسيد الصوديوم؟",
      answer = "١) عند إضافة حمض قوي (أيونات H⁺): تتفاعل أيونات الهيدروجين مع أيونات الأسيتات (CH₃COO⁻) وفيرة التركيز في المحلول لتكوين حمض خليك ضعيف التأين: CH₃COO⁻ + H⁺ ⇌ CH₃COOH، فيستهلك معظم الهيدروجين المضاف ويبقى pH شبه ثابت. ٢) عند إضافة قاعدة قوية (أيونات OH⁻): تتفاعل أيونات الهيدروكسيد مع جزيئات حمض الخليك غير المتأينة: CH₃COOH + OH⁻ ⇌ CH₃COO⁻ + H₂O، فيستهلك الهيدروكسيد وتتحول إلى ماء، وبذلك يقاوم المحلول التغير في الأس الهيدروجيني بفضل توازن منظومة التقاوم.",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "المحاليل المنظمة، سعة التقاوم، الأيون المشترك، الأس الهيدروجيني pH",
      sourceReference = "كتاب الكيمياء - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    ),
    ExamContent(
      id = "EC-MATH-CALCULUS",
      subjectId = "math_spec",
      topicId = "math_differentiation",
      title = "حساب التفاضل والتكامل والنظرية الأساسية في التحليل الرياضي",
      situation = "يربط حساب التفاضل والتكامل بين معدل التغير اللحظي للدوال (المشتقة د'(س)) وبين التراكم الهندسي والمساحات المستوية تحت المنحنى (التكامل المحدد).",
      complication = "يتعامل الطلاب مع قواعد التفاضل والتكامل كقوانين مجردة دون إدراك الرابط الهندسي والفيزيائي الذي توفره النظرية الأساسية، مما يسبب صعوبة في استنتاج المشتقات العكسية وحساب الشغل الميكانيكي أو المساحة المحددة.",
      question = "كيف نوظف النظرية الأساسية للتفاضل والتكامل لحساب التكامل المحدد للدالة د(س) = 3س² - 2س + 4 في الفترة [1، 3]، وما المعنى الهندسي والفيزيائي للنتيجة؟",
      answer = "نوجد المشتقة العكسية (الدالة المقابلة): ت(س) = ∫(3س² - 2س + 4) د س = س³ - س² + 4س. نطبق النظرية الأساسية: [ت(س)] من 1 إلى 3 = ت(3) - ت(1). ت(3) = (3)³ - (3)² + 4(3) = 27 - 9 + 12 = 30. ت(1) = (1)³ - (1)² + 4(1) = 1 - 1 + 4 = 4. إذن قيمة التكامل = 30 - 4 = 26. هندسياً: يمثل هذا الناتج مساحة المنطقة المستوية المحصورة بين منحنى الدالة ومحور السينات في الفترة [1، 3]. فيزيائياً: إذا كانت الدالة تمثل قوة متغيرة ق(س)، فإن الناتج يمثل الشغل الكلي المبذول بالجول (26 جول).",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "التفاضل، التكامل المحدد، الدالة المقابلة، المساحة تحت المنحنى، الشغل الميكانيكي",
      sourceReference = "كتاب الرياضيات المتخصصة - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    ),
    ExamContent(
      id = "EC-BIO-MENDEL",
      subjectId = "biology",
      topicId = "bio_genetics",
      title = "قانون مندل الأول وانعزال العوامل الوراثية",
      situation = "في الكائنات الحية ثنائية المجموعة الصبغية (2n)، يحمل كل كائن زوجاً من العوامل الوراثية (الأليلات) لكل صفة، يُورث أحدهما من الأب والآخر من الأم.",
      complication = "عند تزاوج سلالتين نقيتين تختلفان في صفة متبادلة، تختفي الصفة المتنحية تماماً في الجيل الأول ثم تعاود الظهور مجدداً في الجيل الثاني بنسبة 3 : 1، مما استوجب تفسيراً علمياً لكيفية انتقال العوامل دون اختلاط أو اندماج كيميائي دائم.",
      question = "ما هو نص قانون مندل الأول (انعزال العوامل)، وكيف نفسر وراثياً بالرموز ومربع بانيت نواتج تزاوج نبات بسلة أرجواني الأزهار نقي (RR) مع آخر أبيض الأزهار (rr) في الجيلين الأول والثاني؟",
      answer = "نص القانون: 'عند تزاوج فردين نقيين يختلفان في زوج من الصفات المتضادة، تظهر الصفة السائدة في جميع أفراد الجيل الأول (100%)، وتنعزل العوامل الوراثية عند تكوين الأمشاج لتظهر الصفتان في الجيل الثاني بنسبة 3 سائد : 1 متنحي'. التفسير: الآباء (P): RR × rr -> الأمشاج: R و r -> الجيل الأول (F1): Rr بنسبة 100% أرجواني الأزهار هجين. عند التلقيح الذاتي للجيل الأول (Rr × Rr): تنعزل الأمشاج إلى (R و r) من كل طرف، فينتج الجيل الثاني (F2): 1 RR : 2 Rr : 1 rr وراثياً، و 3 أرجواني : 1 أبيض مظهرياً.",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "قانون مندل الأول، انعزال العوامل، الصفة السائدة والمتنحية، الطراز الجيني والمظهري",
      sourceReference = "كتاب الأحياء - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    ),
    ExamContent(
      id = "EC-ARABIC-GRAMMAR",
      subjectId = "arabic",
      topicId = "arabic_grammar",
      title = "أحكام المستثنى بـ 'إلا' في النحو العربي",
      situation = "يتألف أسلوب الاستثناء في اللغة العربية من أركان ثلاثة: المستثنى منه، وأداة الاستثناء (مثل إلا)، والاسم الواقع بعدها وهو المستثنى.",
      complication = "يختلف إعراب المستثنى بـ 'إلا' اختلافاً جذرياً باختلاف نوع جملة الاستثناء (تام مثبت، تام منفي، ناقص مفرغ)، ويقع الطلاب في خطأ إعرابه دوماً منصوباً على الاستثناء حتى في سياق الحصر والتفريغ.",
      question = "ما هي القواعد الثلاث الحاكمة لإعراب المستثنى بـ 'إلا'، وكيف نعرب الكلمة الواقعة بعد إلا في: 'حضر الطلاب إلا خالداً'، و 'ما تأخر الطلاب إلا زيدٌ / زيداً'، و 'ما فاز إلا المجتهدُ'؟",
      answer = "١) التام المثبت (المستثنى منه موجود والجملة موجبة): يجب نصب المستثنى. 'حضر الطلاب إلا خالداً': خالداً: مستثنى منصوب وجوباً وعلامة نصبه الفتحة الظاهرة. ٢) التام المنفي (المستثنى منه موجود والجملة منفية): يجوز نصبه على الاستثناء أو إتباعه بدلاً من المستثنى منه. 'ما تأخر الطلاب إلا زيدٌ / زيداً': زيدٌ: بدل مرفوع من الطلاب، زيداً: مستثنى منصوب جوازاً. ٣) الناقص المنفي / المفرغ (المستثنى منه محذوف والجملة منفية): يُعرب بحسب موقعه من الجملة كما لو حذفت ما وإلا. 'ما فاز إلا المجتهدُ': المجتهدُ: فاعل مرفوع للفعل فاز وعلامة رفعه الضمة الظاهرة.",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "أسلوب الاستثناء، تام مثبت، تام منفي، استثناء مفرغ، النصب والبدلية",
      sourceReference = "كتاب قواعد اللغة العربية - الصف الثالث الثانوي - وزارة التربية والتعليم السودانية",
      isVerified = true
    )
  )
}

