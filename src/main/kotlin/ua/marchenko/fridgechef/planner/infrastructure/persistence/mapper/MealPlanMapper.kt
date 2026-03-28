package ua.marchenko.fridgechef.planner.infrastructure.persistence.mapper

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import ua.marchenko.fridgechef.planner.infrastructure.persistence.entity.MealPlanJpaEntity
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity.RecipeJpaEntity

/**
 * NOTE: toEntity() requires the recipe entity reference to be resolved by the adapter
 * before calling this mapper (via recipeRepository.getReferenceById). Mappers do not
 * inject repositories.
 */
@Component
class MealPlanMapper {

    fun toDomain(entity: MealPlanJpaEntity): MealPlan =
        throw UnsupportedOperationException("Not yet implemented")

    fun toEntity(domain: MealPlan, recipeEntity: RecipeJpaEntity): MealPlanJpaEntity =
        throw UnsupportedOperationException("Not yet implemented")
}
