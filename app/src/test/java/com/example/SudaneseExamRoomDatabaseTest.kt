package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.exam.ExamContent
import com.example.data.exam.ExamQuestionEntity
import com.example.data.exam.ExamSubjectEntity
import com.example.data.exam.ExamTopicEntity
import com.example.data.local.AppDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class SudaneseExamRoomDatabaseTest {

  private lateinit var database: AppDatabase

  @Before
  fun initDb() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
      .allowMainThreadQueries()
      .build()
  }

  @After
  fun closeDb() {
    database.close()
  }

  @Test
  fun testInsertAndRetrieveSubjectTopicAndQuestions() = runBlocking {
    val subjectDao = database.examSubjectDao()
    val topicDao = database.examTopicDao()
    val questionDao = database.examQuestionDao()

    // 1. Insert Subject
    val physics = ExamSubjectEntity(
      id = "physics",
      nameAr = "الفيزياء",
      nameEn = "Physics",
      track = "المسار العلمي",
      icon = "⚛️",
      totalMarks = 100,
      description = "امتحانات الشهادة الثانوية السودانية - مادة الفيزياء"
    )
    subjectDao.insertSubject(physics)

    // 2. Insert Topic with foreign key to physics
    val topicShm = ExamTopicEntity(
      id = "phys_shm",
      subjectId = "physics",
      unitNumber = 1,
      titleAr = "الحركة التوافقية البسيطة والاهتزازات",
      titleEn = "Simple Harmonic Motion",
      description = "معادلات الحركة والطاقة",
      weightPercentage = 18
    )
    topicDao.insertTopic(topicShm)

    // 3. Insert Exam Question categorized by subject & topic
    val question = ExamQuestionEntity(
      id = "SD-2023-PHYS-Q01",
      subjectId = "physics",
      topicId = "phys_shm",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      isOfficialPastExam = true,
      questionType = "MCQ",
      difficultyLevel = "MEDIUM",
      questionText = "في الحركة التوافقية البسيطة لجسم مهتز، تنعدم طاقة الحركة عند:",
      optionA = "موضع الاتزان الأصلي",
      optionB = "أقصى إزاحة عن موضع الاتزان (السعة A)",
      optionC = "منتصف المسافة بين الاتزان والسعة",
      optionD = "اللحظة التي تنعدم فيها العجلة",
      correctOptionIndex = 1,
      maxMarks = 2.0f,
      modelAnswer = "الخيار الصحيح هو (ب): أقصى إزاحة عن موضع الاتزان.",
      markingRubric = "درجتان كاملتان لاختيار البديل (ب).",
      examinerNotes = "تنبيه لجان التصحيح: عند السعة x = A تكون السرعة صفر وبالتالي Ek = 0."
    )
    questionDao.insertQuestion(question)

    // Verify Subject Retrieval
    val subjects = subjectDao.getAllSubjects().first()
    assertEquals(1, subjects.size)
    assertEquals("الفيزياء", subjects[0].nameAr)

    // Verify Topic Retrieval
    val topics = topicDao.getTopicsBySubject("physics").first()
    assertEquals(1, topics.size)
    assertEquals("phys_shm", topics[0].id)
    assertEquals(18, topics[0].weightPercentage)

    // Verify Question Retrieval by Subject & Topic
    val questionsByTopic = questionDao.getQuestionsBySubjectAndTopic("physics", "phys_shm").first()
    assertEquals(1, questionsByTopic.size)
    assertEquals("SD-2023-PHYS-Q01", questionsByTopic[0].id)
    assertEquals(2023, questionsByTopic[0].examYear)
    assertEquals(1, questionsByTopic[0].correctOptionIndex)

    // Verify Relations
    val subjectWithTopics = subjectDao.getSubjectWithTopics("physics").first()
    assertNotNull(subjectWithTopics)
    assertEquals(1, subjectWithTopics?.topics?.size)

    val topicWithQuestions = topicDao.getTopicWithQuestions("phys_shm").first()
    assertNotNull(topicWithQuestions)
    assertEquals(1, topicWithQuestions?.questions?.size)
  }

  @Test
  fun testBookmarkAndStudentAttemptUpdate() = runBlocking {
    val subjectDao = database.examSubjectDao()
    val topicDao = database.examTopicDao()
    val questionDao = database.examQuestionDao()

    subjectDao.insertSubject(
      ExamSubjectEntity(id = "chem", nameAr = "الكيمياء", nameEn = "Chemistry", track = "العلمي", icon = "🧪")
    )
    topicDao.insertTopic(
      ExamTopicEntity(id = "chem_eq", subjectId = "chem", unitNumber = 1, titleAr = "الاتزان الكيميائي", titleEn = "Equilibrium")
    )
    val question = ExamQuestionEntity(
      id = "SD-2022-CHEM-Q01",
      subjectId = "chem",
      topicId = "chem_eq",
      examYear = 2022,
      questionNumber = 1,
      questionType = "MCQ",
      questionText = "قاعدة لوشاتيليه",
      correctOptionIndex = 2,
      modelAnswer = "الإجابة ج",
      markingRubric = "درجتان"
    )
    questionDao.insertQuestion(question)

    // Set Bookmark
    questionDao.setBookmark("SD-2022-CHEM-Q01", true)
    val bookmarked = questionDao.getBookmarkedQuestions().first()
    assertEquals(1, bookmarked.size)
    assertTrue(bookmarked[0].isBookmarked)

    // Record Student Attempt
    questionDao.recordStudentAttempt(
      id = "SD-2022-CHEM-Q01",
      selectedOption = 2,
      studentAnswer = "ج",
      isCorrect = true,
      score = 2.0f
    )
    val updated = questionDao.getQuestionById("SD-2022-CHEM-Q01")
    assertNotNull(updated)
    assertTrue(updated!!.isAttempted)
    assertTrue(updated.isCorrect == true)
    assertEquals(2.0f, updated.studentScore)
  }

  @Test
  fun testExamRepositoryOperations() = runBlocking {
    val repository = com.example.data.repository.ExamRepository(
      subjectDao = database.examSubjectDao(),
      topicDao = database.examTopicDao(),
      questionDao = database.examQuestionDao()
    )

    // Insert Subject via Repository
    val math = ExamSubjectEntity(
      id = "math_spec",
      nameAr = "الرياضيات المتخصصة",
      nameEn = "Specialized Mathematics",
      track = "المسار العلمي",
      icon = "📐",
      totalMarks = 100,
      description = "امتحانات الشهادة الثانوية السودانية - الرياضيات المتخصصة"
    )
    repository.insertSubject(math)

    // Insert Topic via Repository
    val calculus = ExamTopicEntity(
      id = "calc_diff",
      subjectId = "math_spec",
      unitNumber = 1,
      titleAr = "حساب التفاضل والتكامل",
      titleEn = "Calculus & Differentiation",
      description = "النهايات والاشتقاق وتطبيقاته الفيزيائية والهندسية",
      weightPercentage = 25
    )
    repository.insertTopic(calculus)

    // Insert Question via Repository
    val mathQuestion = ExamQuestionEntity(
      id = "SD-2023-MATH-Q01",
      subjectId = "math_spec",
      topicId = "calc_diff",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      questionType = "MCQ",
      questionText = "إذا كانت ص = جا(س)، فإن مشتقتها دص/دس تساوي:",
      optionA = "جتا(س)",
      optionB = "-جتا(س)",
      optionC = "قا(س)",
      optionD = "ظا(س)",
      correctOptionIndex = 0,
      maxMarks = 2.0f,
      modelAnswer = "مشتقة جا(س) هي جتا(س)",
      markingRubric = "درجتان للاختيار الصحيح"
    )
    repository.insertQuestion(mathQuestion)

    // Fetch via Repository
    val subject = repository.getSubjectById("math_spec")
    assertNotNull(subject)
    assertEquals("الرياضيات المتخصصة", subject?.nameAr)

    val topic = repository.getTopicById("calc_diff")
    assertNotNull(topic)
    assertEquals("حساب التفاضل والتكامل", topic?.titleAr)

    val questionsBySubject = repository.getQuestionsBySubject("math_spec").first()
    assertEquals(1, questionsBySubject.size)
    assertEquals("SD-2023-MATH-Q01", questionsBySubject[0].id)

    val questionsByTopic = repository.getQuestionsByTopic("calc_diff").first()
    assertEquals(1, questionsByTopic.size)

    val questionsBySubjectAndTopic = repository.getQuestionsBySubjectAndTopic("math_spec", "calc_diff").first()
    assertEquals(1, questionsBySubjectAndTopic.size)

    val years = repository.getAvailableExamYears("math_spec").first()
    assertTrue(years.contains(2023))

    // Test Bookmark & Student Attempt via Repository
    repository.toggleBookmark("SD-2023-MATH-Q01", true)
    val bookmarked = repository.bookmarkedQuestions.first()
    assertEquals(1, bookmarked.size)

    repository.recordAttempt(
      id = "SD-2023-MATH-Q01",
      selectedOption = 0,
      studentAnswer = "جتا(س)",
      isCorrect = true,
      score = 2.0f
    )
    val fetchedQ = repository.getQuestionById("SD-2023-MATH-Q01")
    assertNotNull(fetchedQ)
    assertTrue(fetchedQ!!.isAttempted)
    assertTrue(fetchedQ.isCorrect == true)
    assertEquals(2.0f, fetchedQ.studentScore)
    assertEquals(1, repository.attemptedCount.first())
  }

  @Test
  fun testExamViewModelStateFlowOperations() = runBlocking {
    val repository = com.example.data.repository.ExamRepository(
      subjectDao = database.examSubjectDao(),
      topicDao = database.examTopicDao(),
      questionDao = database.examQuestionDao()
    )

    // Insert Bio subject and genetics topic
    val bio = ExamSubjectEntity(
      id = "bio",
      nameAr = "الأحياء",
      nameEn = "Biology",
      track = "المسار العلمي",
      icon = "🧬",
      totalMarks = 100,
      description = "امتحانات الأحياء للشهادة السودانية"
    )
    repository.insertSubject(bio)

    val genetics = ExamTopicEntity(
      id = "bio_genetics",
      subjectId = "bio",
      unitNumber = 3,
      titleAr = "علم الوراثة",
      titleEn = "Genetics",
      description = "قوانين مندل وتوارث الصفات",
      weightPercentage = 20
    )
    repository.insertTopic(genetics)

    val q = ExamQuestionEntity(
      id = "SD-2023-BIO-Q01",
      subjectId = "bio",
      topicId = "bio_genetics",
      examYear = 2023,
      examSession = "الدور الأول",
      questionNumber = 1,
      questionType = "MCQ",
      questionText = "الصفة التي تظهر في جميع أفراد الجيل الأول طبقاً لمبدأ مندل الأول هي الصفة:",
      optionA = "السائدة",
      optionB = "المتنحية",
      optionC = "المرتبطة بالجنس",
      optionD = "المتوسطة",
      correctOptionIndex = 0,
      maxMarks = 2.0f,
      modelAnswer = "الصفة السائدة",
      markingRubric = "درجتان كاملتان"
    )
    repository.insertQuestion(q)

    val examViewModel = com.example.ui.viewmodel.ExamViewModel(repository)

    // 1. Verify initial StateFlow emissions
    val subjects = examViewModel.allSubjects.first { it.isNotEmpty() }
    assertEquals(1, subjects.size)
    assertEquals("الأحياء", subjects[0].nameAr)

    val topics = examViewModel.availableTopicsForSubject.first { it.isNotEmpty() }
    assertEquals(1, topics.size)
    assertEquals("علم الوراثة", topics[0].titleAr)

    val questions = examViewModel.filteredQuestions.first { it.isNotEmpty() }
    assertEquals(1, questions.size)
    assertEquals("SD-2023-BIO-Q01", questions[0].id)

    // 2. Filter testing
    examViewModel.selectSubject("chem") // Non-existent subject
    val filteredEmpty = examViewModel.filteredQuestions.first()
    assertEquals(0, filteredEmpty.size)

    examViewModel.selectSubject("bio")
    val filteredBio = examViewModel.filteredQuestions.first()
    assertEquals(1, filteredBio.size)

    // 3. Search testing
    examViewModel.setSearchQuery("مندل")
    val searched = examViewModel.filteredQuestions.first()
    assertEquals(1, searched.size)

    examViewModel.setSearchQuery("كيمياء")
    val searchNone = examViewModel.filteredQuestions.first()
    assertEquals(0, searchNone.size)

    examViewModel.clearFilters()
    val restored = examViewModel.filteredQuestions.first()
    assertEquals(1, restored.size)

    // 4. MCQ Answer submission
    examViewModel.submitMcqAnswer(q, selectedOption = 0)
    val afterAttempt = repository.getQuestionById("SD-2023-BIO-Q01")
    assertNotNull(afterAttempt)
    assertTrue(afterAttempt!!.isAttempted)
    assertTrue(afterAttempt.isCorrect == true)
    assertEquals(2.0f, afterAttempt.studentScore)

    // 5. Bookmark toggle
    examViewModel.toggleBookmark(q)
    val bookmarked = examViewModel.bookmarkedQuestions.first { it.isNotEmpty() }
    assertEquals(1, bookmarked.size)
  }

  @Test
  fun testRefreshPreseededContentOperations() = runBlocking {
    val repository = com.example.data.repository.ExamRepository(
      subjectDao = database.examSubjectDao(),
      topicDao = database.examTopicDao(),
      questionDao = database.examQuestionDao(),
      contentDao = database.examContentDao()
    )

    val totalCount = repository.refreshPreseededContent()
    assertTrue(totalCount >= 20)

    val subjects = repository.allSubjects.first { it.isNotEmpty() }
    assertTrue(subjects.size >= 8)

    val physicsQuestions = repository.getQuestionsBySubject("physics").first { it.isNotEmpty() }
    assertTrue(physicsQuestions.size >= 5)

    // Verify preseeded SCQA contents
    val scqaContents = repository.allExamContents.first { it.isNotEmpty() }
    assertTrue(scqaContents.size >= 6)
  }

  @Test
  fun testExamContentScqaFrameworkOperations() = runBlocking {
    val subjectDao = database.examSubjectDao()
    val topicDao = database.examTopicDao()
    val contentDao = database.examContentDao()

    // 1. Insert Subject & Topic for Foreign Key constraints
    val chemSubject = ExamSubjectEntity(
      id = "chem_test",
      nameAr = "الكيمياء",
      nameEn = "Chemistry",
      track = "المسار العلمي",
      icon = "🧪"
    )
    subjectDao.insertSubject(chemSubject)

    val eqTopic = ExamTopicEntity(
      id = "chem_eq_test",
      subjectId = "chem_test",
      unitNumber = 1,
      titleAr = "الاتزان الكيميائي",
      titleEn = "Chemical Equilibrium"
    )
    topicDao.insertTopic(eqTopic)

    // 2. Instantiate and Insert ExamContent using SCQA framework
    val scqaContent = ExamContent(
      id = "EC-CHEM-01",
      subjectId = "chem_test",
      topicId = "chem_eq_test",
      title = "الاتزان الديناميكي وقاعدة لوشاتيليه",
      situation = "تفاعل كيميائي انعكاسي في وعاء مغلق حيث يتساوى معدل التفاعل الأمامي والعكسي.",
      complication = "عند رفع درجة حرارة تفاعل طارد للحرارة، يضطرب الاتزان وتتغير قيمة ثابت الاتزان Kc.",
      question = "كيف ينزاح موضع الاتزان وما هو الأثر على قيمة ثابت الاتزان وفق قاعدة لوشاتيليه؟",
      answer = "ينزاح موضع الاتزان في الاتجاه الماص للحرارة (العكسي) وتقل قيمة ثابت الاتزان Kc.",
      learningLevel = "SECONDARY_CERTIFICATE",
      keyConcepts = "قاعدة لوشاتيليه، ثابت الاتزان",
      sourceReference = "كتاب الكيمياء للشهادة السودانية",
      isVerified = true
    )
    contentDao.insertExamContent(scqaContent)

    // 3. Query by Id and verify SCQA fields
    val retrieved = contentDao.getExamContentById("EC-CHEM-01")
    assertNotNull(retrieved)
    assertEquals("تفاعل كيميائي انعكاسي في وعاء مغلق حيث يتساوى معدل التفاعل الأمامي والعكسي.", retrieved!!.situation)
    assertEquals("عند رفع درجة حرارة تفاعل طارد للحرارة، يضطرب الاتزان وتتغير قيمة ثابت الاتزان Kc.", retrieved.complication)
    assertEquals("كيف ينزاح موضع الاتزان وما هو الأثر على قيمة ثابت الاتزان وفق قاعدة لوشاتيليه؟", retrieved.question)
    assertEquals("ينزاح موضع الاتزان في الاتجاه الماص للحرارة (العكسي) وتقل قيمة ثابت الاتزان Kc.", retrieved.answer)
    assertTrue(retrieved.isVerified)

    // 4. Query via Flow
    val subjectContents = contentDao.getExamContentsBySubject("chem_test").first { it.isNotEmpty() }
    assertEquals(1, subjectContents.size)
    assertEquals("EC-CHEM-01", subjectContents[0].id)

    // 5. Search by query in SCQA fields
    val searchResults = contentDao.searchExamContents("لوشاتيليه").first { it.isNotEmpty() }
    assertEquals(1, searchResults.size)

    // 6. Update and Delete
    val updated = retrieved.copy(learningLevel = "ADVANCED_REVISION")
    contentDao.updateExamContent(updated)
    val checkUpdated = contentDao.getExamContentById("EC-CHEM-01")
    assertEquals("ADVANCED_REVISION", checkUpdated?.learningLevel)

    contentDao.deleteExamContentById("EC-CHEM-01")
    val checkDeleted = contentDao.getExamContentById("EC-CHEM-01")
    assertTrue(checkDeleted == null)
  }

  @Test
  fun testExamQuestionScqaFieldsAndConversion() = runBlocking {
    val q = ExamQuestionEntity(
      id = "SD-2024-PHYS-SCQA",
      subjectId = "physics",
      topicId = "phys_shm",
      examYear = 2024,
      questionType = "PROBLEM",
      questionText = "احسب الزمن الدوري لبندول بسيط طوله 0.98 متر",
      modelAnswer = "ن = 2π √(0.98 / 9.8) = 1.99 ثانية تقريباً",
      markingRubric = "درجتان كاملتان",
      scqaSituation = "بندول بسيط يتأرجح بزوايا صغيرة تحت تأثير الجاذبية الأرضية.",
      scqaComplication = "افتراض اعتماد الزمن الدوري على كتلة كرة البندول أو سعة التأرجح.",
      scqaQuestion = "ما هو الزمن الدوري وكيف يثبت استقلاله عن الكتلة؟",
      scqaAnswer = "ن = 2 ثانية، ويعتمد فقط على الطول وتسارع الجاذبية."
    )

    assertEquals("بندول بسيط يتأرجح بزوايا صغيرة تحت تأثير الجاذبية الأرضية.", q.scqaSituation)
    assertEquals("افتراض اعتماد الزمن الدوري على كتلة كرة البندول أو سعة التأرجح.", q.scqaComplication)
    assertEquals("ما هو الزمن الدوري وكيف يثبت استقلاله عن الكتلة؟", q.scqaQuestion)
    assertEquals("ن = 2 ثانية، ويعتمد فقط على الطول وتسارع الجاذبية.", q.scqaAnswer)

    val scqa = q.toExamContent()
    assertEquals("scqa_SD-2024-PHYS-SCQA", scqa.id)
    assertEquals(q.scqaSituation, scqa.situation)
    assertEquals(q.scqaComplication, scqa.complication)
    assertEquals(q.scqaQuestion, scqa.question)
    assertEquals(q.scqaAnswer, scqa.answer)
  }
}


