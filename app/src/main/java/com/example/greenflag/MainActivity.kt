package com.example.greenflag

import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenflag.ui.theme.GreenFlagTheme
import java.time.format.TextStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeScreen()
        }
    }
}


@Composable
@Preview
fun HomeScreen() {
    var currentScreen by rememberSaveable() { mutableStateOf(true) }

    if (currentScreen) {
        MyColumn(onNavigate = { currentScreen = false })


    } else {
        SecondScreen(onNavigate = { currentScreen = true })
    }
}

@Composable
fun MyColumn (onNavigate: () -> Unit){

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
                    onNavigate()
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

@Composable

fun SecondScreen(onNavigate: () -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var repeatPassword by rememberSaveable { mutableStateOf("") }

    var emailErrorMessage by remember { mutableStateOf("") }
    var passwordErrorMessage by remember { mutableStateOf("") }
    var repeatPasswordErrorMessage by remember { mutableStateOf("") }
    var isValidEmail by remember { mutableStateOf(false) }
    var isValidPassword by remember { mutableStateOf(false) }
    var isValidRepeatPassword by remember { mutableStateOf(false) }

    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(0.dp, 6.dp, 0.dp, 0.dp)
        , verticalArrangement = Arrangement.SpaceEvenly) {

        Column {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier) {
                    Text(
                        "<",
                        color = Color.Green,
                        fontSize = 50.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier
                            .padding(20.dp, 0.dp, 20.dp, 0.dp)
                            .clickable(onClick = onNavigate ))

                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "Create an account",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier.padding(10.dp, 14.dp, 0.dp, 0.dp)
                )
            }
            HorizontalDivider(
                modifier = Modifier.padding(top = 15.dp),
                thickness = 0.8.dp,
                color = Color.Gray
            )

            Column(modifier = Modifier.padding(20.dp, 35.dp, 0.dp, 0.dp)) {
                Column {
                    Text(
                        "Email address",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(0.dp, 0.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    TextField(
                        label = { Text("Enter your email address") },
                        value = email,
                        isError = isValidEmail,
                        onValueChange = { email = it },
                        supportingText = {
                            Text(
                                text = emailErrorMessage, // error message
                                color = MaterialTheme.colorScheme.error, // red color
                                fontSize = 12.sp, modifier = Modifier.background(Color.Transparent)
                            )
                        },
                        singleLine = true,
                        modifier = Modifier
                            .background(Color.Transparent))

                }
                Column(modifier = Modifier.padding(top = 30.dp)) {
                    Text(
                        "Password",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(0.dp, 0.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    TextField(
                        label = { Text("Enter your password") },
                        value = password,
                        isError = isValidPassword,
                        onValueChange = { password = it },
                        supportingText = {
                            Text(
                                text = passwordErrorMessage, // error message
                                color = MaterialTheme.colorScheme.error, // red color
                                fontSize = 12.sp, modifier = Modifier.background(Color.Transparent)
                            )
                        },
                        modifier = Modifier
                            .background(Color.Transparent)

                    )
                }
                Column(modifier = Modifier.padding(top = 30.dp)) {
                    Text(
                        "Repeat Password",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(0.dp, 0.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    TextField(
                        label = { Text("Confirm your password") },
                        value = repeatPassword,
                        isError = isValidRepeatPassword,
                        onValueChange = { repeatPassword = it },
                        supportingText = {
                            Text(
                                text = repeatPasswordErrorMessage, // error message
                                color = MaterialTheme.colorScheme.error, // red color
                                fontSize = 12.sp,

                                )
                        },
                        singleLine = true,
                        modifier = Modifier
                            .background(Color.Transparent)

                    )
                }

                Text("Your password should have a minimum of 8 characters and contain at least one number, one uppercase and one lower case letter. You can use special characters", fontSize = 20.sp, color = Color.White, modifier = Modifier.padding(top = 55.dp, end = 20.dp))


            }

            Button(onClick = {
                if (!isValidEmail(email)) {
                    isValidEmail = true
                    emailErrorMessage = "Please enter a valid email address"
                } else if (!isValidPassword(password)) {
                    isValidEmail = false
                    emailErrorMessage = ""
                    isValidPassword = true
                    passwordErrorMessage = "Please enter a valid password"
                } else if (password != repeatPassword) {
                    isValidEmail = false
                    emailErrorMessage = ""
                    isValidPassword = false
                    passwordErrorMessage = ""
                    isValidRepeatPassword = true
                    repeatPasswordErrorMessage = "Passwords do not match"
                } else {
                    isValidEmail = false
                    emailErrorMessage = ""
                    isValidPassword = false
                    passwordErrorMessage = ""
                    isValidRepeatPassword = false
                    repeatPasswordErrorMessage = ""
                    Toast.makeText(context, "Account created successfully", Toast.LENGTH_SHORT).show()
                }
            }, shape = RectangleShape, colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent), modifier = Modifier.padding(0.dp,100.dp,0.dp,0.dp) ) {
                Box() {
                    Image(painterResource(R.drawable.gradient_button_background), contentDescription = "gradient")
                    Text(
                        text = "Next",
                        fontSize = 24.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Black,
                        fontWeight = FontWeight.Thin,
                        modifier = Modifier.fillMaxWidth().padding(top = 11.dp)
                    )
                }
            }
        }

    }
}

@Composable
fun EmailInputField(isValid: Boolean) {

}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}


fun isValidEmail(email: String): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

fun isValidPassword(password: String): Boolean {
    // Regex explanation:
    // (?=.*[0-9])       -> at least one digit
    // (?=.*[a-z])       -> at least one lowercase
    // (?=.*[A-Z])       -> at least one uppercase
    // .{8,}             -> minimum 8 characters
    val passwordRegex = Regex("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$")
    return passwordRegex.matches(password)
}