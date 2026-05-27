package com.example.dacs

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.dacs.model.LoginResponse
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    lateinit var edtUsername: EditText

    lateinit var edtPassword: EditText

    lateinit var btnLogin: Button

    lateinit var txtRegister: TextView

    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        edtUsername =
            findViewById(R.id.edtUsername)

        edtPassword =
            findViewById(R.id.edtPassword)

        btnLogin =
            findViewById(R.id.btnLogin)

        txtRegister =
            findViewById(R.id.txtRegister)

        sharedPreferences =
            getSharedPreferences(
                "USER_FILE",
                MODE_PRIVATE
            )

        // Nếu đã login rồi

        val savedUsername =
            sharedPreferences.getString(
                "username",
                null
            )

        if(savedUsername != null){

            // ADMIN

            if(savedUsername == "admin"){

                startActivity(
                    Intent(
                        this,
                        AdminActivity::class.java
                    )
                )

            }else{

                startActivity(
                    Intent(
                        this,
                        MainActivity::class.java
                    )
                )
            }

            finish()
        }

        txtRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }

        btnLogin.setOnClickListener {

            val username =
                edtUsername.text.toString()

            val password =
                edtPassword.text.toString()

            RetrofitClient.instance
                .login(username, password)
                .enqueue(object : Callback<LoginResponse>{

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        if(response.body()?.success == true){

                            // Lưu tài khoản

                            val editor =
                                sharedPreferences.edit()

                            editor.putString(
                                "username",
                                username
                            )

                            editor.apply()

                            Toast.makeText(
                                this@LoginActivity,
                                "Login Success",
                                Toast.LENGTH_SHORT
                            ).show()

                            // ADMIN LOGIN

                            if(username == "admin"
                                && password == "123"){

                                startActivity(
                                    Intent(
                                        this@LoginActivity,
                                        AdminActivity::class.java
                                    )
                                )

                            }else{

                                startActivity(
                                    Intent(
                                        this@LoginActivity,
                                        MainActivity::class.java
                                    )
                                )
                            }

                            finish()

                        }else{

                            Toast.makeText(
                                this@LoginActivity,
                                "Sai tài khoản hoặc mật khẩu",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<LoginResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@LoginActivity,
                            t.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}