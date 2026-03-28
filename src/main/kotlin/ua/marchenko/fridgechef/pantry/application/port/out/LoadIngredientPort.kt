package ua.marchenko.fridgechef.pantry.application.port.out

import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import java.util.UUID

interface LoadIngredientPort {
    fun findById(id: UUID): Ingredient?
    fun findAll(): List<Ingredient>
}
