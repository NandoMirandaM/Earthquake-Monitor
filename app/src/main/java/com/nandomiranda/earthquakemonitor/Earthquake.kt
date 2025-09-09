package com.nandomiranda.earthquakemonitor

import androidx.room.Entity
import androidx.room.PrimaryKey
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "earthquakes")
data class Earthquake(@PrimaryKey val id:String , val place: String , val magnitude: Double ,
                      val time: Long , val longitud: Double , val latitude: Double ) :
    Parcelable