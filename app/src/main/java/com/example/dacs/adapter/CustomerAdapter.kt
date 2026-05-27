package com.example.dacs.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dacs.R
import com.example.dacs.model.Customer

class CustomerAdapter(
    private val list: List<Customer>
) : RecyclerView.Adapter<CustomerAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView){

        val txtName: TextView =
            itemView.findViewById(R.id.txtName)

        val txtPhone: TextView =
            itemView.findViewById(R.id.txtPhone)

        val txtEmail: TextView =
            itemView.findViewById(R.id.txtEmail)

        val txtPoint: TextView =
            itemView.findViewById(R.id.txtPoint)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_customer,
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

        holder.txtName.text =
            item.name

        holder.txtPhone.text =
            item.phone

        holder.txtEmail.text =
            item.email

        holder.txtPoint.text =
            item.point.toString()
    }

    override fun getItemCount(): Int {

        return list.size
    }
}