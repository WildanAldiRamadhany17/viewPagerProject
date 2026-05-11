package com.example.viewpagerproject.pagger

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.viewpagerproject.components.CityList
import com.example.viewpagerproject.data.CityDataResources

@Composable
fun CityApp() {
    val resources = CityDataResources()

    Column(modifier = Modifier.fillMaxSize()) {
        CityTabCarousel()
        CityList(cityList = resources.loadCities())
    }
}