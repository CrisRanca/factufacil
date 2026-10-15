package com.example.factufacil.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.factufacil.ui.components.clientCard
import com.example.factufacil.ui.theme.grisesillo
import com.example.factufacil.R
import com.example.factufacil.ui.theme.grisasio
import com.example.factufacil.ui.viewModel.ClientViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Listado(vm: ClientViewModel, onBack: () -> Unit = {}, onCard: (String) -> Unit = {}, onAdd: () -> Unit = {}) {

    val clientes by vm.clientes.collectAsState()

    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = grisesillo),
                title = {
                    Text(
                        "Listado de clientes",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Medium
                    )
                },

                navigationIcon = {
                    IconButton(onClick = { onBack() }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.outline_arrow_left_alt_24),
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onAdd() },
                containerColor = grisasio,
                contentColor = Color.Black
                ) {
                Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.outline_add_24),
                    contentDescription = "Añadir"
                )
            }
        }

    ) { innerPadding ->

        LazyColumn(modifier = Modifier.padding(16.dp).padding(innerPadding)) {
            // Recorre la lista de hábitos y muestra una tarjeta para cada uno
            items(clientes) { cliente ->
                clientCard(
                    cliente = cliente,
                    onClick = {
                        onCard(cliente.cif)
                    }
                )
                Spacer(modifier = Modifier.height(16.dp)) // Espacio entre tarjetas
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun ListadoPreview() {
//    val vm = ClientViewModel()
//
//    Listado(
//        vm = vm,
//        onBack = {},
//        onCard = {}
//    )
//}