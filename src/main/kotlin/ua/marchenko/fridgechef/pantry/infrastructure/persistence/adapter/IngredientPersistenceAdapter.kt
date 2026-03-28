package ua.marchenko.fridgechef.pantry.infrastructure.persistence.adapter

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.pantry.application.port.out.LoadIngredientPort
import ua.marchenko.fridgechef.pantry.application.port.out.SaveIngredientPort
import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.mapper.IngredientMapper
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.repository.IngredientRepository
import java.util.UUID

@Component
class IngredientPersistenceAdapter(
    private val ingredientRepository: IngredientRepository,
    private val ingredientMapper: IngredientMapper,
) : LoadIngredientPort, SaveIngredientPort {

    override fun findById(id: UUID): Ingredient? =
        throw UnsupportedOperationException("Not yet implemented")

    override fun findAll(): List<Ingredient> =
        throw UnsupportedOperationException("Not yet implemented")

    override fun save(ingredient: Ingredient): Ingredient =
        throw UnsupportedOperationException("Not yet implemented")

    override fun delete(id: UUID) {
        throw UnsupportedOperationException("Not yet implemented")
    }
}
