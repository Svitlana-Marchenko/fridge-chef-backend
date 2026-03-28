package ua.marchenko.fridgechef.pantry.application.port.out

import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import java.util.UUID

interface SaveIngredientPort {
    fun save(ingredient: Ingredient): Ingredient
    fun delete(id: UUID)
}
