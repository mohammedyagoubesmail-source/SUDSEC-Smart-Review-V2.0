package com.example.data.repository

import com.example.data.local.CourseDao
import com.example.data.local.FlashcardDao
import com.example.data.local.LessonDao
import com.example.data.local.PracticalDao
import com.example.data.local.QuestionDao
import com.example.data.local.SpacedReviewDao
import com.example.data.model.Course
import com.example.data.model.Flashcard
import com.example.data.model.Lesson
import com.example.data.model.PracticalActivity
import com.example.data.model.Question
import com.example.data.model.SpacedReviewItem
import kotlinx.coroutines.flow.Flow

class AppRepository(
  private val courseDao: CourseDao,
  private val lessonDao: LessonDao,
  private val questionDao: QuestionDao,
  private val practicalDao: PracticalDao,
  private val spacedReviewDao: SpacedReviewDao,
  private val flashcardDao: FlashcardDao
) {
  val allCourses: Flow<List<Course>> = courseDao.getAllCourses()
  val allLessons: Flow<List<Lesson>> = lessonDao.getAllLessons()
  val allQuestions: Flow<List<Question>> = questionDao.getAllQuestions()
  val allPracticals: Flow<List<PracticalActivity>> = practicalDao.getAllPracticals()
  val pendingReviews: Flow<List<SpacedReviewItem>> = spacedReviewDao.getPendingReviews()
  val allFlashcards: Flow<List<Flashcard>> = flashcardDao.getAllFlashcards()
  val bookmarkedLessons: Flow<List<Lesson>> = lessonDao.getBookmarkedLessons()
  val completedLessonsCount: Flow<Int> = lessonDao.getCompletedCountFlow()

  fun getLessonsByCourse(courseId: String): Flow<List<Lesson>> {
    return lessonDao.getLessonsByCourse(courseId)
  }

  suspend fun getLessonById(id: String): Lesson? {
    return lessonDao.getLessonById(id)
  }

  suspend fun toggleLessonCompleted(id: String, completed: Boolean) {
    lessonDao.setCompleted(id, completed)
  }

  suspend fun toggleLessonBookmark(id: String, bookmarked: Boolean) {
    lessonDao.setBookmarked(id, bookmarked)
  }

  fun getQuestionsByCourse(courseId: String): Flow<List<Question>> {
    return questionDao.getQuestionsByCourse(courseId)
  }

  fun getQuestionsByLesson(lessonId: String): Flow<List<Question>> {
    return questionDao.getQuestionsByLesson(lessonId)
  }

  suspend fun updateQuestion(question: Question) {
    questionDao.updateQuestion(question)
  }

  suspend fun getPracticalById(id: String): PracticalActivity? {
    return practicalDao.getPracticalById(id)
  }

  suspend fun completeSpacedReview(item: SpacedReviewItem) {
    spacedReviewDao.updateReview(item.copy(isCompleted = true))
  }

  suspend fun toggleFlashcardMastered(id: Long, mastered: Boolean) {
    flashcardDao.setMastered(id, mastered)
  }

  suspend fun getTotalLessonCount(): Int {
    return lessonDao.getTotalCount()
  }
}
