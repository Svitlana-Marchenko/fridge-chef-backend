package ua.marchenko.fridgechef.recipe.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.recipe.application.port.`in`.CreateRecipeCommand
import ua.marchenko.fridgechef.recipe.application.port.`in`.CreateRecipeInPort
import ua.marchenko.fridgechef.recipe.application.port.out.LoadRecipePort
import ua.marchenko.fridgechef.recipe.application.port.out.SaveRecipePort
import ua.marchenko.fridgechef.recipe.domain.model.Recipe

@Service
class CreateRecipeUseCase(
    private val loadRecipePort: LoadRecipePort,
    private val saveRecipePort: SaveRecipePort,
) : CreateRecipeInPort {
    override fun createRecipe(command: CreateRecipeCommand): Recipe =
        throw UnsupportedOperationException("Not yet implemented")
}
