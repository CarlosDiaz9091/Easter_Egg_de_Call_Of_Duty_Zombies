package diaz.carlos.zombies.shadowofevil

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProximamenteScreen(navController: NavHostController) {

    Scaffold(
        containerColor = Color(0xFF0A0F14)
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🚧  PRÓXIMAMENTE  🚧",
                color = Color(0xFFFFD700),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
