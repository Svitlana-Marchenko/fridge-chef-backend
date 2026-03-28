package ua.marchenko.fridgechef.recipe.application.port.`in`

import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import ua.marchenko.fridgechef.recipe.domain.valueobject.RecipeIngredient
import java.util.UUID

data class UpdateRecipeCommand(
    val id: UUID,
    val name: String,
    val description: String?,
    val steps: List<String>,
    val isFavorite: Boolean,
    val ingredients: List<RecipeIngredient>,
)

interface UpdateRecipeInPort {
    fun updateRecipe(command: UpdateRecipeCommand): Recipe
}
