package com.example.factufacil.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import com.example.factufacil.R
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import com.example.factufacil.model.Cliente
import com.example.factufacil.ui.theme.gris
import com.example.factufacil.ui.theme.grisasio
import com.example.factufacil.ui.theme.grisesillo
import com.example.factufacil.ui.viewModel.ClientViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Facturacion(vm: ClientViewModel ,onBack: () -> Unit = {}, esFVes: Boolean = false,) {

    //VARIABLES
    //Variable necesaria para el Toast y el rellenarPlantillaFactura
    val context = LocalContext.current
    //Variable para la lista de clientes
    val clientes by vm.clientes.collectAsState()

    //Variables para el desplegable de clientes
    var clienteSeleccionado by remember { mutableStateOf<Cliente?>(null) }
    var textoBusqueda by remember { mutableStateOf("") }
    var desplegableAbierto by remember { mutableStateOf(false) }

    // Filtra por nombre según lo escrito (ignora mayúsculas)
    val clientesFiltrados = clientes.filter {
        it.nombre.contains(textoBusqueda, ignoreCase = true)
    }

    //Variables para ver si el usuario interactuo con la UI
    var clienteInteractuado by remember { mutableStateOf(false) }
    var importeInteractuado by remember { mutableStateOf(false) }
    var importebase by remember { mutableStateOf("") }
    var fechaInteractuada by remember { mutableStateOf(false) }
    var nfacturaInteractuado by remember { mutableStateOf(false) }
    var conceptoInteractuado by remember { mutableStateOf(false) }

    //Variables para la fecha
    var fecha by remember { mutableStateOf("") }
    var fechaValida by remember { mutableStateOf(true) }
    var mostrarCalendario by remember { mutableStateOf(false) }

    //Variables para los otros campos
    var nfactura by remember { mutableStateOf("") }
    var concepto by remember { mutableStateOf("") }

    var strIrpf = ""


    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = grisesillo),
                title = {
                    Text(
                        if (esFVes){
                            "Factura Vestuario"
                        }else{
                            "Factura Alquiler"
                        },
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Medium,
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
            Button(
                onClick = {
                    //Marca los campos como interactuados para que si hay alguno vacio o invalido, de error
                    importeInteractuado = true
                    nfacturaInteractuado = true
                    conceptoInteractuado = true
                    clienteInteractuado = true
                    fechaInteractuada = true

                    //Convertimos el importe a numero
                    val base = importebase.toDoubleOrNull() ?: 0.0
                    val clienteElegido = clienteSeleccionado

                    //VAlidamos que este todo good y calculamos impuestos
                    if (nfactura.isNotEmpty() && base > 0.0 && clienteElegido != null && esFechaValida(fecha) && concepto.isNotBlank()) {
                        //Cálculo automático de impuestos
                        val ivaCalculado = base * 0.21
                        val irpfCalculado = if (esFVes) base * 0.15 else 0.0
                        val totalCalculado = base + ivaCalculado - irpfCalculado

                        //Pa que quede profesional según papá
                        val strImporte = String.format("%.2f €", base)
                        val strIva = String.format("%.2f €", ivaCalculado)
                        if(esFVes){
                            strIrpf = String.format("%.2f €", irpfCalculado)
                        }
                        val strTotal = String.format("%.2f €", totalCalculado)

                        //Datos del cliente que apareceran en el pdf
                        val cliente = "${clienteElegido.nombre}\n" +
                                "CIF: ${clienteElegido.cif}\n" +
                                clienteElegido.domicilio

                        if(esFVes){
                            //llamamos a rellenarPlantillaFacturaVestuario
                            rellenarPlantillaFacturaVestuario(
                                context = context,
                                nfactura = nfactura,
                                fecha = fecha,
                                concepto = concepto,
                                importe = strImporte,
                                iva = strIva,
                                irpf = strIrpf,
                                total = strTotal,
                                cliente = cliente
                            )
                        }else{
                            //llamamos a rellenarPlantillaFactura
                            rellenarPlantillaFactura(
                                context = context,
                                nfactura = nfactura,
                                fecha = fecha,
                                concepto = concepto,
                                importe = strImporte,
                                iva = strIva,
                                total = strTotal,
                                cliente = cliente
                            )
                        }

                    } else {
                        Toast.makeText(context, "Rellena todos los campos obligatorios", Toast.LENGTH_SHORT).show()
                    }
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = grisesillo, // Color de fondo
                    contentColor = Color.Black // Color del texto/icono
                ),
                border = BorderStroke(1.dp, gris),
                modifier = Modifier.fillMaxWidth().padding(16.dp, end = 16.dp, bottom = 50.dp)
            ) {
                Text("GENERAR FACTURA")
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

            // DESPLEGABLE DE CLIENTES
            ExposedDropdownMenuBox(
                expanded = desplegableAbierto,
                onExpandedChange = { desplegableAbierto = !desplegableAbierto }
            ) {
                TextField(
                    value = textoBusqueda,
                    onValueChange = {
                        clienteInteractuado = true
                        textoBusqueda = it
                        desplegableAbierto = true
                    },
                    label = { Text("Cliente", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("Escribe para buscar...") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = desplegableAbierto) },
                    isError = clienteInteractuado && clienteSeleccionado == null,
                    supportingText = {
                        if (clienteInteractuado && clienteSeleccionado == null) {
                            Text("Selecciona un cliente", color = Color.Red)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                        .border(
                            width = 1.dp,
                            color = grisasio,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    shape = RoundedCornerShape(6.dp),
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
                ExposedDropdownMenu(
                    expanded = desplegableAbierto,
                    onDismissRequest = { desplegableAbierto = false }
                ) {
                    clientesFiltrados.forEach { cliente ->
                        DropdownMenuItem(
                            text = { Text(cliente.nombre) },
                            onClick = {
                                clienteSeleccionado = cliente
                                textoBusqueda = cliente.nombre
                                desplegableAbierto = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // TEXTFEILD DE IMPORTE
            TextField(
                value = importebase,
                onValueChange = {
                    //El usuario ha escrito
                    importeInteractuado = true
                    // Solo permite dígitos y un punto decimal
                    val filtrado = it.filter { c -> c.isDigit() || c == '.' }
                    // Evita que haya más de un punto
                    if (filtrado.count { c -> c == '.' } <= 1) {
                        importebase = filtrado
                    }
                },
                label = { Text("Importe", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Ej: 10$") },
                //indica que hay un error si el campo esta vacio o si el formato no es valido
                isError = importeInteractuado && importebase.toDoubleOrNull() == null,
                //Muestra el mesaje de error si fuese necesario
                supportingText = {
                    if (importeInteractuado && importebase.toDoubleOrNull() == null) {
                        Text("Importe no válido", color = Color.Red)
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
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

            // TEXTFIELD DE FECHA
            TextField(
                value = fecha,
                onValueChange = {
                    fechaInteractuada = true
                    fecha = it
                    fechaValida = esFechaValida(it)
                },
                label = { Text("Fecha", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Ej: 15/08/2021") },
                //Si la fecha no es valida le dice al compose q hay un error
                isError = fechaInteractuada && !esFechaValida(fecha),
                //Si la fecha es invalida, mostramos mensaje de error
                supportingText = {
                    if (fechaInteractuada && !esFechaValida(fecha)) {
                        Text("Formato incorrecto (DD/MM/AAAA)", color = Color.Red)
                    }
                },
                trailingIcon = {
                    IconButton(onClick = { mostrarCalendario = true }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.outline_calendar_month_24),
                            contentDescription = "Elegir fecha"
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = if (fechaInteractuada && !esFechaValida(fecha)) Color.Red else grisasio,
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

            // TEXTFIEL DE NºFACTURA
            TextField(
                value = nfactura,
                onValueChange = {
                    nfacturaInteractuado = true
                    nfactura = it
                },
                label = { Text("NºFactura", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Ej: B4")},
                isError = nfacturaInteractuado && nfactura.isBlank(),
                supportingText = {
                    if (nfacturaInteractuado && nfactura.isBlank()) {
                        Text("El nº de factura es obligatorio", color = Color.Red)
                    }
                },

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

            // TEXTFIELD DE CONCEPTO
            TextField(
                value = concepto,
                onValueChange = {
                    conceptoInteractuado = true
                    concepto = it
                },
                label = { Text("Concepto", fontWeight = FontWeight.Medium)},
                placeholder = { Text("Ej: Alquiler de vestuario y calzado necesarios para " +
                        "la producción de 'El gitano por amor' en el Teatro de la Zarzuela en abril del presente año") },
                isError = conceptoInteractuado && concepto.isBlank(),
                supportingText = {
                    if (conceptoInteractuado && concepto.isBlank()) {
                        Text("El concepto es obligatorio", color = Color.Red)
                    }
                },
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

        // FUNCION PARA MOSTRAR EL CALENDARIO
        if (mostrarCalendario) {
            val state = rememberDatePickerState()
            DatePickerDialog(
                //Si pinchamos fuera de la pantalla o el pa tras del calendario, se quita
                onDismissRequest = { mostrarCalendario = false },
                //Confirmamos fecha
                confirmButton = {
                    TextButton(onClick = {
                        state.selectedDateMillis?.let { millis ->
                            val cal = java.util.Calendar.getInstance().apply { timeInMillis = millis }
                            val dia = cal.get(java.util.Calendar.DAY_OF_MONTH)
                            val mes = cal.get(java.util.Calendar.MONTH) + 1
                            val anio = cal.get(java.util.Calendar.YEAR)
                            fecha = String.format("%02d/%02d/%04d", dia, mes, anio)
                            fechaValida = true
                        }
                        mostrarCalendario = false
                    }) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarCalendario = false }) {
                        Text("Cancelar")
                    }
                }
            ) {
                DatePicker(state = state)
            }
        }
    }
}

//FUNCION PARA VER SI LA FECHA ESCRITA ES VALIDA
fun esFechaValida(fecha: String): Boolean {
    //El regex exige el formato DD/MM/AAAA
    val regex = Regex("^\\d{2}/\\d{2}/\\d{4}$")
    if (!regex.matches(fecha)) return false

    //Separa la lista por /
    val partes = fecha.split("/")
    //Convertimos las partes en Int
    val dia = partes[0].toInt()
    val mes = partes[1].toInt()
    val anio = partes[2].toInt()

    //Comprobamos que no sean meses ni dias invalidos
    if (mes < 1 || mes > 12) return false
    if (dia < 1 || dia > 31) return false

    //Lista de cada dia maximo del mes en orden
    val diasPorMes = listOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
    //Comprobamos si es bisiesto
    val maxDias = if (mes == 2 && anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) 29 else diasPorMes[mes - 1]
    //Comprobamos si el dia va acorde con el maximo de dias permitidos de ese mes
    return dia <= maxDias
}

//@Preview(showBackground = true)
//@Composable
//fun FacturacionPreview() {
//    FactufacilTheme {
//        Facturacion(vm = ClientViewModel(), onBack = {})
//    }
//}