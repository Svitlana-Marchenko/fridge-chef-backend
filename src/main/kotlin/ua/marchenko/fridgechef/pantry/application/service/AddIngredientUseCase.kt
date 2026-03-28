package ua.marchenko.fridgechef.pantry.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.pantry.application.port.`in`.AddIngredientCommand
import ua.marchenko.fridgechef.pantry.application.port.`in`.AddIngredientInPort
import ua.marchenko.fridgechef.pantry.application.port.out.LoadIngredientPort
import ua.marchenko.fridgechef.pantry.application.port.out.SaveIngredientPort
import ua.marchenko.fridgechef.pantry.domain.model.Ingredient

@Service
class AddIngredientUseCase(
    private val loadIngredientPort: LoadIngredientPort,
    private val saveIngredientPort: SaveIngredientPort,
) : AddIngredientInPort {
    override fun addIngredient(command: AddIngredientCommand): Ingredient =
        throw UnsupportedOperationException("Not yet implemented")
}
