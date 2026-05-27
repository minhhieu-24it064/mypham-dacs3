package com.example.dacs.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.dacs.R
import com.example.dacs.model.Cart
import com.example.dacs.utils.CartManager

class CartAdapter(
    private val list: MutableList<Cart>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView){

        val imgProduct: ImageView =
            itemView.findViewById(R.id.imgProduct)

        val txtName: TextView =
            itemView.findViewById(R.id.txtName)

        val txtPrice: TextView =
            itemView.findViewById(R.id.txtPrice)

        val btnRemove: Button =
            itemView.findViewById(R.id.btnRemove)
        val btnMinus: Button =
            itemView.findViewById(R.id.btnMinus)

        val btnPlus: Button =
            itemView.findViewById(R.id.btnPlus)

        val txtQuantity: TextView =
            itemView.findViewById(R.id.txtQuantity)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)

        return CartViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CartViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.txtName.text = item.name

        holder.txtPrice.text =
            item.price + " đ"

        holder.txtQuantity.text =
            item.quantity.toString()

        Glide.with(holder.itemView.context)
            .load(
                "http://10.0.2.2/cosmetic_api/images/" +
                        item.image
            )
            .into(holder.imgProduct)

        holder.btnPlus.setOnClickListener {

            item.quantity++

            holder.txtQuantity.text =
                item.quantity.toString()

            onUpdate()
        }

        holder.btnMinus.setOnClickListener {

            if(item.quantity > 1){

                item.quantity--

                holder.txtQuantity.text =
                    item.quantity.toString()

                onUpdate()
            }
        }

        holder.btnRemove.setOnClickListener {

            CartManager.cartList.removeAt(position)

            notifyDataSetChanged()

            onUpdate()

            Toast.makeText(
                holder.itemView.context,
                "Removed",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
    override fun getItemCount(): Int {

        return list.size
    }
}