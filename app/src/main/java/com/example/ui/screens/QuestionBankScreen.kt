package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.exam.ExamQuestionEntity
import com.example.data.exam.ExamSubjectEntity
import com.example.data.exam.ExamTopicEntity
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.BrandSecondary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusVerified
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.text.style.TextAlign
import com.example.ui.viewmodel.ExamViewModel
import com.example.ui.viewmodel.QuestionsUiState
import com.example.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionBankScreen(examViewModel: ExamViewModel) {
  val questionsUiState by examViewModel.filteredQuestionsUiState.collectAsState()
  val subjects by examViewModel.allSubjects.collectAsState()
  val availableTopics by examViewModel.availableTopicsForSubject.collectAsState()
  val questions by examViewModel.filteredQuestions.collectAsState()
  val selectedSubjectId by examViewModel.selectedSubjectId.collectAsState()
  val selectedTopicId by examViewModel.selectedTopicId.collectAsState()
  val selectedYear by examViewModel.selectedYear.collectAsState()
  val selectedType by examViewModel.selectedQuestionType.collectAsState()
  val searchQuery by examViewModel.searchQuery.collectAsState()
  val bookmarkedOnly by examViewModel.bookmarkedOnly.collectAsState()
  val attemptedCount by examViewModel.attemptedCount.collectAsState()
  val isRefreshing by examViewModel.isRefreshing.collectAsState()
  val refreshFeedback by examViewModel.refreshFeedback.collectAsState()

  var showAddDialog by remember { mutableStateOf(false) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = "بنك امتحانات الشهادة الثانوية السودانية",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )
            Text(
              text = "مصنفة حسب المواد وأبواب المنهج الرسمي مع سلالم التصحيح",
              fontSize = 11.sp,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              fontFamily = CairoFontFamily
            )
          }
        },
        actions = {
          IconButton(
            onClick = { examViewModel.refreshContent() },
            modifier = Modifier.testTag("refresh_content_button"),
            enabled = !isRefreshing
          ) {
            Icon(
              imageVector = Icons.Default.Refresh,
              contentDescription = "تحديث المحتوى",
              tint = if (isRefreshing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary
            )
          }
          IconButton(
            onClick = { examViewModel.toggleBookmarkedOnly() },
            modifier = Modifier.testTag("bookmark_filter_button")
          ) {
            Icon(
              imageVector = if (bookmarkedOnly) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
              contentDescription = "المحفوظات",
              tint = if (bookmarkedOnly) BrandGold else MaterialTheme.colorScheme.onSurface
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.surface
        )
      )
    },
    floatingActionButton = {
      FloatingActionButton(
        onClick = { showAddDialog = true },
        modifier = Modifier.testTag("add_exam_question_fab"),
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
      ) {
        Icon(Icons.Default.Add, contentDescription = "إضافة سؤال جديد")
      }
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding),
      contentPadding = PaddingValues(bottom = 80.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      if (refreshFeedback != null) {
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
            ),
            shape = RoundedCornerShape(12.dp)
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = refreshFeedback ?: "",
                fontFamily = CairoFontFamily,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.weight(1f)
              )
              IconButton(onClick = { examViewModel.dismissRefreshFeedback() }) {
                Icon(
                  imageVector = Icons.Default.Close,
                  contentDescription = "إغلاق",
                  tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
              }
            }
          }
        }
      }
      item {
        StatsOverviewCard(
          totalQuestions = questions.size,
          attemptedCount = attemptedCount,
          totalSubjects = subjects.size,
          modifier = Modifier.padding(horizontal = 16.dp)
        )
      }

      item {
        OutlinedTextField(
          value = searchQuery,
          onValueChange = { examViewModel.setSearchQuery(it) },
          placeholder = {
            Text(
              "ابحث في نص الأسئلة، الإجابات النموذجية، أو ملاحظات المصححين...",
              fontFamily = CairoFontFamily,
              fontSize = 12.sp
            )
          },
          leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
          },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(onClick = { examViewModel.setSearchQuery("") }) {
                Icon(Icons.Default.Clear, contentDescription = "مسح")
              }
            }
          },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .testTag("search_exam_input")
        )
      }

      item {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
          ) {
            Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "المادة الدراسية (الشهادة السودانية):",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              fontFamily = CairoFontFamily
            )
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            item {
              FilterChip(
                selected = selectedSubjectId == "ALL",
                onClick = { examViewModel.selectSubject("ALL") },
                label = { Text("جميع المواد", fontFamily = CairoFontFamily, fontSize = 12.sp) },
                modifier = Modifier.testTag("filter_subject_all")
              )
            }
            items(subjects) { subject ->
              FilterChip(
                selected = selectedSubjectId == subject.id,
                onClick = { examViewModel.selectSubject(subject.id) },
                label = {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(subject.icon, fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(subject.nameAr, fontFamily = CairoFontFamily, fontSize = 12.sp)
                  }
                },
                modifier = Modifier.testTag("filter_subject_${subject.id}")
              )
            }
          }
        }
      }

      item {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
          ) {
            Icon(Icons.Default.FilterList, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "الأبواب المنهجية (حسب المقرر):",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              fontFamily = CairoFontFamily
            )
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            item {
              FilterChip(
                selected = selectedTopicId == "ALL",
                onClick = { examViewModel.selectTopic("ALL") },
                label = { Text("كل الأبواب", fontFamily = CairoFontFamily, fontSize = 12.sp) },
                modifier = Modifier.testTag("filter_topic_all")
              )
            }
            items(availableTopics) { topic ->
              FilterChip(
                selected = selectedTopicId == topic.id,
                onClick = { examViewModel.selectTopic(topic.id) },
                label = {
                  Text(
                    text = "الوحدة ${topic.unitNumber}: ${topic.titleAr} (${topic.weightPercentage}%)",
                    fontFamily = CairoFontFamily,
                    fontSize = 12.sp
                  )
                },
                modifier = Modifier.testTag("filter_topic_${topic.id}")
              )
            }
          }
        }
      }

      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          val types = listOf(
            "ALL" to "كل الأنواع",
            "MCQ" to "اختيارات (MCQ)",
            "PROBLEM" to "مسائل حسابية",
            "REASONING" to "تعليلات علمية",
            "STRUCTURED" to "أسئلة مقالية"
          )
          types.forEach { (typeKey, typeLabel) ->
            FilterChip(
              selected = selectedType == typeKey,
              onClick = { examViewModel.setQuestionType(typeKey) },
              label = { Text(typeLabel, fontFamily = CairoFontFamily, fontSize = 11.sp) }
            )
          }

          val years = listOf(null to "كل السنوات", 2023 to "2023", 2022 to "2022", 2021 to "2021")
          years.forEach { (yearVal, yearLabel) ->
            FilterChip(
              selected = selectedYear == yearVal,
              onClick = { examViewModel.setYearFilter(yearVal) },
              label = { Text(yearLabel, fontFamily = CairoFontFamily, fontSize = 11.sp) }
            )
          }
        }
      }

      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "الأسئلة الامتحانية (${questions.size} سؤال):",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            fontFamily = CairoFontFamily
          )

          if (selectedSubjectId != "ALL" || selectedTopicId != "ALL" || selectedYear != null || selectedType != "ALL") {
            TextButton(
              onClick = { examViewModel.clearFilters() }
            ) {
              Text("إعادة ضبط الفلاتر", fontSize = 11.sp, fontFamily = CairoFontFamily)
            }
          }
        }
      }

      when (val uiState = questionsUiState) {
        is QuestionsUiState.Loading -> {
          item {
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 48.dp)
                .testTag("questions_loading_indicator"),
              contentAlignment = Alignment.Center
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                  text = "جارٍ تحميل أسئلة الامتحانات من قاعدة البيانات...",
                  fontFamily = CairoFontFamily,
                  fontSize = 13.sp,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          }
        }
        is QuestionsUiState.Error -> {
          item {
            Card(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 20.dp)
                .testTag("questions_error_card"),
              colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.errorContainer
              ),
              shape = RoundedCornerShape(14.dp)
            ) {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
              ) {
                Icon(
                  imageVector = Icons.Default.ErrorOutline,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.error,
                  modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                  text = "تعذر تحميل الأسئلة",
                  fontFamily = CairoFontFamily,
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  color = MaterialTheme.colorScheme.onErrorContainer
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = uiState.message,
                  fontFamily = CairoFontFamily,
                  fontSize = 12.sp,
                  color = MaterialTheme.colorScheme.onErrorContainer,
                  textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                  onClick = { examViewModel.refreshContent() },
                  colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                  ),
                  shape = RoundedCornerShape(10.dp)
                ) {
                  Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text("إعادة المحاولة", fontFamily = CairoFontFamily, fontSize = 12.sp)
                }
              }
            }
          }
        }
        is QuestionsUiState.Success -> {
          val currentQuestions = uiState.questions
          if (currentQuestions.isEmpty()) {
            item {
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(vertical = 40.dp, horizontal = 24.dp)
                  .testTag("questions_empty_state"),
                contentAlignment = Alignment.Center
              ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                  Icon(
                    Icons.AutoMirrored.Filled.HelpOutline,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                  )
                  Spacer(modifier = Modifier.height(12.dp))
                  Text(
                    text = "لا توجد أسئلة تطابق الفلاتر المحددة حالياً",
                    fontFamily = CairoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "جرب اختيار مادة أخرى أو مسح معايير الفلترة.",
                    fontFamily = CairoFontFamily,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                  )
                }
              }
            }
          } else {
            items(currentQuestions, key = { it.id }) { question ->
              val subject = subjects.firstOrNull { it.id == question.subjectId }
              val topic = availableTopics.firstOrNull { it.id == question.topicId }

              SudaneseExamQuestionCard(
                question = question,
                subject = subject,
                topic = topic,
                onToggleBookmark = { examViewModel.toggleBookmark(question) },
                onSubmitMcq = { optionIndex -> examViewModel.submitMcqAnswer(question, optionIndex) },
                onSubmitWritten = { answer, score -> examViewModel.submitWrittenAnswer(question, answer, score) },
                onResetAttempt = { examViewModel.resetAttempt(question) },
                modifier = Modifier.padding(horizontal = 16.dp)
              )
            }
          }
        }
      }
    }
  }

  if (showAddDialog) {
    AddQuestionDialog(
      subjects = subjects,
      topics = availableTopics,
      onDismiss = { showAddDialog = false },
      onConfirm = { newQuestion ->
        examViewModel.addQuestion(newQuestion)
        showAddDialog = false
      }
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionBankScreen(viewModel: MainViewModel) {
  val subjects by viewModel.allExamSubjects.collectAsState()
  val availableTopics by viewModel.availableTopicsForSubject.collectAsState()
  val questions by viewModel.filteredExamQuestions.collectAsState()
  val selectedSubjectId by viewModel.selectedExamSubjectId.collectAsState()
  val selectedTopicId by viewModel.selectedExamTopicId.collectAsState()
  val selectedYear by viewModel.selectedExamYear.collectAsState()
  val selectedType by viewModel.selectedQuestionType.collectAsState()
  val searchQuery by viewModel.examSearchQuery.collectAsState()
  val bookmarkedOnly by viewModel.examBookmarkedOnly.collectAsState()
  val attemptedCount by viewModel.examAttemptedCount.collectAsState()
  val isRefreshing by viewModel.isRefreshingContent.collectAsState()
  val refreshFeedback by viewModel.contentRefreshFeedback.collectAsState()

  var showAddDialog by remember { mutableStateOf(false) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = "بنك امتحانات الشهادة الثانوية السودانية",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )
            Text(
              text = "مصنفة حسب المواد وأبواب المنهج الرسمي مع سلالم التصحيح",
              fontSize = 11.sp,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              fontFamily = CairoFontFamily
            )
          }
        },
        actions = {
          IconButton(
            onClick = { viewModel.refreshExamContent() },
            modifier = Modifier.testTag("refresh_content_button"),
            enabled = !isRefreshing
          ) {
            Icon(
              imageVector = Icons.Default.Refresh,
              contentDescription = "تحديث المحتوى",
              tint = if (isRefreshing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary
            )
          }
          IconButton(
            onClick = { viewModel.toggleExamBookmarkedOnly() },
            modifier = Modifier.testTag("bookmark_filter_button")
          ) {
            Icon(
              imageVector = if (bookmarkedOnly) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
              contentDescription = "المحفوظات",
              tint = if (bookmarkedOnly) BrandGold else MaterialTheme.colorScheme.onSurface
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.surface
        )
      )
    },
    floatingActionButton = {
      FloatingActionButton(
        onClick = { showAddDialog = true },
        modifier = Modifier.testTag("add_exam_question_fab"),
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
      ) {
        Icon(Icons.Default.Add, contentDescription = "إضافة سؤال جديد")
      }
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding),
      contentPadding = PaddingValues(bottom = 80.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      if (refreshFeedback != null) {
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
            ),
            shape = RoundedCornerShape(12.dp)
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = refreshFeedback ?: "",
                fontFamily = CairoFontFamily,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.weight(1f)
              )
              IconButton(onClick = { viewModel.dismissContentRefreshFeedback() }) {
                Icon(
                  imageVector = Icons.Default.Close,
                  contentDescription = "إغلاق",
                  tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
              }
            }
          }
        }
      }
      // 1. Schema Stats & Overview Banner
      item {
        StatsOverviewCard(
          totalQuestions = questions.size,
          attemptedCount = attemptedCount,
          totalSubjects = subjects.size,
          modifier = Modifier.padding(horizontal = 16.dp)
        )
      }

      // 2. Search Field
      item {
        OutlinedTextField(
          value = searchQuery,
          onValueChange = { viewModel.setExamSearchQuery(it) },
          placeholder = {
            Text(
              "ابحث في نص الأسئلة، الإجابات النموذجية، أو ملاحظات المصححين...",
              fontFamily = CairoFontFamily,
              fontSize = 12.sp
            )
          },
          leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
          },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(onClick = { viewModel.setExamSearchQuery("") }) {
                Icon(Icons.Default.Clear, contentDescription = "مسح")
              }
            }
          },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .testTag("search_exam_input")
        )
      }

      // 3. Subject Selector (تصنيف حسب المادة الدراسية)
      item {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
          ) {
            Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "المادة الدراسية (الشهادة السودانية):",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              fontFamily = CairoFontFamily
            )
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            item {
              FilterChip(
                selected = selectedSubjectId == "ALL",
                onClick = { viewModel.selectExamSubject("ALL") },
                label = { Text("جميع المواد", fontFamily = CairoFontFamily, fontSize = 12.sp) },
                modifier = Modifier.testTag("filter_subject_all")
              )
            }
            items(subjects) { subject ->
              FilterChip(
                selected = selectedSubjectId == subject.id,
                onClick = { viewModel.selectExamSubject(subject.id) },
                label = {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(subject.icon, fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(subject.nameAr, fontFamily = CairoFontFamily, fontSize = 12.sp)
                  }
                },
                modifier = Modifier.testTag("filter_subject_${subject.id}")
              )
            }
          }
        }
      }

      // 4. Topic Selector (تصنيف حسب الباب / الموضوع المنهجي)
      item {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
          ) {
            Icon(Icons.Default.FilterList, contentDescription = null, modifier = Modifier.size(16.dp), tint = BrandSecondary)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "أبواب ووحدات المنهج المقرر:",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              fontFamily = CairoFontFamily
            )
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            item {
              FilterChip(
                selected = selectedTopicId == "ALL",
                onClick = { viewModel.selectExamTopic("ALL") },
                label = { Text("كل الأبواب", fontFamily = CairoFontFamily, fontSize = 12.sp) },
                modifier = Modifier.testTag("filter_topic_all")
              )
            }
            items(availableTopics) { topic ->
              FilterChip(
                selected = selectedTopicId == topic.id,
                onClick = { viewModel.selectExamTopic(topic.id) },
                label = {
                  Text(
                    text = "الباب ${topic.unitNumber}: ${topic.titleAr} (${topic.weightPercentage}%)",
                    fontFamily = CairoFontFamily,
                    fontSize = 11.sp
                  )
                },
                modifier = Modifier.testTag("filter_topic_${topic.id}")
              )
            }
          }
        }
      }

      // 5. Question Type & Exam Year Secondary Filters
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Type filter
          val types = listOf(
            "ALL" to "كل الأنواع",
            "MCQ" to "اختيارات (MCQ)",
            "PROBLEM" to "مسائل حسابية",
            "REASONING" to "تعليلات علمية",
            "STRUCTURED" to "أسئلة مقالية"
          )
          types.forEach { (typeKey, typeLabel) ->
            FilterChip(
              selected = selectedType == typeKey,
              onClick = { viewModel.setExamQuestionType(typeKey) },
              label = { Text(typeLabel, fontFamily = CairoFontFamily, fontSize = 11.sp) }
            )
          }

          // Year Filter
          val years = listOf(null to "كل السنوات", 2023 to "2023", 2022 to "2022", 2021 to "2021")
          years.forEach { (yearVal, yearLabel) ->
            FilterChip(
              selected = selectedYear == yearVal,
              onClick = { viewModel.setExamYearFilter(yearVal) },
              label = { Text(yearLabel, fontFamily = CairoFontFamily, fontSize = 11.sp) }
            )
          }
        }
      }

      // 6. Section Header
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "الأسئلة الامتحانية (${questions.size} سؤال):",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            fontFamily = CairoFontFamily
          )

          if (selectedSubjectId != "ALL" || selectedTopicId != "ALL" || selectedYear != null || selectedType != "ALL") {
            TextButton(
              onClick = {
                viewModel.selectExamSubject("ALL")
                viewModel.selectExamTopic("ALL")
                viewModel.setExamYearFilter(null)
                viewModel.setExamQuestionType("ALL")
                viewModel.setExamSearchQuery("")
              }
            ) {
              Text("إعادة ضبط الفلاتر", fontSize = 11.sp, fontFamily = CairoFontFamily)
            }
          }
        }
      }

      // 7. Questions List
      if (questions.isEmpty()) {
        item {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(40.dp),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Icon(
                Icons.AutoMirrored.Filled.HelpOutline,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Spacer(modifier = Modifier.height(12.dp))
              Text(
                text = "لا توجد أسئلة مطابقة للبحث أو الفلتر المحدد.",
                fontFamily = CairoFontFamily,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Text(
                text = "جرب اختيار مادة أخرى أو مسح معايير الفلترة.",
                fontFamily = CairoFontFamily,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }
      } else {
        items(questions, key = { it.id }) { question ->
          val subject = subjects.firstOrNull { it.id == question.subjectId }
          val topic = availableTopics.firstOrNull { it.id == question.topicId }

          SudaneseExamQuestionCard(
            question = question,
            subject = subject,
            topic = topic,
            onToggleBookmark = { viewModel.toggleExamBookmark(question) },
            onSubmitMcq = { optionIndex -> viewModel.submitExamMcqAnswer(question, optionIndex) },
            onSubmitWritten = { answer, score -> viewModel.submitExamWrittenAnswer(question, answer, score) },
            onResetAttempt = { viewModel.resetExamAttempt(question) },
            modifier = Modifier.padding(horizontal = 16.dp)
          )
        }
      }
    }
  }

  // Add Question Dialog
  if (showAddDialog) {
    AddQuestionDialog(
      subjects = subjects,
      topics = availableTopics,
      onDismiss = { showAddDialog = false },
      onConfirm = { newQuestion ->
        viewModel.addNewExamQuestion(newQuestion)
        showAddDialog = false
      }
    )
  }
}

