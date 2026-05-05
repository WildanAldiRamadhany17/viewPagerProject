package com.example.viewpagerproject.pagger

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.viewpagerproject.components.CityList
import com.example.viewpagerproject.data.CityDataResources

@Composable
fun CityApp() {
    Column {
        CityTabCarousel() // viewpager
        CityList(cityList = CityDataResources().loadCities())
    }
}