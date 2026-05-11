package com.example.viewpagerproject.pagger

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.example.viewpagerproject.components.CityList
import com.example.viewpagerproject.data.CityDataResources
import kotlinx.coroutines.launch

@Composable
fun CityTabCarousel() {
    val pagerState = rememberPagerState(pageCount = { 2 })
    val resources = CityDataResources()
    val scope = rememberCoroutineScope()

    // Nama untuk setiap Tab
    val tabs = listOf("Kota Dunia", "Destinasi Lokal")

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = pagerState.currentPage) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = { Text(text = title) }
                )
            }
        }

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