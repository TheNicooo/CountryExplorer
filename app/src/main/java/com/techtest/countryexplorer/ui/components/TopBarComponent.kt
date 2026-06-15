package com.techtest.countryexplorer.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent(
    modifier: Modifier = Modifier,
    title: String,
    onNavigateBack: (() -> Unit)? = null
) {
    TopAppBar(
        modifier = modifier,
        title = { Text(title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        navigationIcon = {
            if (onNavigateBack != null) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        tint = Color.White,
                        contentDescription = stringResource(R.string.country_back)
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true, name = "Global TopBar Component")
@Composable
private fun TopBarComponentPreview() {
    CountryExplorerTheme {
        TopBarComponent(
            title = "Title"
        )
    }
}

@Preview(showBackground = true, name = "TopBar Component Variations")
@Composable
private fun TopBarComponentWithBackPreview() {
    CountryExplorerTheme {
        TopBarComponent(
            title = "Colombia",
            onNavigateBack = {}
        )
    }
}