@Composable
fun StatsOverviewCard(
  totalQuestions: Int,
  attemptedCount: Int,
  totalSubjects: Int,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
    )
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      horizontalArrangement = Arrangement.SpaceAround,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "$totalSubjects مواد",
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = MaterialTheme.colorScheme.primary,
          fontFamily = CairoFontFamily
        )
        Text(
          text = "المساقات المعتمدة",
          fontSize = 11.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontFamily = CairoFontFamily
        )
      }

      Box(
        modifier = Modifier
          .width(1.dp)
          .height(32.dp)
          .background(MaterialTheme.colorScheme.outlineVariant)
      )

      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "$totalQuestions سؤال",
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = MaterialTheme.colorScheme.primary,
          fontFamily = CairoFontFamily
        )
        Text(
          text = "في قاعدة البيانات",
          fontSize = 11.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontFamily = CairoFontFamily
        )
      }

      Box(
        modifier = Modifier
          .width(1.dp)
          .height(32.dp)
          .background(MaterialTheme.colorScheme.outlineVariant)
      )

      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "$attemptedCount مجاب",
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = StatusVerified,
          fontFamily = CairoFontFamily
        )
        Text(
          text = "محاولات مجابة",
          fontSize = 11.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontFamily = CairoFontFamily
        )
      }
    }
  }
}

