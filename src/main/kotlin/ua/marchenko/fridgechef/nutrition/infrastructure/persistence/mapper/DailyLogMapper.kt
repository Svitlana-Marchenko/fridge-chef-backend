package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.mapper

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import ua.marchenko.fridgechef.nutrition.infrastructure.persistence.entity.DailyLogJpaEntity
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity.RecipeJpaEntity

/**
 * NOTE: toEntity() requires the recipe entity reference to be resolved by the adapter
 * before calling this mapper (via recipeRepository.getReferenceById). Mappers do not
 * inject repositories.
 */
@Component
class DailyLogMapper {

    fun toDomain(entity: DailyLogJpaEntity): DailyLog =
        throw UnsupportedOperationException("Not yet implemented")

    fun toEntity(domain: DailyLog, recipeEntity: RecipeJpaEntity): DailyLogJpaEntity =
        throw UnsupportedOperationException("Not yet implemented")
}
