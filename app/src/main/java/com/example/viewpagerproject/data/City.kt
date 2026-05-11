package com.example.viewpagerproject.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class City(
    val id: Int,
    @StringRes val nameResourcesId: Int,
    @DrawableRes val imageResourcesId: Int,
    @StringRes val descriptionResourcesId: Int? = null
)
/**
 * Jika ini dimaksudkan untuk kategori atau status loading,
 * pastikan penamaannya diawali huruf besar.
 */
data class DestinationCategory(
    val id: Int,
    val categoryName: String
)