package ua.marchenko.fridgechef.recipe.application.port.out

import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import java.util.UUID

interface SaveRecipePort {
    fun save(recipe: Recipe): Recipe
    fun delete(id: UUID)
}
