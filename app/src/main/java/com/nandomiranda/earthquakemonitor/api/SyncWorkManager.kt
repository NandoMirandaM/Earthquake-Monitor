package com.nandomiranda.earthquakemonitor.api

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.nandomiranda.earthquakemonitor.database.getDatabase
import com.nandomiranda.earthquakemonitor.main.MainRepository

class SyncWorkManager(appContext: Context, params: WorkerParameters): CoroutineWorker(appContext,params) {

    companion object{
        const val WORK_NAME="SyncWorkManager"
    }

    private val database = getDatabase(appContext)
    private val repository= MainRepository(database)

    override suspend fun doWork(): Result {
        repository.fetchEarthquake(true)
        return Result.success()
    }
}