package GabrielJS2005.com.github.gs_indstriaespacial.screens

import GabrielJS2005.com.github.gs_indstriaespacial.model.Station
import GabrielJS2005.com.github.gs_indstriaespacial.model.mockStations
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StationMonitorScreen(
    onNavigateToDetail: (String, Float, String, String) -> Unit
) {
    var filterCritical by remember { mutableStateOf(false) }

    val displayedStations = if (filterCritical) {
        mockStations.filter { it.riskCategory == "Crítico" || it.riskCategory == "Alerta" }
    } else {
        mockStations
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Monitor de Estações") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            // Filtro de Triagem Interativo
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Filtrar: Apenas Alertas", fontWeight = FontWeight.SemiBold)
                Switch(checked = filterCritical, onCheckedChange = { filterCritical = it })
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(displayedStations) { station ->
                    StationCard(station, onNavigateToDetail)
                }
            }
        }
    }
}

@Composable
fun StationCard(station: Station, onNavigateToDetail: (String, Float, String, String) -> Unit) {
    val cardColor = when (station.riskCategory) {
        "Crítico" -> Color(0xFFFFEBEE)
        "Alerta" -> Color(0xFFFFF8E1)
        else -> MaterialTheme.colorScheme.surface
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable {
            onNavigateToDetail(station.id, station.waterLevel, station.riskCategory, station.alertDescription)
        },
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = station.name, fontWeight = FontWeight.Bold)
            Text(text = "ID Orbital: ${station.id}")
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Altura: ${station.waterLevel}m")
                Text(text = station.riskCategory, fontWeight = FontWeight.Bold, color = if(station.riskCategory == "Crítico") Color.Red else Color.DarkGray)
            }
        }
    }
}