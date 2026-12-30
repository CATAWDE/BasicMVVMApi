package com.example.practiceappmvvm.remote

import com.example.practiceappmvvm.model.MainResponse
import com.example.practiceappmvvm.model.MainResult
import retrofit2.http.GET
import retrofit2.http.Query

interface MainApiService {
    
    @GET("api/1.4/")
    suspend fun getApiCall(
        @Query("page")
        page:Int=0,
        @Query("results")
        results:Int=0,
        @Query("seed")
        seed:String?="",

    ): MainResponse
}