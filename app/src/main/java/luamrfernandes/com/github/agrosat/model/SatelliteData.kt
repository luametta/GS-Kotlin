package luamrfernandes.com.github.agrosat.model

data class SatelliteData(
    val ndvi: Double,
    val soilHumidity: Int,
    val temperature: Double,
    val cloudCover: Int,
    val lastSatellitePass: String,
    val source: String
)
