package com.example.practiceappmvvm.view

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practiceappmvvm.R
import com.example.practiceappmvvm.databinding.ActivityMainBinding
import com.example.practiceappmvvm.model.ItemData
import com.example.practiceappmvvm.viewmodel.MainViewModel
import com.example.practiceappmvvm.viewmodel.MainViewmodelFactory

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    private val vm: MainViewModel by viewModels {
        MainViewmodelFactory((application as MainApplication).userRepository)
    }

    var adapter = MainAdapter()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //setContentView(R.layout.activity_main)

        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.vmList.adapter= adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        observeCall()
    }

    fun observeCall(){
        vm.data.observe(this){
            adapter.getData(it as MutableList<ItemData>)
            Log.d("repsonse size :: ", "" + it.size)
        }
    }
}