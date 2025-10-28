package com.tutransporte.frontend.api


import com.tutransporte.frontend.model.Ruta
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body

interface ApiService {

    // Obtener todas las rutas
    @GET("rutas")
    fun getRutas(): Call<List<Ruta>>

    // Crear una nueva ruta
    @POST("rutas")
    fun createRuta(@Body ruta: Ruta): Call<Ruta>
}
