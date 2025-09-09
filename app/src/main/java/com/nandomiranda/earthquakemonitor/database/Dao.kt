package com.nandomiranda.earthquakemonitor.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nandomiranda.earthquakemonitor.Earthquake

@Dao
interface Dao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insetAll(eqList : MutableList<Earthquake>)

    @Query("Select * From earthquakes")
    fun getEarthquake(): MutableList<Earthquake>

    @Query("Select * From earthquakes order by magnitude ASC")
    fun getEarthquakeByMagnitude(): MutableList<Earthquake>
}