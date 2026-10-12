package com.example.ui.screens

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
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Update
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Course
import com.example.ui.components.SubjectTag
import com.example.ui.components.VerificationBadge
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.BrandSecondary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.StatusVerified
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.Screen

@Composable
fun DashboardScreen(viewModel: MainViewModel) {
  val courses by viewModel.allCourses.collectAsState()
  val lessons by viewModel.allLessons.collectAsState()
  val questions by viewModel.allQuestions.collectAsState()
  val examQuestions by viewModel.allExamQuestions.collectAsState()
  val completedCount by viewModel.completedLessonsCount.collectAsState()
  val pendingReviews by viewModel.pendingReviews.collectAsState()
  val isRefreshingContent by viewModel.isRefreshingContent.collectAsState()
  val contentRefreshFeedback by viewModel.contentRefreshFeedback.collectAsState()

  val totalLessons = lessons.size
  val overallProgress = if (totalLessons > 0) completedCount.toFloat() / totalLessons else 0f

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp),
    contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Academic Hero Banner
    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(20.dp))
          .background(
            Brush.linearGradient(
              listOf(Color(0xFF042F2E), BrandDark, Color(0xFF082F49))
            )
          )
          .padding(20.dp)
      ) {
        Column {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier = Modifier
                  .size(46.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(
                    Brush.linearGradient(listOf(BrandPrimary, BrandSecondary))
                  ),
                contentAlignment = Alignment.Center
              ) {
                Text(
                  text = "ب",
                  color = Color.White,
                  fontSize = 26.sp,
                  fontWeight = FontWeight.Bold,
                  fontFamily = AmiriFontFamily
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = "BioMedTechAcademy-SUD",
                  style = MaterialTheme.typography.titleMedium,
                  color = Color.White,
                  fontWeight = FontWeight.Bold,
                  fontFamily = CairoFontFamily
                )
                Text(
                  text = "إشراف: د. محمد يعقوب إسماعيل",
                  style = MaterialTheme.typography.bodySmall,
                  color = Color(0xFF5EEAD4),
                  fontFamily = CairoFontFamily
                )
              }
            }

            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White.copy(alpha = 0.15f))
                .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Text(
                text = "الشهادة السودانية",
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = CairoFontFamily
              )
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          Text(
            text = "منصة المراجعة الذكية للشهادة الثانوية السودانية",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            lineHeight = 28.sp,
            fontFamily = CairoFontFamily
          )

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = "شروح تفصيلية وفق إطار SCQA التعليمي، بنوك أسئلة بسلالم التصحيح النموذجية، ومختبر علمي تفاعلي.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFFCBD5E1),
            lineHeight = 22.sp,
            fontFamily = CairoFontFamily
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Overall Student Progress Bar
          Column {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "جاهزية الامتحان والتقدم العام",
                fontSize = 12.sp,
                color = Color(0xFF94A3B8),
                fontFamily = CairoFontFamily
              )
              Text(
                text = "$completedCount من $totalLessons درساً (${(overallProgress * 100).toInt()}%)",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2DD4BF),
                fontFamily = JetBrainsMonoFamily
              )
            }
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
              progress = { overallProgress },
              modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
              color = BrandPrimary,
              trackColor = Color.White.copy(alpha = 0.2f)
            )
          }
        }
      }
    }

    // 4 Quick Learning Hubs (2x2 Grid)
    item {
      Text(
        text = "مساحات التعلم والمراجعة",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        fontFamily = CairoFontFamily
      )
    }

    item {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          HubActionCard(
            title = "مكتبة المناهج",
            subtitle = "المقررات والدروس (SCQA)",
            icon = Icons.Default.AutoStories,
            accentColor = BrandPrimary,
            modifier = Modifier.weight(1f)
          ) {
            viewModel.navigateTo(Screen.Courses)
          }

          HubActionCard(
            title = "بنك الأسئلة والحلول",
            subtitle = if (examQuestions.isNotEmpty()) "${examQuestions.size} سؤالاً وسلالم التصحيح" else "امتحانات وسلالم التصحيح",
            icon = Icons.Default.Quiz,
            accentColor = BrandSecondary,
            badgeText = if (examQuestions.isNotEmpty()) "${examQuestions.size} سؤالاً" else null,
            modifier = Modifier.weight(1f)
          ) {
            viewModel.navigateTo(Screen.QuestionBank)
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          HubActionCard(
            title = "التكرار المتباعد",
            subtitle = "جدول الأيام (1-3-7-14-30)",
            icon = Icons.Default.Update,
            accentColor = BrandGold,
            badgeText = if (pendingReviews.isNotEmpty()) "${pendingReviews.size} مراجعة" else null,
            modifier = Modifier.weight(1f)
          ) {
            viewModel.navigateTo(Screen.SpacedRevision)
          }

          HubActionCard(
            title = "المعمل الافتراضي",
            subtitle = "محاكاة تجارب الفيزياء والعلوم",
            icon = Icons.Default.Science,
            accentColor = Color(0xFF7C3AED),
            modifier = Modifier.weight(1f)
          ) {
            viewModel.navigateTo(Screen.PracticalSimulations)
          }
        }
      }
    }

    // Content Refresh Banner / Notification
    if (contentRefreshFeedback != null) {
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f)
          )
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.CheckCircle,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = contentRefreshFeedback ?: "",
              fontFamily = CairoFontFamily,
              fontSize = 12.sp,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
              modifier = Modifier.weight(1f)
            )
            androidx.compose.material3.IconButton(
              onClick = { viewModel.dismissContentRefreshFeedback() }
            ) {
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

    // Dedicated Content Refresh Trigger Bar
    item {
      OutlinedCard(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(14.dp))
          .clickable(enabled = !isRefreshingContent) { viewModel.refreshExamContent() }
          .testTag("dashboard_refresh_content_button"),
        shape = RoundedCornerShape(14.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
          ) {
            Box(
              modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "تحديث المحتوى",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = "تحديث محتوى بنك الامتحانات والمناهج",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                fontFamily = CairoFontFamily
              )
              Text(
                text = if (isRefreshingContent) "جارٍ تحديث المحتوى من بنك الأسئلة..." else "مزامنة أحدث أسئلة الشهادة الثانوية وسلالم التصحيح المعتمدة",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
                fontFamily = CairoFontFamily
              )
            }
          }
          Icon(
            imageVector = Icons.Default.ChevronLeft,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
          )
        }
      }
    }

    // Spaced Revision Notice Card if items due
    if (pendingReviews.isNotEmpty()) {
      item {
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable { viewModel.navigateTo(Screen.SpacedRevision) },
          colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)),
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
                .background(BrandGold.copy(alpha = 0.2f)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.NotificationsActive,
                contentDescription = null,
                tint = BrandGold,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "تذكير المراجعة الذكية المتباعدة",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF92400E),
                fontFamily = CairoFontFamily
              )
              Text(
                text = "لديك ${pendingReviews.size} دروس مستحقة للمراجعة اليوم لترسيخ الذاكرة طويلة المدى.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFB45309),
                fontFamily = CairoFontFamily
              )
            }
            Icon(
              imageVector = Icons.Default.ChevronLeft,
              contentDescription = null,
              tint = BrandGold
            )
          }
        }
      }
    }

    // Featured SCQA Lesson of the Day
    val featuredLesson = lessons.firstOrNull()
    if (featuredLesson != null) {
      item {
        Text(
          text = "درس اليوم النموذجي (إطار SCQA)",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )
      }

      item {
        ElevatedCard(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { viewModel.navigateTo(Screen.LessonViewer(featuredLesson.id)) },
          shape = RoundedCornerShape(16.dp),
          elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              SubjectTag(nameAr = "الفيزياء", color = Color(0xFF2563EB))
              VerificationBadge()
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
              text = featuredLesson.titleAr,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
              text = featuredLesson.scqaSituation,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "عرض الشرح الكامل (5 مستويات)",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = BrandPrimary,
                fontFamily = CairoFontFamily
              )
              Icon(
                imageVector = Icons.Default.ChevronLeft,
                contentDescription = null,
                tint = BrandPrimary
              )
            }
          }
        }
      }
    }

    // Courses List Section Header
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "المقررات الدراسية (${courses.size})",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )
        Text(
          text = "عرض الكل",
          style = MaterialTheme.typography.labelSmall,
          color = BrandPrimary,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.clickable { viewModel.navigateTo(Screen.Courses) }
        )
      }
    }

    items(courses) { course ->
      CourseRowCard(
        course = course,
        onClick = { viewModel.navigateTo(Screen.CourseDetail(course.id)) }
      )
    }

    // Platform Guide Quick Link
    item {
      OutlinedCard(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(14.dp))
          .clickable { viewModel.navigateTo(Screen.PlatformGuide) },
        shape = RoundedCornerShape(14.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = BrandPrimary,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "دليل المنصة والتوثيق المنهجي",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )
            Text(
              text = "المنهجية التعليمية، حقوق الملكية الفكرية، وبيانات التواصل مع الأكاديمية.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              fontFamily = CairoFontFamily
            )
          }
          Icon(
            imageVector = Icons.Default.ChevronLeft,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }
  }
}

