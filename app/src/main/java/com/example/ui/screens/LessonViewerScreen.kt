package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.model.Lesson
import com.example.ui.components.ScqaLetterBadge
import com.example.ui.components.VerificationBadge
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.BrandSecondary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.StatusVerified
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonViewerScreen(lessonId: String, viewModel: MainViewModel) {
  BackHandler {
    viewModel.navigateBack()
  }

  val lessons by viewModel.allLessons.collectAsState()
  val lesson = lessons.find { it.id == lessonId }

  if (lesson == null) {
    Scaffold(
      topBar = {
        TopAppBar(
          title = { Text("عرض الدرس") },
          navigationIcon = {
            IconButton(onClick = { viewModel.navigateBack() }) {
              Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
            }
          }
        )
      }
    ) { padding ->
      Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
        Text("لم يتم العثور على الدرس المنهجي.", fontFamily = CairoFontFamily)
      }
    }
    return
  }

  var selectedLevelTab by remember { mutableIntStateOf(2) } // Default to Level 3: Detailed Explanation

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = lesson.titleAr,
            fontFamily = CairoFontFamily,
            fontWeight = FontWeight.Bold,
            maxLines = 1
          )
        },
        navigationIcon = {
          IconButton(onClick = { viewModel.navigateBack() }) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
          }
        },
        actions = {
          IconButton(onClick = { viewModel.toggleLessonBookmark(lesson) }) {
            Icon(
              imageVector = if (lesson.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
              contentDescription = "حفظ",
              tint = if (lesson.isBookmarked) BrandPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }
      )
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .padding(horizontal = 16.dp),
      contentPadding = PaddingValues(bottom = 96.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Header Card with Unit and Objectives
      item {
        ElevatedCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = lesson.unitTitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontFamily = CairoFontFamily
              )
              VerificationBadge()
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
              text = "الدرس ${lesson.lessonNumber}: ${lesson.titleAr}",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
              text = "الأهداف التعليمية ومخرجات التعلم:",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )
            Text(
              text = lesson.learningObjectives,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              lineHeight = 22.sp,
              fontFamily = CairoFontFamily
            )

            if (lesson.prerequisites.isNotBlank()) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "المتطلبات السابقة: ${lesson.prerequisites}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontFamily = CairoFontFamily
              )
            }
          }
        }
      }

      // The SCQA Framework Section
      item {
        Text(
          text = "إطار SCQA التعليمي المنظم للشرح",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )
      }

      item {
        ScqaContainerCard(lesson = lesson)
      }

      // 5-Level Explanation Model
      item {
        Text(
          text = "نموذج الشرح ذو المستويات الخمسة",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )
      }

      item {
        val levelTabs = listOf(
          "1. شمولية",
          "2. تأسيس",
          "3. الشرح المنهجي",
          "4. أمثلة محلولة",
          "5. أسئلة الشهادة"
        )
        PrimaryTabRow(selectedTabIndex = selectedLevelTab) {
          levelTabs.forEachIndexed { index, title ->
            Tab(
              selected = selectedLevelTab == index,
              onClick = { selectedLevelTab = index },
              text = { Text(title, fontFamily = CairoFontFamily, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
            )
          }
        }
      }

      item {
        val (levelTitle, levelContent) = when (selectedLevelTab) {
          0 -> Pair("المستوى الأول: نظرة شمولية مبسطة", lesson.level1Overview)
          1 -> Pair("المستوى الثاني: التأسيس والمفاهيم الأولية", lesson.level2Foundation)
          2 -> Pair("المستوى الثالث: الشرح المنهجي المعمق والقوانين", lesson.level3DeepExplanation)
          3 -> Pair("المستوى الرابع: التطبيق والأمثلة المحلولة خطوة بخطوة", lesson.level4WorkedExamples)
          else -> Pair("المستوى الخامس: المستوى المتقدم وأسئلة امتحانات الشهادة السودانية", lesson.level5AdvancedExam)
        }

        ElevatedCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(14.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = levelTitle,
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
              text = levelContent,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
              lineHeight = 24.sp,
              fontFamily = CairoFontFamily
            )
          }
        }
      }

      // Common Misconceptions & Exam Warnings
      if (lesson.commonMisconceptions.isNotBlank()) {
        item {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(14.dp))
              .background(Color(0xFFFFFBEB))
              .padding(16.dp)
          ) {
            Row {
              Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                tint = BrandGold,
                modifier = Modifier.size(24.dp)
              )
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = "أخطاء شائعة وتحذيرات امتحانات الشهادة السودانية",
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF92400E),
                  fontFamily = CairoFontFamily
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = lesson.commonMisconceptions,
                  style = MaterialTheme.typography.bodySmall,
                  color = Color(0xFF78350F),
                  lineHeight = 20.sp,
                  fontFamily = CairoFontFamily
                )
              }
            }
          }
        }
      }

      // Linked Practical Activity Card if present
      if (lesson.practicalActivityId != null) {
        item {
          OutlinedCard(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(14.dp))
              .clickable { viewModel.navigateTo(Screen.PracticalSimulations) },
            shape = RoundedCornerShape(14.dp)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(40.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF7C3AED).copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Science,
                  contentDescription = null,
                  tint = Color(0xFF7C3AED),
                  modifier = Modifier.size(22.dp)
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "المعمل الافتراضي والمحاكاة التفاعلية",
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  fontFamily = CairoFontFamily
                )
                Text(
                  text = "يتوفر نشاط عملي ومحاكاة تفاعلية مرتبطة بهذا الدرس.",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  fontFamily = CairoFontFamily
                )
              }
              Button(
                onClick = { viewModel.navigateTo(Screen.PracticalSimulations) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7C3AED))
              ) {
                Text("فتح المعمل", fontFamily = CairoFontFamily, fontSize = 12.sp)
              }
            }
          }
        }
      }

      // Completion Button
      item {
        Button(
          onClick = { viewModel.toggleLessonCompleted(lesson) },
          modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .testTag("toggle_complete_button"),
          colors = ButtonDefaults.buttonColors(
            containerColor = if (lesson.isCompleted) StatusVerified else BrandPrimary
          ),
          shape = RoundedCornerShape(12.dp)
        ) {
          Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (lesson.isCompleted) "تم إكمال الدرس بنجاح (مُسجّل بالتقدم)" else "تحديد الدرس كمكتمل وإضافته للمراجعة",
            fontFamily = CairoFontFamily,
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

@Composable
fun ScqaContainerCard(lesson: Lesson) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // S - Situation
      ScqaBlock(
        letter = "S",
        titleAr = "الموقف والسياق (Situation)",
        content = lesson.scqaSituation,
        accentColor = Color(0xFF0284C7)
      )

      // C - Complication
      ScqaBlock(
        letter = "C",
        titleAr = "التعقيد أو المشكلة (Complication)",
        content = lesson.scqaComplication,
        accentColor = Color(0xFFD97706)
      )

      // Q - Question
      ScqaBlock(
        letter = "Q",
        titleAr = "السؤال المحوري (Question)",
        content = lesson.scqaQuestion,
        accentColor = Color(0xFF7C3AED)
      )

      // A - Answer
      ScqaBlock(
        letter = "A",
        titleAr = "الإجابة والتفسير الأساسي (Answer)",
        content = lesson.scqaAnswer,
        accentColor = StatusVerified
      )
    }
  }
}

@Composable
fun ScqaBlock(
  letter: String,
  titleAr: String,
  content: String,
  accentColor: Color
) {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(12.dp))
      .background(accentColor.copy(alpha = 0.08f))
      .padding(12.dp)
  ) {
    Column {
      ScqaLetterBadge(letter = letter, titleAr = titleAr, color = accentColor)
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = content,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
        lineHeight = 22.sp,
        fontFamily = CairoFontFamily
      )
    }
  }
}
