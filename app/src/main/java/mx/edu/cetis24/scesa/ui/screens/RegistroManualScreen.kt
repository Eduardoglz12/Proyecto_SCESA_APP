package mx.edu.cetis24.scesa.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
// Imports de tu proyecto
import mx.edu.cetis24.scesa.ui.viewmodel.AsistenciaViewModel
import mx.edu.cetis24.scesa.ui.viewmodel.AsistenciaState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroManualScreen(
    viewModel: AsistenciaViewModel,
    onVolver: () -> Unit
) {
    var numeroControl by remember { mutableStateOf("") }
    // Importante: collectAsState() requiere androidx.compose.runtime.collectAsState
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    // Manejo de respuestas del servidor
    LaunchedEffect(state) {
        when (state) {
            is AsistenciaState.Success -> {
                Toast.makeText(context, (state as AsistenciaState.Success).message, Toast.LENGTH_LONG).show()
                numeroControl = ""
                viewModel.resetState()
            }
            is AsistenciaState.Error -> {
                Toast.makeText(context, (state as AsistenciaState.Error).message, Toast.LENGTH_LONG).show()
                viewModel.resetState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro Manual") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Ingrese Número de Control",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = numeroControl,
                onValueChange = { numeroControl = it },
                label = { Text("Número de Control") },
                placeholder = { Text("Ej. 21324050600123") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = state !is AsistenciaState.Loading
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { viewModel.registrar(numeroControl) },
                enabled = numeroControl.isNotBlank() && state !is AsistenciaState.Loading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                if (state is AsistenciaState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Registrar Asistencia")
                }
            }
        }
    }
}