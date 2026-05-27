package luamrfernandes.com.github.agrosat.model

data class Property(
    val id: String,
    val name: String,
    val location: String,
    val area: Double,
    val culture: String,
    val status: PropertyStatus,
    val satelliteData: SatelliteData,
    val lastUpdate: String
)

enum class PropertyStatus {
    NORMAL, WARNING, CRITICAL
}
