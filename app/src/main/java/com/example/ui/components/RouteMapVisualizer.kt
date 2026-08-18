package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.ElectricCar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ShareLocation
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.OrderStatus
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.ForestGreenPrimary
import com.example.ui.theme.HarvestGold
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.PaleGreenContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun RouteMapVisualizer(
    farmerName: String,
    farmerLocation: String,
    consumerName: String,
    consumerLocation: String,
    sharedTransportName: String?,
    distanceKm: Double = 14.5,
    travelMinutes: Int = 35,
    orderStatus: OrderStatus,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, OutlineBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(PaleGreenContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShareLocation,
                            contentDescription = null,
                            tint = ForestGreenPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Direct Farm Route Plan",
                            style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp),
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = "No APMC Middleman • Direct Corridor",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = TextSecondary
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(100.dp),
                    color = PaleGreenContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Speed,
                            contentDescription = null,
                            tint = ForestGreenPrimary,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$distanceKm km • ~$travelMinutes min",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = ForestGreenDark
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Canvas Map Schematic
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFF1F6EC))
            ) {
                // Route Canvas Lines
                Canvas(modifier = Modifier.matchParentSize()) {
                    val startX = 60.dp.toPx()
                    val startY = size.height * 0.7f
                    val midX = size.width * 0.48f
                    val midY = size.height * 0.35f
                    val endX = size.width - 60.dp.toPx()
                    val endY = size.height * 0.65f

                    // Background Grid lines
                    drawLine(
                        color = Color(0xFFE1EAD8),
                        start = Offset(0f, size.height * 0.5f),
                        end = Offset(size.width, size.height * 0.5f),
                        strokeWidth = 2f
                    )

                    // Polyline Path
                    val pathColor = Color(0xFF386B1D)
                    drawLine(
                        color = pathColor,
                        start = Offset(startX, startY),
                        end = Offset(midX, midY),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = pathColor,
                        start = Offset(midX, midY),
                        end = Offset(endX, endY),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )

                    // Secondary farmer spur link line
                    drawLine(
                        color = Color(0xFFE65100),
                        start = Offset(midX - 30.dp.toPx(), 15.dp.toPx()),
                        end = Offset(midX, midY),
                        strokeWidth = 3f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f),
                        cap = StrokeCap.Round
                    )
                }

                // Origin: Farmer Farm Pin
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 12.dp, bottom = 10.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = CircleShape,
                            color = ForestGreenPrimary,
                            shadowElevation = 2.dp
                        ) {
                            Icon(
                                imageVector = Icons.Default.Agriculture,
                                contentDescription = "Origin Farm",
                                tint = Color.White,
                                modifier = Modifier.padding(5.dp).size(15.dp)
                            )
                        }
                        Text(
                            text = farmerName.take(12),
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                }

                // Intermediate: Shared Pooling Hub Pin
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 8.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = CircleShape,
                            color = HarvestGold,
                            shadowElevation = 2.dp
                        ) {
                            Icon(
                                imageVector = Icons.Default.ElectricCar,
                                contentDescription = "Shared Transport Hub",
                                tint = Color.White,
                                modifier = Modifier.padding(5.dp).size(15.dp)
                            )
                        }
                        Text(
                            text = "Shared Hub",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            fontWeight = FontWeight.Bold,
                            color = HarvestGold
                        )
                    }
                }

                // Destination: Consumer Doorstep Pin
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 12.dp, bottom = 10.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = CircleShape,
                            color = InfoBlue,
                            shadowElevation = 2.dp
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Consumer Destination",
                                tint = Color.White,
                                modifier = Modifier.padding(5.dp).size(15.dp)
                            )
                        }
                        Text(
                            text = "Doorstep",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Route Breakdown List
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                RouteStepRow(
                    icon = Icons.Default.Agriculture,
                    iconTint = ForestGreenPrimary,
                    title = "Pickup: $farmerName",
                    subtitle = farmerLocation,
                    isDone = orderStatus.stepIndex >= 2
                )

                if (sharedTransportName != null) {
                    RouteStepRow(
                        icon = Icons.Default.LocalShipping,
                        iconTint = HarvestGold,
                        title = "Shared EV Carrier: $sharedTransportName",
                        subtitle = "Pooled with neighboring farmers • Zero middleman fee",
                        isDone = orderStatus.stepIndex >= 3
                    )
                }

                RouteStepRow(
                    icon = Icons.Default.Place,
                    iconTint = InfoBlue,
                    title = "Direct Drop: $consumerName",
                    subtitle = consumerLocation,
                    isDone = orderStatus.stepIndex >= 5
                )
            }
        }
    }
}

@Composable
private fun RouteStepRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    isDone: Boolean
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(if (isDone) PaleGreenContainer else Color(0xFFECEFE6)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isDone) iconTint else TextSecondary,
                modifier = Modifier.size(14.dp)
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                fontWeight = if (isDone) FontWeight.Bold else FontWeight.Normal,
                color = if (isDone) TextPrimary else TextSecondary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = TextSecondary
            )
        }
    }
}
