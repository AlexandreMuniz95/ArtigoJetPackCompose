package com.example.exercicioartigocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercicioartigocompose.ui.theme.ExercicioArtigoComposeTheme
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExercicioArtigoComposeTheme {
               Surface(
                   modifier = Modifier.fillMaxSize(),
                   color = MaterialTheme.colorScheme.background
               ) {
                   GreetingImage(
                       titulo = stringResource(R.string.titulo),
                       paragrafo1 = stringResource(R.string.paragrafo1),
                       paragrafo2 = stringResource(R.string.paragrafo2)
                   )
               }
            }
        }
    }
}

@Composable
fun GreetingImage(titulo: String, paragrafo1: String, paragrafo2: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)
    Column(modifier) {
        Image(
            painter = image,
            contentDescription = null
        )
        GreetingText(
            titulo = titulo,
            paragrafo1 = paragrafo1,
            paragrafo2 = paragrafo2,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize()
        )
    }
}

@Composable
fun GreetingText(titulo: String, paragrafo1: String, paragrafo2: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = titulo,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(16.dp)
        )
        Text(
            text = paragrafo1,
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(16.dp)
        )
        Text(
            text = paragrafo2,
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ExercicioArtigoComposeTheme {
        GreetingText(
            titulo = stringResource(R.string.titulo),
            paragrafo1 = stringResource(R.string.paragrafo1),
            paragrafo2 = stringResource(R.string.paragrafo2)
        )
    }
}