package ua.marchenko.fridgechef.recipe.application.port.`in`

import java.util.UUID

interface DeleteRecipeInPort {
    fun deleteRecipe(id: UUID)
}
