package com.nandomiranda.earthquakemonitor.main

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.nandomiranda.earthquakemonitor.Earthquake
import com.nandomiranda.earthquakemonitor.api.ApiResponseStatus
import com.nandomiranda.earthquakemonitor.database.getDatabase
import kotlinx.coroutines.*
import java.net.UnknownHostException

private val TAG = MainViewModel::class.java.simpleName

class MainViewModel(application: Application): AndroidViewModel(application) {

    private val database = getDatabase(application)
    private val repository= MainRepository(database)

    private val _status = MutableLiveData<ApiResponseStatus>()
    val status: LiveData<ApiResponseStatus>
    get() = _status

    private var _eqList = MutableLiveData<MutableList<Earthquake>>()
    val eqList: LiveData<MutableList<Earthquake>>
        get()=_eqList

    init {
        reloadEarthquakesFromDb(true)
    }

   private fun reloadEarthquakes() {
        viewModelScope.launch {
            try {
                _status.value = ApiResponseStatus.LOADING
                _eqList.value = repository.fetchEarthquake(true)
                _status.value = ApiResponseStatus.DONE
            } catch (e: UnknownHostException) {
                _status.value = ApiResponseStatus.ERROR
                Log.d(TAG , "No Internet Connection." , e)
            }
        }
    }

    fun reloadEarthquakesFromDb(sortByMagnitude: Boolean) {
        viewModelScope.launch {
                _eqList.value = repository.fetchEarthquakeFromDb(sortByMagnitude)

            if (_eqList.value!!.isEmpty()){
                reloadEarthquakes()
            }

        }
    }

}