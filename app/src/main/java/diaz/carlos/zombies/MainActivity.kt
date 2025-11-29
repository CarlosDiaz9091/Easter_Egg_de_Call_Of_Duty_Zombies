package diaz.carlos.zombies

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import diaz.carlos.zombies.dereisendrache.ArcoFuegoScreen
import diaz.carlos.zombies.dereisendrache.ArcoLoboScreen
import diaz.carlos.zombies.dereisendrache.ArcoOscuridadScreen
import diaz.carlos.zombies.dereisendrache.ArcoRayoScreen
import diaz.carlos.zombies.dereisendrache.ArcosMenu
import diaz.carlos.zombies.dereisendrache.DerEisendracheMenu
import diaz.carlos.zombies.dereisendrache.EscudoScreen
import diaz.carlos.zombies.dereisendrache.RagnarokScreen
import diaz.carlos.zombies.dereisendrache.screens.EasterEggScreen
import diaz.carlos.zombies.shadowofevil.ProximamenteScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZombiesApp()

        }
    }
}
@Composable
fun ZombiesApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "menu") {
        composable("menu") { MenuScreen(navController) }

        // Subpantallas por mapa
        composable("shadow") { ProximamenteScreen(navController) }

        // Pantalla principal de Der Eisendrache
        composable("eisendrache") { DerEisendracheMenu(navController) }

        // Subpantallas dentro de Der Eisendrache
        composable("eisendrache/arcos") { ArcosMenu(navController) }
        composable("eisendrache/arcos/rayo") { ArcoRayoScreen(navController) }
        composable("eisendrache/arcos/fuego") { ArcoFuegoScreen(navController) }
        composable("eisendrache/arcos/oscuridad") { ArcoOscuridadScreen(navController) }
        composable("eisendrache/arcos/lobo") { ArcoLoboScreen(navController) }
        composable("eisendrache/escudo") { EscudoScreen(navController)}
        composable("eisendrache/ragnarok") { RagnarokScreen(navController) }
        composable("eisendrache/principal") { EasterEggScreen(navController) }
    }
}