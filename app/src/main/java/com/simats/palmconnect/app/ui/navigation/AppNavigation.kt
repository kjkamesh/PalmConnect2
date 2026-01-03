package com.simats.palmconnect.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.simats.palmconnect.app.ui.admin.AdminDashboardScreen
import com.simats.palmconnect.app.ui.admin.AdminFarmerProfileScreen
import com.simats.palmconnect.app.ui.admin.AdvisoryCenterScreen
import com.simats.palmconnect.app.ui.admin.FarmerListScreen
import com.simats.palmconnect.app.ui.admin.ReportsAndAnalyticsScreen
import com.simats.palmconnect.app.ui.admin.RiskAlertsScreen
import com.simats.palmconnect.app.ui.admin.SuccessStoriesManagementScreen
import com.simats.palmconnect.app.ui.advisory.AdvisoryScreen
import com.simats.palmconnect.app.ui.advisory.ApplicationStatusScreen
import com.simats.palmconnect.app.ui.advisory.GovernmentSchemesScreen
import com.simats.palmconnect.app.ui.advisory.InsuranceAndCreditScreen
import com.simats.palmconnect.app.ui.advisory.LocalExpertsScreen
import com.simats.palmconnect.app.ui.advisory.MicroCreditScreen
import com.simats.palmconnect.app.ui.advisory.NotificationsScreen
import com.simats.palmconnect.app.ui.advisory.SavedAdvisoriesScreen
import com.simats.palmconnect.app.ui.auth.AdminLoginScreen
import com.simats.palmconnect.app.ui.auth.CompleteProfileScreen
import com.simats.palmconnect.app.ui.auth.ForgotPasswordScreen
import com.simats.palmconnect.app.ui.auth.LanguageSelectionScreen
import com.simats.palmconnect.app.ui.auth.LoginScreen
import com.simats.palmconnect.app.ui.auth.RoleSelectionScreen
import com.simats.palmconnect.app.ui.auth.SignUpScreen
import com.simats.palmconnect.app.ui.dashboard.DashboardScreen
import com.simats.palmconnect.app.ui.dashboard.WelcomeScreen
import com.simats.palmconnect.app.ui.onboarding.OnboardingScreen
import com.simats.palmconnect.app.ui.onboarding.SplashScreen
import com.simats.palmconnect.app.ui.planner.PlannerInputScreen
import com.simats.palmconnect.app.ui.planner.PlannerResultScreen
import com.simats.palmconnect.app.ui.premium.PaymentSuccessfulScreen
import com.simats.palmconnect.app.ui.premium.PlanSummaryScreen
import com.simats.palmconnect.app.ui.premium.SelectPaymentScreen
import com.simats.palmconnect.app.ui.premium.UpgradeToPremiumScreen
import com.simats.palmconnect.app.ui.settings.EditProfileScreen
import com.simats.palmconnect.app.ui.settings.MyDocumentsScreen
import com.simats.palmconnect.app.ui.settings.MyProfileScreen
import com.simats.palmconnect.app.ui.settings.SettingsScreen
import com.simats.palmconnect.app.ui.stories.AddStoryScreen
import com.simats.palmconnect.app.ui.stories.MyStoriesScreen
import com.simats.palmconnect.app.ui.stories.StoriesScreen
import com.simats.palmconnect.app.ui.stories.StoryDetailScreen
import com.simats.palmconnect.app.ui.stories.StorySubmittedScreen
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel
import com.simats.palmconnect.app.ui.viewmodel.PlannerViewModel

