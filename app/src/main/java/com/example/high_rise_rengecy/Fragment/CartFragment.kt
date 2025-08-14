package com.example.high_rise_rengecy.Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.high_rise_rengecy.CongratesBottomSheet
import com.example.high_rise_rengecy.R
import com.example.high_rise_rengecy.adaptar.CartAdapter1
import com.example.high_rise_rengecy.databinding.FragmentCartBinding
// Add this import for PayOutActivity - adjust the package path as needed
import com.example.high_rise_rengecy.payOutActivity

class CartFragment : Fragment() {
    private lateinit var binding: FragmentCartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCartBinding.inflate(inflater, container, false)

        val cartFoodName = listOf("Pizza", "Burger", "Sandwich", "Items", "Momo", "Maggie")
        val cartItemPrice = listOf("₹100", "₹150", "₹80", "₹40", "₹150", "₹80")
        val cartImages = listOf(
            R.drawable.menu1,
            R.drawable.menuphoto1,
            R.drawable.menuphoto4,
            R.drawable.menuphoto6,
            R.drawable.menu1,
            R.drawable.photomenu3
        )

        val adapter = CartAdapter1(
            ArrayList(cartFoodName),
            ArrayList(cartItemPrice),
            ArrayList(cartImages)
        )

        binding.cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.cartRecyclerView.adapter = adapter

        binding.ProceedToCheckoutbutton.setOnClickListener {
            val intent = Intent(requireContext(),payOutActivity::class.java)
            startActivity(intent)
        }



        return binding.root
    }

    companion object {
    }
}