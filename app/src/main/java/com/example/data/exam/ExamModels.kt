package com.example.data.exam

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

/**
 * 1. Exam Subject Entity (المادة الدراسية لشهادة الثانوية السودانية)
 */
@Entity(tableName = "exam_subjects")
data class ExamSubjectEntity(
  @PrimaryKey
  val id: String, // e.g. "physics", "chemistry", "biology", "math_spec", "arabic", "english", "islamic"
  @ColumnInfo(name = "name_ar")
  val nameAr: String, // "الفيزياء", "الكيمياء", ...
  @ColumnInfo(name = "name_en")
  val nameEn: String, // "Physics", "Chemistry", ...
  val track: String, // "المسار العلمي", "المسار الأدبي", "المسار المشترك"
  val icon: String, // Emoji or asset symbol
  @ColumnInfo(name = "total_marks")
  val totalMarks: Int = 100, // الدرجة الكاملة للورقة الامتحانية
  @ColumnInfo(name = "color_hex")
  val colorHex: Long = 0xFF0D9488,
  val description: String = ""
)

/**
 * 2. Exam Topic Entity (الباب / الموضوع المنهجي)
 * Foreign key references ExamSubjectEntity with Cascade on delete.
 */
@Entity(
  tableName = "exam_topics",
  foreignKeys = [
    ForeignKey(
      entity = ExamSubjectEntity::class,
      parentColumns = ["id"],
      childColumns = ["subject_id"],
      onDelete = ForeignKey.CASCADE
    )
  ],
  indices = [
    Index(value = ["subject_id"]),
    Index(value = ["unit_number"])
  ]
)
data class ExamTopicEntity(
  @PrimaryKey
  val id: String, // e.g. "phys_shm", "phys_resonance", "chem_equilibrium"
  @ColumnInfo(name = "subject_id")
  val subjectId: String, // References ExamSubjectEntity.id
  @ColumnInfo(name = "unit_number")
  val unitNumber: Int, // رقم الباب / الوحدة في المنهج الرسمي
  @ColumnInfo(name = "title_ar")
  val titleAr: String, // "الحركة التوافقية البسيطة والاهتزازات"
  @ColumnInfo(name = "title_en")
  val titleEn: String, // "Simple Harmonic Motion & Oscillations"
  @ColumnInfo(name = "description")
  val description: String = "",
  @ColumnInfo(name = "weight_percentage")
  val weightPercentage: Int = 15 // الوزن النسبي في ورقة امتحان الشهادة السودانية (%)
)

/**
 * 3. Exam Question Entity (سؤال امتحان الشهادة الثانوية السودانية)
 * Foreign keys reference ExamSubjectEntity and ExamTopicEntity.
 */
