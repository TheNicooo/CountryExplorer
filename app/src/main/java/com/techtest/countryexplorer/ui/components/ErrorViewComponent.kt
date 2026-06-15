package com.techtest.countryexplorer.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme

@Composable
fun ErrorViewComponent(
    modifier: Modifier = Modifier,
    message: String?,
    onRetry: () -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(
                start = dimensionResource(R.dimen.dimen_16),
                end = dimensionResource(R.dimen.dimen_16)
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.country_list_error_title),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(
                modifier = Modifier.height(dimensionResource(R.dimen.dimen_8))
            )
            Text(
                textAlign = TextAlign.Center,
                text = message.orEmpty()
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_16)))
            Button(onClick = onRetry) {
                Text(stringResource(id = R.string.country_list_btn_retry))
            }
        }
    }
}

@Preview(showBackground = true, name = "Global Error Component")
@Composable
private fun ErrorViewComponentPreview() {
    CountryExplorerTheme {
        ErrorViewComponent(
            message = "HTTP 500 Internal Server Error",
            onRetry = {}
        )
    }
}