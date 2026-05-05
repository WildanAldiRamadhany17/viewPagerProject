package com.example.viewpagerproject.pagger

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.viewpagerproject.components.CityList
import com.example.viewpagerproject.data.CityDataResources

@Composable
fun CityTabCarousel() {
    val pagerState = rememberPagerState(pageCount = { 2 })
    val resources = CityDataResources()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            when (page) {
                0 -> CityList(cityList = resources.loadCities())
                1 -> CityList(cityList = resources.loadDestinasi())
            }
        }
    }
}