package com.example.dacs.adapter

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.dacs.EditProductActivity
import com.example.dacs.R
import com.example.dacs.model.MessageResponse
import com.example.dacs.model.Product
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ManageProductAdapter(
    private val context: Context,
    private val list: MutableList<Product>
) : RecyclerView.Adapter<ManageProductAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val imgProduct: ImageView =
            itemView.findViewById(R.id.imgProduct)

        val txtName: TextView =
            itemView.findViewById(R.id.txtName)

        val txtPrice: TextView =
            itemView.findViewById(R.id.txtPrice)

        val btnEdit: Button =
            itemView.findViewById(R.id.btnEdit)

        val btnDelete: Button =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: kotlin.Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_manage_product,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: kotlin.Int
    ) {

        val item = list[position]

        holder.txtName.text =
            item.name

        holder.txtPrice.text =
            item.price.toString() + " đ"

        Glide.with(context)
            .load(
                "http://10.0.2.2/cosmetic_api/images/" +
                        item.image
            )
            .into(holder.imgProduct)

        // XÓA SẢN PHẨM

        holder.btnDelete.setOnClickListener {

            AlertDialog.Builder(context)
                .setTitle("Xóa sản phẩm")
                .setMessage("Bạn có chắc muốn xóa sản phẩm này?")
                .setPositiveButton("Có") { _, _ ->

                    RetrofitClient.instance
                        .deleteProduct(item.id)
                        .enqueue(object :
                            Callback<MessageResponse> {

                            override fun onResponse(
                                call: Call<MessageResponse>,
                                response: Response<MessageResponse>
                            ) {

                                if (response.body()?.success == true) {

                                    list.removeAt(position)

                                    notifyDataSetChanged()

                                    Toast.makeText(
                                        context,
                                        "Đã xóa sản phẩm",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                } else {

                                    Toast.makeText(
                                        context,
                                        "Xóa thất bại",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }

                            override fun onFailure(
                                call: Call<MessageResponse>,
                                t: Throwable
                            ) {

                                Toast.makeText(
                                    context,
                                    t.message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        })
                }
                .setNegativeButton("Không", null)
                .show()
        }

        // SỬA SẢN PHẨM

        holder.btnEdit.setOnClickListener {

            val intent =
                Intent(
                    context,
                    EditProductActivity::class.java
                )

            intent.putExtra("id", item.id)
            intent.putExtra("name", item.name)
            intent.putExtra("price", item.price)
            intent.putExtra("image", item.image)
            intent.putExtra("category", item.category)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {

        return list.size
    }
}