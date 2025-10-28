package com.tutransporte.frontend

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tutransporte.frontend.api.ApiService
import com.tutransporte.frontend.model.Ruta
import com.tutransporte.frontend.network.RetrofitClient
import com.tutransporte.frontend.ui.theme.TransporteAppTheme
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TransporteAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Llamada a la API para obtener rutas
                    MostrarRutas(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MostrarRutas(modifier: Modifier = Modifier) {
    var rutas by remember { mutableStateOf<List<Ruta>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Llamada a la API usando Retrofit
    LaunchedEffect(Unit) {
        val apiService = RetrofitClient.retrofitInstance.create(ApiService::class.java)
        val call = apiService.getRutas()

        call.enqueue(object : Callback<List<Ruta>> {
            override fun onResponse(call: Call<List<Ruta>>, response: Response<List<Ruta>>) {
                if (response.isSuccessful) {
                    rutas = response.body() ?: emptyList()
                } else {
                    errorMessage = "Error: ${response.message()}"
                }
                isLoading = false
            }

            override fun onFailure(call: Call<List<Ruta>>, t: Throwable) {
                errorMessage = "Error: ${t.message}"
                isLoading = false
            }
        })
    }

    // Mostrar mensaje de carga
    if (isLoading) {
        Text(text = "Cargando rutas...", modifier = modifier)
    }

    // Mostrar error si hubo uno
    errorMessage?.let {
        Text(text = it, modifier = modifier.padding(16.dp))
    }

    // Mostrar la lista de rutas
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(rutas.size) { index ->
            RutaItem(ruta = rutas[index])
        }
    }
}

@Composable
fun RutaItem(ruta: Ruta) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Ruta: ${ruta.nombre}")
            Text(text = "Color: ${ruta.color}")
            Text(text = "Descripción: ${ruta.descripcion}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TransporteAppTheme {
        MostrarRutas(modifier = Modifier.fillMaxSize())
    }
}
