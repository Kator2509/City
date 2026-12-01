package com.city.data

import com.city.R
import com.city.model.Recommendation

object RecommendationRepository {

    fun getByCategory(category: String): List<Recommendation> = when (category) {
        "coffee" -> listOf(
            Recommendation(1, R.string.coffee1_title, R.string.coffee1_desc, R.drawable.ic_coffee_1, "coffee"),
            Recommendation(2, R.string.coffee2_title, R.string.coffee2_desc, R.drawable.ic_coffee_2, "coffee"),
            Recommendation(3, R.string.coffee3_title, R.string.coffee3_desc, R.drawable.ic_coffee_3, "coffee"),
            Recommendation(4, R.string.coffee4_title, R.string.coffee4_desc, R.drawable.ic_coffee_4, "coffee"),
            Recommendation(5, R.string.coffee5_title, R.string.coffee5_desc, R.drawable.ic_coffee_5, "coffee")
        )
        "restaurants" -> listOf(
            Recommendation(6, R.string.rest1_title, R.string.rest1_desc, R.drawable.ic_restaurant_1, "restaurants"),
            Recommendation(7, R.string.rest2_title, R.string.rest2_desc, R.drawable.ic_restaurant_2, "restaurants"),
            Recommendation(8, R.string.rest3_title, R.string.rest3_desc, R.drawable.ic_restaurant_3, "restaurants"),
            Recommendation(9, R.string.rest4_title, R.string.rest4_desc, R.drawable.ic_restaurant_4, "restaurants"),
            Recommendation(10, R.string.rest5_title, R.string.rest5_desc, R.drawable.ic_restaurant_5, "restaurants")
        )
        "parks" -> listOf(
            Recommendation(11, R.string.park1_title, R.string.park1_desc, R.drawable.ic_park_1, "parks"),
            Recommendation(12, R.string.park2_title, R.string.park2_desc, R.drawable.ic_park_2, "parks"),
            Recommendation(13, R.string.park3_title, R.string.park3_desc, R.drawable.ic_park_3, "parks"),
            Recommendation(14, R.string.park4_title, R.string.park4_desc, R.drawable.ic_park_4, "parks"),
            Recommendation(15, R.string.park5_title, R.string.park5_desc, R.drawable.ic_park_5, "parks")
        )
        "kids" -> listOf(
            Recommendation(16, R.string.kids1_title, R.string.kids1_desc, R.drawable.ic_kids_1, "kids"),
            Recommendation(17, R.string.kids2_title, R.string.kids2_desc, R.drawable.ic_kids_2, "kids"),
            Recommendation(18, R.string.kids3_title, R.string.kids3_desc, R.drawable.ic_kids_3, "kids"),
            Recommendation(19, R.string.kids4_title, R.string.kids4_desc, R.drawable.ic_kids_4, "kids"),
            Recommendation(20, R.string.kids5_title, R.string.kids5_desc, R.drawable.ic_kids_5, "kids")
        )
        else -> emptyList()
    }

    fun getById(id: Int): Recommendation? {
        val all = listOf("coffee", "restaurants", "parks", "kids")
            .flatMap { getByCategory(it) }
        return all.find { it.id == id }
    }
}