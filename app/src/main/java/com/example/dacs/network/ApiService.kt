package com.example.dacs.network

import com.example.dacs.model.Customer
import com.example.dacs.model.LoginResponse
import com.example.dacs.model.MessageResponse
import com.example.dacs.model.Order
import com.example.dacs.model.Product
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // PRODUCT

    @GET("getProducts.php")
    fun getProducts(): Call<List<Product>>

    @FormUrlEncoded
    @POST("add_product.php")
    fun addProduct(

        @Field("name") name:String,

        @Field("price") price:String,

        @Field("image") image:String,

        @Field("category") category:String

    ): Call<MessageResponse>

    @FormUrlEncoded
    @POST("delete_product.php")
    fun deleteProduct(

        @Field("id") id:Int

    ): Call<MessageResponse>

    // LOGIN

    @FormUrlEncoded
    @POST("login.php")
    fun login(

        @Field("username") username:String,

        @Field("password") password:String

    ): Call<LoginResponse>

    // REGISTER

    @FormUrlEncoded
    @POST("register.php")
    fun register(

        @Field("name") name:String,

        @Field("phone") phone:String,

        @Field("email") email:String,

        @Field("password") password:String

    ): Call<LoginResponse>

    // ORDER

    @GET("get_orders.php")
    fun getOrders(): Call<List<Order>>

    @FormUrlEncoded
    @POST("add_order.php")
    fun addOrder(

        @Field("username") username:String,

        @Field("total") total:String

    ): Call<MessageResponse>

    @FormUrlEncoded
    @POST("delete_order.php")
    fun deleteOrder(

        @Field("id") id:Int

    ): Call<MessageResponse>

    @FormUrlEncoded
    @POST("update_order.php")
    fun updateOrder(

        @Field("id") id:Int,

        @Field("status") status:String

    ): Call<MessageResponse>

    // CUSTOMER

    @GET("get_customers.php")
    fun getCustomers(): Call<List<Customer>>

    @FormUrlEncoded
    @POST("add_customer.php")
    fun addCustomer(

        @Field("name") name:String,

        @Field("phone") phone:String,

        @Field("email") email:String,

        @Field("point") point:String,

        @Field("avatar") avatar:String

    ): Call<MessageResponse>

    @FormUrlEncoded
    @POST("delete_customer.php")
    fun deleteCustomer(

        @Field("id") id:Int

    ): Call<MessageResponse>
    @FormUrlEncoded
    @POST("update_point.php")
    fun updatePoint(

        @Field("name") name:String

    ): Call<MessageResponse>
    @FormUrlEncoded
    @POST("get_my_orders.php")
    fun getMyOrders(
        @Field("username") username:String
    ): Call<List<Order>>
}