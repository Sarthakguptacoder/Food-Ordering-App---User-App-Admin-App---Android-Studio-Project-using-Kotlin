package com.example.high_rise_rengecy

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.high_rise_rengecy.adaptar.MenuAdapter
import com.example.high_rise_rengecy.databinding.FragmentMenubottomsheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class menubottomsheetFragment : BottomSheetDialogFragment(){
    private lateinit var binding: FragmentMenubottomsheetBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentMenubottomsheetBinding.inflate(inflater, container, false)

        binding.buttonBack.setOnClickListener{
            dismiss()
        }
        val menuFoodName = listOf("Pizza", "Burger", "Sandwich", "items", "momo", "maggie", "Sandwich", "items", "momo", "maggie")
        val menuItemPrice = listOf("₹100", "₹150", "₹80", "₹40","₹150", "₹80", "₹40","₹100", "₹150", "₹80")
        val menuImages = listOf(R.drawable.menu1, R.drawable.menuphoto1, R.drawable.menuphoto4, R.drawable.menuphoto6, R.drawable.menu1, R.drawable.photomenu3, R.drawable.menuphoto1, R.drawable.menuphoto4, R.drawable.menuphoto6, R.drawable.menu1 )
        val adapter = MenuAdapter(ArrayList(menuFoodName), ArrayList(menuItemPrice), ArrayList(menuImages), requireContext())
        binding.menuRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuRecyclerView.adapter = adapter

        return binding.root
    }


    companion object {

    }
}