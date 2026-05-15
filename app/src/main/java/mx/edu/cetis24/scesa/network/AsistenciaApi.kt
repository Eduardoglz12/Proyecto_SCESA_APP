package mx.edu.cetis24.scesa.network

import mx.edu.cetis24.scesa.data.EscaneoRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AsistenciaApi {
    @POST("api/asistencia/escanear")
    suspend fun registrarAsistencia(@Body request: EscaneoRequest): Response<String>
}