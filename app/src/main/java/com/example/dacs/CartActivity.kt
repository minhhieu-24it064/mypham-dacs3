package com.example.dacs

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.adapter.CartAdapter
import com.example.dacs.model.MessageResponse
import com.example.dacs.network.RetrofitClient
import com.example.dacs.utils.CartManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CartActivity : AppCompatActivity() {

    lateinit var rcvCart: RecyclerView

    lateinit var txtTotal: TextView

    lateinit var txtSubTotal: TextView

    lateinit var txtTax: TextView

    lateinit var txtClear: TextView

    lateinit var btnCheckout: Button

    lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cart)

        rcvCart =
            findViewById(R.id.rcvCart)

        txtTotal =
            findViewById(R.id.txtTotal)

        txtSubTotal =
            findViewById(R.id.txtSubTotal)

        txtTax =
            findViewById(R.id.txtTax)

        txtClear =
            findViewById(R.id.txtClear)

        btnCheckout =
            findViewById(R.id.btnCheckout)

        rcvCart.layoutManager =
            LinearLayoutManager(this)

        adapter =
            CartAdapter(
                CartManager.cartList
            ) {

                updateTotal()
            }

        rcvCart.adapter = adapter

        updateTotal()

        // THANH TOÁN

        btnCheckout.setOnClickListener {

            if(CartManager.cartList.isEmpty()){

                Toast.makeText(
                    this,
                    "Giỏ hàng đang trống",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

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

            val total =
                txtTotal.text.toString()

            // THÊM ĐƠN HÀNG

            RetrofitClient.instance
                .addOrder(
                    username,
                    total
                )
                .enqueue(object :
                    Callback<MessageResponse>{

                    override fun onResponse(
                        call: Call<MessageResponse>,
                        response: Response<MessageResponse>
                    ) {

                        if(response.body()?.success == true){

                            // CỘNG 100 ĐIỂM

                            RetrofitClient.instance
                                .updatePoint(username)
                                .enqueue(object :
                                    Callback<MessageResponse>{

                                    override fun onResponse(
                                        call: Call<MessageResponse>,
                                        response: Response<MessageResponse>
                                    ) {

                                    }

                                    override fun onFailure(
                                        call: Call<MessageResponse>,
                                        t: Throwable
                                    ) {

                                    }
                                })

                            Toast.makeText(
                                this@CartActivity,
                                "Đặt hàng thành công +100 điểm",
                                Toast.LENGTH_SHORT
                            ).show()

                            CartManager.cartList.clear()

                            adapter.notifyDataSetChanged()

                            updateTotal()

                        }else{

                            Toast.makeText(
                                this@CartActivity,
                                "Đặt hàng thất bại",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<MessageResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@CartActivity,
                            t.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }

        // XÓA GIỎ HÀNG

        txtClear.setOnClickListener {

            CartManager.cartList.clear()

            adapter.notifyDataSetChanged()

            updateTotal()

            Toast.makeText(
                this,
                "Đã xóa giỏ hàng",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun updateTotal() {

        var subtotal = 0

        for(item in CartManager.cartList){

            subtotal +=
                item.price.toInt() * item.quantity
        }

        val tax = 15000

        val total = subtotal + tax

        txtSubTotal.text =
            subtotal.toString() + " đ"

        txtTax.text =
            tax.toString() + " đ"

        txtTotal.text =
            total.toString() + " đ"
    }
}