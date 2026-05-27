package com.example.dacs

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.adapter.CustomerAdapter
import com.example.dacs.model.Customer
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CustomerActivity : AppCompatActivity() {

    lateinit var rcvCustomer: RecyclerView

    // TAB

    lateinit var layoutProduct: LinearLayout

    lateinit var layoutOrder: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_customer)

        // RECYCLER VIEW

        rcvCustomer =
            findViewById(R.id.rcvCustomer)

        rcvCustomer.layoutManager =
            LinearLayoutManager(this)

        // TAB QUẢN LÝ

        layoutProduct =
            findViewById(R.id.layoutProduct)

        layoutOrder =
            findViewById(R.id.layoutOrder)

        // CHUYỂN QUA QUẢN LÝ SẢN PHẨM

        layoutProduct.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ManageProductActivity::class.java
                )
            )
        }

        // CHUYỂN QUA QUẢN LÝ ĐƠN HÀNG

        layoutOrder.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    OrderActivity::class.java
                )
            )
        }

        // LOAD DANH SÁCH KHÁCH HÀNG

        loadCustomers()
    }

    private fun loadCustomers() {

        RetrofitClient.instance
            .getCustomers()
            .enqueue(object : Callback<List<Customer>> {

                override fun onResponse(
                    call: Call<List<Customer>>,
                    response: Response<List<Customer>>
                ) {

                    if(response.isSuccessful){

                        val list = response.body()

                        if(list != null){

                            rcvCustomer.adapter =
                                CustomerAdapter(list)

                        }else{

                            Toast.makeText(
                                this@CustomerActivity,
                                "Không có dữ liệu khách hàng",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    }else{

                        Toast.makeText(
                            this@CustomerActivity,
                            "Lỗi response API",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<List<Customer>>,
                    t: Throwable
                ) {

                    Log.e(
                        "CUSTOMER_ERROR",
                        t.message.toString()
                    )

                    Toast.makeText(
                        this@CustomerActivity,
                        t.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}