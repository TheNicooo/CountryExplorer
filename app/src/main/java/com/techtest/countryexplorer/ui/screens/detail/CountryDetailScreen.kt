package com.techtest.countryexplorer.ui.screens.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.ui.components.ErrorViewComponent
import com.techtest.countryexplorer.ui.components.FlagHeaderComponent
import com.techtest.countryexplorer.ui.components.InformationCardComponent
import com.techtest.countryexplorer.ui.components.LoadingViewComponent
import com.techtest.countryexplorer.ui.components.MapCardComponent
import com.techtest.countryexplorer.ui.components.TopBarComponent
import com.techtest.countryexplorer.ui.screens.list.CountryDummyData
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme
import com.techtest.countryexplorer.util.Constants.DEFAULT_EMPTY_STRING

@Composable
fun CountryDetailScreen(
    viewModel: CountryDetailViewModel = hiltViewModel(),
    countryId: String = DEFAULT_EMPTY_STRING,
    snackbarHostState: SnackbarHostState,
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(countryId) {
        if (countryId != DEFAULT_EMPTY_STRING) {
            viewModel.handleAction(CountryDetailAction.LoadCountryDetail(countryId))
        }
    }

    when (val currentState = state) {
        is CountryDetailState.Loading -> LoadingViewComponent()
        is CountryDetailState.Error -> ErrorViewComponent(
            message = currentState.message,
            onRetry = { viewModel.handleAction(CountryDetailAction.RetryLoad) }
        )
        is CountryDetailState.Success -> CountryDetailContent(
            state = currentState,
            onAction = { viewModel.handleAction(it) },
            onNavigateBack = onNavigateBack
        )
    }
    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is CountryDetailEvent.ShowError -> {
                    snackbarHostState.showSnackbar(message = event.message)
                }
                is CountryDetailEvent.NavigateBack -> {
                    onNavigateBack()
                }
            }
        }
    }
}

@Composable
private fun CountryDetailContent(
    modifier: Modifier = Modifier,
    state: CountryDetailState.Success,
    onAction: (CountryDetailAction) -> Unit,
    onNavigateBack: () -> Unit
) {
    val country = state.countryDetail
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_16))
    ) {
        TopBarComponent(
            title = country.commonName,
            onNavigateBack = { onNavigateBack() }
        )
        MapCardComponent(
            modifier = Modifier.padding(
                start = dimensionResource(R.dimen.dimen_16),
                end = dimensionResource(R.dimen.dimen_16)
            ),
            latitude = country.latitude,
            longitude = country.longitude,
            countryName = country.commonName,
            onMapSuccess = { onAction(CountryDetailAction.MapInitializationSuccess) },
            onMapFailure = { onAction(CountryDetailAction.MapInitializationFailed) }
        )
        FlagHeaderComponent(
            modifier = Modifier.padding(
                start = dimensionResource(R.dimen.dimen_16),
                end = dimensionResource(R.dimen.dimen_16)
            ),
            flagUrl = country.flagUrl,
            contentDescription = country.officialName
        )
        InformationCardComponent(
            modifier = Modifier.padding(
                start = dimensionResource(R.dimen.dimen_16),
                end = dimensionResource(R.dimen.dimen_16)
            ),
            country = country
        )
    }
}

@Preview(showBackground = true, name = "Detail Screen Success State")
@Composable
private fun CountryDetailScreenSuccessPreview() {
    CountryExplorerTheme {
        CountryDetailContent(
            state = CountryDetailState.Success(
                countryDetail = CountryDummyData.mockCountries.first()
            ),
            onAction = {},
            onNavigateBack = {}
        )
    }
}