@Composable
fun SudaneseExamQuestionCard(
  question: ExamQuestionEntity,
  subject: ExamSubjectEntity?,
  topic: ExamTopicEntity?,
  onToggleBookmark: () -> Unit,
  onSubmitMcq: (Int) -> Unit,
  onSubmitWritten: (String, Float) -> Unit,
  onResetAttempt: () -> Unit,
  modifier: Modifier = Modifier
) {
  var selectedMcqOption by remember(question.id, question.isAttempted) {
    mutableIntStateOf(if (question.isAttempted) question.selectedOption else -1)
  }

  var writtenStudentAnswer by remember(question.id) {
    mutableStateOf(question.studentWrittenAnswer)
  }

  var showModelAnswerDetails by remember(question.id) {
    mutableStateOf(question.isAttempted)
  }

  ElevatedCard(
    modifier = modifier
      .fillMaxWidth()
      .testTag("exam_question_card_${question.id}"),
    shape = RoundedCornerShape(16.dp),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      // Top Badges Row: Subject, Topic, Year, Session, Bookmark
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          // Exam Year & Session Badge
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
              .padding(horizontal = 8.dp, vertical = 3.dp)
          ) {
            Text(
              text = "الشهادة السودانية ${question.examYear} • ${question.examSession}",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
              fontFamily = CairoFontFamily
            )
          }

          if (question.isOfficialPastExam) {
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFFE6F4EA))
                .padding(horizontal = 6.dp, vertical = 3.dp)
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Verified, contentDescription = null, tint = StatusVerified, modifier = Modifier.size(11.dp))
                Spacer(modifier = Modifier.width(3.dp))
                Text("امتحان رسمي", color = StatusVerified, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = CairoFontFamily)
              }
            }
          }
        }

        IconButton(
          onClick = onToggleBookmark,
          modifier = Modifier.size(32.dp).testTag("bookmark_${question.id}")
        ) {
          Icon(
            imageVector = if (question.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
            contentDescription = "حفظ السؤال",
            tint = if (question.isBookmarked) BrandGold else MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      // Subject and Topic Breadcrumb
      Spacer(modifier = Modifier.height(6.dp))
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        val subjectName = subject?.nameAr ?: question.subjectId
        val topicName = topic?.titleAr ?: question.topicId
        val unitNum = topic?.unitNumber ?: 1

        Text(
          text = "$subjectName • الباب $unitNum: $topicName",
          fontSize = 11.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontWeight = FontWeight.Medium,
          fontFamily = CairoFontFamily
        )
      }

      // Question Type & Marks Indicator
      Spacer(modifier = Modifier.height(4.dp))
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        val typeLabel = when (question.questionType) {
          "MCQ" -> "اختيار من متعدد"
          "PROBLEM" -> "مسألة حسابية وتطبيقية"
          "REASONING" -> "تعليل علمي وتفسير"
          "STRUCTURED" -> "سؤال مقالي وتطبيقي"
          else -> question.questionType
        }
        Text(
          text = "$typeLabel (السؤال ${question.questionNumber})",
          fontSize = 11.sp,
          fontWeight = FontWeight.SemiBold,
          color = BrandSecondary,
          fontFamily = CairoFontFamily
        )
        Text(
          text = "• الدرجة الكاملة: ${question.maxMarks.toInt()} درجات",
          fontSize = 11.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontFamily = CairoFontFamily
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Question Text
      Text(
        text = question.questionText,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        lineHeight = 24.sp,
        fontFamily = CairoFontFamily
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Interactive Interaction based on Question Type
      if (question.questionType == "MCQ") {
        // MCQ Options
        val options = listOf(
          0 to ("أ: " + question.optionA),
          1 to ("ب: " + question.optionB),
          2 to ("ج: " + question.optionC),
          3 to ("د: " + question.optionD)
        ).filter { it.second.length > 3 }

        options.forEach { (index, optionText) ->
          val isChosen = selectedMcqOption == index
          val isCorrectOption = index == question.correctOptionIndex

          val optionBg = when {
            !question.isAttempted && isChosen -> MaterialTheme.colorScheme.primaryContainer
            question.isAttempted && isCorrectOption -> Color(0xFFE8F5E9)
            question.isAttempted && isChosen && !isCorrectOption -> Color(0xFFFFEBEE)
            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
          }

          val optionTextColor = when {
            !question.isAttempted && isChosen -> MaterialTheme.colorScheme.onPrimaryContainer
            question.isAttempted && isCorrectOption -> Color(0xFF1B5E20)
            question.isAttempted && isChosen && !isCorrectOption -> Color(0xFFB71C1C)
            else -> MaterialTheme.colorScheme.onSurface
          }

          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 4.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(optionBg)
              .clickable(enabled = !question.isAttempted) {
                selectedMcqOption = index
              }
              .padding(12.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              Text(
                text = optionText,
                color = optionTextColor,
                fontFamily = CairoFontFamily,
                fontSize = 13.sp,
                fontWeight = if (isChosen || (question.isAttempted && isCorrectOption)) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
              )

              if (question.isAttempted) {
                if (isCorrectOption) {
                  Icon(Icons.Default.CheckCircle, contentDescription = "صحيح", tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                } else if (isChosen) {
                  Icon(Icons.Default.Close, contentDescription = "خاطئ", tint = Color(0xFFC62828), modifier = Modifier.size(18.dp))
                }
              }
            }
          }
        }

        // Submit Button for MCQ
        if (!question.isAttempted) {
          Spacer(modifier = Modifier.height(10.dp))
          Button(
            onClick = {
              if (selectedMcqOption != -1) {
                onSubmitMcq(selectedMcqOption)
                showModelAnswerDetails = true
              }
            },
            enabled = selectedMcqOption != -1,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("submit_mcq_${question.id}"),
            shape = RoundedCornerShape(10.dp)
          ) {
            Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("اعتماد الإجابة وتصحيح السؤال", fontFamily = CairoFontFamily)
          }
        }
      } else {
        // Written / Problem / Reasoning Type
        if (!question.isAttempted) {
          Column {
            OutlinedTextField(
              value = writtenStudentAnswer,
              onValueChange = { writtenStudentAnswer = it },
              placeholder = {
                Text(
                  "اكتب خطوات حلك أو استنتاجك هنا قبل الاطلاع على النموذج الرسمي...",
                  fontFamily = CairoFontFamily,
                  fontSize = 12.sp
                )
              },
              modifier = Modifier.fillMaxWidth(),
              minLines = 2,
              maxLines = 4,
              shape = RoundedCornerShape(10.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Button(
                onClick = {
                  onSubmitWritten(writtenStudentAnswer, question.maxMarks)
                  showModelAnswerDetails = true
                },
                modifier = Modifier
                  .weight(1f)
                  .testTag("submit_written_${question.id}"),
                shape = RoundedCornerShape(10.dp)
              ) {
                Text("تسجيل الحل وعرض النموذج المعتمد", fontFamily = CairoFontFamily, fontSize = 12.sp)
              }
            }
          }
        }
      }

      // Toggle Model Answer view button if already attempted
      if (question.isAttempted) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          OutlinedButton(
            onClick = { showModelAnswerDetails = !showModelAnswerDetails },
            shape = RoundedCornerShape(8.dp)
          ) {
            Icon(
              imageVector = if (showModelAnswerDetails) Icons.Default.VisibilityOff else Icons.Default.Visibility,
              contentDescription = null,
              modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              if (showModelAnswerDetails) "إخفاء سلم التصحيح" else "عرض الإجابة وسلّم التصحيح",
              fontFamily = CairoFontFamily,
              fontSize = 11.sp
            )
          }

          TextButton(
            onClick = onResetAttempt,
            shape = RoundedCornerShape(8.dp)
          ) {
            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("إعادة المحاولة", fontFamily = CairoFontFamily, fontSize = 11.sp)
          }
        }
      }

      // Official Model Answer & Marking Rubric (سلالم التصحيح النموذجية)
      AnimatedVisibility(visible = showModelAnswerDetails && question.isAttempted) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            .padding(14.dp)
        ) {
          // Model Answer Section
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = StatusVerified, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "الإجابة النموذجية المعتمدة (وزارة التربية والتعليم):",
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = StatusVerified,
              fontFamily = CairoFontFamily
            )
          }

          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = question.modelAnswer,
            fontSize = 12.sp,
            lineHeight = 20.sp,
            fontFamily = CairoFontFamily
          )

          // Marking Rubric Section
          if (question.markingRubric.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.Star, contentDescription = null, tint = BrandSecondary, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "سلّم توزيع الدرجات والخطوات المحتسبة:",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = BrandSecondary,
                fontFamily = CairoFontFamily
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = question.markingRubric,
              fontSize = 11.sp,
              lineHeight = 18.sp,
              fontFamily = CairoFontFamily,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          // Examiner Notes / Pitfalls
          if (question.examinerNotes.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.AutoMirrored.Filled.HelpOutline, contentDescription = null, tint = BrandGold, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "تنبيهات وملاحظات لجان التصحيح:",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = BrandGold,
                fontFamily = CairoFontFamily
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = question.examinerNotes,
              fontSize = 11.sp,
              lineHeight = 18.sp,
              fontFamily = CairoFontFamily,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddQuestionDialog(
  subjects: List<ExamSubjectEntity>,
  topics: List<ExamTopicEntity>,
  onDismiss: () -> Unit,
  onConfirm: (ExamQuestionEntity) -> Unit
) {
  var selectedSubjectId by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "physics") }
  val subjectTopics = remember(selectedSubjectId, topics) {
    topics.filter { it.subjectId == selectedSubjectId }
  }
  var selectedTopicId by remember(selectedSubjectId) {
    mutableStateOf(subjectTopics.firstOrNull()?.id ?: topics.firstOrNull()?.id ?: "phys_shm")
  }
  var examYear by remember { mutableStateOf("2024") }
  var questionType by remember { mutableStateOf("MCQ") }
  var questionText by remember { mutableStateOf("") }
  var optionA by remember { mutableStateOf("") }
  var optionB by remember { mutableStateOf("") }
  var optionC by remember { mutableStateOf("") }
  var optionD by remember { mutableStateOf("") }
  var correctOptionIndex by remember { mutableIntStateOf(0) }
  var modelAnswer by remember { mutableStateOf("") }
  var markingRubric by remember { mutableStateOf("") }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Text(
        text = "إضافة سؤال امتحان شهادة ثانوية سودانية",
        fontFamily = CairoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp
      )
    },
    text = {
      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        item {
          Text("اختر المادة الدراسية:", fontFamily = CairoFontFamily, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(subjects) { subj ->
              FilterChip(
                selected = selectedSubjectId == subj.id,
                onClick = {
                  selectedSubjectId = subj.id
                  selectedTopicId = topics.firstOrNull { it.subjectId == subj.id }?.id ?: ""
                },
                label = { Text(subj.nameAr, fontFamily = CairoFontFamily, fontSize = 11.sp) }
              )
            }
          }
        }

        item {
          Text("اختر الباب / الوحدة المقررة:", fontFamily = CairoFontFamily, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(subjectTopics) { top ->
              FilterChip(
                selected = selectedTopicId == top.id,
                onClick = { selectedTopicId = top.id },
                label = { Text("الباب ${top.unitNumber}: ${top.titleAr}", fontFamily = CairoFontFamily, fontSize = 11.sp) }
              )
            }
          }
        }

        item {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
              value = examYear,
              onValueChange = { examYear = it },
              label = { Text("سنة الامتحان", fontFamily = CairoFontFamily, fontSize = 11.sp) },
              modifier = Modifier.weight(1f)
            )
            // Type toggle
            val types = listOf("MCQ", "PROBLEM", "REASONING")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(2f)) {
              items(types) { t ->
                FilterChip(
                  selected = questionType == t,
                  onClick = { questionType = t },
                  label = { Text(t, fontFamily = CairoFontFamily, fontSize = 10.sp) }
                )
              }
            }
          }
        }

        item {
          OutlinedTextField(
            value = questionText,
            onValueChange = { questionText = it },
            label = { Text("نص السؤال الامتحاني", fontFamily = CairoFontFamily) },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
          )
        }

        if (questionType == "MCQ") {
          item {
            OutlinedTextField(
              value = optionA,
              onValueChange = { optionA = it },
              label = { Text("الخيار (أ)", fontFamily = CairoFontFamily) },
              modifier = Modifier.fillMaxWidth()
            )
          }
          item {
            OutlinedTextField(
              value = optionB,
              onValueChange = { optionB = it },
              label = { Text("الخيار (ب)", fontFamily = CairoFontFamily) },
              modifier = Modifier.fillMaxWidth()
            )
          }
          item {
            OutlinedTextField(
              value = optionC,
              onValueChange = { optionC = it },
              label = { Text("الخيار (ج)", fontFamily = CairoFontFamily) },
              modifier = Modifier.fillMaxWidth()
            )
          }
          item {
            OutlinedTextField(
              value = optionD,
              onValueChange = { optionD = it },
              label = { Text("الخيار (د)", fontFamily = CairoFontFamily) },
              modifier = Modifier.fillMaxWidth()
            )
          }
        }

        item {
          OutlinedTextField(
            value = modelAnswer,
            onValueChange = { modelAnswer = it },
            label = { Text("الإجابة النموذجية المعتمدة", fontFamily = CairoFontFamily) },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
          )
        }

        item {
          OutlinedTextField(
            value = markingRubric,
            onValueChange = { markingRubric = it },
            label = { Text("سلّم التصحيح وتوزيع الدرجات", fontFamily = CairoFontFamily) },
            modifier = Modifier.fillMaxWidth()
          )
        }
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (questionText.isNotBlank()) {
            val generatedId = "SD-${examYear}-${selectedSubjectId.take(4).uppercase()}-${System.currentTimeMillis() % 10000}"
            val newEntity = ExamQuestionEntity(
              id = generatedId,
              subjectId = selectedSubjectId,
              topicId = selectedTopicId.ifBlank { "phys_shm" },
              examYear = examYear.toIntOrNull() ?: 2024,
              examSession = "الدور الأول",
              questionNumber = 1,
              isOfficialPastExam = true,
              questionType = questionType,
              questionText = questionText,
              optionA = optionA,
              optionB = optionB,
              optionC = optionC,
              optionD = optionD,
              correctOptionIndex = correctOptionIndex,
              modelAnswer = modelAnswer.ifBlank { "الإجابة الصحيحة مدرجة أعلاه." },
              markingRubric = markingRubric.ifBlank { "درجتان للإجابة الدقيقة." },
              examinerNotes = "سؤال مضاف لقاعدة بيانات الشهادة السودانية"
            )
            onConfirm(newEntity)
          }
        },
        enabled = questionText.isNotBlank()
      ) {
        Text("حفظ في قاعدة البيانات", fontFamily = CairoFontFamily)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("إلغاء", fontFamily = CairoFontFamily)
      }
    }
  )
}
