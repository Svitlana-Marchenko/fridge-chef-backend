package ua.marchenko.fridgechef.pantry.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.pantry.application.port.`in`.GetPantryInPort
import ua.marchenko.fridgechef.pantry.application.port.out.LoadIngredientPort
import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import java.util.UUID

@Service
class GetPantryUseCase(
    private val loadIngredientPort: LoadIngredientPort,
) : GetPantryInPort {
    override fun getIngredient(id: UUID): Ingredient? =
        throw UnsupportedOperationException("Not yet implemented")

    override fun getAllIngredients(): List<Ingredient> =
        throw UnsupportedOperationException("Not yet implemented")
}
