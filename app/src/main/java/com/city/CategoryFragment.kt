package com.city

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.city.data.RecommendationRepository

class CategoryFragment : Fragment(R.layout.fragment_category) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val category = arguments?.getString("category") ?: "coffee"
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val items = RecommendationRepository.getByCategory(category)
        recyclerView.adapter = RecommendationAdapter(items) { recommendation ->
            val bundle = Bundle().apply {
                putInt("recommendationId", recommendation.id)
            }
            findNavController().navigate(R.id.detailFragment, bundle)
        }
    }
}