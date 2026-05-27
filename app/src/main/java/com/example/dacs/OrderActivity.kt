package com.example.dacs

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.adapter.OrderAdapter
import com.example.dacs.model.Order
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OrderActivity : AppCompatActivity() {

    lateinit var rcvOrder: RecyclerView

    var orderList =
        mutableListOf<Order>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_order)

        rcvOrder =
            findViewById(R.id.rcvOrder)

        rcvOrder.layoutManager =
            LinearLayoutManager(this)

        loadOrder()
    }

    private fun loadOrder(){

        RetrofitClient.instance
            .getOrders()
            .enqueue(object :
                Callback<List<Order>>{

                override fun onResponse(
                    call: Call<List<Order>>,
                    response: Response<List<Order>>
                ) {

                    val list = response.body()

                    if(list != null){

                        orderList =
                            list.toMutableList()

                        rcvOrder.adapter =
                            OrderAdapter(
                                this@OrderActivity,
                                orderList
                            )
                    }
                }

                override fun onFailure(
                    call: Call<List<Order>>,
                    t: Throwable
                ) {

                }
            })
    }
}