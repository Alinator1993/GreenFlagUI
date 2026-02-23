package com.example.greenflag

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenflag.ui.theme.GreenFlagTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyColumn()
        }
    }
}

@Composable
@Preview
fun MyColumn (){

    //var name: String by remember {mutableStateOf("")}
    Column(
        modifier = Modifier
            .background(Color.Black)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        val painter = painterResource(R.drawable.logo_green_flag)
        Image(
            painter = painter,
            contentDescription = "My image"
        )

        Spacer(modifier = Modifier.height(100.dp))

        Text("Green flag Customers can create an account to access",
            modifier = Modifier
                .size(250.dp),
            fontSize = 20.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            // Items inside the nested Row
            val tick = painterResource(R.drawable.tick)
            Image(
                painter = tick,
                contentDescription = "My Check"
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Car Health Updates",
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            // Items inside the nested Row
            val tick = painterResource(R.drawable.tick)
            Image(
                painter = tick,
                contentDescription = "My Check"
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Request a rescue online",
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            // Items inside the nested Row
            val tick = painterResource(R.drawable.tick)
            Image(
                painter = tick,
                contentDescription = "My Check"
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Policy Information",
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(300.dp))

        Box(
            modifier = Modifier
                .width(400.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .clickable {
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.gradient_button_background),
                contentDescription = "Create an account",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Text(
                "Create an account",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

}