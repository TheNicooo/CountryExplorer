package com.techtest.countryexplorer.ui.screens.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.domain.model.CountryModel
import com.techtest.countryexplorer.ui.components.ErrorViewComponent
import com.techtest.countryexplorer.ui.components.LoadingViewComponent
import com.techtest.countryexplorer.ui.components.TopBarComponent
import com.techtest.countryexplorer.util.CountryDummyData
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme
import com.techtest.countryexplorer.ui.theme.White

@Composable
fun CountryListScreen(
    viewModel: CountryListViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState,
    onNavigateToDetail: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()

    when (val currentState = state) {
        is CountryListState.Loading -> LoadingViewComponent()
        is CountryListState.Error -> ErrorViewComponent(
            message = currentState.errorMessage,
            onRetry = { viewModel.handleAction(CountryListAction.LoadCountries) }
        )
        is CountryListState.Success -> CountryListContent(
            state = currentState,
            onAction = { viewModel.handleAction(it) },
            onCountryClick = onNavigateToDetail
        )
    }

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is CountryListEvent.ShowError -> {
                    snackbarHostState.showSnackbar(message = event.message)
                }
            }
        }
    }
}

@Composable
private fun CountryListContent(
    modifier: Modifier = Modifier,
    state: CountryListState.Success,
    onAction: (CountryListAction) -> Unit,
    onCountryClick: (String) -> Unit
) {
    Column(modifier = modifier.fillMaxSize()) {
        TopBarComponent(
            title = stringResource(id = R.string.country_list_top_bar_title)
        )
        SearchBar(
            query = state.searchQuery,
            onQueryChange = { onAction(CountryListAction.SearchQueryChanged(it)) }
        )
        RegionTabs(
            regions = state.regions,
            selectedRegion = state.selectedRegion,
            onRegionSelected = { onAction(CountryListAction.RegionSelected(it)) }
        )
        if (state.filteredCountries.isEmpty()) {
            EmptyStateView()
        } else {
            CountryList(
                countries = state.filteredCountries,
                onCountryClick = onCountryClick
            )
        }
    }
}

@Composable
private fun SearchBar(
    modifier: Modifier = Modifier,
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.dimen_16)),
        placeholder = { Text(stringResource(id = R.string.country_list_search_placeholder)) },
        singleLine = true
    )
}

@Composable
private fun RegionTabs(
    modifier: Modifier = Modifier,
    regions: List<String>,
    selectedRegion: String,
    onRegionSelected: (String) -> Unit
) {
    ScrollableTabRow(
        selectedTabIndex = regions.indexOf(selectedRegion).coerceAtLeast(0),
        modifier = modifier.fillMaxWidth(),
        edgePadding = dimensionResource(R.dimen.dimen_16)
    ) {
        regions.forEach { region ->
            Tab(
                selected = selectedRegion == region,
                onClick = { onRegionSelected(region) },
                text = { Text(region) }
            )
        }
    }
}

@Composable
private fun CountryList(
    modifier: Modifier = Modifier,
    countries: List<CountryModel>,
    onCountryClick: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(dimensionResource(R.dimen.dimen_16)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_12))
    ) {
        items(
            items = countries,
            key = { it.id }
        ) { country ->
            CountryCard(
                country = country,
                onClick = { onCountryClick(country.id) }
            )
        }
    }
}

@Composable
private fun CountryCard(
    modifier: Modifier = Modifier,
    country: CountryModel,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(R.dimen.dimen_2)
        ),
        shape = RoundedCornerShape(dimensionResource(R.dimen.dimen_12)),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.dimen_12)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = country.flagUrl,
                contentDescription = country.commonName,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.dimen_60),
                        dimensionResource(R.dimen.dimen_40)
                    )
                    .clip(RoundedCornerShape(
                        dimensionResource(R.dimen.dimen_40)
                    )),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.dimen_12)))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = country.commonName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_4)))
                Text(
                    text = country.capital,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(
                        id = R.string.country_list_population_format,
                        country.region,
                        country.formattedPopulation
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun EmptyStateView(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(stringResource(id = R.string.country_list_empty_state))
    }
}

@Preview(showBackground = true, name = "Success State")
@Composable
private fun CountryListScreenSuccessPreview() {
    CountryExplorerTheme {
        CountryListContent(
            state = CountryListState.Success(
                countries = CountryDummyData.mockCountries,
                filteredCountries = CountryDummyData.mockCountries
            ),
            onAction = {},
            onCountryClick = {}
        )
    }
}