// app/src/main/java/mx/edu/cetis24/scesa/ui/components/ScesaTopBar.kt
package mx.edu.cetis24.scesa.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.cetis24.scesa.R
import mx.edu.cetis24.scesa.ui.theme.AzulPrimario
import mx.edu.cetis24.scesa.ui.theme.Blanco

@Composable
fun ScesaTopBar(
    titulo: String,
    mostrarBotonVolver: Boolean = false,
    onVolver: (() -> Unit)? = null,
    acciones: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AzulPrimario)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón volver (opcional)
        if (mostrarBotonVolver && onVolver != null) {
            IconButton(onClick = onVolver) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = Blanco
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
        }

        // Logo
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Blanco)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_cetis24),
                contentDescription = "Logo CETIS 24",
                modifier = Modifier
                    .size(40.dp)
                    .padding(2.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Títulos
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = titulo,
                color = Blanco,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "CETIS 24 - Sistema SCESA",
                color = Blanco.copy(alpha = 0.75f),
                fontSize = 11.sp
            )
        }

        // Acciones (botones a la derecha)
        Row(content = acciones)
    }
}
