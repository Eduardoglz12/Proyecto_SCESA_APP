package mx.edu.cetis24.scesa.data

data class EscaneoRequest(
    val numeroControl: String,
    val operadorId: Int = 1
)