package com.example.watchfaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.watchfaceui.ui.theme.WatchFaceUITheme
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WatchFaceUITheme {
                WatchFaceScreen()
            }
        }
    }
}

@Composable
fun WatchFaceScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.apple), // logo en drawable
                contentDescription = "Logo",
                modifier = Modifier
                    .size(100.dp)
            )

            val currentTime = remember { mutableStateOf(LocalDateTime.now()) }
            LaunchedEffect(Unit) {
                while (true) {
                    currentTime.value = LocalDateTime.now()
                    kotlinx.coroutines.delay(1000)
                }
            }

            Text(
                text = currentTime.value.format(DateTimeFormatter.ofPattern("HH:mm")),
                fontSize = 60.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = currentTime.value.format(DateTimeFormatter.ofPattern("EEEE, d MMMM")),
                fontSize = 20.sp,
                color = Color.LightGray
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Batería: 85%", // Simulado
                fontSize = 16.sp,
                color = Color.Gray
            )
        }
    }
}
