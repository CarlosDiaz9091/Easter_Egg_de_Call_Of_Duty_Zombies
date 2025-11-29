package diaz.carlos.zombies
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

@Composable
fun MenuScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF000000), // negro puro arriba
                        Color(0xFF1A1A1A), // gris oscuro medio
                        Color(0xFF0D0D0D)  // casi negro abajo
                    )
                )
            )
    ) {
        // Imagen del personaje superpuesta (derecha)
        Image(
            painter = painterResource(id = R.drawable.snapshot_4), // Usa tu imagen nueva
            contentDescription = "Fondo personaje",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alignment = Alignment.CenterEnd
        )

        // Capa de sombra ligera para contraste
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.8f),
                            Color.Transparent
                        )
                    )
                )
        )

        // 🔹 Logo fijo en la parte superior
        Image(
            painter = painterResource(id = R.drawable.logo_zombies),
            contentDescription = "Logo Black Ops III Zombies",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth(0.9f)
                .padding(top = 40.dp),
            contentScale = ContentScale.Fit
        )

        // 🔹 Contenido del menú (botones)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Botón 1 - Shadow of Evil
            MapaButton(
                text = "🕯 Shadow of Evil",
                imageRes = R.drawable.shadow_bg,
                gradient = listOf(Color(0xFF8E0E00), Color(0xFF1F1C18))
            ) {
                navController.navigate("shadow")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botón 2 - Der Eisendrache
            MapaButton(
                text = "❄ Der Eisendrache",
                imageRes = R.drawable.eisendrache_bg,
                gradient = listOf(Color(0xFF283E51), Color(0xFF485563))
            ) {
                navController.navigate("eisendrache")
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
            .clickable { onClick() }
    ) {
        // Imagen de fondo
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = text,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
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
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMenuScreen() {
    val nav = rememberNavController()
    MenuScreen(navController = nav)
}
