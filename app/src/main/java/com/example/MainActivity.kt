package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.KKM_PASSING_SCORE
import com.example.ui.BioScanViewModel
import com.example.ui.components.BioScanDrawerScaffold
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MaterialDetailScreen
import com.example.ui.screens.MaterialsListScreen
import com.example.ui.screens.MissionGuideScreen
import com.example.ui.screens.MissionHubScreen
import com.example.ui.screens.MissionIdentifyScreen
import com.example.ui.screens.MissionResultScreen
import com.example.ui.screens.MissionSpecimenScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizResultScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.BioScanTheme
import kotlinx.coroutines.launch

object BioRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val HOME = "home"
    const val MATERIALS_LIST = "materials_list"
    const val MATERIAL_DETAIL = "material_detail/{materialId}/{initialPage}"
    const val QUIZ = "quiz/{materialId}"
    const val QUIZ_RESULT = "quiz_result/{materialId}"
    const val MISSION_HUB = "mission_hub"
    const val MISSION_GUIDE = "mission_guide/{missionId}"
    const val MISSION_SPECIMEN = "mission_specimen/{missionId}"
    const val MISSION_IDENTIFY = "mission_identify/{missionId}"
    const val MISSION_RESULT = "mission_result/{missionId}"
    const val PROGRESS = "progress"

    fun materialDetail(materialId: Int, initialPage: Int = 0) =
        "material_detail/$materialId/$initialPage"

    fun quiz(materialId: Int) = "quiz/$materialId"
    fun quizResult(materialId: Int) = "quiz_result/$materialId"
    fun missionGuide(missionId: String) = "mission_guide/$missionId"
    fun missionSpecimen(missionId: String) = "mission_specimen/$missionId"
    fun missionIdentify(missionId: String) = "mission_identify/$missionId"
    fun missionResult(missionId: String) = "mission_result/$missionId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BioScanTheme {
                BioScanApp()
            }
        }
    }
}

