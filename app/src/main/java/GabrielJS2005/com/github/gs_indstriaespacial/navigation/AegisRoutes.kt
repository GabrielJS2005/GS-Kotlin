package GabrielJS2005.com.github.gs_indstriaespacial.navigation

import kotlinx.serialization.Serializable

sealed interface AegisRoutes {
    @Serializable
    data object Dashboard : AegisRoutes

    @Serializable
    data object StationMonitor : AegisRoutes

    @Serializable
    data class DisasterDetail(
        val stationId: String,
        val waterLevel: Float,
        val riskCategory: String,
        val alertDescription: String
    ) : AegisRoutes
}