package com.example.viewpagerproject.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.viewpagerproject.data.City

@Composable
fun CityCard(
    city: City,
    modifier: Modifier = Modifier // Improvement: Tambahkan parameter modifier
) {
    Card(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp), // Membuat sudut lebih melengkung modern
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = city.imageResourcesId),
                contentDescription = stringResource(id = city.nameResourcesId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp) // Sedikit lebih tinggi agar visual lebih puas
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(id = city.nameResourcesId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall // HeadlineSmall biasanya lebih proporsional untuk Card
            )
        }
    }
}