@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.mybook

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.mybook.ui.theme.MyBookTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyBookTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(title = { Text("MyBook — PDF Viewer") })
                    }
                ) { innerPadding ->
                    PdfViewerScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PdfViewerScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var pdfUri by remember { mutableStateOf<Uri?>(null) }
    var rendererRef by remember { mutableStateOf<PdfRenderer?>(null) }
    var parcelFileDescriptorRef by remember { mutableStateOf<ParcelFileDescriptor?>(null) }
    var pageCount by remember { mutableStateOf(0) }
    var currentPageIndex by rememberSaveable { mutableStateOf(0) }
    var pageBitmap by remember { mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null) }
    var scale by rememberSaveable { mutableStateOf(1f) } // zoom scale


    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        pdfUri = uri
    }

// Load PDF
    LaunchedEffect(pdfUri) {
        val uri = pdfUri ?: return@LaunchedEffect
        try { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (_: Exception) {}
        rendererRef?.close()
        parcelFileDescriptorRef?.close()
        rendererRef = null
        parcelFileDescriptorRef = null
        pageBitmap = null
        currentPageIndex = 0

        val pfd = context.contentResolver.openFileDescriptor(uri, "r") ?: return@LaunchedEffect
        parcelFileDescriptorRef = pfd
        try {
            val renderer = PdfRenderer(pfd)
            rendererRef = renderer
            pageCount = renderer.pageCount
        } catch (e: Exception) { Log.e("PdfViewer", "Error creating PdfRenderer", e) }
    }

// Render page
    LaunchedEffect(currentPageIndex, rendererRef) {
        val renderer = rendererRef ?: return@LaunchedEffect
        pageBitmap = renderPageToBitmap(renderer, currentPageIndex)
    }

    Column(modifier = modifier.padding(12.dp)) {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { launcher.launch(arrayOf("application/pdf")) }) { Text("Open PDF") }
            Text("Page ${if (pageCount == 0) 0 else currentPageIndex + 1} / $pageCount", modifier = Modifier.align(Alignment.CenterVertically))
        }

        Spacer(modifier = Modifier.height(8.dp))

        // PDF image with zoom
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            pageBitmap?.let {
                Image(
                    bitmap = it,
                    contentDescription = "PDF page",
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale
                        )
                )
            } ?: Text("No PDF opened", textAlign = TextAlign.Center)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Controls: Prev / Next / Zoom In / Zoom Out
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { if (currentPageIndex > 0) currentPageIndex-- }) { Text("Prev") }
            Button(onClick = { if (currentPageIndex < pageCount - 1) currentPageIndex++ }) { Text("Next") }
            Button(onClick = { scale += 0.25f }) { Text("Zoom +") }
            Button(onClick = { if (scale > 0.25f) scale -= 0.25f }) { Text("Zoom -") }
            Button(onClick = { scale = 1f }) { Text("Reset") }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            try { rendererRef?.close() } catch (_: Exception) {}
            try { parcelFileDescriptorRef?.close() } catch (_: Exception) {}
        }
    }


}

// Helper function to render a PDF page to ImageBitmap
suspend fun renderPageToBitmap(renderer: PdfRenderer, pageIndex: Int): androidx.compose.ui.graphics.ImageBitmap? {
    return withContext(Dispatchers.IO) {
        var page: PdfRenderer.Page? = null
        try {
            page = renderer.openPage(pageIndex)
            val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
            bitmap.asImageBitmap()
        } catch (e: Exception) {
            Log.e("PdfViewer", "Failed to render page", e)
            null
        } finally {
            page?.close()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PdfViewerPreview() {
    MyBookTheme {
        PdfViewerScreen()
    }
}
