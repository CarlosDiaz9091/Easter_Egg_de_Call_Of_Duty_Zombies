package diaz.carlos.zombies.dereisendrache.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import diaz.carlos.zombies.dereisendrache.data.pasosEasterEgg

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EasterEggScreen(navController: NavController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Easter Egg Principal", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0D141A)
                )
            )
        },
        containerColor = Color(0xFF0A0F14) // FONDO oscuro real
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            items(pasosEasterEgg.size) { index ->
                val paso = pasosEasterEgg[index]

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF16222A)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {

                    Column(modifier = Modifier.padding(16.dp)) {

                        // TITULO
                        Text(
                            text = paso.titular,
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color(0xFFFFD700),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // DESCRIPCIÓN
                        Text(
                            text = paso.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFE0E0E0),
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        // IMÁGENES
                        paso.imagenRes.forEach { img ->
                            Image(
                                painter = painterResource(id = img),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 12.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                        }
                    }
                }
            }
        }
    }
}
