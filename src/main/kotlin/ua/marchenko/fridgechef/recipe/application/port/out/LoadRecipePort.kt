package ua.marchenko.fridgechef.recipe.application.port.out

import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import java.util.UUID

interface LoadRecipePort {
    fun findById(id: UUID): Recipe?
    fun findAll(): List<Recipe>
}
