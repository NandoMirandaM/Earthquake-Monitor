package com.nandomiranda.earthquakemonitor.api

import com.nandomiranda.earthquakemonitor.Earthquake
import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.moshi.MoshiConverterFactory


interface EqApiService {
    @GET("all_hour.geojson")
    suspend fun getLastHourEarthquake(): EqJsonResponse
    //suspend fun getLastHourEarthquake(): List<Earthquake>
}

private var retrofit = Retrofit.Builder()
    .baseUrl("https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/")
    .addConverterFactory(MoshiConverterFactory.create())
    //.addConverterFactory(GsonConverterFactory.create())
    .build()

var service: EqApiService = retrofit.create(EqApiService::class.java)