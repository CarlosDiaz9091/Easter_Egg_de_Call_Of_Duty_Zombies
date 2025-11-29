package diaz.carlos.zombies.dereisendrache

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import diaz.carlos.zombies.dereisendrache.data.pasosFuego

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArcoFuegoScreenPreview() {
    val fakeNavController = rememberNavController()
    ArcoFuegoScreen(navController = fakeNavController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArcoFuegoScreen(navController: NavController) {

    val fondo = Brush.verticalGradient(
        colors = listOf(Color(0xFF1B0000), Color(0xFF8B0000), Color(0xFFFF4500))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🔥 Arco de Fuego", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF8B0000)
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(fondo)
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(pasosFuego) { paso ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF8B0000))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = paso.titular,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFFFFA500)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = paso.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White
                            )

                            paso.imagenRes.forEach { res ->
                                Spacer(modifier = Modifier.height(8.dp))
                                Image(
                                    painter = painterResource(id = res),
                                    contentDescription = paso.titular,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clip(RoundedCornerShape(8.dp)),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}