package diaz.carlos.zombies.dereisendrache

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import diaz.carlos.zombies.R

@Composable
fun DerEisendracheMenu(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF000000), // negro
                        Color(0xFF1A1A1A), // gris oscuro
                        Color(0xFF0D0D0D)  // casi negro
                    )
                )
            )
            .padding(16.dp)
    ) {
        // Fondo decorativo opcional (imagen del mapa o castillo)
        Image(
            painter = painterResource(id = R.drawable.eisendrache_bg),
            contentDescription = "Fondo Der Eisendrache",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.25f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "❄ Der Eisendrache",
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 28.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )
            MapaButton(
                text = " Principal ",
                imageRes = R.drawable.pincipal_bg,
                gradient = listOf(Color(0xFF3A6073), Color(0xFF16222A))
            ) {
                navController.navigate("eisendrache/principal")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 🧩 Arcos Mejorados
            MapaButton(
                text = "🏹 Arcos Mejorados",
                imageRes = R.drawable.arcos_bg,
                gradient = listOf(Color(0xFF240046), Color(0xFF6A0572))
            ) {
                navController.navigate("eisendrache/arcos")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ⚡ Ragnarok DG-4
            MapaButton(
                text = "⚡ Ragnarok DG-4",
                imageRes = R.drawable.ragnarok_bg,
                gradient = listOf(Color(0xFF283E51), Color(0xFF485563))
            ) {
                navController.navigate("eisendrache/ragnarok")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 🛡 Escudo
            MapaButton(
                text = "🛡 Escudo ",
                imageRes = R.drawable.escudo_bg,
                gradient = listOf(Color(0xFF3A6073), Color(0xFF16222A))
            ) {
                navController.navigate("eisendrache/escudo")
            }
        }
    }
}

@Composable
fun MapaButton(
    text: String,
    imageRes: Int,
    gradient: List<Color>,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        // Fondo con imagen
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = text,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        // Superposición de color translúcida
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        gradient.map { it.copy(alpha = 0.7f) }
                    )
                )
        )

        // Texto centrado
        Text(
            text = text,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DerEisendracheMenuPreview() {
    val nav = rememberNavController()
    DerEisendracheMenu(navController = nav)
}
