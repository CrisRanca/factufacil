package com.example.factufacil.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.factufacil.R
import com.example.factufacil.model.Cliente
import com.example.factufacil.ui.theme.gris
import com.example.factufacil.ui.theme.grisesillo
import com.example.factufacil.ui.viewModel.ClientViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import com.example.factufacil.ui.theme.grisasio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EdicionClientes(vm: ClientViewModel,cliente: Cliente, onBack: () -> Unit = {}) {

    key (cliente.cif) {
        var cif by remember { mutableStateOf(cliente.cif) }
        var nombre by remember { mutableStateOf(cliente.nombre) }
        var direccion by remember { mutableStateOf(cliente.domicilio) }
        var codigoPostal by remember { mutableStateOf(cliente.codpostal) }
        var provincia by remember { mutableStateOf(cliente.provincia) }
        var extra by remember { mutableStateOf(cliente.extra) }
        var showDialog by remember { mutableStateOf(false) }

        val context = LocalContext.current

        //Variables para ver si has interactuado
        var nombreInteractuado by remember { mutableStateOf(false) }
        var direccionInteractuada by remember { mutableStateOf(false) }
        var cpInteractuado by remember { mutableStateOf(false) }

        Scaffold(
            containerColor = Color.White,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = grisesillo),
                    title = {
                        Text(
                            "Edicion Clientes",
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

            bottomBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp, end = 16.dp, bottom = 50.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    //BOTON ELIMINAR CLIENTE
                    if (cliente.cif.isNotEmpty()){
                        Button(
                            onClick = {
                                showDialog = true
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = grisesillo, // Color de fondo
                                contentColor = Color.Black // Color del texto/icono
                            ),

                            border = BorderStroke(1.dp, gris),
                            modifier = Modifier.weight(1f).padding(start = 8.dp)
                        ) {
                            Text("ELIMINAR")
                        }
                    }
                    //BOTON GUARDAR CLIENTE
                    Button(
                        onClick = {
                            nombreInteractuado = true
                            direccionInteractuada = true
                            cpInteractuado = true

                            val new = Cliente(
                                cif = cif,
                                nombre = nombre,
                                domicilio = direccion,
                                provincia = provincia,
                                codpostal = codigoPostal,
                                extra = extra
                            )

                            // Validación de todos los campos
                            if (!esCifValido(cif)) {
                                Toast.makeText(context, "CIF no válido", Toast.LENGTH_SHORT).show()
                                return@Button
                            }
                            if (nombre.isBlank()) {
                                Toast.makeText(context, "El nombre es obligatorio", Toast.LENGTH_SHORT).show()
                                return@Button
                            }
                            if (direccion.isBlank()) {
                                Toast.makeText(context, "La dirección es obligatoria", Toast.LENGTH_SHORT).show()
                                return@Button
                            }
                            if (!esCodigoPostalValido(codigoPostal)) {
                                Toast.makeText(context, "Código postal no válido", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            if (!esCifValido(cif)) {
                                Toast.makeText(context, "CIF no válido", Toast.LENGTH_SHORT).show()
                                return@Button
                            }


                            if (cliente.cif == "") {
                                vm.agregarCliente(new)
                            } else {
                                vm.actualizarCliente(new)
                            }

                            onBack()
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = grisesillo, // Color de fondo
                            contentColor = Color.Black // Color del texto/icono
                        ),

                        border = BorderStroke(1.dp, gris),
                        modifier = Modifier.weight(1f).padding(start = 8.dp)
                    ){
                        Text("GUARDAR")
                    }



                }
            }

        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                TextField(
                    value = cif,
                    onValueChange = { cif = it },
                    label = { Text("CIF",fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Ej: 12345678A") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp,
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = grisesillo,
                        unfocusedContainerColor = grisesillo,
                        disabledContainerColor = grisesillo,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(25.dp))


                TextField(
                    value = nombre,
                    onValueChange = {
                        nombreInteractuado = true
                        nombre = it
                    },
                    label = { Text("Nombre",fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Ej: ABAO BILBAO ÓPERA") },
                    isError = nombreInteractuado && nombre.isBlank(),
                    supportingText = {
                        if (nombreInteractuado && nombre.isBlank()) {
                            Text("El nombre es obligatorio", color = Color.Red)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = if (nombreInteractuado && nombre.isBlank()) Color.Red else grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp,
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = grisesillo,
                        unfocusedContainerColor = grisesillo,
                        disabledContainerColor = grisesillo,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(25.dp))

                TextField(
                    value = direccion,
                    onValueChange = {
                        direccionInteractuada = true
                        direccion = it
                    },
                    label = { Text("Dirección",fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Ej: Jose María Olabarri 2 y 4") },
                    isError = direccionInteractuada && direccion.isBlank(),
                    supportingText = {
                        if (direccionInteractuada && direccion.isBlank()) {
                            Text("La dirección es obligatoria", color = Color.Red)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = if (direccionInteractuada && direccion.isBlank()) Color.Red else grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp,
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = grisesillo,
                        unfocusedContainerColor = grisesillo,
                        disabledContainerColor = grisesillo,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(25.dp))

                TextField(
                    value = codigoPostal,
                    onValueChange = {
                        cpInteractuado = true
                        codigoPostal = it
                    },
                    label = { Text("Código Postal",fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Ej: 48001") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = cpInteractuado && !esCodigoPostalValido(codigoPostal),
                    supportingText = {
                        if (cpInteractuado && !esCodigoPostalValido(codigoPostal)) {
                            Text("CP no válido (5 dígitos)", color = Color.Red)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = if (cpInteractuado && !esCodigoPostalValido(codigoPostal)) Color.Red else grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp,
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = grisesillo,
                        unfocusedContainerColor = grisesillo,
                        disabledContainerColor = grisesillo,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(25.dp))

                TextField(
                    value = provincia,
                    onValueChange = { provincia = it },
                    label = { Text("Provincia",fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Ej: Bilbao") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp,
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = grisesillo,
                        unfocusedContainerColor = grisesillo,
                        disabledContainerColor = grisesillo,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Transparent,
                    )
                )

                Spacer(modifier = Modifier.height(25.dp))

                TextField(
                    value = extra,
                    onValueChange = { extra = it },
                    label = { Text("Extra",fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Ej: Bla Bla Bla") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp,
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = grisesillo,
                        unfocusedContainerColor = grisesillo,
                        disabledContainerColor = grisesillo,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,

                        errorIndicatorColor = Color.Transparent
                    )
                )

            }
        }

        if (showDialog) {
            AlertDialog(
                icon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(id = R.drawable.outline_brightness_alert_24),
                        contentDescription = "Alert")
                },

                title = {
                    Text(
                        "Eliminar cliente ${cliente.nombre}",
                        textAlign = TextAlign.Center
                    )
                },

                text = {
                    Text(
                        "¿Seguro que quieres eliminar a ${cliente.nombre}?",
                        textAlign = TextAlign.Center
                    )
                },

                onDismissRequest = { showDialog = false },

                confirmButton = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        TextButton(
                            onClick = {
                                vm.eliminarCliente(cliente.cif)
                                showDialog = false
                                onBack()
                            }
                        ) {
                            Text(
                                "Eliminar cliente",
                                fontWeight = FontWeight.Bold,
                                color = gris
                            )
                        }

                        Spacer(modifier = Modifier.padding(16.dp))

                        TextButton(
                            onClick = { showDialog = false }
                        ) {
                            Text(
                                text = "Cancelar",
                                fontWeight = FontWeight.Bold,
                                color = gris
                            )
                        }
                    }
                }
            )
        }
    }
}


//FUNCION PARA COMPROBAR QUE EL CIF SEA VALIDO
fun esCifValido(cif: String): Boolean {
    //Regex exige que sean letras válidas, que tenga 7 digitos y que el último caracter sea una letra o un digito
    val regex = Regex("^[ABCDEFGHJNPQRSUVW][0-9]{7}[0-9A-J]$")
    if (!regex.matches(cif)) return false

    //Separa los digitos dps de la letra
    val digitos = cif.substring(1, 8)   // 7 dígitos
    // Separa el ultimo caracter
    val control = cif[8]

    //hace calculos necesarios para validar CIF
    var sumaPares = 0
    for (i in 1 until 7 step 2) {       // posiciones pares (índices 1,3,5)
        sumaPares += digitos[i].digitToInt()
    }

    var sumaImpares = 0
    for (i in 0 until 7 step 2) {       // posiciones impares (índices 0,2,4,6)
        val doble = digitos[i].digitToInt() * 2
        sumaImpares += if (doble > 9) doble - 9 else doble
    }

    val total = sumaPares + sumaImpares
    val digito = (10 - (total % 10)) % 10

    // El control puede ser el dígito o la letra A-J equivalente
    val letra = "JABCDEFGHI"[digito]

    return control == digito.toString()[0] || control == letra
}


//FUNCION PARA COMPROBAR QUE EL CODIGO POSTAL SEA VALIDO
fun esCodigoPostalValido(cp: String): Boolean {
    //Debe ser exactamente 5 digitos
    return Regex("^[0-9]{5}$").matches(cp)
}

//@Preview(showBackground = true)
//@Composable
//fun EdicionClientesPreview() {
//    val clienteDemo = Cliente(
//        nif = 0,
//        nombre = "ABAO BILBAO ÓPERA",
//        domicilio = "Jose María Olabarri 2 y 4",
//        provincia = "Bilbao",
//        codpostal = 48001,
//        extra = ""
//    )
//
//    FactufacilTheme {
//        EdicionClientes(cliente = clienteDemo, onBack = {}, vm = ClientViewModel())
//    }
//}