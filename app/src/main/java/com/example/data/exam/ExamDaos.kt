package com.example.data.exam

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ExamSubjectDao {
  @Query("SELECT * FROM exam_subjects ORDER BY id ASC")
  fun getAllSubjects(): Flow<List<ExamSubjectEntity>>

  @Query("SELECT * FROM exam_subjects WHERE id = :id")
  suspend fun getSubjectById(id: String): ExamSubjectEntity?

  @Transaction
  @Query("SELECT * FROM exam_subjects ORDER BY id ASC")
  fun getAllSubjectsWithTopics(): Flow<List<SubjectWithTopics>>

  @Transaction
  @Query("SELECT * FROM exam_subjects WHERE id = :subjectId")
  fun getSubjectWithTopics(subjectId: String): Flow<SubjectWithTopics?>

  @Transaction
  @Query("SELECT * FROM exam_subjects WHERE id = :subjectId")
  fun getSubjectWithQuestions(subjectId: String): Flow<SubjectWithQuestions?>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertSubject(subject: ExamSubjectEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertSubjects(subjects: List<ExamSubjectEntity>)

  @Update
  suspend fun updateSubject(subject: ExamSubjectEntity)

  @Query("SELECT COUNT(*) FROM exam_subjects")
  suspend fun getCount(): Int
}

@Dao
interface ExamTopicDao {
  @Query("SELECT * FROM exam_topics ORDER BY unit_number ASC")
  fun getAllTopics(): Flow<List<ExamTopicEntity>>

  @Query("SELECT * FROM exam_topics WHERE subject_id = :subjectId ORDER BY unit_number ASC")
  fun getTopicsBySubject(subjectId: String): Flow<List<ExamTopicEntity>>

  @Query("SELECT * FROM exam_topics WHERE id = :id")
  suspend fun getTopicById(id: String): ExamTopicEntity?

  @Transaction
  @Query("SELECT * FROM exam_topics WHERE id = :topicId")
  fun getTopicWithQuestions(topicId: String): Flow<TopicWithQuestions?>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertTopic(topic: ExamTopicEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertTopics(topics: List<ExamTopicEntity>)

  @Update
  suspend fun updateTopic(topic: ExamTopicEntity)

  @Query("SELECT COUNT(*) FROM exam_topics WHERE subject_id = :subjectId")
  suspend fun getTopicCountBySubject(subjectId: String): Int
}

@Dao
interface ExamQuestionDao {
  @Query("SELECT * FROM exam_questions ORDER BY exam_year DESC, question_number ASC")
  fun getAllQuestions(): Flow<List<ExamQuestionEntity>>

  @Query("SELECT * FROM exam_questions WHERE subject_id = :subjectId ORDER BY exam_year DESC, question_number ASC")
  fun getQuestionsBySubject(subjectId: String): Flow<List<ExamQuestionEntity>>

  @Query("SELECT * FROM exam_questions WHERE topic_id = :topicId ORDER BY exam_year DESC, question_number ASC")
  fun getQuestionsByTopic(topicId: String): Flow<List<ExamQuestionEntity>>

  @Query("SELECT * FROM exam_questions WHERE subject_id = :subjectId AND topic_id = :topicId ORDER BY exam_year DESC, question_number ASC")
  fun getQuestionsBySubjectAndTopic(subjectId: String, topicId: String): Flow<List<ExamQuestionEntity>>

  @Query("SELECT * FROM exam_questions WHERE subject_id = :subjectId AND exam_year = :year ORDER BY question_number ASC")
  fun getQuestionsBySubjectAndYear(subjectId: String, year: Int): Flow<List<ExamQuestionEntity>>

  @Query("SELECT * FROM exam_questions WHERE id = :id")
  suspend fun getQuestionById(id: String): ExamQuestionEntity?

  @Query("SELECT * FROM exam_questions WHERE is_bookmarked = 1 ORDER BY exam_year DESC")
  fun getBookmarkedQuestions(): Flow<List<ExamQuestionEntity>>

  @Query("SELECT * FROM exam_questions WHERE subject_id = :subjectId AND is_official_past_exam = 1 ORDER BY exam_year DESC")
  fun getOfficialPastExamQuestions(subjectId: String): Flow<List<ExamQuestionEntity>>

  @Query("SELECT DISTINCT exam_year FROM exam_questions WHERE subject_id = :subjectId ORDER BY exam_year DESC")
  fun getAvailableExamYears(subjectId: String): Flow<List<Int>>

  @Query("""
    SELECT * FROM exam_questions 
    WHERE question_text LIKE '%' || :query || '%' 
       OR model_answer LIKE '%' || :query || '%' 
       OR examiner_notes LIKE '%' || :query || '%'
    ORDER BY exam_year DESC
  """)
  fun searchQuestions(query: String): Flow<List<ExamQuestionEntity>>

  @Query("UPDATE exam_questions SET is_bookmarked = :bookmarked WHERE id = :id")
  suspend fun setBookmark(id: String, bookmarked: Boolean)

  @Query("""
    UPDATE exam_questions 
    SET is_attempted = 1,
        selected_option = :selectedOption,
        student_written_answer = :studentAnswer,
        is_correct = :isCorrect,
        student_score = :score,
        attempt_timestamp = :timestamp
    WHERE id = :id
  """)
  suspend fun recordStudentAttempt(
    id: String,
    selectedOption: Int,
    studentAnswer: String,
    isCorrect: Boolean,
    score: Float,
    timestamp: Long = System.currentTimeMillis()
  )

  @Query("""
    UPDATE exam_questions 
    SET is_attempted = 0,
        selected_option = -1,
        student_written_answer = '',
        is_correct = NULL,
        student_score = NULL,
        attempt_timestamp = 0
    WHERE id = :id
  """)
  suspend fun resetStudentAttempt(id: String)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertQuestion(question: ExamQuestionEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertQuestions(questions: List<ExamQuestionEntity>)

  @Update
  suspend fun updateQuestion(question: ExamQuestionEntity)

  @Delete
  suspend fun deleteQuestion(question: ExamQuestionEntity)

  @Query("SELECT COUNT(*) FROM exam_questions")
  suspend fun getTotalQuestionCount(): Int

  @Query("SELECT COUNT(*) FROM exam_questions WHERE subject_id = :subjectId")
  suspend fun getQuestionCountBySubject(subjectId: String): Int

  @Query("SELECT COUNT(*) FROM exam_questions WHERE topic_id = :topicId")
  suspend fun getQuestionCountByTopic(topicId: String): Int

  @Query("SELECT COUNT(*) FROM exam_questions WHERE is_attempted = 1")
  fun getAttemptedQuestionsCount(): Flow<Int>
}

@Dao
interface ExamContentDao {
  @Query("SELECT * FROM exam_contents ORDER BY id ASC")
  fun getAllExamContents(): Flow<List<ExamContent>>

  @Query("SELECT * FROM exam_contents WHERE subject_id = :subjectId ORDER BY id ASC")
  fun getExamContentsBySubject(subjectId: String): Flow<List<ExamContent>>

  @Query("SELECT * FROM exam_contents WHERE topic_id = :topicId ORDER BY id ASC")
  fun getExamContentsByTopic(topicId: String): Flow<List<ExamContent>>

  @Query("SELECT * FROM exam_contents WHERE id = :id")
  suspend fun getExamContentById(id: String): ExamContent?

  @Query("""
    SELECT * FROM exam_contents 
    WHERE situation LIKE '%' || :query || '%' 
       OR complication LIKE '%' || :query || '%' 
       OR question LIKE '%' || :query || '%' 
       OR answer LIKE '%' || :query || '%'
       OR title LIKE '%' || :query || '%'
       OR key_concepts LIKE '%' || :query || '%'
    ORDER BY id ASC
  """)
  fun searchExamContents(query: String): Flow<List<ExamContent>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertExamContent(content: ExamContent)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertExamContents(contents: List<ExamContent>)

  @Update
  suspend fun updateExamContent(content: ExamContent)

  @Delete
  suspend fun deleteExamContent(content: ExamContent)

  @Query("DELETE FROM exam_contents WHERE id = :id")
  suspend fun deleteExamContentById(id: String)

  @Query("SELECT COUNT(*) FROM exam_contents")
  suspend fun getTotalContentCount(): Int

  @Query("SELECT COUNT(*) FROM exam_contents WHERE subject_id = :subjectId")
  suspend fun getContentCountBySubject(subjectId: String): Int

  @Query("SELECT COUNT(*) FROM exam_contents WHERE topic_id = :topicId")
  suspend fun getContentCountByTopic(topicId: String): Int
}

