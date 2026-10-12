package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.Course
import com.example.data.model.Flashcard
import com.example.data.model.Lesson
import com.example.data.model.PracticalActivity
import com.example.data.model.Question
import com.example.data.model.SpacedReviewItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
  @Query("SELECT * FROM courses ORDER BY id ASC")
  fun getAllCourses(): Flow<List<Course>>

  @Query("SELECT * FROM courses WHERE id = :id")
  suspend fun getCourseById(id: String): Course?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertCourses(courses: List<Course>)

  @Query("SELECT COUNT(*) FROM courses")
  suspend fun getCount(): Int
}

@Dao
interface LessonDao {
  @Query("SELECT * FROM lessons ORDER BY lessonNumber ASC")
  fun getAllLessons(): Flow<List<Lesson>>

  @Query("SELECT * FROM lessons WHERE courseId = :courseId ORDER BY lessonNumber ASC")
  fun getLessonsByCourse(courseId: String): Flow<List<Lesson>>

  @Query("SELECT * FROM lessons WHERE id = :id")
  suspend fun getLessonById(id: String): Lesson?

  @Query("SELECT * FROM lessons WHERE isBookmarked = 1")
  fun getBookmarkedLessons(): Flow<List<Lesson>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertLessons(lessons: List<Lesson>)

  @Update
  suspend fun updateLesson(lesson: Lesson)

  @Query("UPDATE lessons SET isCompleted = :completed WHERE id = :id")
  suspend fun setCompleted(id: String, completed: Boolean)

  @Query("UPDATE lessons SET isBookmarked = :bookmarked WHERE id = :id")
  suspend fun setBookmarked(id: String, bookmarked: Boolean)

  @Query("SELECT COUNT(*) FROM lessons WHERE courseId = :courseId")
  suspend fun getLessonCountForCourse(courseId: String): Int

  @Query("SELECT COUNT(*) FROM lessons WHERE isCompleted = 1")
  fun getCompletedCountFlow(): Flow<Int>

  @Query("SELECT COUNT(*) FROM lessons")
  suspend fun getTotalCount(): Int
}

@Dao
interface QuestionDao {
  @Query("SELECT * FROM questions ORDER BY id ASC")
  fun getAllQuestions(): Flow<List<Question>>

  @Query("SELECT * FROM questions WHERE courseId = :courseId")
  fun getQuestionsByCourse(courseId: String): Flow<List<Question>>

  @Query("SELECT * FROM questions WHERE lessonId = :lessonId")
  fun getQuestionsByLesson(lessonId: String): Flow<List<Question>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertQuestions(questions: List<Question>)

  @Update
  suspend fun updateQuestion(question: Question)

  @Query("SELECT COUNT(*) FROM questions")
  suspend fun getCount(): Int
}

@Dao
interface PracticalDao {
  @Query("SELECT * FROM practical_activities ORDER BY id ASC")
  fun getAllPracticals(): Flow<List<PracticalActivity>>

  @Query("SELECT * FROM practical_activities WHERE courseId = :courseId")
  fun getPracticalsByCourse(courseId: String): Flow<List<PracticalActivity>>

  @Query("SELECT * FROM practical_activities WHERE id = :id")
  suspend fun getPracticalById(id: String): PracticalActivity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertPracticals(practicals: List<PracticalActivity>)
}

@Dao
interface SpacedReviewDao {
  @Query("SELECT * FROM spaced_reviews ORDER BY dueDateEpoch ASC")
  fun getAllReviews(): Flow<List<SpacedReviewItem>>

  @Query("SELECT * FROM spaced_reviews WHERE isCompleted = 0 ORDER BY dueDateEpoch ASC")
  fun getPendingReviews(): Flow<List<SpacedReviewItem>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertReview(item: SpacedReviewItem)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertReviews(items: List<SpacedReviewItem>)

  @Update
  suspend fun updateReview(item: SpacedReviewItem)
}

@Dao
interface FlashcardDao {
  @Query("SELECT * FROM flashcards ORDER BY id ASC")
  fun getAllFlashcards(): Flow<List<Flashcard>>

  @Query("SELECT * FROM flashcards WHERE courseId = :courseId")
  fun getFlashcardsByCourse(courseId: String): Flow<List<Flashcard>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertFlashcards(flashcards: List<Flashcard>)

  @Query("UPDATE flashcards SET isMastered = :mastered WHERE id = :id")
  suspend fun setMastered(id: Long, mastered: Boolean)
}
