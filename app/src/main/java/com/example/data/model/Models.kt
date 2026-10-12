package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class Course(
  @PrimaryKey
  val id: String,
  val nameAr: String,
  val nameEn: String,
  val track: String,
  val icon: String,
  val totalLessons: Int,
  val verifiedCount: Int,
  val colorHex: Long,
  val description: String
)

@Entity(tableName = "lessons")
data class Lesson(
  @PrimaryKey
  val id: String,
  val courseId: String,
  val unitTitle: String,
  val lessonNumber: Int,
  val titleAr: String,
  val titleEn: String,
  val learningObjectives: String,
  val prerequisites: String,
  // SCQA Framework
  val scqaSituation: String,
  val scqaComplication: String,
  val scqaQuestion: String,
  val scqaAnswer: String,
  // 5-Level Explanations
  val level1Overview: String,
  val level2Foundation: String,
  val level3DeepExplanation: String,
  val level4WorkedExamples: String,
  val level5AdvancedExam: String,
  val commonMisconceptions: String,
  val practicalActivityId: String? = null,
  val verificationStatus: String = "SOURCE_VERIFIED",
  val isCompleted: Boolean = false,
  val isBookmarked: Boolean = false,
  val studyTimeMinutes: Int = 25
)

@Entity(tableName = "questions")
data class Question(
  @PrimaryKey
  val id: String,
  val courseId: String,
  val lessonId: String,
  val examYear: String,
  val isOfficialPastExam: Boolean,
  val questionType: String, // MCQ, PROBLEM, EXPLAIN
  val questionText: String,
  val optionA: String = "",
  val optionB: String = "",
  val optionC: String = "",
  val optionD: String = "",
  val correctOptionIndex: Int = 0,
  val modelAnswer: String,
  val markingRubric: String,
  val explanation: String,
  val isAttempted: Boolean = false,
  val selectedAnswerIndex: Int = -1,
  val isCorrect: Boolean? = null
)

@Entity(tableName = "practical_activities")
data class PracticalActivity(
  @PrimaryKey
  val id: String,
  val courseId: String,
  val lessonId: String,
  val title: String,
  val simulationType: String, // RESONANCE, OHM_LAW, TITRATION, MATH_GRAPH, CELL_ATLAS
  val theoryBackground: String,
  val equipmentNeeded: String,
  val safetyInstructions: String,
  val procedureSteps: String,
  val expectedResults: String
)

@Entity(tableName = "spaced_reviews")
data class SpacedReviewItem(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val lessonId: String,
  val courseId: String,
  val courseNameAr: String,
  val lessonTitle: String,
  val repetitionStage: Int, // 1 to 5 (Days 1, 3, 7, 14, 30)
  val dueDateEpoch: Long,
  val isCompleted: Boolean = false
)

@Entity(tableName = "flashcards")
data class Flashcard(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val courseId: String,
  val lessonId: String,
  val frontQuestion: String,
  val backAnswer: String,
  val category: String,
  val isMastered: Boolean = false
)
