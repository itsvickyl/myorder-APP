package com.app.myorders.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.app.myorders.R
import com.app.myorders.databinding.ItemOrderCardBinding
import com.app.myorders.model.OrderModel
import com.app.myorders.model.OrderStatus

class OrderAdapter(
    private var orders: List<OrderModel>,
    private val onInvoiceClick: (OrderModel) -> Unit,
    private val onBookAgainClick: (OrderModel) -> Unit,
    private val onMenuClick: (OrderModel, View) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    fun updateData(newOrders: List<OrderModel>) {
        orders = newOrders
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }

    override fun getItemCount(): Int = orders.size

    inner class OrderViewHolder(
        private val binding: ItemOrderCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(order: OrderModel) {
            val context = binding.root.context

            // Bind basic text fields
            binding.tvVehicleName.text = order.vehicleName
            binding.tvDate.text = order.date
            binding.tvOrderId.text = "${context.getString(R.string.label_order_id_prefix)}${order.orderId}"
            binding.tvPickupLocation.text = order.pickupLocation
            binding.tvDropLocation.text = order.dropLocation
            binding.tvPrice.text = String.format("₹%.2f", order.amount)

            // Setup Badge depending on status
            when (order.status) {
                OrderStatus.COMPLETED -> {
                    binding.tvStatusBadge.text = context.getString(R.string.status_completed)
                    binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_completed)
                    binding.tvStatusBadge.setTextColor(ContextCompat.getColor(context, R.color.badge_completed_text))
                    
                    // Invoice is accessible
                    binding.btnInvoice.visibility = View.VISIBLE
                    binding.btnInvoice.isEnabled = true
                }
                OrderStatus.CANCELLED -> {
                    binding.tvStatusBadge.text = context.getString(R.string.status_cancelled)
                    binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_cancelled)
                    binding.tvStatusBadge.setTextColor(ContextCompat.getColor(context, R.color.badge_cancelled_text))
                    
                    // Hide invoice button for cancelled trips
                    binding.btnInvoice.visibility = View.GONE
                }
                OrderStatus.BOOKED_AGAIN -> {
                    binding.tvStatusBadge.text = context.getString(R.string.status_booked_again)
                    binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_booked)
                    binding.tvStatusBadge.setTextColor(ContextCompat.getColor(context, R.color.badge_booked_text))
                    
                    // Invoice is accessible
                    binding.btnInvoice.visibility = View.VISIBLE
                    binding.btnInvoice.isEnabled = true
                }
            }

            // Click interactions
            binding.btnInvoice.setOnClickListener {
                onInvoiceClick(order)
            }

            binding.btnBookAgain.setOnClickListener {
                onBookAgainClick(order)
            }

            binding.btnMenu.setOnClickListener { view ->
                onMenuClick(order, view)
            }
        }
    }
}
