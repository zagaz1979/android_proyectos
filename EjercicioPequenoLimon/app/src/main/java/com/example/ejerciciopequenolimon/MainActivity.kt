package com.example.ejerciciopequenolimon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.ejerciciopequenolimon.ui.theme.EjercicioPequenoLimonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjercicioPequenoLimonTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    /*
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    */
                    RestaurantName(
                        name = stringResource(id = R.string.title),
                        size = 32,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EjercicioPequenoLimonTheme {
        Greeting("Android")
    }
}

@Composable
fun RestaurantName(name: String, size: Int, modifier: Modifier = Modifier) {
    Text(
        text = "Hola $name!",
        fontSize = size.sp,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun RestaurantNamePreview() {
    EjercicioPequenoLimonTheme {
        RestaurantName(stringResource(id = R.string.title), 32)
    }
}
