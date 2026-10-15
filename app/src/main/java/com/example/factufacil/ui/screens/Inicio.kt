package com.example.factufacil.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.factufacil.ui.theme.gris
import com.example.factufacil.ui.theme.grisesillo
import com.example.factufacil.ui.theme.FactufacilTheme
import com.example.factufacil.ui.theme.azu
import com.example.factufacil.ui.theme.grisasio

@Composable
fun Inicio(onEdit: () -> Unit ={}, onFAl: () -> Unit = {}, onFVes: () -> Unit = {}){

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(grisasio)   // ← tu color de fondo
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White), // Color de fondo de la tarjeta
                border = BorderStroke(1.dp, gris), // Grosor y color del borde
                modifier = Modifier
                    .size(width = 300.dp, height = 90.dp),
                onClick = { onFAl() }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().fillMaxHeight().
                    padding(start = 16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = "Factura Alquiler",
                        fontSize = 30.sp)
                }
            }
            Spacer(modifier = Modifier.height(25.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, gris),
                modifier = Modifier
                    .size(width = 300.dp, height = 90.dp),
                onClick = { onFVes() }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().fillMaxHeight().
                    padding(start = 16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = "Factura Vestuario",
                        fontSize = 30.sp)
                }
            }
            Spacer(modifier = Modifier.height(25.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, gris),
                modifier = Modifier
                    .size(width = 300.dp, height = 60.dp),
                onClick = { onEdit() }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().fillMaxHeight().
                    padding(start = 16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = "Edicion Clientes",
                        fontSize = 25.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioPreview() {
    FactufacilTheme {
        Inicio()
    }
}
