package com.techtest.countryexplorer.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.dimensionResource
import com.techtest.countryexplorer.R
import com.techtest.countryexplorer.ui.theme.ForeverRed
import com.techtest.countryexplorer.ui.theme.tagButton

@Composable
fun SnackBarComponent(
    snackbarHostState: SnackbarHostState,
    shape: Shape = RoundedCornerShape(dimensionResource(id = R.dimen.dimen_8))
) {
    SnackbarHost(
        hostState = snackbarHostState,
        snackbar = { snackbarData ->
            Snackbar(
                modifier = Modifier.padding(dimensionResource(id = R.dimen.dimen_8)),
                containerColor = ForeverRed,
                contentColor = ForeverRed,
                shape = shape,
            ) {
                Text(text = snackbarData.visuals.message, style = tagButton)
            }
        }
    )
}