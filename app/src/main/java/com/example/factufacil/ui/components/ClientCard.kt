package com.example.factufacil.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.factufacil.model.Cliente
import com.example.factufacil.ui.components.clientCard
import com.example.factufacil.ui.theme.gris
import com.example.factufacil.ui.theme.grisesillo
import com.example.factufacil.ui.viewModel.ClientViewModel


@Composable
fun clientCard(onClick: () -> Unit = {}, cliente: Cliente) {

    Card(
        colors = CardDefaults.cardColors(containerColor = grisesillo), // Color de fondo de la tarjeta
        border = BorderStroke(1.dp, gris), // Grosor y color del borde
        modifier = Modifier
            .size(width = 400.dp, height = 50.dp),
        onClick = {
            onClick()
        }
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().fillMaxHeight().
            padding(start = 16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = cliente.nombre,
                fontSize = 23.sp
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun ClientCardPreview() {
    val clienteDemo = Cliente(
        nombre = "Juan Pérez"
    )

    clientCard(
        onClick = {},
        cliente = clienteDemo
    )
}
