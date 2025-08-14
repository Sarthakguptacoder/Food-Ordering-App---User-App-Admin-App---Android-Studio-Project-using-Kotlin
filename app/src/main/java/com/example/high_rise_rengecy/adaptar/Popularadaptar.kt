package com.example.high_rise_rengecy.adaptar

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.high_rise_rengecy.DetailsActvity
import com.example.high_rise_rengecy.databinding.PopularBinding

class Popularadaptar (private val items:List<String>,private val price:List<String>, private val image:List<Int>, private val requireContext: Context) : RecyclerView.Adapter<Popularadaptar.PopularViewHolder>() {

    // Interface to communicate with Fragment/Activity that uses CartAdapter1
    interface OnAddToCartClickListener {
        fun onAddToCartClick(itemName: String, itemPrice: String, itemImage: Int)
    }

    private var addToCartClickListener: OnAddToCartClickListener? = null

    fun setOnAddToCartClickListener(listener: OnAddToCartClickListener) {
        addToCartClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularViewHolder {
        return PopularViewHolder(PopularBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: PopularViewHolder, position: Int) {
        val items = items[position]
        val images = image[position]
        val price = price[position]
        holder.bind(items,price,images)

        holder.itemView.setOnClickListener {
            val intent = Intent(requireContext, DetailsActvity::class.java)
            intent.putExtra("MenuItemName", items)
            intent.putExtra("MenuItemImage", images)
            requireContext.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    inner class PopularViewHolder (private val binding: PopularBinding) : RecyclerView.ViewHolder(binding.root) {
        private val imagesView = binding.imageView7

        fun bind(items: String,price:String, images: Int) {
            binding.FoodNamePopular.text = items
            binding.Price.text = price
            imagesView.setImageResource(images)

            // Add click listener for adding popular items to cart
            // This will trigger CartAdapter1 usage in the parent Fragment/Activity
            binding.root.setOnClickListener {
                addToCartClickListener?.onAddToCartClick(items, price, images)
            }
        }
    }
}