package luamrfernandes.com.github.agrosat.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Satellite
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import luamrfernandes.com.github.agrosat.data.MockDataRepository
import luamrfernandes.com.github.agrosat.model.PropertyStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyDetailScreen(navController: NavController, propertyId: String) {
    val property = MockDataRepository.getPropertyById(propertyId)

    if (property == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Propriedade não encontrada.")
        }
        return
    }

    val statusColor = when (property.status) {
        PropertyStatus.NORMAL -> Color(0xFF2E7D32)
        PropertyStatus.WARNING -> Color(0xFFE65100)
        PropertyStatus.CRITICAL -> Color(0xFFC62828)
    }
    val statusLabel = when (property.status) {
        PropertyStatus.NORMAL -> "Normal"
        PropertyStatus.WARNING -> "Alerta"
        PropertyStatus.CRITICAL -> "Crítico"
    }

    val ndvi = property.satelliteData.ndvi
    val ndviColor = when {
        ndvi >= 0.6 -> Color(0xFF2E7D32)
        ndvi >= 0.3 -> Color(0xFFE65100)
        else -> Color(0xFFC62828)
    }
    val ndviLabel = when {
        ndvi >= 0.6 -> "Vegetação Saudável"
        ndvi >= 0.3 -> "Vegetação Moderada"
        else -> "Vegetação Crítica"
    }

    val recommendations = when {
        ndvi < 0.3 && property.satelliteData.soilHumidity < 30 ->
            listOf(
                "⚠️ Irrigação urgente necessária",
                "🔍 Verificar sistema de irrigação",
                "📊 Coleta de amostras de solo recomendada",
                "🌡️ Monitorar temperatura nas próximas 48h"
            )
        ndvi < 0.5 ->
            listOf(
                "💧 Aumentar frequência de irrigação",
                "🌱 Avaliar estado nutricional da cultura",
                "📅 Próxima passagem do satélite em 5 dias"
            )
        else ->
            listOf(
                "✅ Cultura em ótimas condições",
                "📅 Manter cronograma de monitoramento",
                "💡 Momento ideal para fertilização nitrogenada"
            )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = property.name,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1B5E20)
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF1F8E9))
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0D1B2A)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = property.name,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = property.location,
                                fontSize = 13.sp,
                                color = Color(0xFFB0BEC5)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(
                                    color = statusColor.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = statusLabel,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = statusColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                        Column {
                            Text(
                                text = "CULTURA",
                                fontSize = 10.sp,
                                color = Color(0xFF76FF03),
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = property.culture,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Column {
                            Text(
                                text = "ÁREA",
                                fontSize = 10.sp,
                                color = Color(0xFF76FF03),
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "${property.area.toInt()} ha",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Column {
                            Text(
                                text = "SATÉLITE",
                                fontSize = 10.sp,
                                color = Color(0xFF76FF03),
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = property.satelliteData.source,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // Satellite data title
            Text(
                text = "DADOS SATELITAIS",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF757575),
                letterSpacing = 1.sp
            )

            // NDVI main card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = ndviColor.copy(alpha = 0.08f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = null,
                        tint = ndviColor,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "NDVI — Índice de Vegetação",
                            fontSize = 12.sp,
                            color = Color(0xFF757575),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = ndviLabel,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = ndviColor
                        )
                    }
                    Text(
                        text = String.format("%.2f", ndvi),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = ndviColor
                    )
                }
            }

            // Secondary metrics row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.WaterDrop,
                    label = "Umidade Solo",
                    value = "${property.satelliteData.soilHumidity}%",
                    color = Color(0xFF1565C0)
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.Thermostat,
                    label = "Temperatura",
                    value = "${property.satelliteData.temperature}°C",
                    color = Color(0xFFE65100)
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.Cloud,
                    label = "Nebulosidade",
                    value = "${property.satelliteData.cloudCover}%",
                    color = Color(0xFF546E7A)
                )
            }

            // Last pass info
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Satellite,
                        contentDescription = null,
                        tint = Color(0xFF1565C0),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Última passagem do satélite",
                            fontSize = 12.sp,
                            color = Color(0xFF757575)
                        )
                        Text(
                            text = property.satelliteData.lastSatellitePass,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1C1C)
                        )
                        Text(
                            text = "Fonte: ${property.satelliteData.source} (ESA / NASA)",
                            fontSize = 11.sp,
                            color = Color(0xFF757575)
                        )
                    }
                }
            }

            // Recommendations
            Text(
                text = "RECOMENDAÇÕES",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF757575),
                letterSpacing = 1.sp
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    recommendations.forEach { recommendation ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            val recIcon = if (recommendation.startsWith("✅") || recommendation.startsWith("💡") || recommendation.startsWith("📅"))
                                Icons.Filled.CheckCircle
                            else
                                Icons.Filled.Warning
                            val recColor = if (recommendation.startsWith("✅") || recommendation.startsWith("💡") || recommendation.startsWith("📅"))
                                Color(0xFF2E7D32)
                            else
                                Color(0xFFE65100)

                            Icon(
                                imageVector = recIcon,
                                contentDescription = null,
                                tint = recColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = recommendation.drop(2),
                                fontSize = 13.sp,
                                color = Color(0xFF1C1C1C),
                                lineHeight = 20.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun MetricCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    color: Color
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = Color(0xFF757575),
                fontWeight = FontWeight.Medium
            )
        }
    }
}
