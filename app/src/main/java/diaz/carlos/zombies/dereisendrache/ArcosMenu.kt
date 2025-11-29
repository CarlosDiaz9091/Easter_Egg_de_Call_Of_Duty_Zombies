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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import diaz.carlos.zombies.R

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArcosMenuPreview() {
    val fakeNav = rememberNavController()
    ArcosMenu(navController = fakeNav)
}

@Composable
fun ArcosMenu(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize() // ocupa toda la pantalla
    ) {
        // 🖼 Fondo con imagen
        Image(
            painter = painterResource(id = R.drawable.patnallabg), // tu imagen de fondo
            contentDescription = "Fondo Arcos",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // 🔲 Sombra ligera para contraste
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Color(0x80090909))
        )

        // Contenido centrado
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp), // padding solo interno
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // ✨ Título
            Text(
                text = "ARCO MEJORADO",
                color = Color(0xFFFFD700),
                fontWeight = FontWeight.ExtraBold,
                fontSize = 34.sp,
                letterSpacing = 2.sp,
                style = MaterialTheme.typography.headlineLarge.copy(
                    shadow = Shadow(
                        color = Color.Black,
                        blurRadius = 25f
                    )
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            // 🔥 Arco de Fuego
            ArcCard(
                text = "🔥 Arco de Fuego",
                imageRes = R.drawable.bg_arco_fuego,
                gradient = listOf(Color(0xFFFF512F), Color(0xFFF09819))
            ) { navController.navigate("eisendrache/arcos/fuego") }

            // ⚡ Arco de Rayo
            ArcCard(
                text = "⚡ Arco de Rayo",
                imageRes = R.drawable.bg_arco_rayo,
                gradient = listOf(Color(0xFF0072FF), Color(0xFF00C6FF))
            ) { navController.navigate("eisendrache/arcos/rayo") }

            // 💀 Arco de Oscuridad
            ArcCard(
                text = "💀 Arco de Oscuridad",
                imageRes = R.drawable.bg_arco_oscuro,
                gradient = listOf(Color(0xFF6A0572), Color(0xFF240046))
            ) { navController.navigate("eisendrache/arcos/oscuridad") }

            // 🐺 Arco del Lobo
            ArcCard(
                text = "🐺 Arco del Lobo",
                imageRes = R.drawable.bg_arco_lobo,
                gradient = listOf(Color(0xFF5C5C5C), Color(0xFF2E3A59))
            ) { navController.navigate("eisendrache/arcos/lobo") }
        }
    }
}


@Composable
fun ArcCard(
    text: String,
    imageRes: Int,
    gradient: List<Color>,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(22.dp))
            .shadow(10.dp, RoundedCornerShape(22.dp))
            .clickable { onClick() }
            .padding(bottom = 12.dp)
    ) {
        // Fondo del botón con imagen
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = text,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradiente translúcido con color personalizado
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        colors = gradient.map { it.copy(alpha = 0.55f) }
                    )
                )
        )

        // Texto centrado
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                style = MaterialTheme.typography.bodyLarge.copy(
                    shadow = Shadow(
                        color = Color.Black,
                        blurRadius = 8f
                    )
                )
            )
        }
    }
}
