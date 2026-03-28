package ua.marchenko.fridgechef.recipe.infrastructure.persistence.mapper

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity.RecipeJpaEntity

@Component
class RecipeMapper {

    fun toDomain(entity: RecipeJpaEntity): Recipe =
        throw UnsupportedOperationException("Not yet implemented")

    fun toEntity(domain: Recipe): RecipeJpaEntity =
        throw UnsupportedOperationException("Not yet implemented")
}
