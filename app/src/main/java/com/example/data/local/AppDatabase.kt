package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.exam.ExamContent
import com.example.data.exam.ExamContentDao
import com.example.data.exam.ExamPreseedData
import com.example.data.exam.ExamQuestionDao
import com.example.data.exam.ExamQuestionEntity
import com.example.data.exam.ExamSubjectDao
import com.example.data.exam.ExamSubjectEntity
import com.example.data.exam.ExamTopicDao
import com.example.data.exam.ExamTopicEntity
import com.example.data.model.Course
import com.example.data.model.Flashcard
import com.example.data.model.Lesson
import com.example.data.model.PracticalActivity
import com.example.data.model.Question
import com.example.data.model.SpacedReviewItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
  entities = [
    // Legacy support
    Course::class,
    Lesson::class,
    Question::class,
    PracticalActivity::class,
    SpacedReviewItem::class,
    Flashcard::class,
    // Sudanese Secondary School Exam Entities & SCQA Framework
    ExamSubjectEntity::class,
    ExamTopicEntity::class,
    ExamQuestionEntity::class,
    ExamContent::class
  ],
  version = 3,
  exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun courseDao(): CourseDao
  abstract fun lessonDao(): LessonDao
  abstract fun questionDao(): QuestionDao
  abstract fun practicalDao(): PracticalDao
  abstract fun spacedReviewDao(): SpacedReviewDao
  abstract fun flashcardDao(): FlashcardDao

  // Sudanese Secondary School Exam DAOs
  abstract fun examSubjectDao(): ExamSubjectDao
  abstract fun examTopicDao(): ExamTopicDao
  abstract fun examQuestionDao(): ExamQuestionDao
  abstract fun examContentDao(): ExamContentDao

  companion object {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          AppDatabase::class.java,
          "sudan_secondary_exams.db"
        )
          .fallbackToDestructiveMigration(dropAllTables = true)
          .addCallback(DatabaseCallback(scope))
          .build()
        INSTANCE = instance
        instance
      }
    }

    private class DatabaseCallback(
      private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
      override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        INSTANCE?.let { database ->
          scope.launch(Dispatchers.IO) {
            populateInitialData(database)
          }
        }
      }

      override fun onOpen(db: SupportSQLiteDatabase) {
        super.onOpen(db)
        INSTANCE?.let { database ->
          scope.launch(Dispatchers.IO) {
            val qCount = database.examQuestionDao().getTotalQuestionCount()
            if (qCount < ExamPreseedData.questions.size) {
              populateInitialData(database)
            }
          }
        }
      }

      private suspend fun populateInitialData(database: AppDatabase) {
        // Pre-populate Sudanese Secondary School Exam database schema & SCQA contents
        database.examSubjectDao().insertSubjects(ExamPreseedData.subjects)
        database.examTopicDao().insertTopics(ExamPreseedData.topics)
        database.examQuestionDao().insertQuestions(ExamPreseedData.questions)
        database.examContentDao().insertExamContents(ExamPreseedData.examContents)

        // Legacy pre-seeded data if needed
        database.courseDao().insertCourses(DefaultData.initialCourses)
        database.lessonDao().insertLessons(DefaultData.initialLessons)
        database.questionDao().insertQuestions(DefaultData.initialQuestions)
        database.practicalDao().insertPracticals(DefaultData.initialPracticals)
        database.spacedReviewDao().insertReviews(DefaultData.initialSpacedReviews)
        database.flashcardDao().insertFlashcards(DefaultData.initialFlashcards)
      }
    }
  }
}
