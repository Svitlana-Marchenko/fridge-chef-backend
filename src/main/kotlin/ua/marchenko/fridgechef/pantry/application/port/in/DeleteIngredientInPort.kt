package ua.marchenko.fridgechef.pantry.application.port.`in`

import java.util.UUID

interface DeleteIngredientInPort {
    fun deleteIngredient(id: UUID)
}
