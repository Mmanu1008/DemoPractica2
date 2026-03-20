package com.example.demopractica2

import android.content.Intent
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.demopractica2.ui.theme.DemoPractica2Theme

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Log.v(TAG, "onCreate called")

        setContent {
            DemoPractica2Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    stringResource(id = R.string.app_name),
                                    color = Color.White,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            navigationIcon = {
                                IconButton(onClick = {
                                    Toast.makeText(this@MainActivity, "Menu click", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = "Menu",
                                        tint = Color.White
                                    )
                                }
                            },
                            actions = {
                                // Botón para Correo
                                IconButton(onClick = {
                                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                                        data = "mailto:ejemplo@correo.com".toUri()
                                        putExtra(Intent.EXTRA_SUBJECT, "Contacto desde mi App")
                                    }
                                    startActivity(intent)
                                }) {
                                    Icon(imageVector = Icons.Default.Email, contentDescription = "Email", tint = Color.White)
                                }

                                // Botón para Llamada
                                IconButton(onClick = {
                                    val intent = Intent(Intent.ACTION_DIAL, "tel:4491234567".toUri())
                                    startActivity(intent)
                                }) {
                                    Icon(imageVector = Icons.Default.Phone, contentDescription = "Llamar", tint = Color.Green)
                                }

                                // Botón para Web
                                IconButton(onClick = {
                                    val intent = Intent(Intent.ACTION_VIEW, "https://www.google.com".toUri())
                                    startActivity(intent)
                                }) {
                                    Icon(imageVector = Icons.Default.Share, contentDescription = "Web", tint = Color.Cyan)
                                }

                                // Menú de tres puntos
                                CustomDropdownMenu()
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color(0xFF0D1B2A)
                            )
                        )
                    }
                ) { innerPadding ->
                    MobileAppScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.v(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.v(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.v(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.v(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.v(TAG, "onDestroy") }
}

@Composable
fun CustomDropdownMenu() {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.padding(8.dp)) {
        IconButton(onClick = { expanded = !expanded }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Opciones",
                tint = Color.White
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color(0xFF1B263B))
        ) {
            // WhatsApp Web
            DropdownMenuItem(
                text = { Text("WhatsApp Web", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = Color(0xFF25D366)) },
                onClick = {
                    expanded = false
                    val intent = Intent(Intent.ACTION_VIEW, "https://web.whatsapp.com".toUri())
                    context.startActivity(intent)
                }
            )

            // Facebook Web
            DropdownMenuItem(
                text = { Text("Facebook Web", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Face, contentDescription = null, tint = Color(0xFF1877F2)) },
                onClick = {
                    expanded = false
                    val intent = Intent(Intent.ACTION_VIEW, "https://www.facebook.com".toUri())
                    context.startActivity(intent)
                }
            )

            // Divisor debajo de Facebook Web
            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))

            // Idioma
            DropdownMenuItem(
                text = { Text("Idioma", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Settings, contentDescription = null, tint = Color.LightGray) },
                trailingIcon = { Icon(Icons.Default.Info, contentDescription = null, tint = Color.Cyan, modifier = Modifier.size(18.dp)) },
                onClick = {
                    expanded = false
                    val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                    context.startActivity(intent)
                }
            )

            // Alarmas
            DropdownMenuItem(
                text = { Text("Alarmas", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.Yellow) },
                trailingIcon = { Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.Cyan, modifier = Modifier.size(18.dp)) },
                onClick = {
                    expanded = false
                    val intent = Intent(AlarmClock.ACTION_SHOW_ALARMS)
                    context.startActivity(intent)
                }
            )

            // Divisor debajo de Alarmas
            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))

            // Salir
            DropdownMenuItem(
                text = { Text("Salir", color = Color.White) },
                leadingIcon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null, tint = Color(0xFFFF5252)) },
                onClick = {
                    expanded = false
                    (context as? android.app.Activity)?.finish()
                }
            )
        }
    }
}

@Composable
fun MobileAppScreen(modifier: Modifier = Modifier) {
    val semestresIds = listOf(
        R.string.semestre1, R.string.semestre2, R.string.semestre3,
        R.string.semestre4, R.string.semestre5, R.string.semestre6, R.string.semestre7
    )

    val imagenes = listOf(
        R.drawable.mi_imagen2, R.drawable.mi_imagen3,
        R.drawable.mi_imagen4, R.drawable.mi_imagen5, R.drawable.mi_imagen6
    )

    var counter by rememberSaveable { mutableIntStateOf(0) }

    LazyColumn(
        modifier = modifier.fillMaxSize().background(Color(0xFF0D1B2A)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Image(
                painter = painterResource(id = R.drawable.mi_imagen),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(230.dp),
                contentScale = ContentScale.Crop
            )
        }

        item {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Like",
                    tint = Color.White,
                    modifier = Modifier.clickable { counter++ }
                )
                Text(text = " $counter", color = Color.White, fontSize = 18.sp)
            }
        }

        item {
            Text(
                text = stringResource(id = R.string.titulo_app),
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Text(
                text = stringResource(id = R.string.sistemas_operativos),
                color = Color.White,
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                fontWeight = FontWeight.SemiBold
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(imagenes) { img ->
                    Card(
                        modifier = Modifier.size(160.dp, 100.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Image(
                            painter = painterResource(id = img),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            contentDescription = null
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = stringResource(id = R.string.autor_nombre),
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 24.dp)
            )
        }

        items(semestresIds) { id ->
            Text(
                text = stringResource(id = id),
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth().padding(16.dp, 8.dp)
            )
        }

        item { Spacer(modifier = Modifier.height(40.dp)) }
    }
}
