package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.exam.ExamContent
import com.example.data.exam.ExamQuestionEntity
import com.example.data.exam.ExamSubjectEntity
import com.example.data.exam.ExamTopicEntity
import com.example.data.exam.SubjectWithTopics
import com.example.data.repository.ExamRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Sealed interface representing UI state for loading Sudanese Secondary School exam questions.
 */
sealed interface QuestionsUiState {
  object Loading : QuestionsUiState
  data class Success(val questions: List<ExamQuestionEntity>) : QuestionsUiState
  data class Error(val message: String) : QuestionsUiState
}

/**
 * Filter and UI state options for Sudanese Secondary School Exams.
 */
data class ExamFilterState(
  val selectedSubjectId: String = "ALL",
  val selectedTopicId: String = "ALL",
  val selectedYear: Int? = null,
  val selectedQuestionType: String = "ALL", // "ALL", "MCQ", "PROBLEM", "REASONING", "STRUCTURED", "DIAGRAM"
  val searchQuery: String = "",
  val bookmarkedOnly: Boolean = false
)

/**
 * High-level statistical overview of student progress in Sudanese Certificate exams.
 */
data class ExamStatsState(
  val totalQuestions: Int = 0,
  val attemptedQuestions: Int = 0,
  val bookmarkedQuestions: Int = 0,
  val totalSubjects: Int = 0
)

/**
 * Dedicated ViewModel for Sudanese Secondary School Exam questions and syllabus topics.
 * Exposes observable StateFlows for UI composables using modern MVVM architecture.
 */
