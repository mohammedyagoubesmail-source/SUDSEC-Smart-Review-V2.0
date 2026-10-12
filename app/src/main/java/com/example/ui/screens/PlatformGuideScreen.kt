package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.BrandSecondary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.StatusVerified
import com.example.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlatformGuideScreen(viewModel: MainViewModel) {
  BackHandler {
    viewModel.navigateBack()
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "دليل المنصة والتوثيق الأكاديمي",
            style = MaterialTheme.typography.titleLarge,
            fontFamily = CairoFontFamily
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
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Leadership & Identity Card
      item {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(
              Brush.linearGradient(
                listOf(Color(0xFF042F2E), BrandDark, Color(0xFF0F172A))
              )
            )
            .padding(20.dp)
        ) {
          Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier = Modifier
                  .size(54.dp)
                  .clip(RoundedCornerShape(14.dp))
                  .background(
                    Brush.linearGradient(listOf(BrandPrimary, BrandSecondary))
                  ),
                contentAlignment = Alignment.Center
              ) {
                Text(
                  text = "ب",
                  color = Color.White,
                  fontSize = 32.sp,
                  fontWeight = FontWeight.Bold,
                  fontFamily = AmiriFontFamily
                )
              }
              Spacer(modifier = Modifier.width(14.dp))
              Column {
                Text(
                  text = "BioMedTechAcademy-SUD",
                  style = MaterialTheme.typography.titleLarge,
                  fontWeight = FontWeight.Bold,
                  color = Color.White,
                  fontFamily = CairoFontFamily
                )
                Text(
                  text = "القيادة الأكاديمية والتقنية: د. محمد يعقوب إسماعيل",
                  style = MaterialTheme.typography.bodySmall,
                  color = Color(0xFF5EEAD4),
                  fontWeight = FontWeight.Bold,
                  fontFamily = CairoFontFamily
                )
              }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
              text = "منصة المراجعة الذكية للشهادة الثانوية السودانية — بيئة تعليمية متكاملة تجمع بين النظرية المنهجية والتطبيق العملي لطلاب الشهادة السودانية والمعلمين والمشرفين الأكاديميين.",
              style = MaterialTheme.typography.bodyMedium,
              color = Color(0xFFE2E8F0),
              lineHeight = 24.sp,
              fontFamily = CairoFontFamily
            )
          }
        }
      }

      // SCQA Framework Explanation
      item {
        ElevatedCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "إطار SCQA التعليمي المعتمد في المنصة",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily,
              color = BrandPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
              text = "تعتمد المنصة إطار SCQA العالمي لتقديم كل درس في صورة قصة علمية متماسكة:",
              style = MaterialTheme.typography.bodySmall,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(10.dp))

            FrameworkStep(letter = "S", label = "Situation (الموقف والسياق)", desc = "ربط الدرس بظاهرة واقعية ومعرفة مسبقة.")
            FrameworkStep(letter = "C", label = "Complication (التعقيد أو الإشكال)", desc = "تحديد الصعوبة المفاهيمية والمفاهيم الخاطئة الشائعة.")
            FrameworkStep(letter = "Q", label = "Question (السؤال المحوري)", desc = "صياغة السؤال المركزي الذي يحفز فضول الطالب.")
            FrameworkStep(letter = "A", label = "Answer (الإجابة والتفسير)", desc = "الشرح العلمي الشامل وتطبيقات امتحانات الشهادة.")
          }
        }
      }

      // Attempt-First & Spaced Repetition Policies
      item {
        OutlinedCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "المبادئ التربوية الخمسة للمنصة",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(10.dp))

            PolicyPoint(
              num = "١",
              title = "سياسة المحاولة أولاً (Attempt-First)",
              detail = "لا تُكشف الإجابة النموذجية وسلالم التصحيح إلا بعد محاولة الطالب المستقلة لتحفيز التعلم النشط."
            )
            PolicyPoint(
              num = "٢",
              title = "التكرار المتباعد العلمي (1-3-7-14-30)",
              detail = "جدولة آلية لمراجعة الدروس في محطات محددة تمنع النسيان وتضمن الاستذكار طويل الأمد."
            )
            PolicyPoint(
              num = "٣",
              title = "نموذج الشرح ذو المستويات الخمسة",
              detail = "التدرج من النظرة الشمولية والمفاهيم الأولية إلى القوانين والأمثلة المحلولة وصولاً لمستوى الامتحان."
            )
            PolicyPoint(
              num = "٤",
              title = "المعمل الافتراضي والمحاكاة التفاعلية",
              detail = "ربط المفاهيم النظرية بتجارب محاكاة حية تتيح للطالب تغيير المتغيرات ومشاهدة النتائج بيانياً."
            )
            PolicyPoint(
              num = "٥",
              title = "الحد الأدنى 22 درساً لكل مقرر",
              detail = "تغطية منهجية شاملة ومتحقق منها لكل مقرر دراسي دون اختصار مخل أو ثغرات."
            )
          }
        }
      }

      // Legal Notice & Intellectual Property
      item {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp)
        ) {
          Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.Security, contentDescription = null, tint = BrandPrimary, modifier = Modifier.size(20.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "حقوق الملكية الفكرية والإسناد القانوني",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                fontFamily = CairoFontFamily
              )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = "جميع الحقوق محفوظة لمنصة BioMedTechAcademy-SUD — د. محمد يعقوب إسماعيل.\n© BioMedTechAcademy-SUD — Dr. Mohammed Yagoub Esmail. All Rights Reserved.\nتؤكد المنصة احترام حقوق المناهج والكتب المدرسية الرسمية لجمهورية السودان وتوظفها للأغراض التعليمية الوطنية.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              lineHeight = 20.sp,
              fontFamily = CairoFontFamily
            )
          }
        }
      }

      // Contact & Academic Supervision
      item {
        ElevatedCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "بيانات التواصل والإشراف الأكاديمي المباشر",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )

            Spacer(modifier = Modifier.height(10.dp))

            ContactRow(
              icon = Icons.Default.Email,
              label = "البريد الإلكتروني الرسمي",
              value = "mohammedyagoubesmail@gmail.com"
            )

            Spacer(modifier = Modifier.height(8.dp))

            ContactRow(
              icon = Icons.Default.Call,
              label = "الهاتف المباشر (السودان)",
              value = "+249 91 286 7327"
            )

            Spacer(modifier = Modifier.height(8.dp))

            ContactRow(
              icon = Icons.Default.Call,
              label = "الهاتف الإقليمي",
              value = "+966 53 807 6790"
            )
          }
        }
      }
    }
  }
}

