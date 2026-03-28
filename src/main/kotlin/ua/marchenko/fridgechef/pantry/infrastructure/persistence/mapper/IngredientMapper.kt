package ua.marchenko.fridgechef.pantry.infrastructure.persistence.mapper

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity.IngredientJpaEntity

@Component
class IngredientMapper {

    fun toDomain(entity: IngredientJpaEntity): Ingredient =
        throw UnsupportedOperationException("Not yet implemented")

    fun toEntity(domain: Ingredient): IngredientJpaEntity =
        throw UnsupportedOperationException("Not yet implemented")
}
