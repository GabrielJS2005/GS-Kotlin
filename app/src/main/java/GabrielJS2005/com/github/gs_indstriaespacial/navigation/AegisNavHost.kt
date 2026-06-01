package GabrielJS2005.com.github.gs_indstriaespacial.navigation

import GabrielJS2005.com.github.gs_indstriaespacial.screens.DashboardScreen
import GabrielJS2005.com.github.gs_indstriaespacial.screens.DisasterDetailScreen
import GabrielJS2005.com.github.gs_indstriaespacial.screens.StationMonitorScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun AegisNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AegisRoutes.Dashboard
    ) {
        composable<AegisRoutes.Dashboard> {
            DashboardScreen(
                onNavigateToMonitor = {
                    navController.navigate(AegisRoutes.StationMonitor)
                }
            )
        }

        composable<AegisRoutes.StationMonitor> {
            StationMonitorScreen(
                onNavigateToDetail = { id, level, category, desc ->
                    navController.navigate(
                        AegisRoutes.DisasterDetail(
                            stationId = id,
                            waterLevel = level,
                            riskCategory = category,
                            alertDescription = desc
                        )
                    )
                }
            )
        }

        composable<AegisRoutes.DisasterDetail> { backStackEntry ->
            // Extração de parâmetros tipados sem conversão de strings manuais
            val detailRoute: AegisRoutes.DisasterDetail = backStackEntry.toRoute()

            DisasterDetailScreen(
                stationId = detailRoute.stationId,
                waterLevel = detailRoute.waterLevel,
                riskCategory = detailRoute.riskCategory,
                alertDescription = detailRoute.alertDescription,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}