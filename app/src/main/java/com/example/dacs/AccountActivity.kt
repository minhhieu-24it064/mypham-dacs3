package com.example.dacs

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AccountActivity : AppCompatActivity() {

    lateinit var txtUsername: TextView

    lateinit var btnEdit: Button

    lateinit var btnLogout: Button

    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_account)

        txtUsername =
            findViewById(R.id.txtUsername)

        btnEdit =
            findViewById(R.id.btnEdit)

        btnLogout =
            findViewById(R.id.btnLogout)

        sharedPreferences =
            getSharedPreferences(
                "USER_FILE",
                MODE_PRIVATE
            )

        val username =
            sharedPreferences.getString(
                "username",
                "User"
            )

        txtUsername.text = username

        btnLogout.setOnClickListener {

            val editor =
                sharedPreferences.edit()

            editor.clear()

            editor.apply()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }
}