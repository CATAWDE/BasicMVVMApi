package com.example.practiceappmvvm.view

import android.app.Application
import com.example.practiceappmvvm.remote.MainApiService
import com.example.practiceappmvvm.repository.MainRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainApplication: Application() {

   lateinit var userRepository: MainRepository

    override fun onCreate() {
        super.onCreate()

        val retrofitInstance = Retrofit
            .Builder()
            .baseUrl("https://randomuser.me/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MainApiService::class.java)

        userRepository= MainRepository(retrofitInstance)

    }
}