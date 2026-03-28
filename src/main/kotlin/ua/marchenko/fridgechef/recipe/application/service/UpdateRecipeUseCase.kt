package ua.marchenko.fridgechef.recipe.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.recipe.application.port.`in`.UpdateRecipeCommand
import ua.marchenko.fridgechef.recipe.application.port.`in`.UpdateRecipeInPort
import ua.marchenko.fridgechef.recipe.application.port.out.LoadRecipePort
import ua.marchenko.fridgechef.recipe.application.port.out.SaveRecipePort
import ua.marchenko.fridgechef.recipe.domain.model.Recipe

@Service
class UpdateRecipeUseCase(
    private val loadRecipePort: LoadRecipePort,
    private val saveRecipePort: SaveRecipePort,
) : UpdateRecipeInPort {
    override fun updateRecipe(command: UpdateRecipeCommand): Recipe =
        throw UnsupportedOperationException("Not yet implemented")
}
