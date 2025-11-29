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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import diaz.carlos.zombies.dereisendrache.data.pasosOscuridad


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArcoOscuridadScreenPreview() {
    val fakeNavController = rememberNavController()
    ArcoOscuridadScreen(navController = fakeNavController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArcoOscuridadScreen(navController: NavController) {

    // Gradiente de fondo de toda la pantalla
    val fondo = Brush.verticalGradient(
        colors = listOf(Color(0xFF0A0010), Color(0xFF240046), Color(0xFF5A189A))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("💀 Arco de Oscuridad", color = Color.White) },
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
                    containerColor = Color(0xFF240046)
                )
            )
        }
    ) { paddingValues ->

        // Box con fondo gradiente que contiene la LazyColumn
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
                items(pasosOscuridad) { paso ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF3C096C))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = paso.titular,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFFFFC0CB)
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

                // Espacio extra al final
                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}