@Composable
fun BioScanApp(
    viewModel: BioScanViewModel = viewModel()
) {
    val navController = rememberNavController()
    val progressState by viewModel.progressState.collectAsStateWithLifecycle()
    val isDataLoaded by viewModel.isDataLoaded.collectAsStateWithLifecycle()
    val loginState by viewModel.loginState.collectAsStateWithLifecycle()
    val quizSession by viewModel.quizSession.collectAsStateWithLifecycle()
    val missionSession by viewModel.missionSession.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val navigateToMaterialGuarded: (Int, Int) -> Unit = { materialId, page ->
        if (progressState.isMaterialUnlocked(materialId)) {
            navController.navigate(BioRoutes.materialDetail(materialId, page)) {
                launchSingleTop = true
            }
        } else {
            scope.launch {
                snackbarHostState.showSnackbar(
                    "Materi $materialId masih terkunci. Raih nilai minimal $KKM_PASSING_SCORE di Materi ${materialId - 1} terlebih dahulu."
                )
            }
        }
    }

    val onDrawerHome = {
        navController.navigate(BioRoutes.HOME) {
            popUpTo(BioRoutes.HOME) { inclusive = true }
            launchSingleTop = true
        }
    }

    val onDrawerMission = {
        navController.navigate(BioRoutes.MISSION_HUB) {
            launchSingleTop = true
        }
    }

    val onDrawerProgress = {
        navController.navigate(BioRoutes.PROGRESS) {
            launchSingleTop = true
        }
    }

    val onDrawerLogout = {
        viewModel.logout {
            navController.navigate(BioRoutes.LOGIN) {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = BioRoutes.SPLASH,
        enterTransition = {
            fadeIn(animationSpec = tween(220)) + slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(220)
            )
        },
        exitTransition = {
            fadeOut(animationSpec = tween(180))
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(220))
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(180)) + slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(220)
            )
        }
    ) {
        composable(BioRoutes.SPLASH) {
            SplashScreen(
                isDataLoaded = isDataLoaded,
                isAlreadyLoggedIn = progressState.isLoggedIn,
                onNavigateToLogin = {
                    navController.navigate(BioRoutes.LOGIN) {
                        popUpTo(BioRoutes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(BioRoutes.HOME) {
                        popUpTo(BioRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(BioRoutes.LOGIN) {
            LoginScreen(
                loginState = loginState,
                onUsernameChange = viewModel::updateUsername,
                onPasswordChange = viewModel::updatePassword,
                onLoginClick = {
                    viewModel.submitLogin {
                        navController.navigate(BioRoutes.HOME) {
                            popUpTo(BioRoutes.LOGIN) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(BioRoutes.HOME) {
            BioScanDrawerScaffold(
                title = "BIOSCAN",
                currentRoute = "home",
                progressState = progressState,
                showBackButton = false,
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                HomeScreen(
                    contentPadding = padding,
                    progressState = progressState,
                    onOpenMateri = { navController.navigate(BioRoutes.MATERIALS_LIST) },
                    onOpenMission = onDrawerMission,
                    onOpenProgress = onDrawerProgress
                )
            }
        }

        composable(BioRoutes.MATERIALS_LIST) {
            BioScanDrawerScaffold(
                title = "Daftar Materi",
                currentRoute = "materials_list",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MaterialsListScreen(
                    contentPadding = padding,
                    progressState = progressState,
                    onSelectMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                    onLockedClick = { id -> navigateToMaterialGuarded(id, 0) }
                )
            }
        }

        composable(
            route = BioRoutes.MATERIAL_DETAIL,
            arguments = listOf(
                navArgument("materialId") { type = NavType.IntType },
                navArgument("initialPage") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val materialId = backStackEntry.arguments?.getInt("materialId") ?: 1
            val initialPage = backStackEntry.arguments?.getInt("initialPage") ?: 0
            BioScanDrawerScaffold(
                title = "Materi $materialId",
                currentRoute = "material_$materialId",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MaterialDetailScreen(
                    contentPadding = padding,
                    materialId = materialId,
                    initialPage = initialPage,
                    onBackToMaterials = { navController.popBackStack() },
                    onStartQuiz = { id ->
                        viewModel.startQuiz(id)
                        navController.navigate(BioRoutes.quiz(id))
                    }
                )
            }
        }

        composable(
            route = BioRoutes.QUIZ,
            arguments = listOf(navArgument("materialId") { type = NavType.IntType })
        ) { backStackEntry ->
            val materialId = backStackEntry.arguments?.getInt("materialId") ?: 1
            BioScanDrawerScaffold(
                title = "Latihan Soal Materi $materialId",
                currentRoute = "material_$materialId",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                QuizScreen(
                    contentPadding = padding,
                    quizSession = quizSession,
                    onSelectOption = viewModel::selectQuizOption,
                    onPrevious = viewModel::goToPreviousQuestion,
                    onNext = viewModel::goToNextQuestion,
                    onRequestSubmit = viewModel::requestSubmitConfirmation,
                    onConfirmSubmit = {
                        viewModel.submitQuiz { finishedId ->
                            navController.navigate(BioRoutes.quizResult(finishedId)) {
                                popUpTo(BioRoutes.quiz(finishedId)) { inclusive = true }
                            }
                        }
                    }
                )
            }
        }

        composable(
            route = BioRoutes.QUIZ_RESULT,
            arguments = listOf(navArgument("materialId") { type = NavType.IntType })
        ) { backStackEntry ->
            val materialId = backStackEntry.arguments?.getInt("materialId") ?: 1
            val result = quizSession.lastSubmittedResult ?: progressState.quizResults[materialId]
            BioScanDrawerScaffold(
                title = "Hasil Latihan Soal",
                currentRoute = "material_$materialId",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                if (result != null) {
                    QuizResultScreen(
                        contentPadding = padding,
                        materialId = materialId,
                        result = result,
                        progressState = progressState,
                        onReviewMaterial = { id ->
                            navController.navigate(BioRoutes.materialDetail(id, 1)) {
                                popUpTo(BioRoutes.MATERIALS_LIST) { inclusive = false }
                            }
                        },
                        onRetryQuiz = { id ->
                            viewModel.startQuiz(id)
                            navController.navigate(BioRoutes.quiz(id)) {
                                popUpTo(BioRoutes.quizResult(id)) { inclusive = true }
                            }
                        },
                        onGoToNextMaterial = { nextId ->
                            navController.navigate(BioRoutes.materialDetail(nextId, 0)) {
                                popUpTo(BioRoutes.MATERIALS_LIST) { inclusive = false }
                            }
                        },
                        onViewProgress = onDrawerProgress
                    )
                }
            }
        }

        composable(BioRoutes.MISSION_HUB) {
            BioScanDrawerScaffold(
                title = "Mission BioScan",
                currentRoute = "mission",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MissionHubScreen(
                    contentPadding = padding,
                    progressState = progressState,
                    onSelectMission = { missionId ->
                        viewModel.startMission(missionId)
                        navController.navigate(BioRoutes.missionGuide(missionId))
                    }
                )
            }
        }

        composable(
            route = BioRoutes.MISSION_GUIDE,
            arguments = listOf(navArgument("missionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val missionId = backStackEntry.arguments?.getString("missionId") ?: "mission_plantae"
            BioScanDrawerScaffold(
                title = "Petunjuk Misi",
                currentRoute = "mission",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MissionGuideScreen(
                    contentPadding = padding,
                    missionId = missionId,
                    onStartSpecimen = {
                        navController.navigate(BioRoutes.missionSpecimen(missionId))
                    }
                )
            }
        }

        composable(
            route = BioRoutes.MISSION_SPECIMEN,
            arguments = listOf(navArgument("missionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val missionId = backStackEntry.arguments?.getString("missionId") ?: "mission_plantae"
            BioScanDrawerScaffold(
                title = "Amati Spesimen",
                currentRoute = "mission",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MissionSpecimenScreen(
                    contentPadding = padding,
                    missionId = missionId,
                    onContinueToIdentify = {
                        navController.navigate(BioRoutes.missionIdentify(missionId))
                    }
                )
            }
        }

        composable(
            route = BioRoutes.MISSION_IDENTIFY,
            arguments = listOf(navArgument("missionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val missionId = backStackEntry.arguments?.getString("missionId") ?: "mission_plantae"
            BioScanDrawerScaffold(
                title = "Identifikasi Organisme",
                currentRoute = "mission",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MissionIdentifyScreen(
                    contentPadding = padding,
                    missionSession = missionSession,
                    onSelectKingdom = viewModel::selectMissionKingdom,
                    onCheckAnswer = viewModel::checkMissionAnswer,
                    onRetry = viewModel::retryMissionIdentification,
                    onContinueToResult = {
                        navController.navigate(BioRoutes.missionResult(missionId)) {
                            popUpTo(BioRoutes.missionGuide(missionId)) { inclusive = true }
                        }
                    }
                )
            }
        }

        composable(
            route = BioRoutes.MISSION_RESULT,
            arguments = listOf(navArgument("missionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val missionId = backStackEntry.arguments?.getString("missionId") ?: "mission_plantae"
            BioScanDrawerScaffold(
                title = "Hasil Mission BioScan",
                currentRoute = "mission",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                MissionResultScreen(
                    contentPadding = padding,
                    missionId = missionId,
                    onChooseAnotherMission = {
                        navController.navigate(BioRoutes.MISSION_HUB) {
                            popUpTo(BioRoutes.MISSION_HUB) { inclusive = true }
                        }
                    },
                    onBackToHome = onDrawerHome
                )
            }
        }

        composable(BioRoutes.PROGRESS) {
            BioScanDrawerScaffold(
                title = "Progres Belajar",
                currentRoute = "progress",
                progressState = progressState,
                showBackButton = true,
                onBackClick = { navController.popBackStack() },
                snackbarHostState = snackbarHostState,
                onNavigateHome = onDrawerHome,
                onNavigateMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                onNavigateMission = onDrawerMission,
                onNavigateProgress = onDrawerProgress,
                onLogout = onDrawerLogout
            ) { padding ->
                ProgressScreen(
                    contentPadding = padding,
                    progressState = progressState,
                    onOpenMaterial = { id -> navigateToMaterialGuarded(id, 0) },
                    onOpenMission = onDrawerMission
                )
            }
        }
    }
}
