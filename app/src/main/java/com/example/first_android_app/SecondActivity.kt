package com.example.first_android_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.first_android_app.ui.theme.First_Android_AppTheme

class SecondActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = intent.getStringExtra("message") ?: "Нет данных"

        setContent {
            First_Android_AppTheme {
                ShowMessage(message)
            }
        }
    }
}

@Composable
fun ShowMessage(text: String) = Text(text = text)