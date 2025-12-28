import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.newpdf.Routes
import com.example.newpdf.getBooksFromAssets

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListScreen(navController: NavController) {
    val context = LocalContext.current
    val books = remember { getBooksFromAssets(context) }

    Scaffold(topBar = { TopAppBar(title = { Text("E-Book Library") }) }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(books) { book ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            navController.navigate(
                                "${Routes.BOOK_READER}/${Uri.encode(book.fileName)}"
                            )
                        }
                ) {
                    Text(text = book.name, modifier = Modifier.padding(16.dp), fontSize = 18.sp)
                }
            }
        }
    }
}
