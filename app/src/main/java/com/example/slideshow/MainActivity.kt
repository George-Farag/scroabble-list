package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.slideshow.ui.theme.SlideShowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlideShowTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WonderList(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun WonderList(modifier: Modifier = Modifier) {

    val wonders = listOf(
        Wonder(R.drawable.pyramids, "Great Pyramid of Giza"),
        Wonder(R.drawable.hanging_gardens, "Hanging Gardens of Babylon"),
        Wonder(R.drawable.lighthouse_of_alexandria, "Lighthouse of Alexandria"),
        Wonder(R.drawable.mausoleum_at_halicarnassus, "Mausoleum at Halicarnassus"),
        Wonder(R.drawable.zues_sculpture, "Statue of Zeus at Olympia"),
        Wonder(R.drawable.colossus_of_rhodes, "Colossus of Rhodes"),
        Wonder(R.drawable.ephesus, "Temple of Artemis at Ephesus"),
        Wonder(R.drawable.taj_mahal, "Taj Mahal"),
        Wonder(R.drawable.collesum, "The Collesum"),
        Wonder(R.drawable.wallofchina, "The Great Wall of China")
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(wonders) { wonder ->
            WonderCard(wonder)
        }
    }
}

@Composable
fun WonderCard(wonder: Wonder) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = wonder.imageRes),
                contentDescription = wonder.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = wonder.title,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewList() {
    SlideShowTheme {
        WonderList()
    }
}
