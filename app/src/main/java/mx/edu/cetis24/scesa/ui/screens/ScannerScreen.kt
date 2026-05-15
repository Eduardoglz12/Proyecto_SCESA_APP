package mx.edu.cetis24.scesa.ui.screens

import android.widget.Toast
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
// Imports de tu proyecto
import mx.edu.cetis24.scesa.ui.viewmodel.AsistenciaViewModel
import mx.edu.cetis24.scesa.ui.viewmodel.AsistenciaState
import mx.edu.cetis24.scesa.ui.screens.QRCodeAnalyzer

@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ScannerScreen(
    viewModel: AsistenciaViewModel,
    onVolver: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val cameraPermissionState = rememberPermissionState(android.Manifest.permission.CAMERA)
    val state by viewModel.uiState.collectAsState()

    // Control para evitar escaneos múltiples del mismo código
    var isCooldownActive by remember { mutableStateOf(false) }

    // Pedir permiso al iniciar
    LaunchedEffect(Unit) {
        cameraPermissionState.launchPermissionRequest()
    }

    // Observar respuesta del servidor de Railway
    LaunchedEffect(state) {
        when (state) {
            is AsistenciaState.Success -> {
                Toast.makeText(context, (state as AsistenciaState.Success).message, Toast.LENGTH_SHORT).show()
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
                title = { Text("Escaneo de Credenciales") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (cameraPermissionState.status.isGranted) {
                AndroidView(
                    factory = { ctx ->
                        val previewView = PreviewView(ctx)
                        val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

                        cameraProviderFuture.addListener({
                            val cameraProvider = cameraProviderFuture.get()
                            val preview = Preview.Builder().build().apply {
                                setSurfaceProvider(previewView.surfaceProvider)
                            }

                            val imageAnalysis = ImageAnalysis.Builder()
                                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                                .build()
                                .apply {
                                    setAnalyzer(
                                        ContextCompat.getMainExecutor(ctx),
                                        QRCodeAnalyzer { numeroControl: String ->
                                            if (!isCooldownActive && state !is AsistenciaState.Loading) {
                                                isCooldownActive = true
                                                viewModel.registrar(numeroControl)

                                                // Pausa de 3 segundos antes de permitir el siguiente escaneo
                                                scope.launch {
                                                    delay(3000)
                                                    isCooldownActive = false
                                                }
                                            }
                                        }
                                    )
                                }

                            try {
                                cameraProvider.unbindAll()
                                cameraProvider.bindToLifecycle(
                                    lifecycleOwner,
                                    CameraSelector.DEFAULT_BACK_CAMERA,
                                    preview,
                                    imageAnalysis
                                )
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }, ContextCompat.getMainExecutor(ctx))
                        previewView
                    },
                    modifier = Modifier.fillMaxSize()
                )

                // Guía visual para el prefecto
                QRScannerOverlay()

                // Indicador de carga si la API de Railway está respondiendo
                if (state is AsistenciaState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = Color.White
                    )
                }
            } else {
                Text(
                    "Se requiere permiso de cámara",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun QRScannerOverlay() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val boxSize = 250.dp.toPx()
        val left = (size.width - boxSize) / 2
        val top = (size.height - boxSize) / 2

        drawRect(
            color = Color.Green,
            topLeft = androidx.compose.ui.geometry.Offset(left, top),
            size = androidx.compose.ui.geometry.Size(boxSize, boxSize),
            style = Stroke(width = 4.dp.toPx())
        )
    }
}