//MARIO RUBY ARIESUSANDI / 0706012410028 / VISUAL PROGRAMMING A

package com.mario.week2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mario.week2.ui.theme.Week2Theme
import com.mario.week2.ui.view.Soal1View

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Soal1View(
                        modifier = Modifier.padding(
                            paddingValues = innerPadding
                        )
                    )

                    /*Soal2View(
                        modifier = Modifier.padding(
                            paddingValues = innerPadding
                        )
                    )

                    Soal3View(
                        modifier = Modifier.padding(
                            paddingValues = innerPadding
                        )
                    )

                    Soal4View(
                        modifier = Modifier.padding(
                            paddingValues = innerPadding
                        )
                    )*/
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Week2Theme {
        Greeting("Android")
    }
}