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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.domain.model.CountryModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryListScreen(
    viewModel: CountryListViewModel = hiltViewModel(),
    onCountryClick: (CountryModel) -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is CountryListEvent.ShowError -> { /* Handle single-use events */ }
            }
        }
    }

    Scaffold(
        topBar = { CountryListTopBar() }
    ) { paddingValues ->
        CountryListContent(
            state = state,
            paddingValues = paddingValues,
            onAction = { viewModel.handleAction(it) },
            onCountryClick = onCountryClick
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CountryListTopBar(modifier: Modifier = Modifier) {
    TopAppBar(
        title = { Text(stringResource(id = R.string.country_list_top_bar_title)) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier
    )
}

@Composable
private fun CountryListContent(
    modifier: Modifier = Modifier,
    state: CountryListState,
    paddingValues: PaddingValues,
    onAction: (CountryListAction) -> Unit,
    onCountryClick: (CountryModel) -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        when (state) {
            is CountryListState.Loading -> LoadingView()
            is CountryListState.Error -> ErrorView(
                message = state.errorMessage,
                onRetry = { onAction(CountryListAction.LoadCountries) }
            )
            is CountryListState.Success -> SuccessView(
                state = state,
                onAction = onAction,
                onCountryClick = onCountryClick
            )
        }
    }
}

@Composable
private fun SuccessView(
    modifier: Modifier = Modifier,
    state: CountryListState.Success,
    onAction: (CountryListAction) -> Unit,
    onCountryClick: (CountryModel) -> Unit
) {
    Column(modifier = modifier.fillMaxSize()) {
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
            .padding(16.dp),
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
        edgePadding = 16.dp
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
    onCountryClick: (CountryModel) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = countries,
            key = { it.commonName }
        ) { country ->
            CountryCard(
                country = country,
                onClick = { onCountryClick(country) }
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
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = country.flagUrl,
                contentDescription = country.commonName,
                modifier = Modifier
                    .size(60.dp, 40.dp)
                    .clip(RoundedCornerShape(4.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = country.commonName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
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
private fun LoadingView(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorView(
    modifier: Modifier = Modifier,
    message: String?,
    onRetry: () -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(id = R.string.country_list_error_title),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(message ?: "")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onRetry) {
                Text(stringResource(id = R.string.country_list_btn_retry))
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
    MaterialTheme {
        Scaffold(
            topBar = { CountryListTopBar() }
        ) { paddingValues ->
            CountryListContent(
                state = CountryListState.Success(
                    countries = CountryDummyData.mockCountries,
                    filteredCountries = CountryDummyData.mockCountries
                ),
                paddingValues = paddingValues,
                onAction = {},
                onCountryClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Loading State")
@Composable
private fun CountryListScreenLoadingPreview() {
    MaterialTheme {
        Scaffold(
            topBar = { CountryListTopBar() }
        ) { paddingValues ->
            CountryListContent(
                state = CountryListState.Loading,
                paddingValues = paddingValues,
                onAction = {},
                onCountryClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun CountryListScreenErrorPreview() {
    MaterialTheme {
        Scaffold(
            topBar = { CountryListTopBar() }
        ) { paddingValues ->
            CountryListContent(
                state = CountryListState.Error(errorMessage = "HTTP 500 Internal Server Error"),
                paddingValues = paddingValues,
                onAction = {},
                onCountryClick = {}
            )
        }
    }
}