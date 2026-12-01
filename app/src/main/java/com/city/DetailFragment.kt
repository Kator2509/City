package com.city

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.city.data.RecommendationRepository

class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val id = arguments?.getInt("recommendationId") ?: return
        val item = RecommendationRepository.getById(id) ?: return

        view.findViewById<TextView>(R.id.textTitle).text = getString(item.titleRes)
        view.findViewById<TextView>(R.id.textDesc).text = getString(item.descRes)
        view.findViewById<ImageView>(R.id.imageIcon).setImageResource(item.iconRes)
        view.findViewById<ImageView>(R.id.imageIcon).contentDescription = getString(item.titleRes)
    }
}