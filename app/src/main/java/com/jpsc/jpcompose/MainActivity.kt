package com.jpsc.jpcompose
import com.jpsc.jpcompose.ui.theme.JPComposeTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
// La clase principal de la actividad, punto de entrada de la app
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
// Establece el contenido de la UI usando Jetpack Compose
        setContent {
            JPComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
// Llama a la función principal que contiene la lógica de navegación
                    MyApp()
                }
            }
        }
    }
}
// Contenedor principal de la aplicación con el sistema de navegación
@Composable
fun MyApp() {
// rememberNavController() crea y recuerda una instancia de NavController
    val navController = rememberNavController()
// NavHost es el componente que gestiona la navegación entre pantallas
    NavHost(
        navController = navController,
        startDestination = "first_screen" // Define la pantalla de inicio
    ) {
// Define la primera pantalla como un destino del NavHost
        composable("first_screen") {
            FirstScreen(navController = navController)
        }
// Define la segunda pantalla como otro destino
        composable("second_screen") {
            SecondScreen(navController = navController)
        }
    }
}
// La UI de la primera pantalla
@Composable
fun FirstScreen(navController: NavController) {
// Column organiza los elementos verticalmente
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "¡Hola desde la primera pantalla!",
            modifier = Modifier.padding(bottom = 16.dp)
        )
// El botón para navegar a la segunda pantalla
        Button(onClick = { navController.navigate("second_screen") }) {
            Text(text = "Ir a la segunda pantalla")
        }
    }
}
// La UI de la segunda pantalla
@Composable
fun SecondScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "¡Hola desde la segunda pantalla!",
            modifier = Modifier.padding(bottom = 16.dp)
        )
// El botón para volver a la pantalla anterior
        Button(onClick = { navController.popBackStack() }) {
            Text(text = "Volver a la primera pantalla")
        }
    }
}