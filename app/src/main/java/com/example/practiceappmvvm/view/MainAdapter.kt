package com.example.practiceappmvvm.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practiceappmvvm.databinding.ItemDataBinding
import com.example.practiceappmvvm.model.ItemData

class MainAdapter: RecyclerView.Adapter<MainAdapter.MainViewHolder>() {

    lateinit var binding: ItemDataBinding
    var list1: MutableList<ItemData> = mutableListOf()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainViewHolder {
        return MainViewHolder(ItemDataBinding.inflate(LayoutInflater.from(parent.context), parent,false))

    }

    override fun onBindViewHolder(
        holder: MainViewHolder,
        position: Int
    ) {
        holder.onBind(list1.get(position))
    }



    override fun getItemCount(): Int {
       return list1.size
    }


    inner class MainViewHolder( private val binding: ItemDataBinding): RecyclerView.ViewHolder(binding.root){
        fun onBind(item: ItemData){
          binding.vmText.text= item.name
        }
    }

    fun getData(list2: MutableList<ItemData>){
        list1.clear()
        list1.addAll(list2)
        notifyDataSetChanged()
    }
}