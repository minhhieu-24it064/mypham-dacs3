package com.example.dacs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.adapter.ManageProductAdapter
import com.example.dacs.model.Product
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ManageProductActivity : AppCompatActivity() {

    lateinit var rcvManageProduct: RecyclerView

    lateinit var btnAdd: Button

    var productList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_manage_product)

        rcvManageProduct =
            findViewById(R.id.rcvManageProduct)

        btnAdd =
            findViewById(R.id.btnAdd)

        rcvManageProduct.layoutManager =
            LinearLayoutManager(this)

        loadProducts()

        btnAdd.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddProductActivity::class.java
                )
            )
        }
    }

    override fun onResume() {

        super.onResume()

        loadProducts()
    }

    private fun loadProducts(){

        RetrofitClient.instance
            .getProducts()
            .enqueue(object : Callback<List<Product>>{

                override fun onResponse(
                    call: Call<List<Product>>,
                    response: Response<List<Product>>
                ) {

                    val list = response.body()

                    if(list != null){

                        productList =
                            list.toMutableList()

                        rcvManageProduct.adapter =
                            ManageProductAdapter(
                                this@ManageProductActivity,
                                productList
                            )
                    }
                }

                override fun onFailure(
                    call: Call<List<Product>>,
                    t: Throwable
                ) {

                }
            })
    }
}