package com.example.appnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appnavigation.ui.theme.AppNavigationTheme

// Data class for list items
data class ImageItem(
    val title: String,
    val description: String,
    val imageRes: Int
)

// Sample image list
val imageList = listOf(
    ImageItem("Image 1", "Description for image 1", R.drawable.pic1),
    ImageItem("Image 2", "Description for image 2", R.drawable.pic2),
    ImageItem("Image 3", "Description for image 3", R.drawable.pic3),
    ImageItem("Image 4", "Description for image 4", R.drawable.pic4),
    ImageItem("Image 5", "Description for image 5", R.drawable.pic5),
    ImageItem("Image 6", "Description for image 6", R.drawable.pic6),
    ImageItem("Image 7", "Description for image 7", R.drawable.pic7),
    ImageItem("Image 8", "Description for image 8", R.drawable.pic8),
    ImageItem("Image 9", "Description for image 9", R.drawable.pic9),
    ImageItem("Image 10", "Description for image 10", R.drawable.pic10)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigationTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") { HomePage(navController) }
                    composable("contact") { ContactPage(navController) }
                }
            }
        }
    }
}

// Home page with scrollable list
@Composable
fun HomePage(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home Page") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("contact") }) {
                Text("Go")
            }
        }
    ) { paddingValues ->
        ImageListScreen(
            items = imageList,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        )
    }
}

// Contact page with back arrow
@Composable
fun ContactPage(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contact Page") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.arrow),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.pic1),
                contentDescription = "Contact Picture",
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Name: argentina")
        }
    }
}

// Scrollable image list
@Composable
fun ImageListScreen(
    items: List<ImageItem>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            ImageListItem(item)
        }
    }
}

// Single item row
@Composable
fun ImageListItem(item: ImageItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = item.title,
            modifier = Modifier.size(80.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(item.title)
            Text(item.description)
        }
    }
}
