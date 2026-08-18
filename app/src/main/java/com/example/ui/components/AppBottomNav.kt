package com.example.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.ElectricCar
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.UserRole
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.ForestGreenPrimary
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.PaleGreenContainer
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.Screen

@Composable
fun AppBottomNav(
    currentRole: UserRole,
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.White,
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            HorizontalDivider(
                color = OutlineBorder.copy(alpha = 0.5f),
                thickness = 1.dp
            )

            NavigationBar(
                containerColor = Color.White,
                contentColor = TextSecondary,
                tonalElevation = 0.dp,
                modifier = Modifier.height(68.dp)
            ) {
                val navItemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ForestGreenDark,
                    selectedTextColor = ForestGreenDark,
                    indicatorColor = PaleGreenContainer,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary
                )

                if (currentRole == UserRole.FARMER) {
                    NavigationBarItem(
                        selected = currentScreen == Screen.FARMER_DASHBOARD,
                        onClick = { onNavigate(Screen.FARMER_DASHBOARD) },
                        icon = { Icon(Icons.Default.Agriculture, contentDescription = "Dashboard") },
                        label = {
                            Text(
                                "Dashboard",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.FARMER_DASHBOARD) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_farmer_dashboard")
                    )

                    NavigationBarItem(
                        selected = currentScreen == Screen.ADD_CROP,
                        onClick = { onNavigate(Screen.ADD_CROP) },
                        icon = { Icon(Icons.Default.Storefront, contentDescription = "Sell Crop") },
                        label = {
                            Text(
                                "Sell Crop",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.ADD_CROP) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_farmer_add_crop")
                    )

                    NavigationBarItem(
                        selected = currentScreen == Screen.SHARED_TRANSPORT,
                        onClick = { onNavigate(Screen.SHARED_TRANSPORT) },
                        icon = { Icon(Icons.Default.ElectricCar, contentDescription = "Transit") },
                        label = {
                            Text(
                                "Transit",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.SHARED_TRANSPORT) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_farmer_transit")
                    )

                    NavigationBarItem(
                        selected = currentScreen == Screen.PROFILE,
                        onClick = { onNavigate(Screen.PROFILE) },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = {
                            Text(
                                "Profile",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.PROFILE) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_farmer_profile")
                    )
                } else {
                    NavigationBarItem(
                        selected = currentScreen == Screen.MARKETPLACE,
                        onClick = { onNavigate(Screen.MARKETPLACE) },
                        icon = { Icon(Icons.Default.ShoppingBag, contentDescription = "Marketplace") },
                        label = {
                            Text(
                                "Market",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.MARKETPLACE) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_consumer_market")
                    )

                    NavigationBarItem(
                        selected = currentScreen == Screen.ORDER_TRACKING,
                        onClick = { onNavigate(Screen.ORDER_TRACKING) },
                        icon = { Icon(Icons.Default.LocalShipping, contentDescription = "Tracking") },
                        label = {
                            Text(
                                "Tracking",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.ORDER_TRACKING) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_consumer_tracking")
                    )

                    NavigationBarItem(
                        selected = currentScreen == Screen.SHARED_TRANSPORT,
                        onClick = { onNavigate(Screen.SHARED_TRANSPORT) },
                        icon = { Icon(Icons.Default.ElectricCar, contentDescription = "Pooled Route") },
                        label = {
                            Text(
                                "Pooled Route",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.SHARED_TRANSPORT) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_consumer_transit")
                    )

                    NavigationBarItem(
                        selected = currentScreen == Screen.PROFILE,
                        onClick = { onNavigate(Screen.PROFILE) },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = {
                            Text(
                                "Profile",
                                fontSize = 10.sp,
                                fontWeight = if (currentScreen == Screen.PROFILE) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = navItemColors,
                        modifier = Modifier.testTag("nav_consumer_profile")
                    )
                }
            }
        }
    }
}

