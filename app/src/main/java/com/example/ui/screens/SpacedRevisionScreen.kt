package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Update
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
import com.example.data.model.Flashcard
import com.example.data.model.SpacedReviewItem
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.StatusVerified
import com.example.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpacedRevisionScreen(viewModel: MainViewModel) {
  var selectedTab by remember { mutableIntStateOf(0) }
  val pendingReviews by viewModel.pendingReviews.collectAsState()
  val flashcards by viewModel.allFlashcards.collectAsState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "المراجعة الذكية المتباعدة",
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
    ) {
      PrimaryTabRow(selectedTabIndex = selectedTab) {
        Tab(
          selected = selectedTab == 0,
          onClick = { selectedTab = 0 },
          text = {
            Text(
              "جدول التكرار المتباعد (${pendingReviews.size})",
              fontFamily = CairoFontFamily,
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp
            )
          }
        )
        Tab(
          selected = selectedTab == 1,
          onClick = { selectedTab = 1 },
          text = {
            Text(
              "بطاقات الاستذكار السريع",
              fontFamily = CairoFontFamily,
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp
            )
          }
        )
      }

      LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        if (selectedTab == 0) {
          // Explanatory Banner of Spaced Repetition (Days 1, 3, 7, 14, 30)
          item {
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFF0FDF4))
                .padding(16.dp)
            ) {
              Row {
                Icon(
                  imageVector = Icons.Default.Psychology,
                  contentDescription = null,
                  tint = StatusVerified,
                  modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                  Text(
                    text = "منهجية التكرار المتباعد (Spaced Repetition)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF166534),
                    fontFamily = CairoFontFamily
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "تعتمد المنصة جدول الفترات العلمية: اليوم 1، اليوم 3، اليوم 7، اليوم 14، واليوم 30. مراجعة المعلومة عند هذه المحطات تنقلها من الذاكرة قصيرة المدى إلى الذاكرة الدائمة وتضمن جاهزية الامتحان.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF14532D),
                    lineHeight = 20.sp,
                    fontFamily = CairoFontFamily
                  )
                }
              }
            }
          }

          if (pendingReviews.isEmpty()) {
            item {
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                .padding(32.dp),
                contentAlignment = Alignment.Center
              ) {
                Text(
                  text = "رائع! لقد أتممت جميع مراجعات اليوم المتباعدة.",
                  fontFamily = CairoFontFamily,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          } else {
            items(pendingReviews) { item ->
              SpacedReviewCard(
                item = item,
                onComplete = { viewModel.markReviewCompleted(item) }
              )
            }
          }
        } else {
          // Flashcards Tab
          item {
            FlashcardDeckSection(
              flashcards = flashcards,
              onToggleMastered = { viewModel.toggleFlashcardMastered(it) }
            )
          }
        }
      }
    }
  }
}

@Composable
fun SpacedReviewCard(
  item: SpacedReviewItem,
  onComplete: () -> Unit
) {
  val stageDayText = when (item.repetitionStage) {
    1 -> "اليوم 1 (تثبيت فوري)"
    2 -> "اليوم 3 (مراجعة مبكرة)"
    3 -> "اليوم 7 (نهاية الأسبوع)"
    4 -> "اليوم 14 (مراجعة الأسبوعين)"
    else -> "اليوم 30 (تثبيت دائم)"
  }

  ElevatedCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(14.dp),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(BrandPrimary.copy(alpha = 0.15f))
              .padding(horizontal = 8.dp, vertical = 3.dp)
          ) {
            Text(
              text = item.courseNameAr,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = BrandPrimary,
              fontFamily = CairoFontFamily
            )
          }
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "المحطة: $stageDayText",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = CairoFontFamily
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = item.lessonTitle,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily
        )
      }

      Button(
        onClick = onComplete,
        colors = ButtonDefaults.buttonColors(containerColor = StatusVerified),
        shape = RoundedCornerShape(8.dp)
      ) {
        Icon(Icons.Default.Done, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text("أتممت المراجعة", fontSize = 11.sp, fontFamily = CairoFontFamily)
      }
    }
  }
}

