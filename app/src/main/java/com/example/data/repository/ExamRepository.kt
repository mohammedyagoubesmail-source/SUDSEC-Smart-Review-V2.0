package com.example.data.repository

import com.example.data.exam.ExamContent
import com.example.data.exam.ExamContentDao
import com.example.data.exam.ExamQuestionDao
import com.example.data.exam.ExamQuestionEntity
import com.example.data.exam.ExamSubjectDao
import com.example.data.exam.ExamSubjectEntity
import com.example.data.exam.ExamTopicDao
import com.example.data.exam.ExamTopicEntity
import com.example.data.exam.SubjectWithQuestions
import com.example.data.exam.SubjectWithTopics
import com.example.data.exam.TopicWithQuestions
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Repository interface for Sudanese Secondary School Exam database operations.
 * Clean abstraction separating Room DAOs from the UI / ViewModel layer.
 */
class ExamRepository(
  private val subjectDao: ExamSubjectDao,
  private val topicDao: ExamTopicDao,
  private val questionDao: ExamQuestionDao,
  private val contentDao: ExamContentDao? = null
) {

  // --- Subjects ---
  val allSubjects: Flow<List<ExamSubjectEntity>> = subjectDao.getAllSubjects()
  val allSubjectsWithTopics: Flow<List<SubjectWithTopics>> = subjectDao.getAllSubjectsWithTopics()

  suspend fun getSubjectById(id: String): ExamSubjectEntity? = subjectDao.getSubjectById(id)

  fun getSubjectWithTopics(subjectId: String): Flow<SubjectWithTopics?> =
    subjectDao.getSubjectWithTopics(subjectId)

  fun getSubjectWithQuestions(subjectId: String): Flow<SubjectWithQuestions?> =
    subjectDao.getSubjectWithQuestions(subjectId)

  suspend fun insertSubject(subject: ExamSubjectEntity) = subjectDao.insertSubject(subject)

  // --- Topics ---
  val allTopics: Flow<List<ExamTopicEntity>> = topicDao.getAllTopics()

  fun getTopicsBySubject(subjectId: String): Flow<List<ExamTopicEntity>> =
    topicDao.getTopicsBySubject(subjectId)

  suspend fun getTopicById(id: String): ExamTopicEntity? = topicDao.getTopicById(id)

  fun getTopicWithQuestions(topicId: String): Flow<TopicWithQuestions?> =
    topicDao.getTopicWithQuestions(topicId)

  suspend fun insertTopic(topic: ExamTopicEntity) = topicDao.insertTopic(topic)

  // --- Questions ---
  val allQuestions: Flow<List<ExamQuestionEntity>> = questionDao.getAllQuestions()
  val bookmarkedQuestions: Flow<List<ExamQuestionEntity>> = questionDao.getBookmarkedQuestions()
  val attemptedCount: Flow<Int> = questionDao.getAttemptedQuestionsCount()

  fun getQuestionsBySubject(subjectId: String): Flow<List<ExamQuestionEntity>> =
    questionDao.getQuestionsBySubject(subjectId)

  fun getQuestionsByTopic(topicId: String): Flow<List<ExamQuestionEntity>> =
    questionDao.getQuestionsByTopic(topicId)

  fun getQuestionsBySubjectAndTopic(subjectId: String, topicId: String): Flow<List<ExamQuestionEntity>> =
    questionDao.getQuestionsBySubjectAndTopic(subjectId, topicId)

  fun getQuestionsBySubjectAndYear(subjectId: String, year: Int): Flow<List<ExamQuestionEntity>> =
    questionDao.getQuestionsBySubjectAndYear(subjectId, year)

  fun getAvailableExamYears(subjectId: String): Flow<List<Int>> =
    questionDao.getAvailableExamYears(subjectId)

  fun searchQuestions(query: String): Flow<List<ExamQuestionEntity>> =
    questionDao.searchQuestions(query)

  suspend fun getQuestionById(id: String): ExamQuestionEntity? =
    questionDao.getQuestionById(id)

  suspend fun insertQuestion(question: ExamQuestionEntity) =
    questionDao.insertQuestion(question)

  suspend fun updateQuestion(question: ExamQuestionEntity) =
    questionDao.updateQuestion(question)

  suspend fun deleteQuestion(question: ExamQuestionEntity) =
    questionDao.deleteQuestion(question)

  suspend fun toggleBookmark(id: String, bookmarked: Boolean) =
    questionDao.setBookmark(id, bookmarked)

  suspend fun recordAttempt(
    id: String,
    selectedOption: Int,
    studentAnswer: String,
    isCorrect: Boolean,
    score: Float
  ) = questionDao.recordStudentAttempt(
    id = id,
    selectedOption = selectedOption,
    studentAnswer = studentAnswer,
    isCorrect = isCorrect,
    score = score
  )

  suspend fun resetAttempt(id: String) = questionDao.resetStudentAttempt(id)

  suspend fun getTotalQuestionCount(): Int = questionDao.getTotalQuestionCount()
  suspend fun getQuestionCountBySubject(subjectId: String): Int =
    questionDao.getQuestionCountBySubject(subjectId)
  suspend fun getQuestionCountByTopic(topicId: String): Int =
    questionDao.getQuestionCountByTopic(topicId)

  // --- SCQA Educational Content ---
  val allExamContents: Flow<List<ExamContent>> =
    contentDao?.getAllExamContents() ?: flowOf(emptyList())

  fun getExamContentsBySubject(subjectId: String): Flow<List<ExamContent>> =
    contentDao?.getExamContentsBySubject(subjectId) ?: flowOf(emptyList())

  fun getExamContentsByTopic(topicId: String): Flow<List<ExamContent>> =
    contentDao?.getExamContentsByTopic(topicId) ?: flowOf(emptyList())

  suspend fun getExamContentById(id: String): ExamContent? =
    contentDao?.getExamContentById(id)

  fun searchExamContents(query: String): Flow<List<ExamContent>> =
    contentDao?.searchExamContents(query) ?: flowOf(emptyList())

  suspend fun insertExamContent(content: ExamContent) {
    contentDao?.insertExamContent(content)
  }

  suspend fun insertExamContents(contents: List<ExamContent>) {
    contentDao?.insertExamContents(contents)
  }

  suspend fun updateExamContent(content: ExamContent) {
    contentDao?.updateExamContent(content)
  }

  suspend fun deleteExamContent(content: ExamContent) {
    contentDao?.deleteExamContent(content)
  }

  suspend fun getTotalContentCount(): Int =
    contentDao?.getTotalContentCount() ?: 0

  /**
   * Refreshes and upserts latest preseeded educational content into Room database.
   * Returns updated total count of questions.
   */
  suspend fun refreshPreseededContent(): Int {
    subjectDao.insertSubjects(com.example.data.exam.ExamPreseedData.subjects)
    topicDao.insertTopics(com.example.data.exam.ExamPreseedData.topics)
    questionDao.insertQuestions(com.example.data.exam.ExamPreseedData.questions)
    contentDao?.insertExamContents(com.example.data.exam.ExamPreseedData.examContents)
    return questionDao.getTotalQuestionCount()
  }
}

