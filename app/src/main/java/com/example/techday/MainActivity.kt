
package com.example.techday

import android.R.attr.version
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techday.ui.theme.TechDayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TechDayTheme {
                Pantalla()
            }
        }
    }
}

// Coloca todos los componentes en una columna con desplazamiento.
@Composable
fun Pantalla() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        miTexto()

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MiButton()
            MiOutlineButton()
        }

        MiTextButton()
        MiContador()

        Spacer(Modifier.height(20.dp))

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth(0.75f),
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(20.dp))

        MiImage()
        MiIcon()
        MiCard()

        Spacer(Modifier.height(20.dp))

        MiTextFieldNombre()

        Spacer(Modifier.height(16.dp))

        MiOutlinedTextField()

        Spacer(Modifier.height(16.dp))

        MiRadioButton()

        Spacer(Modifier.height(20.dp))

        MiSwitch()

        AlertDialogExample()

        Spacer(Modifier.height(16.dp))
    }
}

// Texto grande con tipografía Serif y color morado.
@Composable
fun miTexto() {
    Text(
        text = "Soy un texto",
        fontFamily = FontFamily.Serif,
        fontSize = 48.sp,
        fontWeight = FontWeight.Thin,
        color = Color(0xFF6A1B9A)
    )
}

// Botón normal que cambia su texto al pulsarlo.
@Composable
fun MiButton() {
    var pulsado by remember { mutableStateOf(false) }

    Button(
        onClick = { pulsado = !pulsado }
    ) {
        Text(if (pulsado) "Pulsado" else "Presionar")
    }
}

// Botón con borde e icono de corazón.
@Composable
fun MiOutlineButton() {
    var pulsado by remember { mutableStateOf(false) }

    OutlinedButton(
        onClick = { pulsado = !pulsado },
        shape = RoundedCornerShape(0.dp),
        border = BorderStroke(
            2.dp,
            MaterialTheme.colorScheme.primary
        )
    ) {
        Icon(
            Icons.Default.Favorite,
            contentDescription = "Favorito",
            modifier = Modifier.size(20.dp)
        )

        Spacer(Modifier.width(4.dp))

        Text(if (pulsado) "Pulsado" else "Presionar")
    }
}

// Botón sin fondo ni borde.
@Composable
fun MiTextButton() {
    var pulsado by remember { mutableStateOf(false) }

    TextButton(
        onClick = { pulsado = !pulsado }
    ) {
        Text(
            if (pulsado) "¡Botón pulsado!"
            else "Presione aquí"
        )
    }
}

// Contador que aumenta cada vez que se pulsa el botón.
@Composable
fun MiContador() {
    var pulsaciones by remember { mutableStateOf(0) }

    Text("Pulsaciones: $pulsaciones")

    Button(
        onClick = { pulsaciones++ }
    ) {
        Text("Incrementar")
    }
}

@Composable
fun MiImage() {
    Image(
        painter = painterResource(R.drawable.pablo_motos_yoga),
        contentDescription = "Pablo Motos haciendo yoga",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .width(230.dp)
            .height(150.dp)
    )
}

// Icono de casa.
@Composable
fun MiIcon() {
    Icon(
        imageVector = Icons.Default.Home,
        contentDescription = "Inicio",
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(28.dp)
    )
}

// Tarjeta con imagen, título, descripción y botón.
@Composable
fun MiCard() {
    var pulsado by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.pablo_motos_yoga),
                contentDescription = "Pablo Motos haciendo yoga",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Este es el título de la tarjeta",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Aquí podemos escribir una descripción breve del contenido de nuestra tarjeta.",
                style = MaterialTheme.typography.bodyMedium
            )

            Button(
                onClick = { pulsado = !pulsado },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    if (pulsado) "Pulsado"
                    else "Presione aquí"
                )
            }
        }
    }
}
@Composable
fun DropdownMenuExample() {
    var expanded by remember {
        mutableStateOf(false)
    }
    var selectedOption by remember {
        mutableStateOf<Pair<String, ImageVector>?>(null)
    }
    val options = listOf(
        "Inicio" to Icons.Default.Home,
        "Favoritos" to Icons.Default.Favorite,
        "Configuración" to Icons.Default.Settings
    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            Button(
                onClick = {
                    expanded = true
                }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    selectedOption?.second?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )
                    }
                    Text(
                        text = selectedOption?.first
                            ?: "Selecciona una opción"
                    )
                }
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = option.second,
                                    contentDescription = option.first,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(
                                    modifier = Modifier.width(8.dp)
                                )
                                Text(option.first)
                            }
                        },
                        onClick = {
                            selectedOption = option
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}
@Composable
fun ScaffoldScreen() {
    Scaffold(
        containerColor =
            MaterialTheme.colorScheme.primaryContainer
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text("Contenido principal")
        }
    }
}


