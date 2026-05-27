package luamrfernandes.com.github.agrosat.model

data class Alert(
    val id: String,
    val propertyId: String,
    val propertyName: String,
    val type: AlertType,
    val severity: AlertSeverity,
    val title: String,
    val description: String,
    val timestamp: String,
    val isRead: Boolean = false
)

enum class AlertType {
    DROUGHT, FLOOD, PEST, FROST, IDEAL_CONDITIONS, LOW_NDVI
}

enum class AlertSeverity {
    LOW, MEDIUM, HIGH
}
