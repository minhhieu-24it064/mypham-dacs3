package com.example.dacs

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.dacs.model.LoginResponse
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    lateinit var edtUsername: EditText

    lateinit var edtPhone: EditText

    lateinit var edtEmail: EditText

    lateinit var edtPassword: EditText

    lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        // FIND VIEW

        edtUsername =
            findViewById(R.id.edtUsername)

        edtPhone =
            findViewById(R.id.edtPhone)

        edtEmail =
            findViewById(R.id.edtEmail)

        edtPassword =
            findViewById(R.id.edtPassword)

        btnRegister =
            findViewById(R.id.btnRegister)

        // REGISTER

        btnRegister.setOnClickListener {

            val username =
                edtUsername.text.toString().trim()

            val phone =
                edtPhone.text.toString().trim()

            val email =
                edtEmail.text.toString().trim()

            val password =
                edtPassword.text.toString().trim()

            // VALIDATE

            if(username.isEmpty()
                || phone.isEmpty()
                || email.isEmpty()
                || password.isEmpty()){

                Toast.makeText(
                    this,
                    "Vui lòng nhập đầy đủ thông tin",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // REGISTER API

            RetrofitClient.instance
                .register(
                    username,
                    phone,
                    email,
                    password
                )
                .enqueue(object : Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        if(response.body()?.success == true){

                            Toast.makeText(
                                this@RegisterActivity,
                                "Đăng ký thành công",
                                Toast.LENGTH_SHORT
                            ).show()

                            finish()

                        }else{

                            Toast.makeText(
                                this@RegisterActivity,
                                "Đăng ký thất bại",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<LoginResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@RegisterActivity,
                            t.message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }
    }
}