sealed class PremiumRoutes(val route: String) {
    object PlanSummary : PremiumRoutes("plan_summary/{planId}/{planName}/{planPrice}")
    object SelectPayment : PremiumRoutes("select_payment/{planId}/{planName}/{planPrice}")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val plannerViewModel: PlannerViewModel = viewModel()
    val userName by authViewModel.userName.collectAsState()
    val email by authViewModel.email.collectAsState()
    val loginResponse by authViewModel.loginResponse.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val subscriptionState by authViewModel.subscriptionState.collectAsState()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onTimeout = { navController.navigate("onboarding") { popUpTo("splash") { inclusive = true } } })
        }
        composable("onboarding") {
            OnboardingScreen(onGetStarted = { navController.navigate("language_selection") })
        }
        composable("language_selection") {
            LanguageSelectionScreen(onContinue = { navController.navigate("role_selection") })
        }
        composable("role_selection") {
            RoleSelectionScreen(
                onRoleSelected = {
                    if (it == "Admin") {
                        navController.navigate("admin_login")
                    } else {
                        navController.navigate("login")
                    }
                }
            )
        }
        composable("login") {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = { isProfileComplete, email ->
                    if (isProfileComplete) {
                        navController.navigate("dashboard/$userName") { popUpTo("login") { inclusive = true } }
                    } else {
                        val userId = authViewModel.loginState.value?.getOrNull()?.userId
                        if (userId != null) {
                            navController.navigate("complete_profile/$userId/$email")
                        }
                    }
                },
                onSignUp = { navController.navigate("signup") },
                onForgotPassword = { navController.navigate("forgot_password") }
            )
        }
        composable("admin_login") {
            AdminLoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate("admin_dashboard") { popUpTo("admin_login") { inclusive = true } }
                }
            )
        }
        composable("signup") {
            SignUpScreen(
                authViewModel = authViewModel,
                onSignUpSuccess = { email -> navController.navigate("login") },
                onLogin = { navController.navigate("login") }
            )
        }
        composable("forgot_password") {
            ForgotPasswordScreen(
                authViewModel = authViewModel,
                onOtpSent = { navController.navigate("login") },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            "complete_profile/{userId}/{email}",
            arguments = listOf(
                navArgument("userId") { type = NavType.IntType },
                navArgument("email") { type = NavType.StringType })
        ) {
            val userId = it.arguments?.getInt("userId") ?: -1
            val emailArg = it.arguments?.getString("email") ?: ""
            CompleteProfileScreen(
                authViewModel = authViewModel,
                userId = userId,
                email = emailArg,
                onSaveSuccess = {
                    navController.navigate("welcome/$userName") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("welcome/{userName}", arguments = listOf(navArgument("userName") { type = NavType.StringType })) {
            val name = it.arguments?.getString("userName") ?: ""
            WelcomeScreen(userName = name, onGoToDashboard = { navController.navigate("dashboard/$name") })
        }
        composable("dashboard/{userName}", arguments = listOf(navArgument("userName") { type = NavType.StringType })) {
            val name = it.arguments?.getString("userName") ?: ""
            DashboardScreen(
                authViewModel = authViewModel,
                userName = name,
                userId = loginResponse?.userId ?: -1,
                currentRoute = currentRoute,
                onHome = { navController.navigate("dashboard/$name") },
                onAdvisory = { navController.navigate("advisory") },
                onNotifications = { navController.navigate("notifications") },
                onInsurance = { navController.navigate("insurance_and_credit") },
                onSchemes = { navController.navigate("government_schemes") },
                onStories = { navController.navigate("stories") },
                onSettings = { navController.navigate("settings") },
                onPlanner = { navController.navigate("planner_input") },
                onUpgrade = { navController.navigate("upgrade_to_premium") },
                onProfile = { navController.navigate("my_profile") }
            )
        }
        composable("advisory") {
            AdvisoryScreen(onBack = { navController.popBackStack() })
        }
        composable("local_experts") {
            LocalExpertsScreen(onBack = { navController.popBackStack() })
        }
        composable("notifications") {
            NotificationsScreen(onBack = { navController.popBackStack() })
        }
        composable("saved_advisories") {
            SavedAdvisoriesScreen(onBack = { navController.popBackStack() })
        }
        composable("insurance_and_credit") {
            InsuranceAndCreditScreen(
                onBack = { navController.popBackStack() },
                onMicroCreditClick = { navController.navigate("micro_credit") }
            )
        }
        composable("micro_credit") {
            MicroCreditScreen(onBack = { navController.popBackStack() })
        }
        composable("government_schemes") {
            GovernmentSchemesScreen(
                onBack = { navController.popBackStack() },
                onTrackApplication = { navController.navigate("application_status") }
            )
        }
        composable("application_status") {
            ApplicationStatusScreen(onBack = { navController.popBackStack() })
        }
        composable("stories") {
            StoriesScreen(
                authViewModel = authViewModel,
                currentRoute = currentRoute,
                onBack = { navController.popBackStack() },
                onNotifications = { navController.navigate("notifications") },
                onMyStories = { navController.navigate("my_stories") },
                onPostStory = { navController.navigate("add_story") },
                onHome = { navController.navigate("dashboard/$userName") },
                onAdvisory = { navController.navigate("advisory") },
                onPlanner = { navController.navigate("planner_input") },
                onStories = { navController.navigate("stories") },
                onSettings = { navController.navigate("settings") }
            )
        }
        composable("my_stories") {
            MyStoriesScreen(
                authViewModel = authViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable("story_detail") {
            StoryDetailScreen(onBack = { navController.popBackStack() })
        }
        composable("add_story") {
            AddStoryScreen(
                authViewModel = authViewModel,
                userId = loginResponse?.userId ?: -1,
                currentRoute = currentRoute,
                onBack = { navController.popBackStack() },
                onSubmit = { navController.navigate("story_submitted") },
                onHome = { navController.navigate("dashboard/$userName") },
                onAdvisory = { navController.navigate("advisory") },
                onPlanner = { navController.navigate("planner_input") },
                onStories = { navController.navigate("stories") },
                onSettings = { navController.navigate("settings") }
            )
        }
        composable("story_submitted") {
            StorySubmittedScreen(onBackToCommunity = { navController.navigate("stories") { popUpTo("stories") { inclusive = true } } })
        }
        composable("settings") {
            SettingsScreen(
                currentRoute = currentRoute,
                userName = userName ?: "",
                email = email ?: "",
                onProfileClick = { navController.navigate("my_profile") },
                onLogoutClick = {
                    authViewModel.logout()
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onHomeClick = { navController.navigate("dashboard/$userName") },
                onAdvisoryClick = { navController.navigate("advisory") },
                onPlannerClick = { navController.navigate("planner_input") },
                onStoriesClick = { navController.navigate("stories") },
                onSettingsClick = { navController.navigate("settings") }
            )
        }
        composable("my_profile") {
            MyProfileScreen(
                authViewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onEditProfile = { navController.navigate("edit_profile") },
                onDocuments = { navController.navigate("my_documents") },
                onNotifications = { navController.navigate("notifications") }
            )
        }
        composable("edit_profile") {
            EditProfileScreen(
                onBack = { navController.popBackStack() },
                onSaveChanges = { navController.popBackStack() }
            )
        }
        composable("my_documents") {
            MyDocumentsScreen(
                onBack = { navController.popBackStack() },
                onUploadNew = { /* TODO */ }
            )
        }
        composable("planner_input") {
            PlannerInputScreen(
                plannerViewModel = plannerViewModel,
                onBack = { navController.popBackStack() },
                onPlanGenerated = { navController.navigate("planner_result") }
            )
        }
        composable("planner_result") {
            PlannerResultScreen(
                plannerViewModel = plannerViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable("upgrade_to_premium") {
            UpgradeToPremiumScreen(
                authViewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onPlanSelected = { planId, planName, planPrice ->
                    navController.navigate("plan_summary/$planId/$planName/$planPrice")
                }
            )
        }
        composable(
            PremiumRoutes.PlanSummary.route,
            arguments = listOf(
                navArgument("planId") { type = NavType.IntType },
                navArgument("planName") { type = NavType.StringType },
                navArgument("planPrice") { type = NavType.StringType }
            )
        ) {
            val planId = it.arguments?.getInt("planId") ?: -1
            val planName = it.arguments?.getString("planName")
            val planPrice = it.arguments?.getString("planPrice")
            PlanSummaryScreen(
                planName = planName,
                planPrice = planPrice,
                onBack = { navController.popBackStack() },
                onProceedToPayment = { navController.navigate("select_payment/$planId/$planName/$planPrice") }
            )
        }
        composable(
            PremiumRoutes.SelectPayment.route,
            arguments = listOf(
                navArgument("planId") { type = NavType.IntType },
                navArgument("planName") { type = NavType.StringType },
                navArgument("planPrice") { type = NavType.StringType }
            )
        ) {
            val planId = it.arguments?.getInt("planId") ?: -1
            val planName = it.arguments?.getString("planName") ?: ""
            val planPrice = it.arguments?.getString("planPrice") ?: ""

            SelectPaymentScreen(
                onBack = { navController.popBackStack() },
                onPaymentSelected = { paymentMethod ->
                    val userId = loginResponse?.userId ?: -1
                    val plan = authViewModel.premiumPlans.value.find { it.id == planId }
                    if (plan != null) {
                        authViewModel.purchaseSubscription(userId, plan, paymentMethod, "TXN_" + System.currentTimeMillis())
                        navController.navigate("payment_successful")
                    }
                }
            )
        }
        composable("payment_successful") {
            PaymentSuccessfulScreen(
                validTill = subscriptionState?.getOrNull()?.validTill,
                onGoToDashboard = { navController.navigate("dashboard/$userName") { popUpTo("dashboard") { inclusive = true } } }
            )
        }

        // Admin Flow
        composable("admin_dashboard") {
            AdminDashboardScreen(
                onViewFarmers = { navController.navigate("farmer_list") },
                onRiskAlerts = { navController.navigate("risk_alerts") },
                onAdvisoryApproval = { navController.navigate("advisory_center") },
                onReports = { navController.navigate("reports_and_analytics") },
                onSuccessStories = { navController.navigate("success_stories_management") },
                onLogout = { navController.navigate("role_selection") { popUpTo("onboarding") { inclusive = true } } }
            )
        }
        composable("farmer_list") {
            FarmerListScreen(
                onBack = { navController.popBackStack() },
                onFarmerClick = { navController.navigate("admin_farmer_profile") }
            )
        }
        composable("admin_farmer_profile") {
            AdminFarmerProfileScreen(onBack = { navController.popBackStack() })
        }
        composable("risk_alerts") {
            RiskAlertsScreen(onBack = { navController.popBackStack() })
        }
        composable("advisory_center") {
            AdvisoryCenterScreen(onBack = { navController.popBackStack() })
        }
        composable("reports_and_analytics") {
            ReportsAndAnalyticsScreen(onBack = { navController.popBackStack() })
        }
        composable("success_stories_management") {
            SuccessStoriesManagementScreen(onBack = { navController.popBackStack() })
        }
    }
}
