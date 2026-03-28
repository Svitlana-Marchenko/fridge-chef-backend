package ua.marchenko.fridgechef.recipe.infrastructure.persistence.adapter

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.recipe.application.port.out.LoadRecipePort
import ua.marchenko.fridgechef.recipe.application.port.out.SaveRecipePort
import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.mapper.RecipeMapper
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.repository.RecipeRepository
import java.util.UUID

@Component
class RecipePersistenceAdapter(
    private val recipeRepository: RecipeRepository,
    private val recipeMapper: RecipeMapper,
) : LoadRecipePort, SaveRecipePort {

    override fun findById(id: UUID): Recipe? =
        throw UnsupportedOperationException("Not yet implemented")

    override fun findAll(): List<Recipe> =
        throw UnsupportedOperationException("Not yet implemented")

    override fun save(recipe: Recipe): Recipe =
        throw UnsupportedOperationException("Not yet implemented")

    override fun delete(id: UUID) {
        throw UnsupportedOperationException("Not yet implemented")
    }
}
