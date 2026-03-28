package ua.marchenko.fridgechef.recipe.domain.model

import ua.marchenko.fridgechef.recipe.domain.valueobject.RecipeIngredient
import java.time.LocalDateTime
import java.util.UUID

data class Recipe(
    val id: UUID,
    val name: String,
    val description: String?,
    val steps: List<String>,
    val isFavorite: Boolean,
    val createdAt: LocalDateTime,
    val ingredients: List<RecipeIngredient>,
)