@Composable
fun HubActionCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  accentColor: Color,
  badgeText: String? = null,
  modifier: Modifier = Modifier,
  onClick: () -> Unit
) {
  ElevatedCard(
    modifier = modifier
      .clip(RoundedCornerShape(14.dp))
      .clickable(onClick = onClick)
      .testTag("hub_${title}"),
    shape = RoundedCornerShape(14.dp),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
      ) {
        Box(
          modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(10.dp))
          .background(accentColor.copy(alpha = 0.15f)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = accentColor,
            modifier = Modifier.size(22.dp)
          )
        }

        if (badgeText != null) {
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(accentColor)
              .padding(horizontal = 6.dp, vertical = 2.dp)
          ) {
            Text(
              text = badgeText,
              color = Color.White,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        fontFamily = CairoFontFamily
      )

      Spacer(modifier = Modifier.height(2.dp))

      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 11.sp,
        fontFamily = CairoFontFamily,
        lineHeight = 16.sp
      )
    }
  }
}

@Composable
fun CourseRowCard(
  course: Course,
  onClick: () -> Unit
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(14.dp))
      .clickable(onClick = onClick)
      .testTag("course_${course.id}"),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(44.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(Color(course.colorHex).copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
      ) {
        Text(text = course.icon, fontSize = 22.sp)
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = course.nameAr,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            fontFamily = CairoFontFamily
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "(${course.nameEn})",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = JetBrainsMonoFamily
          )
        }

        Spacer(modifier = Modifier.height(2.dp))

        Text(
          text = "${course.totalLessons} درساً مُكتملاً • ${course.track}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontFamily = CairoFontFamily
        )
      }

      Icon(
        imageVector = Icons.Default.ChevronLeft,
        contentDescription = "فتح المقرر",
        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
      )
    }
  }
}
