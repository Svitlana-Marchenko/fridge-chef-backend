package ua.marchenko.fridgechef.pantry.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.pantry.application.port.`in`.UpdateIngredientCommand
import ua.marchenko.fridgechef.pantry.application.port.`in`.UpdateIngredientInPort
import ua.marchenko.fridgechef.pantry.application.port.out.LoadIngredientPort
import ua.marchenko.fridgechef.pantry.application.port.out.SaveIngredientPort
import ua.marchenko.fridgechef.pantry.domain.model.Ingredient

@Service
class UpdateIngredientUseCase(
    private val loadIngredientPort: LoadIngredientPort,
    private val saveIngredientPort: SaveIngredientPort,
) : UpdateIngredientInPort {
    override fun updateIngredient(command: UpdateIngredientCommand): Ingredient =
        throw UnsupportedOperationException("Not yet implemented")
}
