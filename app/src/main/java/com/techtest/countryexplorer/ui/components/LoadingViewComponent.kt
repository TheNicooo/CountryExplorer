package com.techtest.countryexplorer.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme

@Composable
fun LoadingViewComponent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true, name = "Global Loading Component")
@Composable
private fun LoadingViewComponentPreview() {
    CountryExplorerTheme {
        LoadingViewComponent()
    }
}