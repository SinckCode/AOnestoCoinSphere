package com.example.aonestocoinsphere

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aonestocoinsphere.ui.theme.AOnestoCoinSphereTheme
import com.example.aonestocoinsphere.ui.theme.Background
import com.example.aonestocoinsphere.ui.theme.Surface
import com.example.aonestocoinsphere.ui.theme.TextDim
import com.example.aonestocoinsphere.ui.theme.TextMain

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AOnestoCoinSphereTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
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

@Composable
fun CoinScreen(){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 20.dp, top = 30.dp, end = 20.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {

            Text(
                text = "CoinSphere",
                color = TextMain
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Surface, shape = RoundedCornerShape(15.dp))
                    .padding(horizontal = 16.dp, vertical = 18.dp)

            ) {
                Text(
                    text = "Global Market Cap",
                    color = TextDim,
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    text = "$2.18T",
                    color = TextMain,
                    style = MaterialTheme.typography.titleMedium
                )

            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Surface, shape = RoundedCornerShape(15.dp))
                    .padding(horizontal = 16.dp, vertical = 18.dp)

            ) {
                Text(
                    text = "Fear & Greed",
                    color = TextDim,
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    text = "Neutral (54)",
                    color = TextMain,
                    style = MaterialTheme.typography.titleMedium
                )

            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Surface, shape = RoundedCornerShape(15.dp))
                    .padding(horizontal = 16.dp, vertical = 18.dp)

            ) {
                Text(
                    text = "Altcoin Season",
                    color = TextDim,
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    text = "No",
                    color = TextMain,
                    style = MaterialTheme.typography.titleMedium
                )

            }



        }

    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    AOnestoCoinSphereTheme {
        CoinScreen()
    }
}