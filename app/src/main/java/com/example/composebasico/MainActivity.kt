package com.example.composebasico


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
import androidx.compose.ui.tooling.preview.Preview
import com.example.composebasico.ui.theme.ComposeBasicoTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeBasicoTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    DragoniteImage("Hola, este es Dragonite",
                        "Su nombre proviene de las palabras inglesas dragon (dragón) y knight (caballero). También podría derivar del draconite, una piedra legendaria de color azul que se encontraba en la cabeza de los dragones (como la que muestran sus preevoluciones).",
                        "Dragonite es un Pokémon dragón, conocido como el \"Avatar del Mar\". " +
                                "Además, al igual que sus preevoluciones, es un Pokémon de buen corazón que gusta de volar por el océano rescatando náufragos sean personas o Pokémon y guiando barcos perdidos a punto de zozobrar en las tormentas hasta la costa, debido a su constitución puede volar desafiando las más fieras tempestades sin sufrir daño aparente." +
                                " A pesar de ser pacífico por naturaleza, si alguien osa hacerlo enfadar, no se calmará hasta haber destruido todo a su alrededor. Se trata de un Pokémon sumamente raro de ver y su inteligencia es comparable con la inteligencia humana."
                    )}

            }
    }
}

@Composable
fun DragoniteImage(texto1: String, texto2: String, texto3: String, modifier: Modifier= Modifier){
    val image= painterResource(R.drawable.dragonite);
    Column(modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Fit
        );
        Text(
            texto1,
            fontSize = 24.sp,
            modifier= Modifier.padding(16.dp)
        );
        Text(
            texto2,
            textAlign = TextAlign.Justify,
            modifier= Modifier.padding(start = 16.dp, end = 16.dp)

        );
        Text(
            texto3,
            textAlign = TextAlign.Justify,
            modifier= Modifier.padding(16.dp)
        )
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeBasicoTheme {
        DragoniteImage("Prueba1",
            "Prueba2",
            "Prueba3");
    }
}
}