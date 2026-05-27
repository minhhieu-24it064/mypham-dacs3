package com.example.dacs

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.adapter.MyOrderAdapter
import com.example.dacs.model.Order
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MyOrderActivity : AppCompatActivity() {

    lateinit var rcvMyOrder: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_my_order)

        rcvMyOrder =
            findViewById(R.id.rcvMyOrder)

        rcvMyOrder.layoutManager =
            LinearLayoutManager(this)

        val sharedPreferences =
            getSharedPreferences(
                "USER_FILE",
                MODE_PRIVATE
            )

        val username =
            sharedPreferences.getString(
                "username",
                ""
            ).toString()

        RetrofitClient.instance
            .getMyOrders(username)
            .enqueue(object : Callback<List<Order>> {

                override fun onResponse(
                    call: Call<List<Order>>,
                    response: Response<List<Order>>
                ) {

                    val list = response.body()

                    if(list != null){

                        rcvMyOrder.adapter =
                            MyOrderAdapter(list)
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