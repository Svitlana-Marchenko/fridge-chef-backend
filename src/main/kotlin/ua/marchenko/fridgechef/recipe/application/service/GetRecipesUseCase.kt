package ua.marchenko.fridgechef.recipe.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.recipe.application.port.`in`.GetRecipesInPort
import ua.marchenko.fridgechef.recipe.application.port.out.LoadRecipePort
import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import java.util.UUID

@Service
class GetRecipesUseCase(
    private val loadRecipePort: LoadRecipePort,
) : GetRecipesInPort {
    override fun getRecipe(id: UUID): Recipe? =
        throw UnsupportedOperationException("Not yet implemented")

    override fun getAllRecipes(): List<Recipe> =
        throw UnsupportedOperationException("Not yet implemented")
}
