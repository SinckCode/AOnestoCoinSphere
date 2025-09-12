package com.example.aonestocoinsphere

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.aonestocoinsphere.models.coins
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
                    CoinScreen(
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
fun CoinScreen(modifier: Modifier = Modifier){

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

            //Parte de las tarjetas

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

            //Lista de Coins

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()

            ) {
                items(coins){coin ->

                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 10.dp)
                            .background(color = Surface, shape = RoundedCornerShape(15.dp))
                            .padding(horizontal = 16.dp, vertical = 18.dp)
                    ) {


                        Column(
                            modifier = Modifier
                                .weight(1f)
                        ) {
                            Row(
                                modifier = Modifier

                            ) {
                                AsyncImage(
                                    model = coin.image,
                                    contentDescription = coin.coin,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                )
                                Text(text = coin.coin)
                                Text(text = coin.price)
                            }

                        }
                    }
                }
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