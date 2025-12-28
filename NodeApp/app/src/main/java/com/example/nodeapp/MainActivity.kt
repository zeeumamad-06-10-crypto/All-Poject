import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nodeapp.ui.theme.NodeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NodeAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AllFun(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AllFun(modifier: Modifier = Modifier) {
    // State for checkbox
    var checked by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(16.dp)) {
        SharedPrefsToggle(
            text = "Enable Feature",
            value = checked,
            onValueChanged = { checked = it }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Simple()
    }
}

@Composable
fun SharedPrefsToggle(
    text: String,
    value: Boolean,
    onValueChanged: (Boolean) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text, modifier = Modifier.padding(end = 8.dp))
        Checkbox(checked = value, onCheckedChange = onValueChanged)
    }
}

@Composable
fun Simple(modifier: Modifier = Modifier) {
    Text("Hello", modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NodeAppTheme {
        AllFun()
    }
}
