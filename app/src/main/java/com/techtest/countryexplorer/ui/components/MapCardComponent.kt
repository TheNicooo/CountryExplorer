package com.techtest.countryexplorer.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.ui.screens.list.CountryDummyData
import com.techtest.countryexplorer.ui.theme.CountryExplorerTheme

@Composable
fun MapCardComponent(
    modifier: Modifier = Modifier,
    latitude: Double,
    longitude: Double,
    countryName: String,
    onMapSuccess: () -> Unit,
    onMapFailure: () -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }
    val countryLocation = remember(latitude, longitude) { LatLng(latitude, longitude) }
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(countryLocation, 5f)
    }
    LaunchedEffect(countryLocation) {
        cameraPositionState.position = CameraPosition.fromLatLngZoom(
            countryLocation,
            5f
        )
    }
    val mapCardModifier = if (isExpanded) {
        Modifier
            .fillMaxSize()
            .zIndex(1f)
    } else {
        modifier.fillMaxWidth()
            .height(
                dimensionResource(R.dimen.dimen_200)
            )
    }

    Column(
        modifier = if (isExpanded) Modifier.fillMaxSize() else Modifier.fillMaxWidth(),
        verticalArrangement = if (isExpanded) Arrangement.Top else Arrangement.spacedBy(dimensionResource(R.dimen.dimen_8))
    ) {
        if (isExpanded.not()) {
            Text(
                text = stringResource(R.string.country_detail_map_description),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Card(
            modifier = mapCardModifier
                .animateContentSize(animationSpec = tween(durationMillis = 300))
                .clickable { isExpanded = !isExpanded },
            shape = RoundedCornerShape(
                if (isExpanded) dimensionResource(R.dimen.dimen_zero) else dimensionResource(R.dimen.dimen_12)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = if (isExpanded) {
                    dimensionResource(R.dimen.dimen_zero)
                } else {
                    dimensionResource(R.dimen.dimen_2)
                }
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    uiSettings = MapUiSettings(
                        zoomControlsEnabled = isExpanded,
                        myLocationButtonEnabled = false
                    ),
                    onMapLoaded = onMapSuccess
                ) {
                    Marker(
                        state = MarkerState(position = countryLocation),
                        title = countryName
                    )
                }
                Text(
                    text = if (isExpanded) {
                        stringResource(id = R.string.country_detail_map_click_to_collapse)
                    } else {
                        stringResource(id = R.string.country_detail_map_click_to_expand)
                    },
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(dimensionResource(R.dimen.dimen_8))
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Map Card Component")
@Composable
private fun MapCardComponentPreview() {
    CountryExplorerTheme {
        Box(modifier = Modifier.padding(dimensionResource(R.dimen.dimen_16))) {
            MapCardComponent(
                latitude = CountryDummyData.mockCountries.first().latitude,
                longitude = CountryDummyData.mockCountries.first().longitude,
                countryName = CountryDummyData.mockCountries.first().commonName,
                onMapSuccess = {},
                onMapFailure = {}
            )
        }
    }
}