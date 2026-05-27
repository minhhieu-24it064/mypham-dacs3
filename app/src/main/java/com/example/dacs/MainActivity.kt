package com.example.dacs

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.adapter.ProductAdapter
import com.example.dacs.model.Product
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    lateinit var rcvProduct: RecyclerView

    lateinit var imgCart: ImageView

    lateinit var edtSearch: EditText

    lateinit var layoutSon: LinearLayout

    lateinit var layoutSkin: LinearLayout

    lateinit var layoutMakeup: LinearLayout

    lateinit var layoutPerfume: LinearLayout

    lateinit var layoutAccount: LinearLayout

    lateinit var layoutOrder: LinearLayout

    var productList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        rcvProduct =
            findViewById(R.id.rcvProduct)

        imgCart =
            findViewById(R.id.imgCart)

        edtSearch =
            findViewById(R.id.edtSearch)

        layoutSon =
            findViewById(R.id.layoutSon)

        layoutSkin =
            findViewById(R.id.layoutSkin)

        layoutMakeup =
            findViewById(R.id.layoutMakeup)

        layoutPerfume =
            findViewById(R.id.layoutPerfume)

        layoutAccount =
            findViewById(R.id.layoutAccount)

        layoutOrder =
            findViewById(R.id.layoutOrder)

        // GIỎ HÀNG THANH TOÁN

        imgCart.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CartActivity::class.java
                )
            )
        }

        // ĐƠN HÀNG CỦA TÔI

        layoutOrder.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MyOrderActivity::class.java
                )
            )
        }

        // TÀI KHOẢN

        layoutAccount.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AccountActivity::class.java
                )
            )
        }

        rcvProduct.layoutManager =
            GridLayoutManager(this, 2)

        loadProducts()

        // SEARCH

        edtSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {

            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                val filteredList =
                    productList.filter {

                        it.name.lowercase()
                            .contains(
                                s.toString().lowercase()
                            )
                    }

                rcvProduct.adapter =
                    ProductAdapter(filteredList)
            }

            override fun afterTextChanged(s: Editable?) {

            }
        })

        // CATEGORY

        layoutSon.setOnClickListener {

            filterCategory("son")
        }

        layoutSkin.setOnClickListener {

            filterCategory("skincare")
        }

        layoutMakeup.setOnClickListener {

            filterCategory("makeup")
        }

        layoutPerfume.setOnClickListener {

            filterCategory("perfume")
        }
    }

    private fun loadProducts() {

        RetrofitClient.instance
            .getProducts()
            .enqueue(object : Callback<List<Product>> {

                override fun onResponse(
                    call: Call<List<Product>>,
                    response: Response<List<Product>>
                ) {

                    val list = response.body()

                    if(list != null){

                        productList =
                            list.toMutableList()

                        rcvProduct.adapter =
                            ProductAdapter(productList)
                    }
                }

                override fun onFailure(
                    call: Call<List<Product>>,
                    t: Throwable
                ) {

                }
            })
    }

    private fun filterCategory(category:String) {

        val filteredList =
            productList.filter {

                it.category == category
            }

        rcvProduct.adapter =
            ProductAdapter(filteredList)
    }
}