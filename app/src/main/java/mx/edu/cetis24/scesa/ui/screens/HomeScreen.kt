// app/src/main/java/mx/edu/cetis24/scesa/ui/screens/HomeScreen.kt
package mx.edu.cetis24.scesa.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.cetis24.scesa.ui.components.ScesaTopBar
import mx.edu.cetis24.scesa.ui.theme.*

@Composable
fun HomeScreen(
    onEscanearQR: () -> Unit,
    onRegistroManual: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrisFondo)
    ) {
        // Barra superior
        ScesaTopBar(
            titulo = "Panel Principal",
            acciones = {
                TextButton(onClick = onCerrarSesion) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                        contentDescription = "Salir",
                        tint = Blanco,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Salir", color = Blanco, fontSize = 14.sp)
                }
            }
        )

        // Contenido
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Registro de Asistencia",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Negro
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Selecciona una opción para registrar la entrada o salida de un alumno.",
                fontSize = 14.sp,
                color = GrisTexto,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Tarjeta: Escanear QR
            OpcionCard(
                icono = Icons.Default.QrCodeScanner,
                titulo = "Escanear QR",
                descripcion = "Abre la cámara para escanear la credencial del alumno",
                colorIcono = AzulPrimario,
                onClick = onEscanearQR
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjeta: Registro Manual
            OpcionCard(
                icono = Icons.Default.Edit,
                titulo = "Registro Manual",
                descripcion = "Ingresa el numero de control del alumno",
                colorIcono = AzulSecundario,
                onClick = onRegistroManual
            )
        }
    }
}

@Composable
private fun OpcionCard(
    icono: ImageVector,
    titulo: String,
    descripcion: String,
    colorIcono: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(12.dp),
                color = colorIcono
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icono,
                        contentDescription = titulo,
                        tint = Blanco,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Negro
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = descripcion,
                    fontSize = 13.sp,
                    color = GrisTexto,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