@Composable
fun FrameworkStep(letter: String, label: String, desc: String) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp),
    verticalAlignment = Alignment.Top
  ) {
    Box(
      modifier = Modifier
        .size(24.dp)
        .clip(CircleShape)
        .background(BrandPrimary),
      contentAlignment = Alignment.Center
    ) {
      Text(text = letter, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFamily)
    }
    Spacer(modifier = Modifier.width(10.dp))
    Column {
      Text(text = label, fontWeight = FontWeight.Bold, fontSize = 13.sp, fontFamily = CairoFontFamily)
      Text(text = desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = CairoFontFamily)
    }
  }
}

@Composable
fun PolicyPoint(num: String, title: String, detail: String) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp),
    verticalAlignment = Alignment.Top
  ) {
    Box(
      modifier = Modifier
        .size(22.dp)
        .clip(CircleShape)
        .background(BrandSecondary.copy(alpha = 0.2f)),
      contentAlignment = Alignment.Center
    ) {
      Text(text = num, color = BrandSecondary, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = CairoFontFamily)
    }
    Spacer(modifier = Modifier.width(10.dp))
    Column {
      Text(text = title, fontWeight = FontWeight.Bold, fontSize = 13.sp, fontFamily = CairoFontFamily)
      Text(text = detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = CairoFontFamily)
    }
  }
}

@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Icon(imageVector = icon, contentDescription = null, tint = BrandPrimary, modifier = Modifier.size(20.dp))
    Spacer(modifier = Modifier.width(10.dp))
    Column {
      Text(text = label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = CairoFontFamily)
      Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFamily)
    }
  }
}
