package com.nandomiranda.earthquakemonitor.main

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nandomiranda.earthquakemonitor.Earthquake
import com.nandomiranda.earthquakemonitor.R
import com.nandomiranda.earthquakemonitor.api.ApiResponseStatus
import com.nandomiranda.earthquakemonitor.api.WorkerUtil
import com.nandomiranda.earthquakemonitor.databinding.ActivityMainBinding
import com.nandomiranda.earthquakemonitor.detail.DetailActivity

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val recyclerView = binding.eqRecycler
        recyclerView.layoutManager = LinearLayoutManager(this)

        WorkerUtil.scheduleSync(this)

        viewModel = ViewModelProvider(this, MainViewModelFactory(application)).get(MainViewModel::class.java)

        val adapter= EqAdapter(this)
        recyclerView.adapter = adapter

        viewModel.eqList.observe(this, Observer {
                eqList:MutableList<Earthquake> ->
            adapter.submitList(eqList)
            handleEmptyView(eqList , binding)
        })

        viewModel.status.observe(this, Observer {
            apiResponseStatus : ApiResponseStatus ->
            if(apiResponseStatus == ApiResponseStatus.LOADING){
                binding.loading.visibility = View.VISIBLE
            }else if(apiResponseStatus == ApiResponseStatus.DONE){
                binding.loading.visibility = View.GONE
            }else if(apiResponseStatus == ApiResponseStatus.ERROR){
                binding.loading.visibility = View.GONE
            }
        })


        adapter.onItemClickListener = {
            openDetailActivity(it)
           // Toast.makeText(this,it.place, Toast.LENGTH_SHORT).show()

        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu,menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val itemId =item.itemId
        if (itemId == R.id.main_menu_sort_magnitude){
          viewModel.reloadEarthquakesFromDb(true)
        }else if(itemId== R.id.main_menu_sort_time){
            viewModel.reloadEarthquakesFromDb(false)
        }
        return super.onOptionsItemSelected(item)
    }

    private fun handleEmptyView(
        eqList: MutableList<Earthquake> ,
        binding: ActivityMainBinding
    ) {
        if (eqList.isEmpty()) {
            binding.eqEmptyView.visibility = View.VISIBLE
        } else {
            binding.eqEmptyView.visibility = View.GONE
        }
    }

    private fun openDetailActivity(earthquake: Earthquake) {
        val intent = Intent(this,DetailActivity::class.java)
        intent.putExtra(DetailActivity.EQ_KEY,earthquake)
        startActivity(intent)
    }

}