package ua.marchenko.fridgechef.pantry.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.pantry.application.port.`in`.DeleteIngredientInPort
import ua.marchenko.fridgechef.pantry.application.port.out.SaveIngredientPort
import java.util.UUID

@Service
class DeleteIngredientUseCase(
    private val saveIngredientPort: SaveIngredientPort,
) : DeleteIngredientInPort {
    override fun deleteIngredient(id: UUID) {
        throw UnsupportedOperationException("Not yet implemented")
    }
}
