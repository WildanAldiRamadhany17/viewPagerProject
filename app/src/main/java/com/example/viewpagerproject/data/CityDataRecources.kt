package com.example.viewpagerproject.data

import com.example.viewpagerproject.R

class CityDataResources {
    fun loadCities(): List<City> {
        return listOf(
            City(id = 1, nameResourcesId = R.string.spain, imageResourcesId = R.drawable.spain),
            City(id = 2, nameResourcesId = R.string.new_york, imageResourcesId = R.drawable.newyork),
            City(id = 3, nameResourcesId = R.string.tokyo, imageResourcesId = R.drawable.tokyo),
            City(id = 4, nameResourcesId = R.string.switzerland, imageResourcesId = R.drawable.switzerland),
            City(id = 5, nameResourcesId = R.string.Singaphore, imageResourcesId = R.drawable.singapore),
            City(id = 6, nameResourcesId = R.string.paris, imageResourcesId = R.drawable.paris)
        )
    }

    fun loadDestinasi(): List<City> {
        return listOf(
            City(id = 7, nameResourcesId = R.string.Bromo, imageResourcesId = R.drawable.bromo),
            City(id = 8, nameResourcesId = R.string.Parangtritis, imageResourcesId = R.drawable.parangtritis),
            City(id = 9, nameResourcesId = R.string.Coban_rondo, imageResourcesId = R.drawable.cobanrondo),
            City(id = 10, nameResourcesId = R.string.Candi_badut, imageResourcesId = R.drawable.candibadut),
            City(id = 11, nameResourcesId = R.string.Sumber_maron, imageResourcesId = R.drawable.sumbermaron),
            City(id = 12, nameResourcesId = R.string.jodipan, imageResourcesId = R.drawable.jodipan),
            City(id = 13, nameResourcesId = R.string.cangar, imageResourcesId = R.drawable.cangar),
            City(id = 14, nameResourcesId = R.string.paradise, imageResourcesId = R.drawable.paradise),
            City(id = 15, nameResourcesId = R.string.teh, imageResourcesId = R.drawable.teh),
            City(id = 16, nameResourcesId = R.string.arjuna, imageResourcesId = R.drawable.arjuna)
        )
    }
}