// app/src/main/java/mx/edu/cetis24/scesa/ui/screens/LoginScreen.kt
package mx.edu.cetis24.scesa.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.cetis24.scesa.R
import mx.edu.cetis24.scesa.ui.theme.*

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GrisFondo),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // Logo
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(AzulPrimario),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_cetis24),
                    contentDescription = "Logo CETIS 24",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Sistema SCESA",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Negro
            )
            Text(
                text = "Control de Entradas y Salidas para Alumnos\nCETIS 24",
                fontSize = 13.sp,
                color = GrisTexto,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tarjeta de login
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Iniciar Sesión",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Negro
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Campo Usuario
                    Text(text = "Usuario", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Negro)
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = usuario,
                        onValueChange = { usuario = it; error = false },
                        placeholder = { Text("Ingrese su usuario", color = GrisTexto) },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = GrisTexto) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = error,
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor   = AzulSecundario,
                            unfocusedBorderColor = GrisBorde
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Campo Contraseña
                    Text(text = "Contraseña", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Negro)
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = contrasena,
                        onValueChange = { contrasena = it; error = false },
                        placeholder = { Text("Ingrese su contraseña", color = GrisTexto) },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = GrisTexto) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = error,
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor   = AzulSecundario,
                            unfocusedBorderColor = GrisBorde
                        )
                    )

                    if (error) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Usuario o contraseña incorrectos",
                            color = Rojo,
                            fontSize = 12.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Botón ingresar
                    Button(
                        onClick = {
                            if (usuario == "admin" && contrasena == "cetis24") {
                                onLoginSuccess()
                            } else {
                                error = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario)
                    ) {
                        Text(
                            text = "Ingresar al Sistema",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Blanco
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Nota demo
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = GrisFondo
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Solo personal autorizado con dispositivos registrados.",
                                fontSize = 11.sp,
                                color = GrisTexto,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Demo: usuario: admin / contraseña: cetis24",
                                fontSize = 11.sp,
                                color = GrisTexto,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "© 2026 CETIS 24 - Todos los derechos reservados",
                fontSize = 11.sp,
                color = GrisTexto
            )
        }
    }
}
