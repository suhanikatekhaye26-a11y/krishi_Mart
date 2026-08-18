package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.AppBottomNav
import com.example.ui.screens.AddCropScreen
import com.example.ui.screens.CheckoutAndPaymentScreen
import com.example.ui.screens.ConsumerMarketplaceScreen
import com.example.ui.screens.CropDetailScreen
import com.example.ui.screens.FarmerDashboardScreen
import com.example.ui.screens.OrderTrackingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SharedTransportScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.FarmViewModel
import com.example.ui.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                KisanDirectApp()
            }
        }
    }
}

@Composable
fun KisanDirectApp(
    viewModel: FarmViewModel = viewModel()
) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val currentRole by viewModel.currentRole.collectAsStateWithLifecycle()

    val showBottomBar = currentScreen in listOf(
        Screen.MARKETPLACE,
        Screen.FARMER_DASHBOARD,
        Screen.ORDER_TRACKING,
        Screen.SHARED_TRANSPORT,
        Screen.PROFILE
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AppBottomNav(
                    currentRole = currentRole,
                    currentScreen = currentScreen,
                    onNavigate = { viewModel.navigateTo(it) }
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        AnimatedContent(
            targetState = currentScreen,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "screen_transition",
            modifier = Modifier.padding(innerPadding)
        ) { targetScreen ->
            when (targetScreen) {
                Screen.MARKETPLACE -> ConsumerMarketplaceScreen(viewModel = viewModel)
                Screen.CROP_DETAIL -> CropDetailScreen(viewModel = viewModel)
                Screen.CHECKOUT -> CheckoutAndPaymentScreen(viewModel = viewModel)
                Screen.ORDER_TRACKING -> OrderTrackingScreen(viewModel = viewModel)
                Screen.FARMER_DASHBOARD -> FarmerDashboardScreen(viewModel = viewModel)
                Screen.ADD_CROP -> AddCropScreen(viewModel = viewModel)
                Screen.AI_PRICE_ADVISOR -> AddCropScreen(viewModel = viewModel)
                Screen.AI_QUALITY_CHECK -> AddCropScreen(viewModel = viewModel)
                Screen.SHARED_TRANSPORT -> SharedTransportScreen(viewModel = viewModel)
                Screen.PROFILE -> ProfileScreen(viewModel = viewModel)
            }
        }
    }
}
