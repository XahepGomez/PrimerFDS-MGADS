package co.edu.unab.basicoapp

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Mi nombre es Xahep Gomez",
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 8.dp)
                .border(width = 5.dp, color = Color.Red)
                .background(Color.Cyan)
                .padding(all = 8.dp)
        )
        Text(
            text = "Mi nombre es Xahep Gomez",
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 8.dp)
                .border(width = 5.dp, color = Color.Red)
                .background(Color.Magenta)
                .padding(all = 8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "inico",
                color = Color.White,
                modifier = Modifier
                    .background(Color.Blue)
                    .padding(8.dp)
            )
            Text(
                text = "inico", modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )
            Text(
                text = "inico", modifier = Modifier
                    .background(Color.Yellow)
                    .padding(8.dp)
            )
        }
        Spacer(modifier = Modifier.height(15.dp))
        Image(
            painter = painterResource(R.drawable.el_bicho),
            contentDescription = "EL BICHO. SIUUU",
            modifier = Modifier.width(200.dp).height(200.dp).clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(15.dp))
        TextField(value = "", onValueChange = {}, label = {Text(text = "Nombre de usuario")})
        Row() {
            Button(onClick = {}) {
                Text(text = "Guardar")
            }
            FilledTonalButton(onClick = {}) {
                Text(text = "Cancelar")
            }
        }
    }

}