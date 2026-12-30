package com.example.practiceappmvvm.repository

import com.example.practiceappmvvm.model.ItemData
import com.example.practiceappmvvm.model.MainResult
import com.example.practiceappmvvm.remote.MainApiService

class MainRepository(private var api: MainApiService) {

    suspend fun getApiCall(page:Int, results:Int, seed:String?=""): List<ItemData>{
        var response = api.getApiCall(page,results,seed)
      return response.results.map { it.toItemData() }
    }



}
fun MainResult.toItemData(): ItemData{
    return ItemData(this.email)
}