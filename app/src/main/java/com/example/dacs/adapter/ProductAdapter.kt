package com.example.dacs.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.dacs.R
import com.example.dacs.model.Product
import android.widget.Toast
import com.example.dacs.model.Cart
import com.example.dacs.utils.CartManager

class ProductAdapter(
    private val list: List<Product>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imgProduct: ImageView =
            itemView.findViewById(R.id.imgProduct)

        val txtName: TextView =
            itemView.findViewById(R.id.txtName)

        val txtPrice: TextView =
            itemView.findViewById(R.id.txtPrice)

        val btnBuy: Button =
            itemView.findViewById(R.id.btnBuy)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)

        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {

        val product = list[position]

        holder.txtName.text = product.name

        holder.txtPrice.text =
            product.price.toString() + " đ"

        Glide.with(holder.itemView.context)
            .load(
                "http://10.0.2.2/cosmetic_api/images/" +
                        product.image
            )
            .into(holder.imgProduct)
        holder.btnBuy.setOnClickListener {

            CartManager.cartList.add(

                Cart(
                    product.name,
                    product.price,
                    product.image
                )
            )

            Toast.makeText(
                holder.itemView.context,
                "Added to cart",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int {

        return list.size
    }
}