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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.example.data.model.Course
import com.example.data.model.Lesson
import com.example.ui.components.VerificationBadge
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.StatusVerified
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoursesScreen(viewModel: MainViewModel) {
  val courses by viewModel.allCourses.collectAsState()
  var searchQuery by remember { mutableStateOf("") }
  var selectedTrack by remember { mutableStateOf("الكل") }

  val filteredCourses = courses.filter { course ->
    val matchesSearch = searchQuery.isBlank() ||
      course.nameAr.contains(searchQuery, ignoreCase = true) ||
      course.nameEn.contains(searchQuery, ignoreCase = true)

    val matchesTrack = selectedTrack == "الكل" || course.track.contains(selectedTrack)
    matchesSearch && matchesTrack
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "مكتبة المناهج الدراسية",
            style = MaterialTheme.typography.titleLarge,
            fontFamily = CairoFontFamily
          )
        }
      )
    }
  ) { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .padding(horizontal = 16.dp)
    ) {
      // Search Box
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = { Text("ابحث عن مادة دراسية...", fontFamily = CairoFontFamily) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "بحث") },
        modifier = Modifier
          .fillMaxWidth()
          .testTag("courses_search_field"),
        singleLine = true,
        shape = RoundedCornerShape(12.dp)
      )

      Spacer(modifier = Modifier.height(10.dp))

      // Track Filters
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        val tracks = listOf("الكل", "العلمي", "المشترك")
        items(tracks) { tr ->
          FilterChip(
            selected = selectedTrack == tr,
            onClick = { selectedTrack = tr },
            label = { Text(tr, fontFamily = CairoFontFamily, fontSize = 12.sp) }
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      LazyColumn(
        contentPadding = PaddingValues(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        items(filteredCourses) { course ->
          CourseRowCard(
            course = course,
            onClick = { viewModel.navigateTo(Screen.CourseDetail(course.id)) }
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(courseId: String, viewModel: MainViewModel) {
  BackHandler {
    viewModel.navigateBack()
  }

  val courses by viewModel.allCourses.collectAsState()
  val course = courses.find { it.id == courseId }
  val allLessons by viewModel.allLessons.collectAsState()
  val courseLessons = allLessons.filter { it.courseId == courseId }

  if (course == null) {
    Scaffold(
      topBar = {
        TopAppBar(
          title = { Text("المقرر") },
          navigationIcon = {
            IconButton(onClick = { viewModel.navigateBack() }) {
              Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
            }
          }
        )
      }
    ) { padding ->
      Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
        Text("لم يتم العثور على المقرر الدراسي.", fontFamily = CairoFontFamily)
      }
    }
    return
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = course.nameAr,
            fontFamily = CairoFontFamily,
            fontWeight = FontWeight.Bold
          )
        },
        navigationIcon = {
          IconButton(onClick = { viewModel.navigateBack() }) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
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
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // Course Header Card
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
              Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                  modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(course.colorHex).copy(alpha = 0.15f)),
                  contentAlignment = Alignment.Center
                ) {
                  Text(text = course.icon, fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                  Text(
                    text = course.nameAr,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    fontFamily = CairoFontFamily
                  )
                  Text(
                    text = "${course.nameEn} • ${course.track}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = CairoFontFamily
                  )
                }
              }

              VerificationBadge()
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
              text = course.description,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              lineHeight = 22.sp,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Text(
                text = "الحد الأدنى المنهجي: 22 درساً مُتحققاً وفق إطار SCQA",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                fontFamily = CairoFontFamily
              )
            }
          }
        }
      }

      // Lessons Section Header
      item {
        Text(
          text = "فهرس الدروس المنهجية (${courseLessons.size})",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )
      }

      items(courseLessons) { lesson ->
        LessonItemCard(
          lesson = lesson,
          onClick = { viewModel.navigateTo(Screen.LessonViewer(lesson.id)) },
          onToggleCompleted = { viewModel.toggleLessonCompleted(lesson) },
          onToggleBookmark = { viewModel.toggleLessonBookmark(lesson) }
        )
      }
    }
  }
}

@Composable
fun LessonItemCard(
  lesson: Lesson,
  onClick: () -> Unit,
  onToggleCompleted: () -> Unit,
  onToggleBookmark: () -> Unit
) {
  ElevatedCard(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(14.dp))
      .clickable(onClick = onClick)
      .testTag("lesson_card_${lesson.id}"),
    shape = RoundedCornerShape(14.dp),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(onClick = onToggleCompleted, modifier = Modifier.size(32.dp)) {
        Icon(
          imageVector = if (lesson.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
          contentDescription = "اكتمل",
          tint = if (lesson.isCompleted) StatusVerified else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = lesson.unitTitle,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.primary,
          fontFamily = CairoFontFamily
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
          text = "${lesson.lessonNumber}. ${lesson.titleAr}",
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(4.dp))
              .background(BrandPrimary.copy(alpha = 0.1f))
              .padding(horizontal = 6.dp, vertical = 2.dp)
          ) {
            Text(
              text = "SCQA",
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = JetBrainsMonoFamily,
              color = BrandPrimary
            )
          }

          Spacer(modifier = Modifier.width(6.dp))

          Text(
            text = "${lesson.studyTimeMinutes} دقيقة • 5 مستويات شرح",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = CairoFontFamily
          )
        }
      }

      IconButton(onClick = onToggleBookmark, modifier = Modifier.size(32.dp)) {
        Icon(
          imageVector = if (lesson.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
          contentDescription = "حفظ",
          tint = if (lesson.isBookmarked) BrandPrimary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        )
      }
    }
  }
}
