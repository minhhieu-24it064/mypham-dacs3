package com.example.dacs.adapter

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.R
import com.example.dacs.model.MessageResponse
import com.example.dacs.model.Order
import com.example.dacs.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OrderAdapter(
    private val context: Context,
    private val list: MutableList<Order>
) : RecyclerView.Adapter<OrderAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val txtUser: TextView =
            itemView.findViewById(R.id.txtUser)

        val txtTotal: TextView =
            itemView.findViewById(R.id.txtTotal)

        val txtStatus: TextView =
            itemView.findViewById(R.id.txtStatus)

        val btnConfirm: Button =
            itemView.findViewById(R.id.btnConfirm)

        val btnPaid: Button =
            itemView.findViewById(R.id.btnPaid)

        val btnDelivery: Button =
            itemView.findViewById(R.id.btnDelivery)

        val btnDelete: Button =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_order,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.txtUser.text =
            "Khách hàng: ${item.username}"

        holder.txtTotal.text =
            "Tổng tiền: ${item.total}"

        holder.txtStatus.text =
            "Trạng thái: ${item.status}"

        // ĐÃ XÁC NHẬN

        holder.btnConfirm.setOnClickListener {

            updateStatus(
                item.id,
                "Đã xác nhận",
                position
            )
        }

        // ĐÃ THANH TOÁN

        holder.btnPaid.setOnClickListener {

            updateStatus(
                item.id,
                "Đã thanh toán",
                position
            )
        }

        // ĐÃ GIAO

        holder.btnDelivery.setOnClickListener {

            updateStatus(
                item.id,
                "Đã giao",
                position
            )
        }

        // XÓA ĐƠN

        holder.btnDelete.setOnClickListener {

            AlertDialog.Builder(context)
                .setTitle("Xóa đơn hàng")
                .setMessage("Bạn có chắc muốn xóa?")
                .setPositiveButton("Có") { _, _ ->

                    RetrofitClient.instance
                        .deleteOrder(item.id)
                        .enqueue(object :
                            Callback<MessageResponse> {

                            override fun onResponse(
                                call: Call<MessageResponse>,
                                response: Response<MessageResponse>
                            ) {

                                if(response.body()?.success == true){

                                    list.removeAt(position)

                                    notifyItemRemoved(position)

                                    Toast.makeText(
                                        context,
                                        "Đã xóa đơn hàng",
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
    }

    private fun updateStatus(
        id:Int,
        status:String,
        position:Int
    ){

        RetrofitClient.instance
            .updateOrder(id, status)
            .enqueue(object :
                Callback<MessageResponse>{

                override fun onResponse(
                    call: Call<MessageResponse>,
                    response: Response<MessageResponse>
                ) {

                    if(response.body()?.success == true){

                        list[position].status =
                            status

                        notifyItemChanged(position)

                        Toast.makeText(
                            context,
                            "Cập nhật thành công",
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

    override fun getItemCount(): Int {

        return list.size
    }
}