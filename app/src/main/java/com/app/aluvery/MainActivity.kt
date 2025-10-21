package com.app.aluvery

import android.content.res.Configuration
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.os.Bundle
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.aluvery.ui.theme.AluveryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AluveryTheme {
                Surface {

                    FirstComposable("Hello World!")
                }
            }
        }
    }
}

@Composable
fun FirstComposable(text: String, modifier: Modifier = Modifier) {
    Text(text = text)
    Text(text = "Segundo texto $text")
}

@Preview(
    name = "TextPreview",
    heightDp = 100,
    widthDp = 300,
    showBackground = true
)
@Composable
private fun FirstComposablePreview() {
    AluveryTheme {
        Surface {
            FirstComposable("TESTE")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CustomLayout() {
    Column{
        Text("TextoUm")
        Text("TextoDois")

        Row{
            Text("TextoTres")
            Text("TextoQuatro")

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ColumnPreview() {
    Column{
        Text("TextoUm")
        Text("TextoDois")
    }
}

@Preview(showBackground = true)
@Composable
private fun RowPreview() {
    Row{
        Text("TextoUm")
        Text("TextoDois")
    }
}

@Preview(showBackground = true)
@Composable
private fun BoxPreview() {
    Box{
        Text("TextoUm")
        Text("TextoDois")
    }
}

