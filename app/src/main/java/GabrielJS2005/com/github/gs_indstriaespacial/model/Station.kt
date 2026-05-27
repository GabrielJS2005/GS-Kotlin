package GabrielJS2005.com.github.gs_indstriaespacial.model

data class Station(
    val id: String,
    val name: String,
    val waterLevel: Float,
    val riskCategory: String,
    val alertDescription: String
)

val mockStations = listOf(
    Station("J3-SP-01", "Jason-3 (Litoral SP)", 1.2f, "Normal", "Taxa de variação em 3 milímetros por ano. Dentro do padrão."),
    Station("S6-RJ-02", "Sentinel-6 (Guanabara)", 2.8f, "Alerta", "Anomalia de altura dinâmica detectada. Monitoramento contínuo sugerido."),
    Station("J3-PE-03", "Jason-3 (Recife)", 4.5f, "Crítico", "Risco altíssimo. Elevação extrema com provável inundação portuária nas próximas 2h."),
    Station("S6-SC-04", "Sentinel-6 (Itajaí)", 1.0f, "Normal", "Nível do mar regular. Nenhuma intercorrência climática apontada.")
)