package com.adam9e96.adamroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.home.HomeScreen
import com.adam9e96.adamroid.navigation.NavGraph
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AdamroidTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavGraph()
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun HomePreview() {
    AdamroidTheme {
        HomeScreen(
            navController = rememberNavController()
        )
    }
}
