package com.adam9e96.adamroid.chapter.chapter3_list

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.chapter.chapter3_list.navi.Ch3NavGraph
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

@Composable
fun Chapter3Screen3(navController: NavController) {
    Ch3NavGraph()
}

@Preview(showBackground = true)
@Composable
fun Chapter3Screen3Preview() {
    AdamroidTheme {
        Ch3NavGraph(
            navController = rememberNavController()
        )
    }
}
