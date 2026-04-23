package com.example.lab4.data

import com.example.lab4.R

object CityRepository {
    private val categories = listOf(
        RecommendationCategory(
            id = CityCategoryIds.COFFEE,
            titleRes = R.string.category_coffee,
            summaryRes = R.string.category_coffee_summary,
            iconRes = R.drawable.ic_category_coffee
        ),
        RecommendationCategory(
            id = CityCategoryIds.RESTAURANTS,
            titleRes = R.string.category_restaurants,
            summaryRes = R.string.category_restaurants_summary,
            iconRes = R.drawable.ic_category_restaurant
        ),
        RecommendationCategory(
            id = CityCategoryIds.PARKS,
            titleRes = R.string.category_parks,
            summaryRes = R.string.category_parks_summary,
            iconRes = R.drawable.ic_category_park
        ),
        RecommendationCategory(
            id = CityCategoryIds.FAMILY,
            titleRes = R.string.category_family,
            summaryRes = R.string.category_family_summary,
            iconRes = R.drawable.ic_category_family
        ),
        RecommendationCategory(
            id = CityCategoryIds.MUSEUMS,
            titleRes = R.string.category_museums,
            summaryRes = R.string.category_museums_summary,
            iconRes = R.drawable.ic_category_museum
        )
    )

    private val recommendations = listOf(
        Recommendation(101, CityCategoryIds.COFFEE, R.string.rec_white_cup_title, R.string.rec_white_cup_short, R.string.rec_white_cup_details, R.string.rec_white_cup_address, R.drawable.ic_category_coffee),
        Recommendation(102, CityCategoryIds.COFFEE, R.string.rec_carry_title, R.string.rec_carry_short, R.string.rec_carry_details, R.string.rec_carry_address, R.drawable.ic_category_coffee),
        Recommendation(103, CityCategoryIds.COFFEE, R.string.rec_skuratov_title, R.string.rec_skuratov_short, R.string.rec_skuratov_details, R.string.rec_skuratov_address, R.drawable.ic_category_coffee),
        Recommendation(104, CityCategoryIds.COFFEE, R.string.rec_coffee_beans_title, R.string.rec_coffee_beans_short, R.string.rec_coffee_beans_details, R.string.rec_coffee_beans_address, R.drawable.ic_category_coffee),
        Recommendation(201, CityCategoryIds.RESTAURANTS, R.string.rec_benji_title, R.string.rec_benji_short, R.string.rec_benji_details, R.string.rec_benji_address, R.drawable.ic_category_restaurant),
        Recommendation(202, CityCategoryIds.RESTAURANTS, R.string.rec_dom77_title, R.string.rec_dom77_short, R.string.rec_dom77_details, R.string.rec_dom77_address, R.drawable.ic_category_restaurant),
        Recommendation(203, CityCategoryIds.RESTAURANTS, R.string.rec_perchini_title, R.string.rec_perchini_short, R.string.rec_perchini_details, R.string.rec_perchini_address, R.drawable.ic_category_restaurant),
        Recommendation(204, CityCategoryIds.RESTAURANTS, R.string.rec_cherchill_title, R.string.rec_cherchill_short, R.string.rec_cherchill_details, R.string.rec_cherchill_address, R.drawable.ic_category_restaurant),
        Recommendation(301, CityCategoryIds.PARKS, R.string.rec_embankment_title, R.string.rec_embankment_short, R.string.rec_embankment_details, R.string.rec_embankment_address, R.drawable.ic_category_park),
        Recommendation(302, CityCategoryIds.PARKS, R.string.rec_strukovsky_title, R.string.rec_strukovsky_short, R.string.rec_strukovsky_details, R.string.rec_strukovsky_address, R.drawable.ic_category_park),
        Recommendation(303, CityCategoryIds.PARKS, R.string.rec_zagorodny_title, R.string.rec_zagorodny_short, R.string.rec_zagorodny_details, R.string.rec_zagorodny_address, R.drawable.ic_category_park),
        Recommendation(304, CityCategoryIds.PARKS, R.string.rec_voroninsky_title, R.string.rec_voroninsky_short, R.string.rec_voroninsky_details, R.string.rec_voroninsky_address, R.drawable.ic_category_park),
        Recommendation(401, CityCategoryIds.FAMILY, R.string.rec_oceanarium_title, R.string.rec_oceanarium_short, R.string.rec_oceanarium_details, R.string.rec_oceanarium_address, R.drawable.ic_category_family),
        Recommendation(402, CityCategoryIds.FAMILY, R.string.rec_park_gagarina_title, R.string.rec_park_gagarina_short, R.string.rec_park_gagarina_details, R.string.rec_park_gagarina_address, R.drawable.ic_category_family),
        Recommendation(403, CityCategoryIds.FAMILY, R.string.rec_kidspace_title, R.string.rec_kidspace_short, R.string.rec_kidspace_details, R.string.rec_kidspace_address, R.drawable.ic_category_family),
        Recommendation(404, CityCategoryIds.FAMILY, R.string.rec_planetarium_title, R.string.rec_planetarium_short, R.string.rec_planetarium_details, R.string.rec_planetarium_address, R.drawable.ic_category_family),
        Recommendation(501, CityCategoryIds.MUSEUMS, R.string.rec_space_title, R.string.rec_space_short, R.string.rec_space_details, R.string.rec_space_address, R.drawable.ic_category_museum),
        Recommendation(502, CityCategoryIds.MUSEUMS, R.string.rec_art_title, R.string.rec_art_short, R.string.rec_art_details, R.string.rec_art_address, R.drawable.ic_category_museum),
        Recommendation(503, CityCategoryIds.MUSEUMS, R.string.rec_alabin_title, R.string.rec_alabin_short, R.string.rec_alabin_details, R.string.rec_alabin_address, R.drawable.ic_category_museum),
        Recommendation(504, CityCategoryIds.MUSEUMS, R.string.rec_modern_title, R.string.rec_modern_short, R.string.rec_modern_details, R.string.rec_modern_address, R.drawable.ic_category_museum)
    )

    fun getCategories(): List<RecommendationCategory> = categories

    fun getCategory(categoryId: Int): RecommendationCategory {
        return categories.firstOrNull { it.id == categoryId } ?: categories.first()
    }

    fun getRecommendationsForCategory(categoryId: Int): List<Recommendation> {
        return recommendations.filter { it.categoryId == categoryId }
    }

    fun getRecommendation(categoryId: Int, recommendationId: Int): Recommendation {
        return getRecommendationsForCategory(categoryId)
            .firstOrNull { it.id == recommendationId }
            ?: getRecommendationsForCategory(categoryId).first()
    }
}