@Entity(
  tableName = "exam_questions",
  foreignKeys = [
    ForeignKey(
      entity = ExamSubjectEntity::class,
      parentColumns = ["id"],
      childColumns = ["subject_id"],
      onDelete = ForeignKey.CASCADE
    ),
    ForeignKey(
      entity = ExamTopicEntity::class,
      parentColumns = ["id"],
      childColumns = ["topic_id"],
      onDelete = ForeignKey.CASCADE
    )
  ],
  indices = [
    Index(value = ["subject_id"]),
    Index(value = ["topic_id"]),
    Index(value = ["exam_year"]),
    Index(value = ["question_type"]),
    Index(value = ["is_official_past_exam"]),
    Index(value = ["is_bookmarked"])
  ]
)
data class ExamQuestionEntity(
  @PrimaryKey
  val id: String, // e.g. "SD-2023-PHYS-Q01", "SD-2022-CHEM-Q04"
  @ColumnInfo(name = "subject_id")
  val subjectId: String, // References ExamSubjectEntity.id
  @ColumnInfo(name = "topic_id")
  val topicId: String, // References ExamTopicEntity.id
  @ColumnInfo(name = "exam_year")
  val examYear: Int, // سنة الامتحان (e.g. 2024, 2023, 2022, 2021)
  @ColumnInfo(name = "exam_session")
  val examSession: String = "الدور الأول", // "الدور الأول", "الدور الثاني / البديل"
  @ColumnInfo(name = "question_number")
  val questionNumber: Int = 1, // رقم السؤال في كراسة الامتحان
  @ColumnInfo(name = "is_official_past_exam")
  val isOfficialPastExam: Boolean = true, // سؤال امتحان رسمي سابق vs تمرين محاكي
  @ColumnInfo(name = "question_type")
  val questionType: String, // "MCQ", "PROBLEM", "REASONING", "DEFINITION", "STRUCTURED", "DIAGRAM"
  @ColumnInfo(name = "difficulty_level")
  val difficultyLevel: String = "MEDIUM", // "EASY", "MEDIUM", "HARD"
  @ColumnInfo(name = "question_text")
  val questionText: String, // نص السؤال
  @ColumnInfo(name = "diagram_asset")
  val diagramAsset: String? = null, // مسار صورة أو رسم بياني مرافق

  // MCQ Options (used when questionType == "MCQ")
  @ColumnInfo(name = "option_a")
  val optionA: String = "",
  @ColumnInfo(name = "option_b")
  val optionB: String = "",
  @ColumnInfo(name = "option_c")
  val optionC: String = "",
  @ColumnInfo(name = "option_d")
  val optionD: String = "",
  @ColumnInfo(name = "correct_option_index")
  val correctOptionIndex: Int = -1, // 0=أ, 1=ب, 2=ج, 3=د, or -1 for written questions

  // Scoring & Model Answers (سلالم التصحيح النموذجية)
  @ColumnInfo(name = "max_marks")
  val maxMarks: Float = 2.0f, // الدرجة الكاملة للسؤال
  @ColumnInfo(name = "model_answer")
  val modelAnswer: String, // الإجابة النموذجية المعتمدة من وزارة التربية والتعليم
  @ColumnInfo(name = "marking_rubric")
  val markingRubric: String, // توزيع الدرجات والخطوات المحتسبة في التصحيح
  @ColumnInfo(name = "examiner_notes")
  val examinerNotes: String = "", // ملاحظات المصححين وتنبيهات الأخطاء الشائعة

  // Student Interaction & History Tracking
  @ColumnInfo(name = "is_attempted")
  val isAttempted: Boolean = false,
  @ColumnInfo(name = "selected_option")
  val selectedOption: Int = -1,
  @ColumnInfo(name = "student_written_answer")
  val studentWrittenAnswer: String = "",
  @ColumnInfo(name = "student_score")
  val studentScore: Float? = null,
  @ColumnInfo(name = "is_correct")
  val isCorrect: Boolean? = null,
  @ColumnInfo(name = "is_bookmarked")
  val isBookmarked: Boolean = false,
  @ColumnInfo(name = "attempt_timestamp")
  val attemptTimestamp: Long = 0L,

  // SCQA Framework (Situation, Complication, Question, Answer)
  @ColumnInfo(name = "scqa_situation")
  val scqaSituation: String = "",
  @ColumnInfo(name = "scqa_complication")
  val scqaComplication: String = "",
  @ColumnInfo(name = "scqa_question")
  val scqaQuestion: String = "",
  @ColumnInfo(name = "scqa_answer")
  val scqaAnswer: String = ""
) {
  /**
   * Helper function converting exam question context into SCQA ExamContent.
   */
  fun toExamContent(): ExamContent = ExamContent(
    id = "scqa_$id",
    subjectId = subjectId,
    topicId = topicId,
    title = questionText.take(50),
    situation = scqaSituation.ifBlank { "السياق العام لمنهاج الشهادة الثانوية السودانية للموضوع المقرر." },
    complication = scqaComplication.ifBlank { "التحدي المفاهيمي وربط المعطيات الفيزيائية/الرياضية لاستخراج الحل." },
    question = scqaQuestion.ifBlank { questionText },
    answer = scqaAnswer.ifBlank { modelAnswer }
  )
}

