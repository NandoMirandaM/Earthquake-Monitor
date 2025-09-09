package com.nandomiranda.earthquakemonitor.detail

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.nandomiranda.earthquakemonitor.Earthquake
import com.nandomiranda.earthquakemonitor.R
import com.nandomiranda.earthquakemonitor.databinding.ActivityDetailBinding
import java.text.SimpleDateFormat
import java.util.*

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EQ_KEY = "earthquake"
        private const val TIME_FORMAT = "dd/MMM/yyyy HH:mm:ss"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bundle = intent.extras!!
        val earthquake=bundle.getParcelable<Earthquake>(EQ_KEY)!!
        binding.mag.text= getString(R.string.magnitude_format, earthquake.magnitude)
        binding.eqLongitud.text= earthquake.longitud.toString()
        binding.eqLatitude.text= earthquake.latitude.toString()
        binding.eqPlace.text= earthquake.place
        setupTime(binding, earthquake)
    }

    private fun setupTime(binding: ActivityDetailBinding,
                          earthquake: Earthquake) {
        val dateFormat = SimpleDateFormat(TIME_FORMAT, Locale.getDefault())
        val date = Date(earthquake.time)
        binding.eqTime.text = dateFormat.format(date)
    }

}