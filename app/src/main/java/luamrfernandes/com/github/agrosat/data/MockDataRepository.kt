package luamrfernandes.com.github.agrosat.data

import luamrfernandes.com.github.agrosat.model.Alert
import luamrfernandes.com.github.agrosat.model.AlertSeverity
import luamrfernandes.com.github.agrosat.model.AlertType
import luamrfernandes.com.github.agrosat.model.Property
import luamrfernandes.com.github.agrosat.model.PropertyStatus
import luamrfernandes.com.github.agrosat.model.SatelliteData

object MockDataRepository {

    val properties = listOf(
        Property(
            id = "1",
            name = "Fazenda Boa Vista",
            location = "Ribeirão Preto, SP",
            area = 450.0,
            culture = "Soja",
            status = PropertyStatus.NORMAL,
            satelliteData = SatelliteData(
                ndvi = 0.72,
                soilHumidity = 68,
                temperature = 24.5,
                cloudCover = 15,
                lastSatellitePass = "27/05/2026 08:30",
                source = "Sentinel-2"
            ),
            lastUpdate = "27/05/2026"
        ),
        Property(
            id = "2",
            name = "Fazenda São João",
            location = "Uberlândia, MG",
            area = 820.0,
            culture = "Milho",
            status = PropertyStatus.WARNING,
            satelliteData = SatelliteData(
                ndvi = 0.38,
                soilHumidity = 28,
                temperature = 31.2,
                cloudCover = 5,
                lastSatellitePass = "27/05/2026 09:15",
                source = "Landsat-9"
            ),
            lastUpdate = "27/05/2026"
        ),
        Property(
            id = "3",
            name = "Sítio Esperança",
            location = "Campinas, SP",
            area = 120.0,
            culture = "Café",
            status = PropertyStatus.NORMAL,
            satelliteData = SatelliteData(
                ndvi = 0.65,
                soilHumidity = 72,
                temperature = 22.8,
                cloudCover = 30,
                lastSatellitePass = "26/05/2026 10:45",
                source = "Sentinel-2"
            ),
            lastUpdate = "26/05/2026"
        ),
        Property(
            id = "4",
            name = "Fazenda Santa Clara",
            location = "Goiânia, GO",
            area = 1200.0,
            culture = "Soja",
            status = PropertyStatus.CRITICAL,
            satelliteData = SatelliteData(
                ndvi = 0.18,
                soilHumidity = 15,
                temperature = 36.7,
                cloudCover = 0,
                lastSatellitePass = "27/05/2026 07:00",
                source = "Landsat-9"
            ),
            lastUpdate = "27/05/2026"
        ),
        Property(
            id = "5",
            name = "Fazenda Horizonte",
            location = "Uberaba, MG",
            area = 670.0,
            culture = "Cana-de-açúcar",
            status = PropertyStatus.NORMAL,
            satelliteData = SatelliteData(
                ndvi = 0.81,
                soilHumidity = 74,
                temperature = 26.3,
                cloudCover = 20,
                lastSatellitePass = "27/05/2026 08:00",
                source = "Sentinel-2"
            ),
            lastUpdate = "27/05/2026"
        )
    )

    val alerts = listOf(
        Alert(
            id = "1",
            propertyId = "4",
            propertyName = "Fazenda Santa Clara",
            type = AlertType.DROUGHT,
            severity = AlertSeverity.HIGH,
            title = "Risco Crítico de Seca",
            description = "Imagens do Landsat-9 detectaram umidade do solo de apenas 15% e NDVI de 0.18. Irrigação urgente necessária.",
            timestamp = "27/05/2026 07:30"
        ),
        Alert(
            id = "2",
            propertyId = "2",
            propertyName = "Fazenda São João",
            type = AlertType.LOW_NDVI,
            severity = AlertSeverity.MEDIUM,
            title = "NDVI Abaixo do Esperado",
            description = "O índice de vegetação detectado pelo Sentinel-2 está em 0.38, abaixo do ideal para a cultura de milho nesta fase.",
            timestamp = "27/05/2026 09:20"
        ),
        Alert(
            id = "3",
            propertyId = "1",
            propertyName = "Fazenda Boa Vista",
            type = AlertType.IDEAL_CONDITIONS,
            severity = AlertSeverity.LOW,
            title = "Condições Ideais Detectadas",
            description = "Dados do Sentinel-2 confirmam NDVI saudável (0.72) e umidade adequada para a soja. Momento ideal para fertilização.",
            timestamp = "27/05/2026 08:35",
            isRead = true
        ),
        Alert(
            id = "4",
            propertyId = "4",
            propertyName = "Fazenda Santa Clara",
            type = AlertType.FROST,
            severity = AlertSeverity.HIGH,
            title = "Temperatura Elevada Anormal",
            description = "Temperatura de 36.7°C detectada por satélite. Risco de danos à cultura. Considere irrigação noturna.",
            timestamp = "27/05/2026 11:00"
        ),
        Alert(
            id = "5",
            propertyId = "3",
            propertyName = "Sítio Esperança",
            type = AlertType.PEST,
            severity = AlertSeverity.MEDIUM,
            title = "Possível Anomalia na Vegetação",
            description = "Variação irregular no NDVI detectada em setor nordeste da propriedade. Recomenda-se inspeção presencial.",
            timestamp = "26/05/2026 11:00"
        )
    )

    fun getPropertyById(id: String): Property? = properties.find { it.id == id }

    fun getAverageNdvi(): Double = properties.map { it.satelliteData.ndvi }.average()

    fun getActiveAlertsCount(): Int = alerts.count { it.severity == AlertSeverity.HIGH || it.severity == AlertSeverity.MEDIUM }
}