/**
 * 4. Exam Content Entity (المحتوى التعليمي المنهجي وفق إطار SCQA)
 * Structures information using the SCQA framework:
 * - Situation: الوضع القائم / السياق المنهجي المعرفي
 * - Complication: المشكلة / التناقض / التعقيد العلمي والتحدي المفاهيمي
 * - Question: السؤال التعليمي / الإشكالية المحورية المطلوب معالجتها
 * - Answer: الحل والبرهان المنهجي / الإجابة النموذجية المعتمدة
 */
@Entity(
  tableName = "exam_contents",
  foreignKeys = [
    ForeignKey(
      entity = ExamSubjectEntity::class,
      parentColumns = ["id"],
      childColumns = ["subject_id"],
      onDelete = ForeignKey.CASCADE
    ),
    ForeignKey(
      entity = ExamTopicEntity::class,
      parentColumns = ["id"],
      childColumns = ["topic_id"],
      onDelete = ForeignKey.CASCADE
    )
  ],
  indices = [
    Index(value = ["subject_id"]),
    Index(value = ["topic_id"])
  ]
)
data class ExamContent(
  @PrimaryKey
  val id: String = java.util.UUID.randomUUID().toString(),
  @ColumnInfo(name = "subject_id")
  val subjectId: String = "",
  @ColumnInfo(name = "topic_id")
  val topicId: String = "",
  @ColumnInfo(name = "title")
  val title: String = "",
  // SCQA Framework Fields
  @ColumnInfo(name = "situation")
  val situation: String, // Situation: الوضع الراهن أو السياق التعليمي
  @ColumnInfo(name = "complication")
  val complication: String, // Complication: التعقيد أو المشكلة المنهجية
  @ColumnInfo(name = "question")
  val question: String, // Question: السؤال أو التساؤل الموجه
  @ColumnInfo(name = "answer")
  val answer: String, // Answer: الإجابة النموذجية أو الحل الرياضي/العلمي
  @ColumnInfo(name = "learning_level")
  val learningLevel: String = "SECONDARY_CERTIFICATE",
  @ColumnInfo(name = "key_concepts")
  val keyConcepts: String = "",
  @ColumnInfo(name = "source_reference")
  val sourceReference: String = "دليل المنهج والامتحانات - وزارة التربية والتعليم السودانية",
  @ColumnInfo(name = "is_verified")
  val isVerified: Boolean = true
)

/**
 * 5. Room Relational Data Classes (1-to-many & embedded relations)
 */

// Subject with its complete list of Topics
data class SubjectWithTopics(
  @Embedded
  val subject: ExamSubjectEntity,
  @Relation(
    parentColumn = "id",
    entityColumn = "subject_id"
  )
  val topics: List<ExamTopicEntity>
)

// Topic with its complete list of Exam Questions
data class TopicWithQuestions(
  @Embedded
  val topic: ExamTopicEntity,
  @Relation(
    parentColumn = "id",
    entityColumn = "topic_id"
  )
  val questions: List<ExamQuestionEntity>
)

// Subject with all its Exam Questions across all topics
data class SubjectWithQuestions(
  @Embedded
  val subject: ExamSubjectEntity,
  @Relation(
    parentColumn = "id",
    entityColumn = "subject_id"
  )
  val questions: List<ExamQuestionEntity>
)

// Topic with all its SCQA structured Exam Contents
data class TopicWithExamContents(
  @Embedded
  val topic: ExamTopicEntity,
  @Relation(
    parentColumn = "id",
    entityColumn = "topic_id"
  )
  val contents: List<ExamContent>
)

// Subject with all its SCQA structured Exam Contents
data class SubjectWithExamContents(
  @Embedded
  val subject: ExamSubjectEntity,
  @Relation(
    parentColumn = "id",
    entityColumn = "subject_id"
  )
  val contents: List<ExamContent>
)
