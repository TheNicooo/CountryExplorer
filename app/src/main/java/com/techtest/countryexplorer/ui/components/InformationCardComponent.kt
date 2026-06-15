package com.techtest.countryexplorer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.domain.model.CountryModel
import com.techtest.countryexplorer.util.CountryDummyData

@Composable
fun InformationCardComponent(
    modifier: Modifier = Modifier,
    country: CountryModel
) {
    val languagesFormatted = country.languages.joinToString(", ")
    val currenciesFormatted = country.currencies.joinToString(", ")
    val timezonesFormatted = country.timezones.joinToString(", ")
    val bordersFormatted = if (country.borders.isNotEmpty()) {
        country.borders.joinToString(", ")
    } else {
        stringResource(R.string.country_detail_no_borders)
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(dimensionResource(R.dimen.dimen_12)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.dimen_16)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_8))
        ) {
            Text(
                text = country.officialName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_4)))
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_capital),
                value = country.capital
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_region),
                value = country.region
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_subregion),
                value = country.subregion
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_population),
                value = country.formattedPopulation
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_area),
                value = country.formattedArea
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_languages),
                value = languagesFormatted
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_currencies),
                value = currenciesFormatted
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_timezones),
                value = timezonesFormatted
            )
            DetailRowComponent(
                label = stringResource(R.string.country_detail_label_borders),
                value = bordersFormatted
            )
        }
    }
}

@Composable
private fun DetailRowComponent(
    modifier: Modifier = Modifier,
    label: String,
    value: String
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            modifier = Modifier.weight(1.2f),
            text = label,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            modifier = Modifier.weight(1.3f),
            text = value,
            textAlign = TextAlign.End,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true, name = "Information Card Component")
@Composable
private fun InformationCardComponentPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier.padding(
                dimensionResource(R.dimen.dimen_16)
            )
        ) {
            InformationCardComponent(
                country = CountryDummyData.mockCountries.first()
            )
        }
    }
}