package mx.edu.cetis24.scesa.network

import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://proyectoscesa-production.up.railway.app/"

    val api: AsistenciaApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create()) // Para respuestas de texto simple
            .addConverterFactory(GsonConverterFactory.create())    // Para el JSON de envío
            .build()
            .create(AsistenciaApi::class.java)
    }
}