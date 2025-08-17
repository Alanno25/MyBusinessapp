package com.example.mybusinessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybusinessapp.ui.theme.MyBusinessappTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyBusinessappTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                }
            }
        }
    }
}

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Image(
            painter = painterResource(id = R.drawable.rigby), // 👈 ใช้ไอคอนจาก drawable
            contentDescription = "Phone",
            modifier = Modifier
                .size(120.dp)        // 👈 ลดขนาดไอคอน
                .padding(end = 8.dp)
        )
        Text(
            text = message,
            fontSize = 30.sp,
            lineHeight = 80.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
        )
        Text(
            text = from,
            color = Color.Green,
            fontSize = 26.sp,
            modifier = Modifier




        )
    }
}

@Composable
fun GreetingText2(tel: String, social: String, email:String, modifier: Modifier = Modifier) {

    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    )
    {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.phone_call), // 👈 ใช้ไอคอนจาก drawable
                contentDescription = "Phone",
                modifier = Modifier
                            .size(24.dp)        // 👈 ลดขนาดไอคอน
                            .padding(end = 8.dp)
            )
            Text(
                text = tel,
                fontSize = 20.sp,
                lineHeight = 40.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.user), // 👈 ไอคอน social
                contentDescription = "Social",
                modifier = Modifier
                    .size(24.dp)        // 👈 ลดขนาดไอคอน
                    .padding(end = 8.dp)
            )
            Text(
                text = social,
                fontSize = 20.sp,
                lineHeight = 40.sp,
                textAlign = TextAlign.Start,
                modifier = Modifier
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.envelope), // 👈 ไอคอน emai
                contentDescription = "Social",
                modifier = Modifier
                    .size(24.dp)        // 👈 ลดขนาดไอคอน
                    .padding(end = 8.dp)
            )
            Text(
                text = email,
                fontSize = 20.sp,
                lineHeight = 40.sp,
                textAlign = TextAlign.Start,
                modifier = Modifier
            )
        }
    }
}
@Composable
fun GreetingImage(message: String, from: String, tel:String,social:String,email:String, modifier: Modifier = Modifier) {

    Box(modifier) {
        Image(
            painter = painterResource(id = R.drawable.androidparty),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.5F
        )
        GreetingText(
            message = message,
            from = from,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 1.dp)
        )
        GreetingText2(
            tel = tel,
            social = social,
            email=email,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp)
        )
    }
}

@Preview(showBackground = false)
@Composable
private fun BusinessCardPreview() {
    MyBusinessappTheme {
        GreetingImage(
            stringResource(R.string.full_name_text),
            stringResource(R.string.title_text),
            tel = stringResource(R.string.tel_text),
            social = stringResource(R.string.social_text),
            email = stringResource(R.string.email_text)
        )
    }
}
