package ua.marchenko.fridgechef.pantry.domain.valueobject

import java.util.UUID

data class NutritionInfo(
    val id: UUID,
    val ingredientId: UUID,
    val caloriesPer100: Double,
    val proteinPer100: Double,
    val carbsPer100: Double,
    val fatsPer100: Double,
    val fiberPer100: Double,
    val sugarPer100: Double,
)
