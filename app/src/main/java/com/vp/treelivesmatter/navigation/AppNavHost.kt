package com.vp.treelivesmatter.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vp.treelivesmatter.ui.Screen.PaymentStepScreen
import com.vp.treelivesmatter.ui.Screen.ReviewStepScreen
import com.vp.treelivesmatter.ui.Screen.SuccessStepScreen
import com.vp.treelivesmatter.ui.Screen.TreeQuantityStepScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    var selectedTreeCount by remember { mutableIntStateOf(1) }

    NavHost(
        navController = navController,
        startDestination = TreeQuantityRoute,
        modifier = modifier
    ) {
        composable<TreeQuantityRoute> {
            TreeQuantityStepScreen(
                treeCount = selectedTreeCount,
                onTreeCountChange = { count -> selectedTreeCount = count },
                onNextClick = { count ->
                    selectedTreeCount = count
                    navController.navigate(ReviewStepRoute)
                },
                onCancelClick = { navController.popBackStack() }
            )
        }
        composable<ReviewStepRoute> {
            ReviewStepScreen(
                treeCount = selectedTreeCount,
                onPaymentClick = { navController.navigate(PaymentStepRoute) },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<PaymentStepRoute> {
            PaymentStepScreen(
                treeCount = selectedTreeCount,
                onPaymentSuccess = { navController.navigate(SuccessStepRoute) },
                onCancelClick = { navController.popBackStack() }
            )
        }
        composable<SuccessStepRoute> {
            SuccessStepScreen(
                treeCount = selectedTreeCount,
                onTrackTreesClick = {
                    navController.popBackStack(TreeQuantityRoute, inclusive = false)
                },
                onExploreClick = {
                    navController.popBackStack(TreeQuantityRoute, inclusive = false)
                }
            )
        }
    }
}
