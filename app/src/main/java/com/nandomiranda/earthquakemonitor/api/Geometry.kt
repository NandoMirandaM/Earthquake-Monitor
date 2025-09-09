package com.nandomiranda.earthquakemonitor.api

class Geometry(private val coordinates: Array<Double>) {
    val Longitude: Double
    get()=coordinates[0]

    val latitude: Double
        get()=coordinates[1]
}