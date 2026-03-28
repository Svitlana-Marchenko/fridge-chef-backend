package ua.marchenko.fridgechef.recipe.domain.valueobject

import ua.marchenko.fridgechef.pantry.domain.valueobject.Unit as MeasurementUnit
import java.util.UUID

data class RecipeIngredient(
    val id: UUID,
    val recipeId: UUID,
    val ingredientId: UUID,
    val quantity: Double,
    val unit: MeasurementUnit,
)
