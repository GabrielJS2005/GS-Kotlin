package GabrielJS2005.com.github.gs_indstriaespacial.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisasterDetailScreen(
    stationId: String,
    waterLevel: Float,
    riskCategory: String,
    alertDescription: String,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhe de Telemetria") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp)) {
            Button(onClick = onNavigateBack) { Text("← Voltar") }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Alvo: $stationId", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Nível Captado: $waterLevel metros", fontSize = 18.sp)
                    Text("Classificação: $riskCategory", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = if(riskCategory == "Crítico") Color.Red else Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Diagnóstico Orbital:", fontWeight = FontWeight.Bold)
            Text(alertDescription, modifier = Modifier.padding(top = 8.dp))
            Spacer(modifier = Modifier.weight(1f))

            if (riskCategory == "Crítico" || riskCategory == "Alerta") {
                Button(
                    onClick = { Toast.makeText(context, "Sinalizador ativado. Equipes de evacuação notificadas via GPS.", Toast.LENGTH_LONG).show() },
                    modifier = Modifier.fillMaxWidth().height(55.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Acionar Sinalizador de Campo", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}