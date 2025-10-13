package com.example.high_rise_rengecy.adaptar

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.high_rise_rengecy.databinding.CartItemBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class CartAdapter1(
    private val context: Context,
    private val cartItems: MutableList<String>,
    private val cartItemPrices: MutableList<String>,
    private var cartDescriptions: MutableList<String>,
    private var cartImages: MutableList<String>,
    private var cartQuantity: MutableList<Int>,
    private var cartIngredient: MutableList<String>
) : RecyclerView.Adapter<CartAdapter1.CartViewHolder>() {

    private val auth = FirebaseAuth.getInstance()
    private lateinit var cartItemsReference: DatabaseReference
    private val deletingPositions = mutableSetOf<Int>()

    init {
        val database = FirebaseDatabase.getInstance()
        val userId = auth.currentUser?.uid ?: ""
        cartItemsReference = database.reference.child("user").child(userId).child("CartItems")
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartAdapter1.CartViewHolder {
        val binding = CartItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = cartItems.size



    fun getUpdatedItemsQuantities(): MutableList<Int>{
        val itemQuantity = mutableListOf<Int>()
        itemQuantity.addAll(cartQuantity)
        return itemQuantity
    }

    // Increase quantity method
    private fun increaseQuantity(position: Int) {
        try {
            if (position >= 0 && position < cartQuantity.size) {
                val currentQuantity = cartQuantity[position]
                if (currentQuantity < 10) {
                    cartQuantity[position] = currentQuantity + 1
                    notifyItemChanged(position)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Decrease quantity method
    private fun deceaseQuantity(position: Int) {
        try {
            if (position >= 0 && position < cartQuantity.size) {
                val currentQuantity = cartQuantity[position]
                if (currentQuantity > 1) {
                    cartQuantity[position] = currentQuantity - 1
                    notifyItemChanged(position)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun deleteItem(position: Int) {
        try {
            // Check if position is valid and not already being deleted
            if (position < 0 || position >= cartItems.size || deletingPositions.contains(position)) {
                return
            }

            // Mark this position as being deleted
            deletingPositions.add(position)

            getUniqueKeyAtPosition(position) { uniqueKey ->
                if (uniqueKey != null) {
                    removeItem(position, uniqueKey)
                } else {
                    deletingPositions.remove(position)
                    Toast.makeText(context, "Failed to get item key", Toast.LENGTH_SHORT).show()
                }
            }
        } catch (e: Exception) {
            deletingPositions.remove(position)
            e.printStackTrace()
            Toast.makeText(context, "Error deleting item: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun removeItem(position: Int, uniqueKey: String) {
        cartItemsReference.child(uniqueKey).removeValue()
            .addOnSuccessListener {
                try {
                    // Double check position is still valid
                    if (position >= 0 && position < cartItems.size) {
                        // Remove from all lists safely
                        cartItems.removeAt(position)

                        if (cartImages.size > position) {
                            cartImages.removeAt(position)
                        }
                        if (cartDescriptions.size > position) {
                            cartDescriptions.removeAt(position)
                        }
                        if (cartQuantity.size > position) {
                            cartQuantity.removeAt(position)
                        }
                        if (cartItemPrices.size > position) {
                            cartItemPrices.removeAt(position)
                        }
                        if (cartIngredient.size > position) {
                            cartIngredient.removeAt(position)
                        }

                        // Remove from deleting set
                        deletingPositions.remove(position)

                        // Notify adapter
                        notifyItemRemoved(position)
                        notifyItemRangeChanged(position, cartItems.size)

                        Toast.makeText(context, "Item Deleted Successfully", Toast.LENGTH_SHORT).show()
                    } else {
                        deletingPositions.remove(position)
                        Toast.makeText(context, "Item already removed", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    deletingPositions.remove(position)
                    e.printStackTrace()
                    Toast.makeText(context, "Error updating list: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener { exception ->
                deletingPositions.remove(position)
                exception.printStackTrace()
                Toast.makeText(context, "Failed to Delete: ${exception.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun getUniqueKeyAtPosition(positionRetrieve: Int, onComplete: (String?) -> Unit) {
        try {
            cartItemsReference.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    try {
                        var uniqueKey: String? = null
                        var currentIndex = 0

                        for (dataSnapshot in snapshot.children) {
                            if (currentIndex == positionRetrieve) {
                                uniqueKey = dataSnapshot.key
                                break
                            }
                            currentIndex++
                        }

                        onComplete(uniqueKey)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        onComplete(null)
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    error.toException().printStackTrace()
                    onComplete(null)
                }
            })
        } catch (e: Exception) {
            e.printStackTrace()
            onComplete(null)
        }
    }

    inner class CartViewHolder(private val binding: CartItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            try {
                binding.apply {
                    // Safely get quantity
                    val quantity = if (position < cartQuantity.size) {
                        cartQuantity[position]
                    } else {
                        1
                    }

                    cartfoodname.text = cartItems.getOrNull(position) ?: ""
                    cartitemprice.text = cartItemPrices.getOrNull(position) ?: ""
                    cartItemquantity.text = quantity.toString()

                    // Load image safely
                    val uriString = cartImages.getOrNull(position)
                    if (!uriString.isNullOrEmpty()) {
                        try {
                            val uri = Uri.parse(uriString)
                            Glide.with(context).load(uri).into(cartImage)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }

                    // Disable delete button if already deleting
                    deletebutton.isEnabled = !deletingPositions.contains(position)

                    minusbutton.setOnClickListener {
                        val currentPosition = adapterPosition
                        if (currentPosition != RecyclerView.NO_POSITION) {
                            deceaseQuantity(currentPosition)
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
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}