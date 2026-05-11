package com.example.viewpagerproject.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.viewpagerproject.data.City

@Composable
fun CityList(
    cityList: List<City>,
    headerContent: @Composable (() -> Unit)? = null
) {
    LazyColumn(
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (headerContent != null) {
            item {
                headerContent()
            }
        }

        items(cityList) { city ->
            CityCard(city = city)
        }
    }
}