package com.nandomiranda.earthquakemonitor.main

import androidx.lifecycle.LiveData
import com.nandomiranda.earthquakemonitor.Earthquake
import com.nandomiranda.earthquakemonitor.api.EqJsonResponse
import com.nandomiranda.earthquakemonitor.api.service
import com.nandomiranda.earthquakemonitor.database.EqDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainRepository(private val database : EqDatabase) {

    suspend fun fetchEarthquake(sortByMagnitude: Boolean): MutableList<Earthquake> {
        return withContext(Dispatchers.IO) {
            val eqJsonResponse = service.getLastHourEarthquake()
            val eqList = parseEqResult(eqJsonResponse)
            database.eqDao.insetAll(eqList)

            fetchEarthquakeFromDb(sortByMagnitude)
        }
    }

    suspend fun fetchEarthquakeFromDb(sortByMagnitude: Boolean): MutableList<Earthquake> {
        return withContext(Dispatchers.IO) {
            if (sortByMagnitude) {
                database.eqDao.getEarthquakeByMagnitude()
            } else {
                database.eqDao.getEarthquake()
            }
        }
    }

    private fun parseEqResult(eqJsonResponse: EqJsonResponse): MutableList<Earthquake> {
        val eqList= mutableListOf<Earthquake>()
        val featuresList = eqJsonResponse.features

        for(features in featuresList){
            val properties=features.properties

            val id= features.id
            val magnitude= properties.mag
            val place= properties.place
            val time= properties.time

            val geometry = features.geometry
            val longitude = geometry.Longitude
            val latitude = geometry.latitude

            eqList.add(Earthquake(id,place,magnitude,time,longitude,latitude))
        }

        return eqList
    }
}