package com.techtest.countryexplorer

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.techtest.countryexplorer.ui.navigation.AppNavigation
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme
import com.techtest.countryexplorer.data.network.NetworkHelper
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NetworkHelper.initialize(this)
        enableEdgeToEdge()
        setContent {
            val snackbarHostState = remember { SnackbarHostState() }
            CountryExplorerTheme {
                AppNavigation(snackbarHostState = snackbarHostState)
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true)
@Composable
fun FakeStorePreview() {
    val snackbarHostState = remember { SnackbarHostState() }
    CountryExplorerTheme {
        AppNavigation(snackbarHostState)
    }
}