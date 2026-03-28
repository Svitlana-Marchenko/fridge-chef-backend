package ua.marchenko.fridgechef.recipe.application.port.`in`

import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import ua.marchenko.fridgechef.recipe.domain.valueobject.RecipeIngredient

data class CreateRecipeCommand(
    val name: String,
    val description: String?,
    val steps: List<String>,
    val isFavorite: Boolean,
    val ingredients: List<RecipeIngredient>,
)

interface CreateRecipeInPort {
    fun createRecipe(command: CreateRecipeCommand): Recipe
}
