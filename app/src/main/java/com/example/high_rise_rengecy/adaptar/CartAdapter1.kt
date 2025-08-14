package com.example.high_rise_rengecy.adaptar

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.high_rise_rengecy.databinding.CartItemBinding

class CartAdapter1(private val cartItems: MutableList<String>, private val cartItemPrice: MutableList<String>, private val cartImage: MutableList<Int>) : RecyclerView.Adapter<CartAdapter1.CartViewHolder>() {

    private val itemQuantities = mutableListOf<Int>().apply {
        repeat(cartItems.size) { add(1) }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartAdapter1.CartViewHolder {
        val binding = CartItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = cartItems.size

    private fun increaseQuantity(position: Int) {
        if (position < itemQuantities.size && itemQuantities[position] < 10) {
            itemQuantities[position]++
            notifyItemChanged(position)
        }
    }

    private fun decreaseQuantity(position: Int) {
        if (position < itemQuantities.size && itemQuantities[position] > 1) {
            itemQuantities[position]--
            notifyItemChanged(position)
        }
    }

    private fun deleteItem(position: Int) {
        if (position < cartItems.size) {
            cartItems.removeAt(position)
            cartItemPrice.removeAt(position)
            cartImage.removeAt(position)
            itemQuantities.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, cartItems.size)
        }
    }

    inner class CartViewHolder(private val binding: CartItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            binding.apply {
                val quantity = if (position < itemQuantities.size) itemQuantities[position] else 1
                cartfoodname.text = cartItems[position]
                acrtitemprice.text = cartItemPrice[position]
                cartimage.setImageResource(cartImage[position])
                cartItemquantity.text = quantity.toString()

                minusbutton.setOnClickListener {
                    val currentPosition = adapterPosition
                    if (currentPosition != RecyclerView.NO_POSITION) {
                        decreaseQuantity(currentPosition)
                    }
                }

                plusbutton.setOnClickListener {
                    val currentPosition = adapterPosition
                    if (currentPosition != RecyclerView.NO_POSITION) {
                        increaseQuantity(currentPosition)
                    }
                }

                deletebutton.setOnClickListener {
                    val currentPosition = adapterPosition
                    if (currentPosition != RecyclerView.NO_POSITION) {
                        deleteItem(currentPosition)
                    }
                }
            }
        }
    }
}