package com.example.aonestocoinsphere

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
                Scaffold(containerColor = Background) { innerPadding ->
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
                .padding(start = 20.dp, top = 30.dp, end = 20.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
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


        }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp, top = 10.dp, start = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "#   Name",
                    color = TextDim,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 12.sp
                )
                Spacer(Modifier.weight(1f))
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Price",
                        color = TextDim,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 12.sp
                    )
                }
            }
            Divider(color = Surface.copy(alpha = 0.6f), thickness = 3.dp)


        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {




            itemsIndexed(coins) { index, coin ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Surface, shape = RoundedCornerShape(15.dp))
                        .padding(horizontal = 16.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = (index + 1).toString(),
                        color = TextDim,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.width(24.dp)
                    )


                    AsyncImage(
                        model = coin.image,
                        contentDescription = coin.coin,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                    )

                    Spacer(Modifier.width(12.dp))


                    Text(
                        text = coin.coin,
                        color = TextMain,
                        modifier = Modifier.weight(1f)
                    )


                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Text(
                            text = coin.price,
                            color = TextMain
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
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