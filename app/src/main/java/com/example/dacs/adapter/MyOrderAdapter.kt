package com.example.dacs.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.R
import com.example.dacs.model.Order

class MyOrderAdapter(
    private val list: List<Order>
) : RecyclerView.Adapter<MyOrderAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView){

        val txtOrderId: TextView =
            itemView.findViewById(R.id.txtOrderId)

        val txtTotal: TextView =
            itemView.findViewById(R.id.txtTotal)

        val txtStatus: TextView =
            itemView.findViewById(R.id.txtStatus)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_my_order,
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

        holder.txtOrderId.text =
            "Đơn hàng #" + item.id

        holder.txtTotal.text =
            item.total + " đ"

        holder.txtStatus.text =
            item.status
    }

    override fun getItemCount(): Int {

        return list.size
    }
}