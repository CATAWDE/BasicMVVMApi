package com.example.practiceappmvvm.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.practiceappmvvm.model.ItemData
import com.example.practiceappmvvm.repository.MainRepository
import kotlinx.coroutines.launch

class MainViewModel(var repo: MainRepository): ViewModel() {

    private val _data: MutableLiveData<List<ItemData>> = MutableLiveData()
    val data= _data

    init {
        getData()
    }


     fun getData(){

         viewModelScope.launch {
            val repo = repo.getApiCall(1,20,"")
             _data.postValue(repo)
         }
    }
}

class MainViewmodelFactory(private val repo: MainRepository): ViewModelProvider.Factory{
    override public fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel(repo) as T
    }
}