package com.example.dacs

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.dacs.model.MessageResponse
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AddProductActivity : AppCompatActivity() {

    lateinit var edtName: EditText

    lateinit var edtPrice: EditText

    lateinit var edtImage: EditText

    lateinit var edtCategory: EditText

    lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_product)

        edtName =
            findViewById(R.id.edtName)

        edtPrice =
            findViewById(R.id.edtPrice)

        edtImage =
            findViewById(R.id.edtImage)

        edtCategory =
            findViewById(R.id.edtCategory)

        btnSave =
            findViewById(R.id.btnSave)

        btnSave.setOnClickListener {

            addProduct()
        }
    }

    private fun addProduct(){

        val name =
            edtName.text.toString()

        val price =
            edtPrice.text.toString()

        val image =
            edtImage.text.toString()

        val category =
            edtCategory.text.toString()

        RetrofitClient.instance
            .addProduct(
                name,
                price,
                image,
                category
            )
            .enqueue(object :
                Callback<MessageResponse>{

                override fun onResponse(
                    call: Call<MessageResponse>,
                    response: Response<MessageResponse>
                ) {

                    Toast.makeText(
                        this@AddProductActivity,
                        "Thêm thành công",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }

                override fun onFailure(
                    call: Call<MessageResponse>,
                    t: Throwable
                ) {

                    Toast.makeText(
                        this@AddProductActivity,
                        t.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}