package com.example.viewpagerproject.data
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class City(
    val id: Int,
    @StringRes val nameResourcesId: Int,
    @DrawableRes val imageResourcesId: Int,

)

data class loadDestinasi (
    val id: Int,

)
