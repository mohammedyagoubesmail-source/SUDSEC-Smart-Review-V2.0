package com.example.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandPrimary
import com.example.ui.theme.BrandSecondary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.StatusVerified
import com.example.ui.viewmodel.MainViewModel
import java.util.Locale
import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticalSimulationsScreen(viewModel: MainViewModel) {
  var selectedTab by remember { mutableIntStateOf(0) }
  val tabs = listOf("البندول البسيط", "قانون أوم", "الاتزان الكيميائي", "مماس المشتقة")

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "المعمل الافتراضي والمحاكاة التفاعلية",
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
        tabs.forEachIndexed { index, title ->
          Tab(
            selected = selectedTab == index,
            onClick = { selectedTab = index },
            text = { Text(title, fontFamily = CairoFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp) }
          )
        }
      }

      LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        when (selectedTab) {
          0 -> item { PendulumSimulationCard() }
          1 -> item { OhmsLawSimulationCard() }
          2 -> item { LeChatelierSimulationCard() }
          3 -> item { MathDerivativeSimulationCard() }
        }
      }
    }
  }
}

@Composable
fun PendulumSimulationCard() {
  var lengthMeters by remember { mutableFloatStateOf(0.80f) }
  val g = 9.80f // m/s^2 on Earth
  val periodT = (2 * PI * sqrt(lengthMeters / g)).toFloat()
  val frequencyF = 1.0f / periodT

  ElevatedCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "تجربة البندول البسيط وحساب عجلة الجاذبية",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        fontFamily = CairoFontFamily
      )

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = "النموذج الفيزيائي: T = 2π √(L / g) • g = 4π² L / T²",
        fontFamily = JetBrainsMonoFamily,
        fontSize = 12.sp,
        color = BrandPrimary
      )

      Spacer(modifier = Modifier.height(14.dp))

      // Live Canvas Graphic of Pendulum
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(160.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(Color(0xFF0F172A)),
        contentAlignment = Alignment.Center
      ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
          val centerX = size.width / 2
          val originY = 20f
          val bobLength = (lengthMeters / 1.5f) * (size.height - 60f) + 40f
          val angle = 0.25f // static tilted snapshot

          val bobX = centerX + (sin(angle.toDouble()) * bobLength).toFloat()
          val bobY = originY + bobLength

          // Pivot support
          drawLine(
            color = Color.LightGray,
            start = Offset(centerX - 40f, originY),
            end = Offset(centerX + 40f, originY),
            strokeWidth = 6f
          )

          // String
          drawLine(
            color = Color.White,
            start = Offset(centerX, originY),
            end = Offset(bobX, bobY),
            strokeWidth = 3f
          )

          // Bob
          drawCircle(
            color = Color(0xFFF59E0B),
            radius = 18f,
            center = Offset(bobX, bobY)
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Slider: Length
      Text(
        text = "طول الخيط (L): ${String.format(Locale.US, "%.2f", lengthMeters)} متر",
        fontFamily = CairoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp
      )
      Slider(
        value = lengthMeters,
        onValueChange = { lengthMeters = it },
        valueRange = 0.20f..1.50f
      )

      Spacer(modifier = Modifier.height(10.dp))

      // Live Readouts
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
      ) {
        SimulationMetric(
          title = "الزمن الدوري (T)",
          value = "${String.format(Locale.US, "%.2f", periodT)} ثانية",
          color = BrandPrimary
        )
        SimulationMetric(
          title = "التردد (f)",
          value = "${String.format(Locale.US, "%.2f", frequencyF)} هرتز",
          color = BrandSecondary
        )
        SimulationMetric(
          title = "الجاذبية (g)",
          value = "9.80 م/ث²",
          color = StatusVerified
        )
      }
    }
  }
}

@Composable
fun OhmsLawSimulationCard() {
  var voltageVolts by remember { mutableFloatStateOf(12.0f) }
  var resistanceOhms by remember { mutableFloatStateOf(50.0f) }

  val currentAmperes = voltageVolts / resistanceOhms
  val currentMilliAmps = currentAmperes * 1000f
  val powerWatts = voltageVolts * currentAmperes

  ElevatedCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "محاكاة قانون أوم والدوائر الكهربائية",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        fontFamily = CairoFontFamily
      )

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = "العلاقة: I = V / R • القدرة المستهلكة: P = V × I",
        fontFamily = JetBrainsMonoFamily,
        fontSize = 12.sp,
        color = BrandPrimary
      )

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = "فرق الجهد (V): ${voltageVolts.toInt()} فولت",
        fontFamily = CairoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp
      )
      Slider(
        value = voltageVolts,
        onValueChange = { voltageVolts = it },
        valueRange = 1.0f..24.0f
      )

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = "المقاومة الكهربائية (R): ${resistanceOhms.toInt()} أوم (Ω)",
        fontFamily = CairoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp
      )
      Slider(
        value = resistanceOhms,
        onValueChange = { resistanceOhms = it },
        valueRange = 10.0f..200.0f
      )

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
      ) {
        SimulationMetric(
          title = "شدة التيار (I)",
          value = "${String.format(Locale.US, "%.1f", currentMilliAmps)} mA",
          color = Color(0xFF2563EB)
        )
        SimulationMetric(
          title = "القدرة (P)",
          value = "${String.format(Locale.US, "%.2f", powerWatts)} W",
          color = Color(0xFFE11D48)
        )
      }
    }
  }
}

