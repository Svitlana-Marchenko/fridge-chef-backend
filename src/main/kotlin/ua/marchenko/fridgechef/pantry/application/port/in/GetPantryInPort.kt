package ua.marchenko.fridgechef.pantry.application.port.`in`

import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import java.util.UUID

interface GetPantryInPort {
    fun getIngredient(id: UUID): Ingredient?
    fun getAllIngredients(): List<Ingredient>
}