class ExamViewModel(
  private val examRepository: ExamRepository
) : ViewModel() {

  // --- Base Data Flows from Repository ---
  val allSubjects: StateFlow<List<ExamSubjectEntity>> = examRepository.allSubjects.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  val allSubjectsWithTopics: StateFlow<List<SubjectWithTopics>> = examRepository.allSubjectsWithTopics.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  val allTopics: StateFlow<List<ExamTopicEntity>> = examRepository.allTopics.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  val allQuestions: StateFlow<List<ExamQuestionEntity>> = examRepository.allQuestions.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  val bookmarkedQuestions: StateFlow<List<ExamQuestionEntity>> = examRepository.bookmarkedQuestions.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  val attemptedCount: StateFlow<Int> = examRepository.attemptedCount.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = 0
  )

  // --- SCQA Educational Contents StateFlow ---
  val allExamContents: StateFlow<List<ExamContent>> = examRepository.allExamContents.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  // --- Filter State ---
  private val _filterState = MutableStateFlow(ExamFilterState())
  val filterState: StateFlow<ExamFilterState> = _filterState.asStateFlow()

  // Convenient individual StateFlow delegates matching UI expectations
  private val _selectedSubjectId = MutableStateFlow("ALL")
  val selectedSubjectId: StateFlow<String> = _selectedSubjectId.asStateFlow()

  private val _selectedTopicId = MutableStateFlow("ALL")
  val selectedTopicId: StateFlow<String> = _selectedTopicId.asStateFlow()

  private val _selectedYear = MutableStateFlow<Int?>(null)
  val selectedYear: StateFlow<Int?> = _selectedYear.asStateFlow()

  private val _selectedQuestionType = MutableStateFlow("ALL")
  val selectedQuestionType: StateFlow<String> = _selectedQuestionType.asStateFlow()

  private val _searchQuery = MutableStateFlow("")
  val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

  private val _bookmarkedOnly = MutableStateFlow(false)
  val bookmarkedOnly: StateFlow<Boolean> = _bookmarkedOnly.asStateFlow()

  // --- Derived StateFlows ---

  /**
   * Available syllabus units filtered dynamically for the currently active subject.
   */
  val availableTopicsForSubject: StateFlow<List<ExamTopicEntity>> = combine(
    allTopics,
    _selectedSubjectId
  ) { topics, subjectId ->
    if (subjectId == "ALL") topics else topics.filter { it.subjectId == subjectId }
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  /**
   * Questions matching all active subject, topic, year, question type, search, and bookmark filters.
   */
  val filteredQuestions: StateFlow<List<ExamQuestionEntity>> = combine(
    allQuestions,
    _selectedSubjectId,
    _selectedTopicId,
    _selectedYear,
    combine(_selectedQuestionType, _searchQuery, _bookmarkedOnly) { type, query, bookmarked ->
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
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = emptyList()
  )

  /**
   * Questions UI State Flow exposing Loading, Success, and Error states
   * to ensure the UI can display exam content fetched from Room with proper feedback.
   */
  val questionsUiState: StateFlow<QuestionsUiState> = examRepository.allQuestions
    .map<List<ExamQuestionEntity>, QuestionsUiState> { questions ->
      QuestionsUiState.Success(questions)
    }
    .catch { throwable ->
      emit(QuestionsUiState.Error(throwable.message ?: "حدث خطأ أثناء تحميل الأسئلة من قاعدة البيانات"))
    }
    .stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = QuestionsUiState.Loading
    )

  /**
   * Filtered Questions UI State Flow combining filtered results with Loading and Error handling.
   */
  val filteredQuestionsUiState: StateFlow<QuestionsUiState> = filteredQuestions
    .map<List<ExamQuestionEntity>, QuestionsUiState> { questions ->
      QuestionsUiState.Success(questions)
    }
    .catch { throwable ->
      emit(QuestionsUiState.Error(throwable.message ?: "حدث خطأ أثناء معالجة فلاتر الأسئلة"))
    }
    .stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = QuestionsUiState.Loading
    )

  // Explicit property exposing StateFlow of questions UI state
  val questions: StateFlow<QuestionsUiState> = questionsUiState

  /**
   * Aggregate statistics for display in UI header / cards.
   */
  val statsState: StateFlow<ExamStatsState> = combine(
    allQuestions,
    attemptedCount,
    bookmarkedQuestions,
    allSubjects
  ) { questions, attempted, bookmarked, subjects ->
    ExamStatsState(
      totalQuestions = questions.size,
      attemptedQuestions = attempted,
      bookmarkedQuestions = bookmarked.size,
      totalSubjects = subjects.size
    )
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = ExamStatsState()
  )

  // --- Filter Intent Handlers ---

  fun selectSubject(subjectId: String) {
    _selectedSubjectId.value = subjectId
    _selectedTopicId.value = "ALL" // Reset topic when switching subject
    _filterState.value = _filterState.value.copy(
      selectedSubjectId = subjectId,
      selectedTopicId = "ALL"
    )
  }

  fun selectTopic(topicId: String) {
    _selectedTopicId.value = topicId
    _filterState.value = _filterState.value.copy(selectedTopicId = topicId)
  }

  fun setYearFilter(year: Int?) {
    _selectedYear.value = year
    _filterState.value = _filterState.value.copy(selectedYear = year)
  }

  fun setQuestionType(type: String) {
    _selectedQuestionType.value = type
    _filterState.value = _filterState.value.copy(selectedQuestionType = type)
  }

  fun setSearchQuery(query: String) {
    _searchQuery.value = query
    _filterState.value = _filterState.value.copy(searchQuery = query)
  }

  fun toggleBookmarkedOnly() {
    val newValue = !_bookmarkedOnly.value
    _bookmarkedOnly.value = newValue
    _filterState.value = _filterState.value.copy(bookmarkedOnly = newValue)
  }

  fun clearFilters() {
    _selectedSubjectId.value = "ALL"
    _selectedTopicId.value = "ALL"
    _selectedYear.value = null
    _selectedQuestionType.value = "ALL"
    _searchQuery.value = ""
    _bookmarkedOnly.value = false
    _filterState.value = ExamFilterState()
  }

  // --- Exam Question Actions ---

  fun toggleBookmark(question: ExamQuestionEntity) {
    viewModelScope.launch {
      examRepository.toggleBookmark(question.id, !question.isBookmarked)
    }
  }

  fun submitMcqAnswer(question: ExamQuestionEntity, selectedOption: Int) {
    viewModelScope.launch {
      val isCorrect = selectedOption == question.correctOptionIndex
      val score = if (isCorrect) question.maxMarks else 0.0f
      val studentAnswerText = when (selectedOption) {
        0 -> "أ: ${question.optionA}"
        1 -> "ب: ${question.optionB}"
        2 -> "ج: ${question.optionC}"
        3 -> "د: ${question.optionD}"
        else -> ""
      }
      examRepository.recordAttempt(
        id = question.id,
        selectedOption = selectedOption,
        studentAnswer = studentAnswerText,
        isCorrect = isCorrect,
        score = score
      )
    }
  }

  fun submitWrittenAnswer(question: ExamQuestionEntity, studentAnswer: String, selfScore: Float) {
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

  fun resetAttempt(question: ExamQuestionEntity) {
    viewModelScope.launch {
      examRepository.resetAttempt(question.id)
    }
  }

  fun addQuestion(question: ExamQuestionEntity) {
    viewModelScope.launch {
      examRepository.insertQuestion(question)
    }
  }

  fun addSubject(subject: ExamSubjectEntity) {
    viewModelScope.launch {
      examRepository.insertSubject(subject)
    }
  }

  fun addTopic(topic: ExamTopicEntity) {
    viewModelScope.launch {
      examRepository.insertTopic(topic)
    }
  }

  // --- Content Refresh (تحديث المحتوى) ---
  private val _isRefreshing = MutableStateFlow(false)
  val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

  private val _refreshFeedback = MutableStateFlow<String?>(null)
  val refreshFeedback: StateFlow<String?> = _refreshFeedback.asStateFlow()

  fun refreshContent() {
    viewModelScope.launch {
      _isRefreshing.value = true
      try {
        val total = examRepository.refreshPreseededContent()
        _refreshFeedback.value = "تم تحديث محتوى بنك الامتحانات بنجاح! إجمالي الأسئلة: $total سؤالاً."
      } catch (e: Exception) {
        _refreshFeedback.value = "حدث خطأ أثناء تحديث المحتوى: ${e.message}"
      } finally {
        _isRefreshing.value = false
      }
    }
  }

  fun dismissRefreshFeedback() {
    _refreshFeedback.value = null
  }

  /**
   * Factory provider for constructing ExamViewModel with its repository dependency.
   */
  companion object {
    fun provideFactory(examRepository: ExamRepository): ViewModelProvider.Factory =
      object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
          if (modelClass.isAssignableFrom(ExamViewModel::class.java)) {
            return ExamViewModel(examRepository) as T
          }
          throw IllegalArgumentException("Unknown ViewModel class ${modelClass.name}")
        }
      }
  }
}
