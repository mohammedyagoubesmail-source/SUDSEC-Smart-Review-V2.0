package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.exam.ExamQuestionEntity
import com.example.data.exam.ExamSubjectEntity
import com.example.data.exam.ExamTopicEntity
import com.example.data.local.AppDatabase
import com.example.data.model.Course
import com.example.data.model.Flashcard
import com.example.data.model.Lesson
import com.example.data.model.PracticalActivity
import com.example.data.model.Question
import com.example.data.model.SpacedReviewItem
import com.example.data.repository.AppRepository
import com.example.data.repository.ExamRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface Screen {
  object Dashboard : Screen
  object Courses : Screen
  data class CourseDetail(val courseId: String) : Screen
  data class LessonViewer(val lessonId: String) : Screen
  object QuestionBank : Screen
  object SpacedRevision : Screen
  object PracticalSimulations : Screen
  data class SimulationDetail(val simId: String) : Screen
  object PlatformGuide : Screen
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
  val repository: AppRepository
  val examRepository: ExamRepository

  init {
    val db = AppDatabase.getDatabase(application, viewModelScope)
    repository = AppRepository(
      courseDao = db.courseDao(),
      lessonDao = db.lessonDao(),
      questionDao = db.questionDao(),
      practicalDao = db.practicalDao(),
      spacedReviewDao = db.spacedReviewDao(),
      flashcardDao = db.flashcardDao()
    )
    examRepository = ExamRepository(
      subjectDao = db.examSubjectDao(),
      topicDao = db.examTopicDao(),
      questionDao = db.examQuestionDao(),
      contentDao = db.examContentDao()
    )
  }

  // Navigation Stack
  private val _navigationStack = MutableStateFlow<List<Screen>>(listOf(Screen.Dashboard))
  val currentScreen: StateFlow<Screen> = MutableStateFlow<Screen>(Screen.Dashboard).apply {
    viewModelScope.launch {
      _navigationStack.collect { stack ->
        value = stack.lastOrNull() ?: Screen.Dashboard
      }
    }
  }

  fun navigateTo(screen: Screen) {
    val current = _navigationStack.value
    if (current.lastOrNull() != screen) {
      _navigationStack.value = current + screen
    }
  }

  fun navigateBack(): Boolean {
    val current = _navigationStack.value
    return if (current.size > 1) {
      _navigationStack.value = current.dropLast(1)
      true
    } else {
      false
    }
  }

  fun navigateToRoot(screen: Screen) {
    _navigationStack.value = listOf(screen)
  }

  // ==========================================
  // Sudanese Secondary School Exam Schema Flow
  // ==========================================

  val allExamSubjects: StateFlow<List<ExamSubjectEntity>> = examRepository.allSubjects.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val allExamTopics: StateFlow<List<ExamTopicEntity>> = examRepository.allTopics.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val allExamQuestions: StateFlow<List<ExamQuestionEntity>> = examRepository.allQuestions.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val bookmarkedExamQuestions: StateFlow<List<ExamQuestionEntity>> = examRepository.bookmarkedQuestions.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val examAttemptedCount: StateFlow<Int> = examRepository.attemptedCount.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    0
  )

  // Filters for Sudanese Exam Questions categorized by Subject & Topic
  private val _selectedExamSubjectId = MutableStateFlow("ALL")
  val selectedExamSubjectId: StateFlow<String> = _selectedExamSubjectId.asStateFlow()

  private val _selectedExamTopicId = MutableStateFlow("ALL")
  val selectedExamTopicId: StateFlow<String> = _selectedExamTopicId.asStateFlow()

  private val _selectedExamYear = MutableStateFlow<Int?>(null)
  val selectedExamYear: StateFlow<Int?> = _selectedExamYear.asStateFlow()

  private val _selectedQuestionType = MutableStateFlow("ALL") // "ALL", "MCQ", "PROBLEM", "REASONING", "STRUCTURED"
  val selectedQuestionType: StateFlow<String> = _selectedQuestionType.asStateFlow()

  private val _examSearchQuery = MutableStateFlow("")
  val examSearchQuery: StateFlow<String> = _examSearchQuery.asStateFlow()

  private val _examBookmarkedOnly = MutableStateFlow(false)
  val examBookmarkedOnly: StateFlow<Boolean> = _examBookmarkedOnly.asStateFlow()

  // Dynamic list of topics filtered by currently selected subject
  val availableTopicsForSubject: StateFlow<List<ExamTopicEntity>> = combine(
    allExamTopics,
    _selectedExamSubjectId
  ) { topics, subjectId ->
    if (subjectId == "ALL") topics else topics.filter { it.subjectId == subjectId }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Dynamic filtered questions categorized by subject, topic, year, type, search
  val filteredExamQuestions: StateFlow<List<ExamQuestionEntity>> = combine(
    allExamQuestions,
    _selectedExamSubjectId,
    _selectedExamTopicId,
    _selectedExamYear,
    combine(_selectedQuestionType, _examSearchQuery, _examBookmarkedOnly) { type, query, bookmarked ->
      Triple(type, query, bookmarked)
    }
  ) { questions, subjectId, topicId, year, (type, query, bookmarked) ->
    questions.filter { q ->
      val matchesSubject = subjectId == "ALL" || q.subjectId == subjectId
      val matchesTopic = topicId == "ALL" || q.topicId == topicId
      val matchesYear = year == null || q.examYear == year
      val matchesType = type == "ALL" || q.questionType == type
      val matchesBookmarked = !bookmarked || q.isBookmarked
      val matchesSearch = query.isBlank() ||
        q.questionText.contains(query, ignoreCase = true) ||
        q.modelAnswer.contains(query, ignoreCase = true) ||
        q.examinerNotes.contains(query, ignoreCase = true)

      matchesSubject && matchesTopic && matchesYear && matchesType && matchesBookmarked && matchesSearch
    }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  fun selectExamSubject(subjectId: String) {
    _selectedExamSubjectId.value = subjectId
    // Reset topic filter when switching subjects if the current topic doesn't belong to the new subject
    _selectedExamTopicId.value = "ALL"
  }

  fun selectExamTopic(topicId: String) {
    _selectedExamTopicId.value = topicId
  }

  fun setExamYearFilter(year: Int?) {
    _selectedExamYear.value = year
  }

  fun setExamQuestionType(type: String) {
    _selectedQuestionType.value = type
  }

  fun setExamSearchQuery(query: String) {
    _examSearchQuery.value = query
  }

  fun toggleExamBookmarkedOnly() {
    _examBookmarkedOnly.value = !_examBookmarkedOnly.value
  }

  fun toggleExamBookmark(question: ExamQuestionEntity) {
    viewModelScope.launch {
      examRepository.toggleBookmark(question.id, !question.isBookmarked)
    }
  }

  fun submitExamMcqAnswer(question: ExamQuestionEntity, selectedOption: Int) {
    viewModelScope.launch {
      val isCorrect = selectedOption == question.correctOptionIndex
      val score = if (isCorrect) question.maxMarks else 0.0f
      examRepository.recordAttempt(
        id = question.id,
        selectedOption = selectedOption,
        studentAnswer = when (selectedOption) {
          0 -> "أ: ${question.optionA}"
          1 -> "ب: ${question.optionB}"
          2 -> "ج: ${question.optionC}"
          3 -> "د: ${question.optionD}"
          else -> ""
        },
        isCorrect = isCorrect,
        score = score
      )
    }
  }

  fun submitExamWrittenAnswer(question: ExamQuestionEntity, studentAnswer: String, selfScore: Float) {
    viewModelScope.launch {
      val isCorrect = selfScore >= (question.maxMarks * 0.7f)
      examRepository.recordAttempt(
        id = question.id,
        selectedOption = -1,
        studentAnswer = studentAnswer,
        isCorrect = isCorrect,
        score = selfScore
      )
    }
  }

  fun resetExamAttempt(question: ExamQuestionEntity) {
    viewModelScope.launch {
      examRepository.resetAttempt(question.id)
    }
  }

  fun addNewExamQuestion(question: ExamQuestionEntity) {
    viewModelScope.launch {
      examRepository.insertQuestion(question)
    }
  }

  // Content Refresh (تحديث المحتوى)
  private val _isRefreshingContent = MutableStateFlow(false)
  val isRefreshingContent: StateFlow<Boolean> = _isRefreshingContent.asStateFlow()

  private val _contentRefreshFeedback = MutableStateFlow<String?>(null)
  val contentRefreshFeedback: StateFlow<String?> = _contentRefreshFeedback.asStateFlow()

  fun refreshExamContent() {
    viewModelScope.launch {
      _isRefreshingContent.value = true
      try {
        val total = examRepository.refreshPreseededContent()
        _contentRefreshFeedback.value = "تم تحديث محتوى بنك الامتحانات بنجاح! إجمالي الأسئلة: $total سؤالاً معتمداً."
      } catch (e: Exception) {
        _contentRefreshFeedback.value = "حدث خطأ أثناء تحديث المحتوى: ${e.message}"
      } finally {
        _isRefreshingContent.value = false
      }
    }
  }

  fun dismissContentRefreshFeedback() {
    _contentRefreshFeedback.value = null
  }

  // ==========================================
  // Legacy Course / Lesson / Practice Support
  // ==========================================

  val allCourses: StateFlow<List<Course>> = repository.allCourses.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val allLessons: StateFlow<List<Lesson>> = repository.allLessons.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val completedLessonsCount: StateFlow<Int> = repository.completedLessonsCount.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    0
  )

  fun toggleLessonCompleted(lesson: Lesson) {
    viewModelScope.launch {
      repository.toggleLessonCompleted(lesson.id, !lesson.isCompleted)
    }
  }

  fun toggleLessonBookmark(lesson: Lesson) {
    viewModelScope.launch {
      repository.toggleLessonBookmark(lesson.id, !lesson.isBookmarked)
    }
  }

  val allQuestions: StateFlow<List<Question>> = repository.allQuestions.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  private val _questionCourseFilter = MutableStateFlow("ALL")
  val questionCourseFilter = _questionCourseFilter.asStateFlow()

  fun setQuestionCourseFilter(courseId: String) {
    _questionCourseFilter.value = courseId
  }

  val filteredQuestions = combine(allQuestions, _questionCourseFilter) { list, filter ->
    if (filter == "ALL") list else list.filter { it.courseId == filter }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  fun submitQuestionAnswer(question: Question, selectedIndex: Int) {
    viewModelScope.launch {
      val isCorrect = selectedIndex == question.correctOptionIndex
      val updated = question.copy(
        isAttempted = true,
        selectedAnswerIndex = selectedIndex,
        isCorrect = isCorrect
      )
      repository.updateQuestion(updated)
    }
  }

  fun resetQuestionAttempt(question: Question) {
    viewModelScope.launch {
      val updated = question.copy(
        isAttempted = false,
        selectedAnswerIndex = -1,
        isCorrect = null
      )
      repository.updateQuestion(updated)
    }
  }

  val allPracticals: StateFlow<List<PracticalActivity>> = repository.allPracticals.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val pendingReviews: StateFlow<List<SpacedReviewItem>> = repository.pendingReviews.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  fun markReviewCompleted(item: SpacedReviewItem) {
    viewModelScope.launch {
      repository.completeSpacedReview(item)
    }
  }

  val allFlashcards: StateFlow<List<Flashcard>> = repository.allFlashcards.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  fun toggleFlashcardMastered(flashcard: Flashcard) {
    viewModelScope.launch {
      repository.toggleFlashcardMastered(flashcard.id, !flashcard.isMastered)
    }
  }
}
