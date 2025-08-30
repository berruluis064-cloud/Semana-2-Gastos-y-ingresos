package com.example.ingresosygastos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Movimiento(
    val tipo: String,
    val monto: Double,
    val hora: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaMovimientos()
            }
        }
    }
}

@Composable
fun PantallaMovimientos() {
    val movimientos = listOf(
        Movimiento("Ingreso", 200.0, "10:30 AM"),
        Movimiento("Gasto", 50.0, "11:00 AM"),
        Movimiento("Ingreso", 120.0, "01:15 PM"),
        Movimiento("Gasto", 80.0, "03:40 PM")
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Registro de Ingresos y Gastos") })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(movimientos) { movimiento ->
                MovimientoCard(movimiento)
            }
        }
    }
}

@Composable
fun MovimientoCard(movimiento: Movimiento) {
    val color = if (movimiento.tipo == "Ingreso") Color.Blue else Color.Red
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${movimiento.tipo} - ${movimiento.hora}",
                color = color,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "S/ ${movimiento.monto}",
                color = color,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
