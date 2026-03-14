package com.example.agrihear

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.agrihear.ui.theme.AgriHearTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AgriHearTheme {
                CropScreen()
            }
        }
    }
}

@Composable
fun CropScreen() {

    val context = LocalContext.current

    var cropName by remember { mutableStateOf("") }
    var advice by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var pest by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "🌾 AgriHear - Smart Farming Assistant",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = cropName,
            onValueChange = { cropName = it },
            label = { Text("Enter Crop Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                try {
                    advice = DataManager.getCropAdvice(context, cropName.lowercase())
                    price = DataManager.getMarketPrice(context, cropName.lowercase())
                    pest = DataManager.getPestAlert(context, cropName.lowercase())
                } catch (e: Exception) {
                    advice = "Crop not found"
                    price = ""
                    pest = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Get Information")
        }

        Spacer(modifier = Modifier.height(30.dp))

        if (advice.isNotEmpty()) {
            Text("🌱 Crop Advice:")
            Text(advice)
        }

        Spacer(modifier = Modifier.height(15.dp))

        if (price.isNotEmpty()) {
            Text("💰 Market Price:")
            Text(price)
        }

        Spacer(modifier = Modifier.height(15.dp))

        if (pest.isNotEmpty()) {
            Text("🐛 Pest Alert:")
            Text(pest)
        }
    }
}