@Composable
fun FlashcardDeckSection(
  flashcards: List<Flashcard>,
  onToggleMastered: (Flashcard) -> Unit
) {
  var currentIndex by remember { mutableIntStateOf(0) }
  var isFlipped by remember { mutableStateOf(false) }

  if (flashcards.isEmpty()) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .padding(32.dp),
      contentAlignment = Alignment.Center
    ) {
      Text("لا توجد بطاقات استذكار مضافة حالياً.", fontFamily = CairoFontFamily)
    }
    return
  }

  val currentCard = flashcards.getOrElse(currentIndex) { flashcards.first() }

  Column(
    modifier = Modifier.fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    Text(
      text = "بطاقة ${currentIndex + 1} من ${flashcards.size}",
      style = MaterialTheme.typography.labelMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      fontFamily = CairoFontFamily
    )

    Spacer(modifier = Modifier.height(12.dp))

    // Interactive Flip Card
    Card(
      modifier = Modifier
        .fillMaxWidth()
        .height(240.dp)
        .clip(RoundedCornerShape(20.dp))
        .clickable { isFlipped = !isFlipped }
        .testTag("flashcard_flip_card"),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(
        containerColor = if (isFlipped) Color(0xFFE0F2FE) else MaterialTheme.colorScheme.surface
      ),
      elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(20.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center
        ) {
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(if (isFlipped) BrandPrimary else BrandGold.copy(alpha = 0.2f))
              .padding(horizontal = 8.dp, vertical = 4.dp)
          ) {
            Text(
              text = if (isFlipped) "الإجابة النموذجية" else "سؤال استرجاعي: ${currentCard.category}",
              color = if (isFlipped) Color.White else BrandGold,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = CairoFontFamily
            )
          }

          Spacer(modifier = Modifier.height(16.dp))

          Text(
            text = if (isFlipped) currentCard.backAnswer else currentCard.frontQuestion,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = if (isFlipped) Color(0xFF0369A1) else MaterialTheme.colorScheme.onSurface,
            lineHeight = 26.sp,
            fontFamily = CairoFontFamily
          )

          Spacer(modifier = Modifier.height(14.dp))

          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.Flip,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isFlipped) "انقر للعودة للسؤال" else "انقر لقلب البطاقة وإظهار الإجابة",
              fontSize = 11.sp,
              color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
              fontFamily = CairoFontFamily
            )
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Card Navigation Controls
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      OutlinedButton(
        onClick = {
          if (currentIndex > 0) {
            currentIndex--
            isFlipped = false
          }
        },
        enabled = currentIndex > 0,
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(Icons.Default.ChevronRight, contentDescription = null)
        Spacer(modifier = Modifier.width(4.dp))
        Text("السابق", fontFamily = CairoFontFamily)
      }

      Button(
        onClick = { onToggleMastered(currentCard) },
        colors = ButtonDefaults.buttonColors(
          containerColor = if (currentCard.isMastered) StatusVerified else MaterialTheme.colorScheme.primaryContainer
        ),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(
          imageVector = Icons.Default.Star,
          contentDescription = null,
          tint = if (currentCard.isMastered) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = if (currentCard.isMastered) "أتقنتها" else "تحديد كمتقنة",
          color = if (currentCard.isMastered) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
          fontFamily = CairoFontFamily
        )
      }

      OutlinedButton(
        onClick = {
          if (currentIndex < flashcards.size - 1) {
            currentIndex++
            isFlipped = false
          }
        },
        enabled = currentIndex < flashcards.size - 1,
        shape = RoundedCornerShape(10.dp)
      ) {
        Text("التالي", fontFamily = CairoFontFamily)
        Spacer(modifier = Modifier.width(4.dp))
        Icon(Icons.Default.ChevronLeft, contentDescription = null)
      }
    }
  }
}
