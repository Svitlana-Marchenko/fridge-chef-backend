package ua.marchenko.fridgechef.recipe.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.recipe.application.port.`in`.DeleteRecipeInPort
import ua.marchenko.fridgechef.recipe.application.port.out.SaveRecipePort
import java.util.UUID

@Service
class DeleteRecipeUseCase(
    private val saveRecipePort: SaveRecipePort,
) : DeleteRecipeInPort {
    override fun deleteRecipe(id: UUID) {
        throw UnsupportedOperationException("Not yet implemented")
    }
}
