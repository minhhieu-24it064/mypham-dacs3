package com.example.dacs

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout

class AdminActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout

    lateinit var imgMenu: ImageView

    lateinit var layoutProduct: LinearLayout

    lateinit var layoutOrder: LinearLayout

    lateinit var layoutCustomer: LinearLayout

    lateinit var layoutRevenue: LinearLayout

    lateinit var layoutLogout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_admin)

        drawerLayout =
            findViewById(R.id.drawerLayout)

        imgMenu =
            findViewById(R.id.imgMenu)

        layoutProduct =
            findViewById(R.id.layoutProduct)

        layoutOrder =
            findViewById(R.id.layoutOrder)

        layoutCustomer =
            findViewById(R.id.layoutCustomer)

        layoutRevenue =
            findViewById(R.id.layoutRevenue)

        layoutLogout =
            findViewById(R.id.layoutLogout)

        // MENU 3 GẠCH

        imgMenu.setOnClickListener {

            drawerLayout.openDrawer(
                GravityCompat.START
            )
        }

        // QUẢN LÝ SẢN PHẨM

        layoutProduct.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ManageProductActivity::class.java
                )
            )

            drawerLayout.closeDrawer(
                GravityCompat.START
            )
        }

        // ĐƠN HÀNG

        layoutOrder.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    OrderActivity::class.java
                )
            )

            drawerLayout.closeDrawer(
                GravityCompat.START
            )
        }

        // KHÁCH HÀNG

        layoutCustomer.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CustomerActivity::class.java
                )
            )

            drawerLayout.closeDrawer(
                GravityCompat.START
            )
        }

        // DOANH THU

        layoutRevenue.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RevenueActivity::class.java
                )
            )

            drawerLayout.closeDrawer(
                GravityCompat.START
            )
        }

        // ĐĂNG XUẤT

        layoutLogout.setOnClickListener {

            val sharedPreferences =
                getSharedPreferences(
                    "USER_FILE",
                    MODE_PRIVATE
                )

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