@Composable
fun LeChatelierSimulationCard() {
  var temperatureC by remember { mutableFloatStateOf(25.0f) }

  // Fraction of NO2 (reddish brown) increases with temperature
  val no2Percent = ((temperatureC / 100.0f).coerceIn(0.05f, 0.95f) * 100f).toInt()
  val n2o4Percent = 100 - no2Percent

  ElevatedCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "محاكاة قاعدة لوشاتيليه (تفكك N₂O₄ إلى 2 NO₂)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        fontFamily = CairoFontFamily
      )

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = "N₂O₄(عديم اللون) ⇌ 2 NO₂(بني محمر) + حرارة ماصة",
        fontFamily = JetBrainsMonoFamily,
        fontSize = 12.sp,
        color = BrandPrimary
      )

      Spacer(modifier = Modifier.height(14.dp))

      // Gas Tube Color Visual
      val brownAlpha = (temperatureC / 100.0f).coerceIn(0.1f, 0.9f)
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(80.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(Color(0xFF8B4513).copy(alpha = brownAlpha)),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = if (temperatureC < 20f) "لون شاحب (غلبة N₂O₄ عديم اللون)" else "لون بني محمر داكن (غلبة NO₂)",
          color = if (brownAlpha > 0.5f) Color.White else Color.Black,
          fontWeight = FontWeight.Bold,
          fontFamily = CairoFontFamily,
          fontSize = 13.sp
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = "درجة الحرارة: ${temperatureC.toInt()} °م",
        fontFamily = CairoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp
      )
      Slider(
        value = temperatureC,
        onValueChange = { temperatureC = it },
        valueRange = 0.0f..100.0f
      )

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
      ) {
        SimulationMetric(
          title = "نسبة NO₂ (بني)",
          value = "$no2Percent%",
          color = Color(0xFFB45309)
        )
        SimulationMetric(
          title = "نسبة N₂O₄ (صافٍ)",
          value = "$n2o4Percent%",
          color = Color(0xFF0284C7)
        )
      }
    }
  }
}

@Composable
fun MathDerivativeSimulationCard() {
  var xVal by remember { mutableFloatStateOf(2.0f) }

  // f(x) = x^2 - 4x + 3
  // f'(x) = 2x - 4
  val fx = (xVal * xVal) - (4 * xVal) + 3
  val slope = (2 * xVal) - 4

  val slopeStatus = when {
    slope > 0.01f -> "الدالة متزايدة (الميل موجب)"
    slope < -0.01f -> "الدالة متناقصة (الميل سالب)"
    else -> "نقطة حرجة / قاع المنحنى (الميل أفقي = 0)"
  }

  ElevatedCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "مستكشف مماس المشتقة الأولى للدالة",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        fontFamily = CairoFontFamily
      )

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = "د(س) = س² - 4س + 3 • المشتقة: د'(س) = 2س - 4",
        fontFamily = JetBrainsMonoFamily,
        fontSize = 12.sp,
        color = BrandPrimary
      )

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = "قيمة الإحداثي س: ${String.format(Locale.US, "%.1f", xVal)}",
        fontFamily = CairoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp
      )
      Slider(
        value = xVal,
        onValueChange = { xVal = it },
        valueRange = -1.0f..5.0f
      )

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
      ) {
        SimulationMetric(
          title = "قيمة د(س)",
          value = String.format(Locale.US, "%.2f", fx),
          color = BrandPrimary
        )
        SimulationMetric(
          title = "ميل المماس د'(س)",
          value = String.format(Locale.US, "%.2f", slope),
          color = if (slope == 0f) StatusVerified else Color(0xFF7C3AED)
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(8.dp))
          .background(MaterialTheme.colorScheme.surfaceVariant)
          .padding(10.dp)
      ) {
        Text(
          text = "التفسير الهندسي: $slopeStatus",
          style = MaterialTheme.typography.bodySmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.primary,
          fontFamily = CairoFontFamily
        )
      }
    }
  }
}

@Composable
fun SimulationMetric(title: String, value: String, color: Color) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(
      text = title,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      fontFamily = CairoFontFamily
    )
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = color,
      fontFamily = JetBrainsMonoFamily
    )
  }
}
