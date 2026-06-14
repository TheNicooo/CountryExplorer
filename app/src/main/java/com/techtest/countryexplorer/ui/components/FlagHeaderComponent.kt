package com.techtest.countryexplorer.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.ui.screens.list.CountryDummyData
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme

@Composable
fun FlagHeaderComponent(
    modifier: Modifier = Modifier,
    flagUrl: String,
    contentDescription: String
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(R.dimen.dimen_4)
        ),
        shape = RoundedCornerShape(dimensionResource(R.dimen.dimen_12))
    ) {
        AsyncImage(
            model = flagUrl,
            contentDescription = contentDescription,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.dimen_180)),
            contentScale = ContentScale.Crop
        )
    }
}

@Preview(showBackground = true, name = "Flag Header Component")
@Composable
private fun FlagHeaderComponentPreview() {
    CountryExplorerTheme {
        Box(modifier = Modifier.padding(
            dimensionResource(R.dimen.dimen_16)
        )) {
            FlagHeaderComponent(
                flagUrl = CountryDummyData.mockCountries.first().flagUrl,
                contentDescription = CountryDummyData.mockCountries.first().officialName
            )
        }
    }
}