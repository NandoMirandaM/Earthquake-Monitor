package com.nandomiranda.earthquakemonitor.database

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import com.nandomiranda.earthquakemonitor.Earthquake
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.internal.synchronized

@Database(entities = [Earthquake::class], version = 1)
abstract class EqDatabase : RoomDatabase(){
    abstract val eqDao : Dao
}

private lateinit var INSTANCE: EqDatabase

@OptIn(InternalCoroutinesApi::class)
fun getDatabase(context: Context) : EqDatabase{
    synchronized(EqDatabase::class.java){
        if (!::INSTANCE.isInitialized){
            INSTANCE = Room.databaseBuilder(
                context.applicationContext,
                EqDatabase::class.java,
                "earthquake_db"
            ).build()
        }
        return INSTANCE
    }
}