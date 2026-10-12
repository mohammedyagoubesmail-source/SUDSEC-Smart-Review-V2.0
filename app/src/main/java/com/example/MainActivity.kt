package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Update
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.outlined.Update
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.CoursesScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LessonViewerScreen
import com.example.ui.screens.PlatformGuideScreen
import com.example.ui.screens.PracticalSimulationsScreen
import com.example.ui.screens.QuestionBankScreen
import com.example.ui.screens.SpacedRevisionScreen
import com.example.ui.theme.BioMedTechTheme
import com.example.ui.theme.CairoFontFamily
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.Screen

class MainActivity : ComponentActivity() {
  private val viewModel: MainViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        BioMedTechTheme {
          BioMedTechApp(viewModel = viewModel)
        }
      }
    }
  }
}

@Composable
fun BioMedTechApp(viewModel: MainViewModel) {
  val currentScreen by viewModel.currentScreen.collectAsState()

  BackHandler(enabled = currentScreen !is Screen.Dashboard) {
    viewModel.navigateBack()
  }

  val isRootTab = currentScreen is Screen.Dashboard ||
    currentScreen is Screen.Courses ||
    currentScreen is Screen.QuestionBank ||
    currentScreen is Screen.SpacedRevision ||
    currentScreen is Screen.PracticalSimulations

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    bottomBar = {
      if (isRootTab) {
        NavigationBar(
          modifier = Modifier.testTag("biomed_bottom_nav"),
          containerColor = MaterialTheme.colorScheme.surface
        ) {
          NavigationBarItem(
            selected = currentScreen is Screen.Dashboard,
            onClick = { viewModel.navigateToRoot(Screen.Dashboard) },
            icon = {
              Icon(
                if (currentScreen is Screen.Dashboard) Icons.Default.Dashboard else Icons.Outlined.Dashboard,
                contentDescription = "الرئيسية"
              )
            },
            label = { Text("الرئيسية", fontFamily = CairoFontFamily, fontSize = 11.sp) }
          )

          NavigationBarItem(
            selected = currentScreen is Screen.Courses,
            onClick = { viewModel.navigateToRoot(Screen.Courses) },
            icon = {
              Icon(
                if (currentScreen is Screen.Courses) Icons.Default.AutoStories else Icons.Outlined.AutoStories,
                contentDescription = "المناهج"
              )
            },
            label = { Text("المناهج", fontFamily = CairoFontFamily, fontSize = 11.sp) }
          )

          NavigationBarItem(
            selected = currentScreen is Screen.QuestionBank,
            onClick = { viewModel.navigateToRoot(Screen.QuestionBank) },
            icon = {
              Icon(
                if (currentScreen is Screen.QuestionBank) Icons.Default.Quiz else Icons.Outlined.Quiz,
                contentDescription = "الأسئلة"
              )
            },
            label = { Text("الأسئلة", fontFamily = CairoFontFamily, fontSize = 11.sp) }
          )

          NavigationBarItem(
            selected = currentScreen is Screen.SpacedRevision,
            onClick = { viewModel.navigateToRoot(Screen.SpacedRevision) },
            icon = {
              Icon(
                if (currentScreen is Screen.SpacedRevision) Icons.Default.Update else Icons.Outlined.Update,
                contentDescription = "المراجعة"
              )
            },
            label = { Text("المراجعة", fontFamily = CairoFontFamily, fontSize = 11.sp) }
          )

          NavigationBarItem(
            selected = currentScreen is Screen.PracticalSimulations,
            onClick = { viewModel.navigateToRoot(Screen.PracticalSimulations) },
            icon = {
              Icon(
                if (currentScreen is Screen.PracticalSimulations) Icons.Default.Science else Icons.Outlined.Science,
                contentDescription = "المعمل"
              )
            },
            label = { Text("المعمل", fontFamily = CairoFontFamily, fontSize = 11.sp) }
          )
        }
      }
    }
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      when (val screen = currentScreen) {
        is Screen.Dashboard -> DashboardScreen(viewModel = viewModel)
        is Screen.Courses -> CoursesScreen(viewModel = viewModel)
        is Screen.CourseDetail -> CourseDetailScreen(courseId = screen.courseId, viewModel = viewModel)
        is Screen.LessonViewer -> LessonViewerScreen(lessonId = screen.lessonId, viewModel = viewModel)
        is Screen.QuestionBank -> QuestionBankScreen(viewModel = viewModel)
        is Screen.SpacedRevision -> SpacedRevisionScreen(viewModel = viewModel)
        is Screen.PracticalSimulations -> PracticalSimulationsScreen(viewModel = viewModel)
        is Screen.PlatformGuide -> PlatformGuideScreen(viewModel = viewModel)
        else -> DashboardScreen(viewModel = viewModel)
      }
    }
  }
}
