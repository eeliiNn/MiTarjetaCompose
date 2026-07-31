package com.example.mitarjetacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mitarjetacompose.ui.theme.MiTarjetaComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            TarjetPresentacion()
        }
    }
}

@Composable
fun TarjetPresentacion() {
    var mostrarFrase by remember { mutableStateOf(false) }
    var darkMode by remember { mutableStateOf(false) }
    var nivel by remember { mutableStateOf("Principiante") }

    var indiceFrase by remember { mutableIntStateOf(0) }
    var contadorFrases by remember { mutableIntStateOf(0) }

    val frases = listOf(
        "Mi meta: es ser una Cloud Engineer.",
        "Si fuera facil, ya estaria en la nasa.",
        "Apasionada por la arquitectura de microservicios." // Tercera frase (Desafío)
    )

    val backgroundColor = if (darkMode) Color(0xFF121212) else Color(0xFFF2F2F2)
    val cardColor = if (darkMode) Color(0xFF1E1E1E) else Color.White
    val textColor = if (darkMode) Color.White else Color.Black

    var interesTecnologico by remember { mutableStateOf("Web Development") }

    var mostrarFoto by remember { mutableStateOf(false) }

    var esAvatarGrande by remember { mutableStateOf(false) }

    // Animación opcional: el tamaño cambiará suavemente entre 60dp y 120dp
    val tamanoAvatar by animateDpAsState(targetValue = if (esAvatarGrande) 120.dp else 60.dp)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = cardColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(20.dp)
            ) {
                // NOMBRE
                Text(
                    text = "Gabriela Elizabeth Nuñez Navidad",
                    fontSize = 26.sp,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(10.dp))

                if (mostrarFoto){
                    Image(
                        painter = painterResource(id = R.drawable.yopi),
                        contentDescription = "Foto",
                        modifier = Modifier
                            .size(size = 100.dp)
                            .clip(CircleShape)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))

                // ROL
                Text(
                    text = "Software Development - Junior",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                // DATOS
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text("Correo: ", color = textColor)
                    Text("eli@mail.com", color = textColor)
                }

                /// Ubicacion
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text("Ciudad/Pais: ", color = textColor)
                    Text("San Salvador, EL Salvador", color = textColor)
                }
                ///Espacialidad
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text("Especialidad tecnica: ", color = textColor)
                    Text(interesTecnologico, color = textColor)
                }

                Spacer(modifier = Modifier.height(20.dp))

                ///Institucion educativa
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text("Colegio: ", color = textColor)
                    Text("Español Padre Arrupe", color = textColor)
                }

                Spacer(modifier = Modifier.height(20.dp))

                // AVATAR
                Image(
                    painter = painterResource(id = R.drawable.miperfil),
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .size(tamanoAvatar)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // NIVEL
                Text(
                    text = "Nivel: $nivel",
                    color = textColor
                )
                Spacer(modifier = Modifier.height(20.dp))
                if (nivel == "Experto") {
                    Surface(
                        color = Color(0xFF00C853),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = "¡Listo para trabajar!",
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // FRASE PERSONAL
                Text(
                    text = frases[indiceFrase],
                    color = textColor
                )

                Spacer(modifier = Modifier.height(8.dp))

                // CONTADOR
                Text(
                    text = "Cambios de Frase: $contadorFrases",
                    color = textColor
                )

                // BOTON FRASE
                Button(
                    onClick = {
                        indiceFrase = (indiceFrase + 1) % frases.size
                        contadorFrases++
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cambiar frase")
                }

                Spacer(modifier = Modifier.height(10.dp))

                // BOTON NIVEL
                Button(
                    onClick = {
                        nivel = when (nivel) {
                            "Principiante" -> "Intermedio"
                            "Intermedio" -> "Avanzado"
                            "Avanzado" -> "Experto"
                            else -> "Principiante"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Subir Nivel")
                }

                Button(
                    onClick = {
                        interesTecnologico = when (interesTecnologico) {
                            "Web Development" -> "Mobile Development"
                            "Mobile Development" -> "DataBase"
                            "DataBase" -> "Cloud Computing"
                            else -> "Web Development"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Intereses")
                }

                Spacer(modifier = Modifier.height(10.dp))

                // BOTON MODO OSCURO
                Button(
                    onClick = { darkMode = !darkMode },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (darkMode) "Modo Claro" else "Modo Oscuro"
                    )
                }

                // OCULTAR IMAGEN
                Button(
                    onClick = { mostrarFoto = !mostrarFoto },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text(if (mostrarFoto) "Ocultar Foto" else "Mostrar Foto")
                }

                //AUMENTAR TAMAÑO AVATAR
                Button(
                    onClick = { esAvatarGrande = !esAvatarGrande },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6200EE) // Color diferente para distinguir
                    )
                ) {
                    Text(if (esAvatarGrande) "Little Avatar" else "BIG Avatar")
                }

                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MiTarjetaComposeTheme {
        Greeting("Android")
    }
}