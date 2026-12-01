package com.city

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.city.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentHomeBinding.bind(view)

        binding.cardCoffee.setOnClickListener {
            findNavController().navigate(R.id.coffeeFragment)
        }
        binding.cardRestaurants.setOnClickListener {
            findNavController().navigate(R.id.restaurantsFragment)
        }
        binding.cardParks.setOnClickListener {
            findNavController().navigate(R.id.parksFragment)
        }
        binding.cardKids.setOnClickListener {
            findNavController().navigate(R.id.kidsFragment)
        }
    }
}