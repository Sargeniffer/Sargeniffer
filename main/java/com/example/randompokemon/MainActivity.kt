package com.example.randompokemon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme // Import this to detect the system theme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.randompokemon.ui.theme.RandomPokemonTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 1. Call your custom theme.
            //    It will automatically use the phone's light/dark setting.
            RandomPokemonTheme(darkTheme = isSystemInDarkTheme()) {

                // 2. Add a Surface for better background color handling.
                Surface(modifier = Modifier.fillMaxSize()) {

                    // 3. Call the main composable that holds your app's UI.
                    RandomPokemonApp()
                }
            }
        }
    }
}

@Composable
fun RandomPokemonApp() {
    val pokemons = listOf(
        "Pikachu" to R.drawable.pikachu,
        "Charmander" to R.drawable.charmander,
        "Bulbasaur" to R.drawable.bulbasaur,
        "Squirtle" to R.drawable.squirtle,
        "Eevee" to R.drawable.eevee,
        "Snorlax" to R.drawable.snorlax
    )

    var currentPokemon by remember { mutableStateOf<Pair<String, Int>?>(null) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = currentPokemon?.let { "You got: ${it.first}!" }
                ?: "Tap the button to get a Pokémon!",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        currentPokemon?.let {
            Image(
                painter = painterResource(id = it.second),
                contentDescription = it.first,
                modifier = Modifier.size(200.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(onClick = {
            currentPokemon = pokemons.random()
        }) {
            Text("Generate Pokémon")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            currentPokemon = null
        }) {
            Text("Reset")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    // Also wrap your preview in the theme to see it correctly.
    RandomPokemonTheme(darkTheme = false) {
        RandomPokemonApp()
    }
}

