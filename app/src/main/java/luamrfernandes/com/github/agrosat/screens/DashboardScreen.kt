package luamrfernandes.com.github.agrosat.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Satellite
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {
    val properties = MockDataRepository.properties
    val avgNdvi = MockDataRepository.getAverageNdvi()
    val activeAlerts = MockDataRepository.getActiveAlertsCount()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Satellite,
                            contentDescription = null,
                            tint = Color(0xFF76FF03),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "AgroSat",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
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
            // Satellite status card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0D1B2A)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Satellite,
                            contentDescription = null,
                            tint = Color(0xFF76FF03),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "STATUS DOS SATÉLITES",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF76FF03),
                            letterSpacing = 1.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Sentinel-2",
                                fontSize = 14.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "● Online",
                                fontSize = 12.sp,
                                color = Color(0xFF4CAF50)
                            )
                        }
                        Column {
                            Text(
                                text = "Landsat-9",
                                fontSize = 14.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "● Online",
                                fontSize = 12.sp,
                                color = Color(0xFF4CAF50)
                            )
                        }
                        Column {
                            Text(
                                text = "Última Atualização",
                                fontSize = 12.sp,
                                color = Color(0xFFB0BEC5)
                            )
                            Text(
                                text = "27/05/2026",
                                fontSize = 14.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Stats row
            Text(
                text = "VISÃO GERAL",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF757575),
                letterSpacing = 1.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.Agriculture,
                    value = "${properties.size}",
                    label = "Propriedades",
                    color = Color(0xFF1565C0)
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.Warning,
                    value = "$activeAlerts",
                    label = "Alertas Ativos",
                    color = Color(0xFFE65100)
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.Satellite,
                    value = String.format("%.2f", avgNdvi),
                    label = "NDVI Médio",
                    color = Color(0xFF2E7D32)
                )
            }

            // NDVI Overview
            Text(
                text = "ÍNDICE DE VEGETAÇÃO (NDVI)",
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
                    properties.forEach { property ->
                        NdviRow(
                            name = property.name,
                            ndvi = property.satelliteData.ndvi,
                            culture = property.culture
                        )
                        if (property != properties.last()) {
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }

            // Navigation buttons
            Text(
                text = "NAVEGAÇÃO",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF757575),
                letterSpacing = 1.sp
            )

            Button(
                onClick = { navController.navigate("properties") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Agriculture,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Ver Propriedades",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = { navController.navigate("alerts") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Notifications,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Ver Alertas ($activeAlerts ativos)",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    value: String,
    label: String,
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
                fontSize = 22.sp,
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

@Composable
private fun NdviRow(name: String, ndvi: Double, culture: String) {
    val ndviColor = when {
        ndvi >= 0.6 -> Color(0xFF2E7D32)
        ndvi >= 0.3 -> Color(0xFFE65100)
        else -> Color(0xFFC62828)
    }
    val ndviLabel = when {
        ndvi >= 0.6 -> "Saudável"
        ndvi >= 0.3 -> "Moderado"
        else -> "Crítico"
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = name,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1C1C1C)
            )
            Text(
                text = culture,
                fontSize = 11.sp,
                color = Color(0xFF757575)
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = String.format("%.2f", ndvi),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = ndviColor
            )
            Text(
                text = ndviLabel,
                fontSize = 10.sp,
                color = ndviColor,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