@Composable
fun SliderExample() {
    var sliderValue by remember {
        mutableFloatStateOf(50f)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Volumen actual: ${sliderValue.toInt()}",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Slider(
            value = sliderValue,
            onValueChange = {
                sliderValue = it
            },
            valueRange = 0f..100f,
            steps = 3,
            onValueChangeFinished = {
                println(
                    "El usuario soltó el slider en: $sliderValue"
                )
            },
            colors = SliderDefaults.colors(
                activeTrackColor =
                    MaterialTheme.colorScheme.primary,
                inactiveTrackColor =
                    MaterialTheme.colorScheme.surfaceVariant,
                thumbColor =
                    MaterialTheme.colorScheme.primary
            )
        )
    }
}
// Campo de texto normal.
@Composable
fun MiTextFieldNombre() {
    var nombre by remember { mutableStateOf("") }

    TextField(
        value = nombre,
        onValueChange = { nombre = it },
        label = { Text("Nombre") },
        singleLine = true,
        modifier = Modifier.width(280.dp)
    )
}

// Campo de texto con borde exterior.
@Composable
fun MiOutlinedTextField() {
    var nombre by remember { mutableStateOf("") }

    OutlinedTextField(
        value = nombre,
        onValueChange = { nombre = it },
        label = { Text("Nombre") },
        singleLine = true,
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.width(280.dp)
    )
}

// Permite seleccionar una única opción.
@Composable
fun MiRadioButton() {
    val opciones = listOf("Opción A", "Opción B", "Opción C")

    var opcionSeleccionada by remember {
        mutableStateOf("Opción A")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
    ) {
        Text(
            text = "Selecciona una opción",
            fontWeight = FontWeight.Medium
        )

        // Recorre todas las opciones de la lista.
        opciones.forEach { opcion ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        opcionSeleccionada = opcion
                    }
            ) {
                RadioButton(
                    selected = opcionSeleccionada == opcion,
                    onClick = {
                        opcionSeleccionada = opcion
                    }
                )

                Text(opcion)
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Opción seleccionada: $opcionSeleccionada",
            color = MaterialTheme.colorScheme.primary
        )
    }
}

// Interruptor que simula la activación del Wi-Fi.
@Composable
fun MiSwitch() {
    var wifiEnabled by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Wi-Fi",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = if (wifiEnabled)
                    "Conectado a la red"
                else
                    "Wi-Fi desactivado",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        // Cambia el estado del interruptor.
        Switch(
            checked = wifiEnabled,
            onCheckedChange = {
                wifiEnabled = it
            }
        )
    }
}

// Botón que muestra una ventana emergente.
@Composable
fun AlertDialogExample() {
    var mostrarDialogo by remember { mutableStateOf(false) }

    Button(
        onClick = { mostrarDialogo = true }
    ) {
        Text("Mostrar AlertDialog")
    }

    // Muestra el diálogo cuando la variable es true.
    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = {
                mostrarDialogo = false
            },
            title = {
                Text("Confirmación")
            },
            text = {
                Text("¿Deseas continuar?")
            },
            confirmButton = {
                TextButton(
                    onClick = { mostrarDialogo = false }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { mostrarDialogo = false }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}

// Permite visualizar la aplicación sin ejecutarla.
@Preview(showBackground = true)
@Composable
fun VistaPrevia() {
    TechDayTheme {
        Pantalla()
    }
}
