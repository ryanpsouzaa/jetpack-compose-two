package com.app.aluvery.challenges

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.aluvery.ui.theme.AluveryTheme

class ChallengeOne : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AluveryTheme {
                Surface {

                }
            }
        }
    }
}

@Preview
@Composable
fun ComponentsChallenge() {
    Row(Modifier
        .fillMaxWidth()
        .height(150.dp)
    ) {
        Box(Modifier
            .background(Color.Blue)
            .width(100.dp)
            .fillMaxHeight()
        )

        Column(Modifier.background(Color.White)
            .fillMaxHeight()
        ) {
            Text(text = "Test 1",
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp))
            Text(text = "Test 2",
                Modifier
                    .padding(16.dp))
        }
    }

}