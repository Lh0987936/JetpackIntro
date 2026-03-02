package edu.otc.jetpackcomposeintro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.otc.jetpackcomposeintro.ui.theme.JetpackComposeIntroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp(name="Stitch")
        }
    }

    @Composable
    fun MyApp(name:String){
        Column(modifier = Modifier.padding(16.dp)) {
            Text("WOOOOOOOOOOOOO YAYYYYY")
            Spacer(modifier = Modifier.height(12.dp))
            Text("YAAAYAYAYAYAYAYAYAYYAY WAHOOOOOO " + name)
        }
    }
}

