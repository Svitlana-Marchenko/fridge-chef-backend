package ua.marchenko.fridgechef.recipe.application.port.`in`

import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import java.util.UUID

interface GetRecipesInPort {
    fun getRecipe(id: UUID): Recipe?
    fun getAllRecipes(): List<Recipe>
}
